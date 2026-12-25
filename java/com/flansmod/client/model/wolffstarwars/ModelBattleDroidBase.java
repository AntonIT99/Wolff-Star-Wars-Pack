package com.flansmod.client.model.wolffstarwars;

import com.flansmod.client.model.ModelCustomArmour;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Vector3f;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * The stance and gait of the battle droids. They turn around the joints of their own frame instead of the player's, bend their elbows, knees
 * and ankles, and march with stiff, even steps.
 */
public abstract class ModelBattleDroidBase extends ModelCustomArmour
{
    /**
     * The build of a droid. Joints are those of the left side, in the coordinates the whole model is drawn in with the feet at 24; the right
     * side mirrors them. Lengths are in model pixels, angles in radians.
     *
     * @param stride
     *            how far a foot reaches forward and back at full speed
     * @param standingDrop
     *            how far the droid sinks into its knees when it stands
     * @param armHang
     *            how far the upper arm hangs back from the player's
     * @param elbowBend
     *            the bend of the elbow of a hanging arm
     * @param aimDrop
     *            how far the upper arm drops below the forearm of a raised arm
     * @param waistTurn
     *            how much of the wearer's head turn the torso follows, for droids that cannot turn their head
     * @param grip
     *            where the left hand holds an item, relative to the player's hand
     */
    protected record Frame(Vector3f neck, Vector3f shoulder, Vector3f elbow, Vector3f hip, Vector3f knee, Vector3f ankle, float stride, float stepHeight, float standingDrop, float armHang,
        float elbowBend, float aimDrop, float waistTurn, Vector3f grip)
    {}

    protected static final Frame B1 = new Frame(new Vector3f(0F, -6.5F, 1F), new Vector3f(4.75F, 1F, 0.5F), new Vector3f(5F, 6F, 0.5F), new Vector3f(2.15F, 13F, 0.5F),
        new Vector3f(2.15F, 18F, 0.5F), new Vector3f(2.15F, 22.5F, 0.5F), 5.5F, 2.5F, 0.15F, 0.1F, 0.35F, 0.8F, 0F, new Vector3f(-1F, 1.2F, -1.2F));

    private static final float GROUND = 24F;
    /** How far Minecraft sinks a sneaking player into the ground, in model pixels. */
    private static final float SNEAKING_DROP = 2.13F;
    /** The height of the player's hips, which a seat is made for. */
    private static final float SEAT = 12F;
    /** The swing of the player model's legs at full speed, which the droid's stride is measured by. */
    private static final float FULL_SWING = 1.4F;
    /** Vanilla's walk cycle per travelled distance. */
    private static final float CYCLE = 0.6662F;
    private static final float MAX_WAIST_TURN = 0.7F;

    private final Frame frame;
    private final float thigh;
    private final float shin;

    protected ModelBattleDroidBase(Frame frame)
    {
        this.frame = frame;
        thigh = frame.knee().y() - frame.hip().y();
        shin = frame.ankle().y() - frame.knee().y();
    }

    @Override
    public boolean hasOwnPose()
    {
        return true;
    }

    @Override
    protected void poseUpperBody(LivingEntity wearer)
    {
        if (isStanding(wearer) && !crouching)
        {
            float reach = thigh + shin;
            float stride = Math.max(footOffset(rightLeg.xRot), Math.max(footOffset(leftLeg.xRot), Math.max(-footOffset(rightLeg.xRot), -footOffset(leftLeg.xRot))));
            body.y += frame.standingDrop() + reach - Mth.sqrt(reach * reach - stride * stride);
            // The hips stay behind with the legs.
            float turn = Mth.clamp(head.yRot * frame.waistTurn(), -MAX_WAIST_TURN, MAX_WAIST_TURN);
            body.yRot += turn;
            hips.yRot = -turn;
        }
        else if (riding)
            body.y += Math.max(0F, SEAT - frame.hip().y());
        attachToBody(head, frame.neck());
        poseArm(wearer, rightArm, rightForearm, HumanoidArm.RIGHT);
        poseArm(wearer, leftArm, leftForearm, HumanoidArm.LEFT);
    }

