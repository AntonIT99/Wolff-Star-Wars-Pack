package com.flansmod.client.model.wolffstarwars;

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmodultimate.common.guns.GunArmPoses;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * The movement of the droideka. It walks on three legs, lifting one at a time, and points both blasters where its wearer looks. A sprinting
 * droideka folds up into a wheel and rolls; it unfolds again to walk or to fire.
 *
 * <p>
 * Joints are in the coordinates the whole model is drawn in with the feet at 24. Lengths are in model pixels, angles in radians.
 * </p>
 */
public abstract class ModelDroidekaBase extends ModelCustomArmour
{
    /**
     * A leg that bends at the knee.
     *
     * @param phase
     *            where in the walk cycle the leg is when the others start theirs
     * @param foldedFoot
     *            where the foot rests in the wheel
     */
    private record Leg(Vector3f hip, Vector3f knee, Vector3f foot, float phase, Vector3f foldedFoot)
    {}

    /** The turns of a leg's upper part, and of its lower part relative to the upper. */
    private record LegTurn(Quaternionf thigh, Quaternionf calf)
    {}

    /** What the wheel needs to remember about one wearer between two frames. */
    private static final class Motion
    {
        private long time = Util.getMillis();
        private float walk;
        private float speed;
        /** 0 for standing, 1 for a finished wheel. */
        private float fold;
        private float roll;
    }

    private static final float GROUND = 24F;
    /** How far Minecraft sinks a sneaking player into the ground. */
    private static final float SNEAKING_DROP = 2.13F;

    private static final Vector3f WAIST = new Vector3f(0.5F, 9F, 1F);
    private static final Vector3f NECK = new Vector3f(0.5F, -7.9F, -5F);
    private static final Vector3f RIGHT_SHOULDER = new Vector3f(-6F, 0F, -2F);
    private static final Vector3f LEFT_SHOULDER = new Vector3f(7F, 0F, -2F);
    private static final Vector3f RIGHT_WRIST = new Vector3f(-9.5F, 8F, -6F);
    private static final Vector3f LEFT_WRIST = new Vector3f(10.5F, 8F, -6F);
    private static final Leg[] LEGS = {
        new Leg(new Vector3f(-3F, 13F, -2F), new Vector3f(-10.5F, 15F, -6.8F), new Vector3f(-9.8F, 24F, -6.4F), 0F, new Vector3f(-4.1F, -1.5F, -12.4F)),
        new Leg(new Vector3f(4F, 13F, -2F), new Vector3f(11.5F, 15F, -6.8F), new Vector3f(10.8F, 24F, -6.4F), 1F / 3F, new Vector3f(5.1F, -1.5F, -12.4F)),
        new Leg(new Vector3f(0F, 13F, 3F), new Vector3f(0F, 15F, 10.4F), new Vector3f(0F, 24F, 10F), 2F / 3F, new Vector3f(0F, -4F, -11.5F))};

    /** The walked distance, in units of the limb swing, in which every leg makes one step. */
    private static final float CYCLE = 7F;
    /** How far a foot reaches forward and back. */
    private static final float STRIDE = 5F;
    private static final float STEP_HEIGHT = 3F;
    /** The part of the cycle a foot stays on the ground, so that two of the three always do. */
    private static final float STANCE = 2F / 3F;

    private static final float FOLD_MILLIS = 350F;
    private static final Vector3f WHEEL_CENTER = new Vector3f(0.5F, 0.2F, -3.6F);
    private static final float WHEEL_RADIUS = 10.6F;
    /** The turn of the wheel per limb swing, which grows by one every four pixels. */
    private static final float ROLL_SPEED = 4F / WHEEL_RADIUS;
    /** How long a shot keeps the droideka from folding up. */
    private static final int SHOT_TICKS = 20;

    private static final Quaternionf FOLDED_HEAD = new Quaternionf().rotationX(0.61F);
    private static final Quaternionf FOLDED_ABDOMEN = new Quaternionf().rotationX(-2.27F);
    private static final Quaternionf FOLDED_FINS = new Quaternionf().rotationX(2F);
    private static final Quaternionf FOLDED_BLASTER = new Quaternionf().rotationX(-1.75F);
    private static final float FOLDED_ARM_PITCH = -0.3F;
    private static final float FOLDED_ARM_ROLL = 0.36F;

