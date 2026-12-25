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
 * The stance and gait of the B1 battle droids. They turn around the joints of their own frame instead of the player's, bend their elbows,
 * knees and ankles, and march with stiff, even steps.
 */
public abstract class ModelBattleDroidBase extends ModelCustomArmour
{
    private static final Vector3f NECK = new Vector3f(0F, -6.5F, 1F);
    private static final Vector3f RIGHT_SHOULDER = new Vector3f(-4.75F, 1F, 0.5F);
    private static final Vector3f LEFT_SHOULDER = new Vector3f(4.75F, 1F, 0.5F);
    private static final Vector3f RIGHT_ELBOW = new Vector3f(-5F, 6F, 0.5F);
    private static final Vector3f LEFT_ELBOW = new Vector3f(5F, 6F, 0.5F);
    private static final Vector3f RIGHT_HIP = new Vector3f(-2.15F, 13F, 0.5F);
    private static final Vector3f LEFT_HIP = new Vector3f(2.15F, 13F, 0.5F);
    private static final Vector3f RIGHT_KNEE = new Vector3f(-2.15F, 18F, 0.5F);
    private static final Vector3f LEFT_KNEE = new Vector3f(2.15F, 18F, 0.5F);
    private static final Vector3f RIGHT_ANKLE = new Vector3f(-2.15F, 22.5F, 0.5F);
    private static final Vector3f LEFT_ANKLE = new Vector3f(2.15F, 22.5F, 0.5F);

    private static final float THIGH = 5F;
    private static final float SHIN = 4.5F;
    /** Height of the ankles above the ground. */
    private static final float ANKLE_HEIGHT = 1.5F;
    private static final float GROUND = 24F;
    /** How far Minecraft sinks a sneaking player into the ground, in model pixels. */
    private static final float SNEAKING_DROP = 2.13F;
    /** The swing of the player model's legs at full speed, which the droid's stride is measured by. */
    private static final float FULL_SWING = 1.4F;
    private static final float STRIDE = 5.5F;
    private static final float STEP_HEIGHT = 2.5F;
    /** Keeps the knees slightly bent when the droid stands. */
    private static final float STANDING_DROP = 0.15F;
    /** Vanilla's walk cycle per travelled distance. */
    private static final float CYCLE = 0.6662F;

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
            float reach = THIGH + SHIN;
            float stride = Math.max(footOffset(rightLeg.xRot), Math.max(footOffset(leftLeg.xRot), Math.max(-footOffset(rightLeg.xRot), -footOffset(leftLeg.xRot))));
            body.y += STANDING_DROP + reach - Mth.sqrt(reach * reach - stride * stride);
        }
        attachToBody(head, NECK);
        poseArm(wearer, rightArm, rightForearm, HumanoidArm.RIGHT, RIGHT_SHOULDER, RIGHT_ELBOW);
        poseArm(wearer, leftArm, leftForearm, HumanoidArm.LEFT, LEFT_SHOULDER, LEFT_ELBOW);
    }

    private void poseArm(LivingEntity wearer, ModelPart arm, ModelPart forearm, HumanoidArm side, Vector3f shoulder, Vector3f elbow)
    {
        // The forearm keeps the direction of the player's arm, and with it the aim; only the upper arm drops from it.
        float upper = 0.1F;
        float lower = 0.35F;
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
            upper = 0.8F * Mth.clamp(-arm.xRot, 0F, 1F);
            lower = upper;
        }
        else if (attackTime <= 0F && !riding)
        {
            arm.xRot *= 0.6F;
            arm.yRot = 0F;
            arm.zRot = 0F;
        }
        arm.xRot += upper;
        attachToBody(arm, shoulder);
        bend(forearm, arm, elbow, -lower);
    }

    /** The droid's hands are slimmer and sit further in than the player's, so the grip moves into them. */
    @Override
    public void translateToModelHand(PoseStack poseStack, HumanoidArm side)
    {
        super.translateToModelHand(poseStack, side);
        poseStack.translate((side == HumanoidArm.LEFT ? -1F : 1F) / 16F, 1.2F / 16F, -1.2F / 16F);
    }

    @Override
    protected void poseLegs(LivingEntity wearer, float limbSwing, float limbSwingAmount)
    {
        if (isStanding(wearer))
        {
            float lift = Mth.sin(limbSwing * CYCLE) * Math.min(limbSwingAmount, 1F) * STEP_HEIGHT;
            step(wearer, rightLeg, rightShin, rightFoot, RIGHT_HIP, RIGHT_KNEE, RIGHT_ANKLE, limbSwingAmount, Math.max(0F, lift));
            step(wearer, leftLeg, leftShin, leftFoot, LEFT_HIP, LEFT_KNEE, LEFT_ANKLE, limbSwingAmount, Math.max(0F, -lift));
            return;
        }
        float knee = riding ? 1.35F : 0.15F;
        attachToBody(rightLeg, RIGHT_HIP);
        attachToBody(leftLeg, LEFT_HIP);
        bend(rightShin, rightLeg, RIGHT_KNEE, knee);
        bend(leftShin, leftLeg, LEFT_KNEE, knee);
    }

    /** Puts one foot on its place in the walk cycle, flat, and bends the leg to reach it. */
    private void step(LivingEntity wearer, ModelPart leg, ModelPart shin, ModelPart foot, Vector3f hip, Vector3f knee, Vector3f ankle, float amount, float lift)
    {
        // An even pace between two abrupt turns looks like a machine; the player's leg slows down towards each end of its swing.
        float swing = Math.min(amount, 1F) * FULL_SWING;
        float offset = swing > 0.01F ? footOffset(swing) * (float) Math.asin(Mth.clamp(leg.xRot / swing, -1F, 1F)) / Mth.HALF_PI : 0F;

        leg.xRot = 0F;
        attachToBody(leg, hip);
        float hipY = leg.y + hip.y() - 12F;
        float ground = crouching && wearer instanceof Player ? GROUND - SNEAKING_DROP : GROUND;
        float down = ground - ANKLE_HEIGHT - lift - hipY;
        float back = crouching ? offset - 1F : offset;

        float distance = Mth.clamp(Mth.sqrt(down * down + back * back), 2F, THIGH + SHIN - 0.01F);
        float thighBend = (float) Math.acos((THIGH * THIGH + distance * distance - SHIN * SHIN) / (2F * THIGH * distance));
        float shinBend = (float) Math.acos((SHIN * SHIN + distance * distance - THIGH * THIGH) / (2F * SHIN * distance));

        leg.xRot = (float) Mth.atan2(back, down) - thighBend;
        attachToBody(leg, hip);
        bend(shin, leg, knee, thighBend + shinBend);
        bend(foot, leg, ankle, -leg.xRot - thighBend - shinBend);
    }

    private static float footOffset(float legSwing)
    {
        return Mth.clamp(legSwing / FULL_SWING, -1F, 1F) * STRIDE;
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