    private void poseArm(LivingEntity wearer, ModelPart arm, ModelPart forearm, HumanoidArm side)
    {
        // The forearm keeps the direction of the player's arm, and with it the aim; only the upper arm drops from it.
        float upper = frame.armHang();
        float lower = frame.elbowBend();
        if (isLying(wearer))
        {
            upper = 0F;
            lower = 0F;
        }
        else if (isArmSupporting(wearer, side))
        {
            // The droid's shoulders are too far apart for the player's supporting arm to reach the gun.
            upper = 0.15F;
            lower = upper;
            arm.xRot += 0.3F;
            arm.yRot += side == HumanoidArm.LEFT ? 0.3F : -0.3F;
        }
        else if (isArmRaised(wearer, side))
        {
            upper = frame.aimDrop() * Mth.clamp(-arm.xRot, 0F, 1F);
            lower = upper;
        }
        else if (attackTime <= 0F && !riding)
        {
            arm.xRot *= 0.6F;
            arm.yRot = body.yRot;
            arm.zRot = 0F;
        }
        arm.xRot += upper;
        attachToBody(arm, onSide(frame.shoulder(), side));
        bend(forearm, arm, onSide(frame.elbow(), side), -lower);
    }

    @Override
    public void translateToModelHand(PoseStack poseStack, HumanoidArm side)
    {
        super.translateToModelHand(poseStack, side);
        Vector3f grip = onSide(frame.grip(), side);
        poseStack.translate(grip.x() / 16F, grip.y() / 16F, grip.z() / 16F);
    }

    @Override
    protected void poseLegs(LivingEntity wearer, float limbSwing, float limbSwingAmount)
    {
        float bodyTurn = body.yRot;
        body.yRot += hips.yRot;
        float lift = Mth.sin(limbSwing * CYCLE) * Math.min(limbSwingAmount, 1F) * frame.stepHeight();
        poseLeg(wearer, rightLeg, rightShin, rightFoot, HumanoidArm.RIGHT, limbSwingAmount, Math.max(0F, lift));
        poseLeg(wearer, leftLeg, leftShin, leftFoot, HumanoidArm.LEFT, limbSwingAmount, Math.max(0F, -lift));
        body.yRot = bodyTurn;
    }

    private void poseLeg(LivingEntity wearer, ModelPart leg, ModelPart shinPart, ModelPart foot, HumanoidArm side, float amount, float lift)
    {
        if (isStanding(wearer))
        {
            step(wearer, leg, shinPart, foot, side, amount, lift);
            return;
        }
        attachToBody(leg, onSide(frame.hip(), side));
        bend(shinPart, leg, onSide(frame.knee(), side), riding ? 1.35F : 0.15F);
    }

    /** Puts one foot on its place in the walk cycle, flat, and bends the leg to reach it. */
    private void step(LivingEntity wearer, ModelPart leg, ModelPart shinPart, ModelPart foot, HumanoidArm side, float amount, float lift)
    {
        Vector3f hip = onSide(frame.hip(), side);
        Vector3f knee = onSide(frame.knee(), side);
        Vector3f ankle = onSide(frame.ankle(), side);

        // An even pace between two abrupt turns looks like a machine; the player's leg slows down towards each end of its swing.
        float swing = Math.min(amount, 1F) * FULL_SWING;
        float offset = swing > 0.01F ? footOffset(swing) * (float) Math.asin(Mth.clamp(leg.xRot / swing, -1F, 1F)) / Mth.HALF_PI : 0F;

        leg.xRot = 0F;
        attachToBody(leg, hip);
        float hipY = leg.y + hip.y() - 12F;
        float ground = crouching && wearer instanceof Player ? GROUND - SNEAKING_DROP : GROUND;
        float down = ground - (GROUND - ankle.y()) - lift - hipY;
        float back = crouching ? offset - 1F : offset;

        float distance = Mth.clamp(Mth.sqrt(down * down + back * back), 2F, thigh + shin - 0.01F);
        float thighBend = (float) Math.acos((thigh * thigh + distance * distance - shin * shin) / (2F * thigh * distance));
        float shinBend = (float) Math.acos((shin * shin + distance * distance - thigh * thigh) / (2F * shin * distance));

        leg.xRot = (float) Mth.atan2(back, down) - thighBend;
        attachToBody(leg, hip);
        bend(shinPart, leg, knee, thighBend + shinBend);
        bend(foot, leg, ankle, -leg.xRot - thighBend - shinBend);
    }

    private static Vector3f onSide(Vector3f left, HumanoidArm side)
    {
        return side == HumanoidArm.LEFT ? left : new Vector3f(-left.x(), left.y(), left.z());
    }

    private float footOffset(float legSwing)
    {
        return Mth.clamp(legSwing / FULL_SWING, -1F, 1F) * frame.stride();
    }

    private boolean isStanding(LivingEntity wearer)
    {
        return !riding && !isLying(wearer) && !wearer.isFallFlying();
    }

    private static boolean isLying(LivingEntity wearer)
    {
        return wearer.isVisuallySwimming() || wearer.getSwimAmount(1F) > 0F;
    }
}