    /** Models are shared by all wearers and only used on the render thread. */
    private final Map<LivingEntity, Motion> motions = new WeakHashMap<>();
    private final ModelPart[] thighs = new ModelPart[LEGS.length];
    private final ModelPart[] calves = new ModelPart[LEGS.length];
    private ModelPart abdomen;
    private ModelPart fins;

    /** Hangs the abdomen, the plates behind it and the right, left and rear leg on the body. */
    protected void addLowerBody(ModelRendererTurbo[] abdomenModel, ModelRendererTurbo[] finModel, ModelRendererTurbo[][] thighModels, ModelRendererTurbo[][] calfModels)
    {
        abdomen = addJoint(abdomenModel, body);
        fins = addJoint(finModel, body);
        for (int i = 0; i < LEGS.length; i++)
        {
            thighs[i] = addJoint(thighModels[i], body, abdomen);
            calves[i] = addJoint(calfModels[i], body, abdomen, thighs[i]);
        }
    }

    @Override
    public boolean hasOwnPose()
    {
        return true;
    }

    @Override
    protected void poseUpperBody(LivingEntity wearer)
    {
        Motion motion = motion(wearer);
        float fold = smooth(motion.fold);
        float step = stepSize(motion.speed) * (1F - fold);
        float cycle = Mth.TWO_PI * motion.walk / CYCLE;
        float yaw = head.yRot;
        float pitch = isLying(wearer) ? 0F : head.xRot;

        // The torso follows about half of the wearer's look, and waddles with the steps.
        float turn = Mth.clamp(yaw * 0.5F, -0.6F, 0.6F) * (1F - fold);
        float sway = 0.05F * step * Mth.sin(cycle);
        float nod = 0.04F * step * Mth.sin(3F * cycle);
        float sink = 0.5F * step * Math.abs(Mth.sin(1.5F * cycle));
        if (crouching)
            sink += 4F;
        else if (riding)
            sink -= 2F;

        Quaternionf upright = euler(nod, turn, sway);
        turn(body, body, WAIST, upright);
        body.y += sink;
        Vector3f center = new Vector3f(WHEEL_CENTER).rotate(upright).add(body.x, body.y, body.z);
        center.lerp(new Vector3f(WHEEL_CENTER.x(), GROUND - WHEEL_RADIUS, 0F), fold);
        Quaternionf torso = new Quaternionf().rotationX(motion.fold < 1F ? motion.roll * fold : motion.roll).mul(new Quaternionf(upright).slerp(new Quaternionf(), fold));
        turn(body, body, WHEEL_CENTER, torso);
        body.x += center.x() - WHEEL_CENTER.x();
        body.y += center.y() - WHEEL_CENTER.y();
        body.z += center.z() - WHEEL_CENTER.z();

        // The parts below turn relative to the torso.
        Quaternionf level = new Quaternionf(upright).conjugate();
        Quaternionf hipSway = new Quaternionf(level).rotateZ(sway * 0.3F);
        turn(abdomen, body, WAIST, new Quaternionf(hipSway).slerp(FOLDED_ABDOMEN, fold));
        turn(fins, body, WAIST, new Quaternionf(hipSway).slerp(FOLDED_FINS, fold));

        Quaternionf look = new Quaternionf(level).mul(euler(0F, turn, 0F)).mul(euler(Mth.clamp(pitch, -0.5F, 0.6F), Mth.clamp(yaw - turn, -0.7F, 0.7F), 0F));
        setRotation(head, new Quaternionf(torso).mul(look.slerp(FOLDED_HEAD, fold)));
        attachToBody(head, NECK);

        // Both blasters belong to the one gun in the wearer's hand.
        boolean raised = isArmRaised(wearer, HumanoidArm.RIGHT) || isArmRaised(wearer, HumanoidArm.LEFT);
        for (HumanoidArm side : HumanoidArm.values())
        {
            float swing = 0.05F * step * Mth.sin(side == HumanoidArm.RIGHT ? cycle : cycle + Mth.PI);
            Quaternionf aim = new Quaternionf(level).mul(raised ? euler(pitch, yaw, 0F) : euler(0.35F + swing, turn, 0F));
            poseArm(side, torso, new Quaternionf().rotationX((raised ? 0.2F * pitch : 0F) + swing), aim, fold);
        }
    }

