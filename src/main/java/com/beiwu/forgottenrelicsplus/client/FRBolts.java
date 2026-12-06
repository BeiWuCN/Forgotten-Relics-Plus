package com.beiwu.forgottenrelicsplus.client;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import com.beiwu.forgottenrelicsplus.particle.FRBoltParticleData;
import com.beiwu.forgottenrelicsplus.registry.FRParticleTypes;
import com.beiwu.forgottenrelicsplus.utils.BoltRibbonGeometry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@EventBusSubscriber(modid = ForgottenRelics.MOD_ID, value = Dist.CLIENT)
public final class FRBolts {
    /** The 26.1 particle pipeline only renders axis-aligned billboards, so ribbons are drawn here instead. */
    private static final List<BoltParticle> LIVE_BOLTS = new CopyOnWriteArrayList<>();
    private static final Vector3f CAMERA_RIGHT = new Vector3f();
    private static final RenderType BOLT_RENDER_TYPE = RenderTypes.entityTranslucentEmissive(
            SingleQuadParticle.Layer.TRANSLUCENT.textureAtlasLocation());

    private FRBolts() {}

    public static void registerProvider(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FRParticleTypes.BOLT.get(), BoltProvider::new);
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent.AfterWeather event) {
        if (LIVE_BOLTS.isEmpty()) return;
        Minecraft minecraft = Minecraft.getInstance();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 cameraPos = camera.position();
        CAMERA_RIGHT.set(1.0F, 0.0F, 0.0F).rotate(camera.rotation());
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        VertexConsumer consumer = buffers.getBuffer(BOLT_RENDER_TYPE);
        List<BoltParticle> stale = null;
        for (BoltParticle bolt : LIVE_BOLTS) {
            // ParticleEngine.clearParticles() drops particles without calling remove(), so old levels leak in here.
            if (bolt.clientLevel != minecraft.level) {
                if (stale == null) stale = new ArrayList<>();
                stale.add(bolt);
                continue;
            }
            bolt.submit(poseStack, consumer, cameraPos, partialTick);
        }
        if (stale != null) LIVE_BOLTS.removeAll(stale);
        buffers.endBatch(BOLT_RENDER_TYPE);
    }

    private static final class BoltProvider implements ParticleProvider<FRBoltParticleData> {
        private final SpriteSet sprites;

        private BoltProvider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(FRBoltParticleData data, ClientLevel level, double x, double y, double z,
                                       double dx, double dy, double dz, RandomSource random) {
            double lengthSquared = data.from().distanceToSqr(data.to());
            if (!Double.isFinite(lengthSquared) || lengthSquared < 1.0E-6D || lengthSquared > 65536.0D) {
                return null;
            }
            return new BoltParticle(data, level, sprites);
        }
    }

    private static final class BoltParticle extends Particle {
        private final float[][] paths;
        private final float width;
        private final float[][] renderPoints;
        private final float[][] edges;
        private final int fromEntityId;
        private final int toEntityId;
        private final Vec3 originalDelta;
        private final TextureAtlasSprite sprite;
        private final float red;
        private final float green;
        private final float blue;
        private final ClientLevel clientLevel;
        private AABB bounds;
        private Vec3 from;
        private Vec3 to;

        private BoltParticle(FRBoltParticleData data, ClientLevel level, SpriteSet sprites) {
            super(level, data.from().x, data.from().y, data.from().z);
            sprite = sprites.get(random);
            clientLevel = level;
            lifetime = 8;
            hasPhysics = false;
            width = Mth.clamp(data.width(), 0.005F, 0.2F);
            red = data.red();
            green = data.green();
            blue = data.blue();
            from = data.from();
            to = data.to();
            fromEntityId = data.fromEntityId();
            toEntityId = data.toEntityId();
            originalDelta = to.subtract(from);
            bounds = new AABB(from, to).inflate(0.75D);
            double dx = data.to().x - data.from().x;
            double dy = data.to().y - data.from().y;
            double dz = data.to().z - data.from().z;
            int segments = Mth.clamp((int) Math.ceil(Math.sqrt(dx * dx + dy * dy + dz * dz) * 2), 4, 24);
            paths = new float[Mth.clamp(data.count(), 1, 4)][(segments + 1) * 3];
            renderPoints = new float[paths.length][(segments + 1) * 3];
            edges = new float[paths.length][(segments + 1) * 3];
            for (float[] path : paths) {
                for (int point = 0; point <= segments; point++) {
                    double t = point / (double) segments;
                    double scatter = point == 0 || point == segments ? 0 : 0.25D;
                    path[point * 3] = (float) (dx * t + (random.nextDouble() - 0.5D) * scatter);
                    path[point * 3 + 1] = (float) (dy * t + (random.nextDouble() - 0.5D) * scatter);
                    path[point * 3 + 2] = (float) (dz * t + (random.nextDouble() - 0.5D) * scatter);
                }
            }
            LIVE_BOLTS.add(this);
        }

        @Override
        public ParticleRenderType getGroup() {
            return ParticleRenderType.NO_RENDER;
        }

        @Override
        public void tick() {
            if (age++ >= lifetime) {
                remove();
                return;
            }
            from = endpoint(fromEntityId, from, 1);
            to = endpoint(toEntityId, to, 1);
            bounds = new AABB(from, to).inflate(1.0D);
        }

        @Override
        public void remove() {
            super.remove();
            LIVE_BOLTS.remove(this);
        }

        private Vec3 endpoint(int entityId, Vec3 fallback, float partialTick) {
            Entity entity = entityId < 0 ? null : level.getEntity(entityId);
            if (entity == null || entity.isRemoved()) return fallback;
            return new Vec3(
                    Mth.lerp(partialTick, entity.xOld, entity.getX()),
                    Mth.lerp(partialTick, entity.yOld, entity.getY()) + entity.getBbHeight() * 0.5D,
                    Mth.lerp(partialTick, entity.zOld, entity.getZ()));
        }

        private void submit(PoseStack poseStack, VertexConsumer consumer, Vec3 cameraPos, float partialTick) {
            Vec3 start = endpoint(fromEntityId, from, partialTick);
            Vec3 end = endpoint(toEntityId, to, partialTick);
            double shiftX = end.x - start.x - originalDelta.x;
            double shiftY = end.y - start.y - originalDelta.y;
            double shiftZ = end.z - start.z - originalDelta.z;
            float opacity = 0.8F * Mth.clamp((lifetime - age - partialTick) / lifetime, 0, 1);
            float u = Mth.lerp(0.5F, sprite.getU0(), sprite.getU1());
            poseStack.pushPose();
            poseStack.translate(start.x - cameraPos.x, start.y - cameraPos.y, start.z - cameraPos.z);
            Matrix4f pose = poseStack.last().pose();
            for (int strand = 0; strand < paths.length; strand++) {
                float[] path = paths[strand];
                float[] points = renderPoints[strand];
                float[] sides = edges[strand];
                for (int i = 0; i < path.length; i += 3) {
                    double t = i / (double) (path.length - 3);
                    points[i] = (float) (path[i] + shiftX * t);
                    points[i + 1] = (float) (path[i + 1] + shiftY * t);
                    points[i + 2] = (float) (path[i + 2] + shiftZ * t);
                }
                BoltRibbonGeometry.updateEdges(points, sides, width, CAMERA_RIGHT.x, CAMERA_RIGHT.y, CAMERA_RIGHT.z);
                for (int i = 0; i < points.length - 3; i += 3) {
                    ribbonVertex(consumer, pose, points, sides, i, -1, u, sprite.getV0(), opacity);
                    if (BoltRibbonGeometry.reverseWinding(points, sides, i)) {
                        ribbonVertex(consumer, pose, points, sides, i + 3, -1, u, sprite.getV0(), opacity);
                        ribbonVertex(consumer, pose, points, sides, i + 3, 1, u, sprite.getV1(), opacity);
                        ribbonVertex(consumer, pose, points, sides, i, 1, u, sprite.getV1(), opacity);
                    } else {
                        ribbonVertex(consumer, pose, points, sides, i, 1, u, sprite.getV1(), opacity);
                        ribbonVertex(consumer, pose, points, sides, i + 3, 1, u, sprite.getV1(), opacity);
                        ribbonVertex(consumer, pose, points, sides, i + 3, -1, u, sprite.getV0(), opacity);
                    }
                }
            }
            poseStack.popPose();
        }

        private void ribbonVertex(VertexConsumer consumer, Matrix4f pose, float[] points, float[] sides, int i,
                                  int sign, float u, float v, float alpha) {
            vertex(consumer, pose, points[i] + sign * sides[i], points[i + 1] + sign * sides[i + 1],
                    points[i + 2] + sign * sides[i + 2], u, v, alpha);
        }

        private void vertex(VertexConsumer consumer, Matrix4f pose, double x, double y, double z,
                            float u, float v, float alpha) {
            consumer.addVertex(pose, (float) x, (float) y, (float) z)
                    .setUv(u, v)
                    .setColor(red, green, blue, alpha)
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(LightCoordsUtil.FULL_BRIGHT)
                    .setNormal(0.0F, 0.0F, 1.0F);
        }
    }
}
