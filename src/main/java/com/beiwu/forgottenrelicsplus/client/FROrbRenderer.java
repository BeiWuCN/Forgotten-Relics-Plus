package com.beiwu.forgottenrelicsplus.client;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import com.beiwu.forgottenrelicsplus.entity.FRHomingProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.function.ToIntFunction;
import net.minecraft.client.renderer.SubmitNodeCollector;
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
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import org.joml.Quaternionf;

public class FROrbRenderer<T extends Entity> extends EntityRenderer<T, FROrbRenderer.State> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(ForgottenRelics.MOD_ID, "textures/entity/fr_orb.png");

    private static final float MAX_BILLBOARD_SCALE = 1.1F;

    private static final int FULL_BRIGHT = LightCoordsUtil.FULL_BRIGHT;

    private static final float FLASH_U = 0.5F;
    private static final float FLASH_V = 0.5F;

    private static final long FLASH_SEED = 187L;
    private static final int FLASH_COUNT = 12;

    private static final float FLASH_SCALE = 30.0F;
    private static final float FLASH_RAMP_TICKS = 10.0F;
    private static final FlashParameters[] FLASH_PARAMETERS = createFlashParameters();

    private final float red;
    private final float green;
    private final float blue;
    private final float baseScale;
    private final boolean renderBillboard;
    private final RenderType billboardType;

    private final ToIntFunction<T> colorSource;

    public FROrbRenderer(EntityRendererProvider.Context context, float red, float green, float blue, float baseScale) {
        this(context, red, green, blue, baseScale, true, null);
    }

    public FROrbRenderer(EntityRendererProvider.Context context, float red, float green, float blue, float baseScale,
                         boolean renderBillboard) {
        this(context, red, green, blue, baseScale, renderBillboard, null);
    }

    public FROrbRenderer(EntityRendererProvider.Context context, float red, float green, float blue, float baseScale,
                         boolean renderBillboard, ToIntFunction<T> colorSource) {
        super(context);
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.baseScale = baseScale;
        this.renderBillboard = renderBillboard;
        this.billboardType = RenderTypes.entityTranslucentEmissive(TEXTURE);
        this.colorSource = colorSource;
        this.shadowRadius = 0.0F;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(T entity, State state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.age = entity.tickCount + partialTick;
        state.color = this.colorSource == null ? -1 : this.colorSource.applyAsInt(entity);
        if (entity instanceof FRHomingProjectile projectile) {
            state.fade = projectile.renderScale();
            if (projectile.renderMotion() != null) {
                var motion = projectile.renderMotion();
                state.motionX = (float) (motion.x(partialTick) - Mth.lerp(partialTick, entity.xOld, entity.getX()));
                state.motionY = (float) (motion.y(partialTick) - Mth.lerp(partialTick, entity.yOld, entity.getY()));
                state.motionZ = (float) (motion.z(partialTick) - Mth.lerp(partialTick, entity.zOld, entity.getZ()));
            }
        }
    }

    @Override
    public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        super.submit(state, poseStack, collector, camera);
        poseStack.pushPose();
        poseStack.translate(state.motionX, state.motionY, state.motionZ);

        float r = this.red;
        float g = this.green;
        float b = this.blue;
        if (state.color >= 0) {
            r = ((state.color >> 16) & 0xFF) / 255.0F;
            g = ((state.color >> 8) & 0xFF) / 255.0F;
            b = (state.color & 0xFF) / 255.0F;
        }

        if (this.renderBillboard) {
            renderBillboard(state, poseStack, collector, camera, r, g, b);
        }
        renderFlash(state, poseStack, collector, camera, r, g, b);
        poseStack.popPose();
    }

    private record FlashParameters(Quaternionf rotation, float height, float width) {}

    private static FlashParameters[] createFlashParameters() {
        RandomSource random = RandomSource.create(FLASH_SEED);
        FlashParameters[] parameters = new FlashParameters[FLASH_COUNT];
        for (int i = 0; i < parameters.length; i++) {
            Quaternionf rotation = new Quaternionf();
            for (int cycle = 0; cycle < 2; cycle++) {
                rotation.rotateX(random.nextFloat() * (float) (Math.PI * 2));
                rotation.rotateY(random.nextFloat() * (float) (Math.PI * 2));
                rotation.rotateZ(random.nextFloat() * (float) (Math.PI * 2));
            }
            float height = (random.nextFloat() * 20.0F + 5.0F) / FLASH_SCALE;
            float width = (random.nextFloat() * 2.0F + 1.0F) / FLASH_SCALE;
            parameters[i] = new FlashParameters(rotation, height, width);
        }
        return parameters;
    }

    private void renderBillboard(State state, PoseStack poseStack, SubmitNodeCollector collector,
                                 CameraRenderState camera, float r, float g, float b) {
        float bob = Mth.sin(state.age / 5.0F) * 0.2F + 0.2F;
        float scale = Math.min(this.baseScale * (1.0F + bob), MAX_BILLBOARD_SCALE) * state.fade;
        if (scale <= 0.0F) return;

        poseStack.pushPose();
        poseStack.mulPose(camera.orientation);
        poseStack.scale(scale, scale, scale);
        float a = state.fade;
        collector.submitCustomGeometry(poseStack, this.billboardType, (pose, consumer) -> {
            vertex(consumer, pose, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, r, g, b, a);
            vertex(consumer, pose, -0.5F, 0.5F, 0.0F, 1.0F, 0.0F, r, g, b, a);
            vertex(consumer, pose, 0.5F, 0.5F, 0.0F, 0.0F, 0.0F, r, g, b, a);
            vertex(consumer, pose, 0.5F, -0.5F, 0.0F, 0.0F, 1.0F, r, g, b, a);
        });
        poseStack.popPose();
    }

    private void renderFlash(State state, PoseStack poseStack, SubmitNodeCollector collector,
                             CameraRenderState camera, float r, float g, float b) {
        float ramp = Math.min(state.age, FLASH_RAMP_TICKS) / FLASH_RAMP_TICKS;
        if (ramp <= 0.0F || state.fade <= 0.0F) {
            return;
        }

        float er = r * 0.3F;
        float eg = g * 0.3F;
        float eb = b * 0.3F;
        float spin = state.age / 80.0F * 360.0F;
        float fade = state.fade;

        poseStack.pushPose();
        Quaternionf spinRotation = Axis.ZP.rotationDegrees(spin);
        for (FlashParameters spike : FLASH_PARAMETERS) {
            poseStack.pushPose();
            poseStack.mulPose(spike.rotation());
            poseStack.mulPose(spinRotation);
            float fa = spike.height() * ramp;
            float f4 = spike.width() * ramp;
            collector.submitCustomGeometry(poseStack, this.billboardType,
                    (pose, consumer) -> addSpike(consumer, pose, fa, f4, er, eg, eb, fade));
            poseStack.popPose();
        }
        poseStack.popPose();
    }

    private static void addSpike(VertexConsumer consumer, PoseStack.Pose pose, float fa, float f4,
                                 float er, float eg, float eb, float fade) {
        float ax = -0.866F * f4;
        float az = -0.5F * f4;
        float bx = 0.866F * f4;
        float bz = -0.5F * f4;
        float cz = f4;
        spikeFace(consumer, pose, ax, fa, az, bx, fa, bz, er, eg, eb, fade);
        spikeFace(consumer, pose, bx, fa, bz, 0.0F, fa, cz, er, eg, eb, fade);
        spikeFace(consumer, pose, 0.0F, fa, cz, ax, fa, az, er, eg, eb, fade);
    }

    private static void spikeFace(VertexConsumer consumer, PoseStack.Pose pose,
                                  float x1, float y1, float z1, float x2, float y2, float z2,
                                  float er, float eg, float eb, float fade) {
        vertex(consumer, pose, 0, 0, 0, FLASH_U, FLASH_V, 1, 1, 1, fade);
        vertex(consumer, pose, x1, y1, z1, FLASH_U, FLASH_V, er, eg, eb, fade * 0.12F);
        vertex(consumer, pose, x2, y2, z2, FLASH_U, FLASH_V, er, eg, eb, fade * 0.12F);
        vertex(consumer, pose, x2, y2, z2, FLASH_U, FLASH_V, er, eg, eb, fade * 0.12F);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                               float u, float v, float r, float g, float b, float a) {
        consumer.addVertex(pose.pose(), x, y, z)
                .setColor(r, g, b, a)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(FULL_BRIGHT)
                .setNormal(pose, 0.0F, 0.0F, 1.0F);
    }

    public static class State extends EntityRenderState {
        public float age;
        public float fade = 1.0F;
        public int color = -1;
        public float motionX;
        public float motionY;
        public float motionZ;
    }
}