    /** Turns an arm to the given directions, both relative to the torso. */
    private void poseArm(HumanoidArm side, Quaternionf torso, Quaternionf upper, Quaternionf aim, float fold)
    {
        boolean left = side == HumanoidArm.LEFT;
        ModelPart arm = left ? leftArm : rightArm;
        Quaternionf folded = euler(FOLDED_ARM_PITCH, 0F, left ? FOLDED_ARM_ROLL : -FOLDED_ARM_ROLL);
        Quaternionf foldedBlaster = new Quaternionf(folded).conjugate().mul(FOLDED_BLASTER);
        upper.slerp(folded, fold);
        Quaternionf blaster = new Quaternionf(upper).conjugate().mul(aim).slerp(foldedBlaster, fold);

        setRotation(arm, new Quaternionf(torso).mul(upper));
        attachToBody(arm, left ? LEFT_SHOULDER : RIGHT_SHOULDER);
        turn(left ? leftForearm : rightForearm, arm, left ? LEFT_WRIST : RIGHT_WRIST, blaster);
    }

    @Override
    public void translateToModelHand(PoseStack poseStack, HumanoidArm side)
    {
        super.translateToModelHand(poseStack, side);
        // The player's hand is at the lower end of the arm, the droideka's blaster points forward.
        boolean left = side == HumanoidArm.LEFT;
        poseStack.translate((left ? 5.5F : -4.5F) / 16F, 6.15F / 16F, -7F / 16F);
        poseStack.mulPose(new Quaternionf().rotationX(-Mth.HALF_PI));
        poseStack.translate(0F, -10F / 16F, 0F);
    }

    @Override
    protected void poseLegs(LivingEntity wearer, float limbSwing, float limbSwingAmount)
    {
        Motion motion = motion(wearer);
        float fold = smooth(motion.fold);
        float step = stepSize(limbSwingAmount) * (1F - fold);
        float cycle = (isMovingBackwards(wearer) ? -limbSwing : limbSwing) / CYCLE;
        float ground = crouching && wearer instanceof Player ? -SNEAKING_DROP : 0F;
        Quaternionf abdomenTurn = rotation(abdomen);
        Quaternionf standing = rotation(body).mul(abdomenTurn);

        for (int i = 0; i < LEGS.length; i++)
        {
            Leg leg = LEGS[i];
            Vector3f foot = new Vector3f(leg.foot());
            float phase = Mth.positiveModulo(cycle + leg.phase(), 1F);
            float swing = Math.max(0F, (phase - STANCE) / (1F - STANCE));
            float offset = phase < STANCE ? 2F * phase / STANCE - 1F : 1F - 2F * smooth(swing);
            foot.add(0F, ground - Mth.sin(Mth.PI * swing) * step * STEP_HEIGHT, offset * step * STRIDE);
            if (crouching)
                foot.add(new Vector3f(leg.foot().x() - WAIST.x(), 0F, leg.foot().z() - WAIST.z()).normalize(1.5F));
            else if (riding)
                foot.y = 16.5F;

            // Both feet positions are taken into the frame of the abdomen, which the legs hang on.
            foot.sub(body.x, body.y, body.z).rotate(rotation(body).conjugate());
            LegTurn walking = reach(leg, inAbdomen(foot, abdomenTurn), new Vector3f(0F, -1F, 0F).rotate(new Quaternionf(standing).conjugate()));
            if (fold > 0F)
            {
                LegTurn folded = reach(leg, inAbdomen(new Vector3f(leg.foldedFoot()), FOLDED_ABDOMEN), new Vector3f(0F, 1F, -1F).rotate(new Quaternionf(FOLDED_ABDOMEN).conjugate()));
                walking.thigh().slerp(folded.thigh(), fold);
                walking.calf().slerp(folded.calf(), fold);
            }
            turn(thighs[i], abdomen, leg.hip(), walking.thigh());
            turn(calves[i], thighs[i], leg.knee(), walking.calf());
        }
        advance(motion, isRolling(wearer), limbSwing, limbSwingAmount);
    }

    private static Vector3f inAbdomen(Vector3f point, Quaternionf turn)
    {
        return point.sub(WAIST).rotate(new Quaternionf(turn).conjugate()).add(WAIST);
    }

