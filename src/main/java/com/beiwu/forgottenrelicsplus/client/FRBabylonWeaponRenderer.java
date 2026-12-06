package com.beiwu.forgottenrelicsplus.client;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import com.beiwu.forgottenrelicsplus.entity.EntityBabylonWeapon;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.Random;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import velrondevs.botania.client.core.helper.RenderHelper;

public class FRBabylonWeaponRenderer extends EntityRenderer<EntityBabylonWeapon, FRBabylonWeaponRenderer.State> {

    private static final Identifier ORB_TEXTURE =
            Identifier.fromNamespaceAndPath(ForgottenRelics.MOD_ID, "textures/entity/fr_orb.png");
    private static final Identifier HALO_TEXTURE =
            Identifier.fromNamespaceAndPath("botania", "textures/misc/babylon.png");
    private static final RenderType HALO_RENDER_TYPE = RenderTypes.entityTranslucentEmissive(HALO_TEXTURE);
    private static final RenderType ORB_RENDER_TYPE = RenderTypes.entityTranslucentEmissive(ORB_TEXTURE);

    private static final float FULL_CHARGE_TICKS = 10.0F;

    private static final float MODEL_SCALE = 1.5F;

    public FRBabylonWeaponRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0F;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(EntityBabylonWeapon weapon, State state, float partialTicks) {
        super.extractRenderState(weapon, state, partialTicks);
        state.partialTick = partialTicks;
        state.rotation = weapon.getRotation();
        state.live = weapon.getLiveTicks();
        state.delay = weapon.getDelay();
        state.chargeTicks = weapon.getChargeTicks();
        state.variety = weapon.getVariety();
        state.seed = weapon.getUUID().getMostSignificantBits();
        state.age = weapon.tickCount + partialTicks;
        var motion = weapon.renderMotion();
        if (motion != null) {
            state.hasMotion = true;
            state.motionX = (float) (motion.x(partialTicks) - Mth.lerp(partialTicks, weapon.xOld, weapon.getX()));
            state.motionY = (float) (motion.y(partialTicks) - Mth.lerp(partialTicks, weapon.yOld, weapon.getY()));
            state.motionZ = (float) (motion.z(partialTicks) - Mth.lerp(partialTicks, weapon.zOld, weapon.getZ()));
        }
    }

    @Override
    public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        super.submit(state, poseStack, collector, camera);
        poseStack.pushPose();
        if (state.hasMotion) {
            poseStack.translate(state.motionX, state.motionY, state.motionZ);
        }

        poseStack.mulPose(Axis.YP.rotationDegrees(state.rotation));

        float charge = Math.min(FULL_CHARGE_TICKS, Math.max(state.live, state.chargeTicks) + state.partialTick);
        float chargeMul = charge / FULL_CHARGE_TICKS;

        renderWeaponModel(state, poseStack, collector, camera);

        renderHalo(state, poseStack, collector, charge, chargeMul);

        poseStack.popPose();
    }

    private void renderWeaponModel(State state, PoseStack poseStack, SubmitNodeCollector collector,
                                   CameraRenderState camera) {
        BlockStateModelPart model = kingKeyModel(state.variety);
        if (model == null) {
            renderFallbackOrb(poseStack, collector, camera);
            return;
        }
        poseStack.pushPose();
        poseStack.translate(-0.75D, 0.0D, 1.0D);
        poseStack.scale(MODEL_SCALE, MODEL_SCALE, MODEL_SCALE);
        poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(-45.0F));
        RenderHelper.renderModelPart(model, poseStack, RenderHelper.buffers(collector),
                LightCoordsUtil.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }

    private void renderHalo(State state, PoseStack poseStack, SubmitNodeCollector collector,
                            float charge, float chargeMul) {
        float scale = chargeMul;
        if (state.live > state.delay) {
            scale -= Math.min(1.0F, (state.live - state.delay + state.partialTick) * 0.2F);
        }
        if (scale <= 0.0F || chargeMul <= 0.0F) {
            return;
        }
        Random rand = new Random(state.seed);
        poseStack.pushPose();
        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        poseStack.translate(0.0F, -0.3F + rand.nextFloat() * 0.1F, 0.0F);
        scale *= 2.0F;
        poseStack.scale(scale, scale, scale);
        poseStack.mulPose(Axis.YP.rotationDegrees(
                charge * 9.0F + state.age * 0.5F + rand.nextFloat() * 360.0F));

        collector.submitCustomGeometry(poseStack, HALO_RENDER_TYPE, (pose, consumer) -> {
            haloVertex(consumer, pose, -1.0F, -1.0F, 0.0F, 0.0F, chargeMul);
            haloVertex(consumer, pose, -1.0F, 1.0F, 0.0F, 1.0F, chargeMul);
            haloVertex(consumer, pose, 1.0F, 1.0F, 1.0F, 1.0F, chargeMul);
            haloVertex(consumer, pose, 1.0F, -1.0F, 1.0F, 0.0F, chargeMul);
        });
        poseStack.popPose();
    }

    private static void haloVertex(VertexConsumer consumer, PoseStack.Pose pose,
                                   float x, float z, float u, float v, float alpha) {
        consumer.addVertex(pose.pose(), x, 0.0F, z)
                .setColor(1.0F, 1.0F, 1.0F, alpha)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(LightCoordsUtil.FULL_BRIGHT)
                .setNormal(pose, 0.0F, 0.0F, 1.0F);
    }

    private static BlockStateModelPart kingKeyModel(int variety) {
        BlockStateModelPart[] models = RevivedBotaniaModels.weapons();
        if (models == null || models.length == 0) {
            return null;
        }
        BlockStateModelPart model = models[Math.floorMod(variety, models.length)];
        return model;
    }

    private void renderFallbackOrb(PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(camera.orientation);
        poseStack.scale(0.55F, 0.55F, 0.55F);
        collector.submitCustomGeometry(poseStack, ORB_RENDER_TYPE, (pose, consumer) -> {
            orbVertex(consumer, pose, -0.5F, -0.5F, 1.0F, 1.0F);
            orbVertex(consumer, pose, -0.5F, 0.5F, 1.0F, 0.0F);
            orbVertex(consumer, pose, 0.5F, 0.5F, 0.0F, 0.0F);
            orbVertex(consumer, pose, 0.5F, -0.5F, 0.0F, 1.0F);
        });
        poseStack.popPose();
    }

    private static void orbVertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float u, float v) {
        consumer.addVertex(pose.pose(), x, y, 0.0F)
                .setColor(1.0F, 0.90F, 0.45F, 1.0F)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(LightCoordsUtil.FULL_BRIGHT)
                .setNormal(pose, 0.0F, 0.0F, 1.0F);
    }

    public static class State extends EntityRenderState {
        public float partialTick;
        public float rotation;
        public int live;
        public int delay;
        public int chargeTicks;
        public int variety;
        public long seed;
        public float age;
        public boolean hasMotion;
        public float motionX;
        public float motionY;
        public float motionZ;
    }
}