    /** Bends a leg so that its foot reaches the given point, with the knee on the side of the given direction. */
    private static LegTurn reach(Leg leg, Vector3f foot, Vector3f kneeSide)
    {
        Vector3f thigh = new Vector3f(leg.knee()).sub(leg.hip());
        Vector3f calf = new Vector3f(leg.foot()).sub(leg.knee());
        Vector3f restAxis = new Vector3f(leg.foot()).sub(leg.hip()).cross(thigh).normalize();
        float upper = thigh.length();
        float lower = calf.length();

        Vector3f way = new Vector3f(foot).sub(leg.hip());
        float distance = Mth.clamp(way.length(), Math.abs(upper - lower) + 0.01F, upper + lower - 0.01F);
        way.normalize();
        Vector3f axis = new Vector3f(way).cross(kneeSide).normalize();
        float bend = (float) Math.acos((upper * upper + distance * distance - lower * lower) / (2F * upper * distance));
        Vector3f newThigh = new Vector3f(way).rotateAxis(bend, axis.x(), axis.y(), axis.z());
        Vector3f newCalf = new Vector3f(way).mul(distance).sub(new Vector3f(newThigh).mul(upper));

        Quaternionf thighTurn = between(thigh, restAxis, newThigh, axis);
        return new LegTurn(thighTurn, new Quaternionf(thighTurn).conjugate().mul(between(calf, restAxis, newCalf, axis)));
    }

    /** The rotation that takes one direction and the axis square to it to another such pair. */
    private static Quaternionf between(Vector3f from, Vector3f fromAxis, Vector3f to, Vector3f toAxis)
    {
        return new Quaternionf().setFromNormalized(basis(to, toAxis).mul(basis(from, fromAxis).transpose()));
    }

    private static Matrix3f basis(Vector3f direction, Vector3f axis)
    {
        Vector3f first = new Vector3f(direction).normalize();
        return new Matrix3f(first, axis, new Vector3f(first).cross(axis));
    }

    private Motion motion(LivingEntity wearer)
    {
        return motions.computeIfAbsent(wearer, key -> new Motion());
    }

    /** Folds or unfolds the droideka by the time since its last frame, and turns the finished wheel by the distance it covered. */
    private static void advance(Motion motion, boolean rolling, float walk, float speed)
    {
        long now = Util.getMillis();
        float change = Math.min(now - motion.time, 100L) / FOLD_MILLIS;
        if (rolling && motion.fold >= 1F)
            motion.roll = Mth.positiveModulo(motion.roll + Mth.clamp(walk - motion.walk, -2F, 2F) * ROLL_SPEED + Mth.PI, Mth.TWO_PI) - Mth.PI;
        motion.fold = Mth.clamp(motion.fold + (rolling ? change : -change), 0F, 1F);
        if (motion.fold <= 0F)
            motion.roll = 0F;
        motion.time = now;
        motion.walk = walk;
        motion.speed = speed;
    }

    private boolean isRolling(LivingEntity wearer)
    {
        return wearer.isSprinting() && !crouching && !riding && !isLying(wearer) && !GunArmPoses.isFiring(wearer, InteractionHand.MAIN_HAND, SHOT_TICKS)
            && !GunArmPoses.isFiring(wearer, InteractionHand.OFF_HAND, SHOT_TICKS);
    }

    private static boolean isLying(LivingEntity wearer)
    {
        return wearer.isVisuallySwimming() || wearer.getSwimAmount(1F) > 0F || wearer.isFallFlying();
    }

    private static boolean isMovingBackwards(LivingEntity wearer)
    {
        float facing = wearer.yBodyRot * Mth.DEG_TO_RAD;
        return (wearer.getZ() - wearer.zo) * Mth.cos(facing) - (wearer.getX() - wearer.xo) * Mth.sin(facing) < -0.005D;
    }

    private static float stepSize(float speed)
    {
        return Math.min(1F, speed * 1.3F);
    }

    private static float smooth(float value)
    {
        return value * value * (3F - 2F * value);
    }

    private static Quaternionf euler(float pitch, float yaw, float roll)
    {
        return new Quaternionf().rotationZYX(roll, yaw, pitch);
    }
}
