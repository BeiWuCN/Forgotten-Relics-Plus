package com.beiwu.forgottenrelicsplus.client;

import com.beiwu.forgottenrelicsplus.registry.FRParticleTypes;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.util.LightCoordsUtil;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import velrondevs.botania.client.fx.FXSparkle;
import velrondevs.botania.client.fx.FXWisp;

public final class RevivedBotaniaParticles {
    private RevivedBotaniaParticles() {}

    public static void register(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FRParticleTypes.WISP.get(), sprites ->
                (data, level, x, y, z, dx, dy, dz, random) -> new FXWisp(level, x, y, z, dx, dy, dz,
                        data.size(), data.red(), data.green(), data.blue(), true, data.duration(), true, 0,
                        sprites.get(random)) {
                    @Override
                    protected SingleQuadParticle.Layer getLayer() {
                        return SingleQuadParticle.Layer.TRANSLUCENT;
                    }

                    @Override
                    protected int getLightCoords(float partialTick) {
                        return LightCoordsUtil.FULL_BRIGHT;
                    }
                });
        event.registerSpriteSet(FRParticleTypes.SPARKLE.get(), sprites ->
                (data, level, x, y, z, dx, dy, dz, random) ->
                        new FXSparkle(level, x, y, z, data.size(), data.red(), data.green(), data.blue(),
                                Math.max(1, (int) data.duration()), false, true, false, sprites) {
                            @Override
                            protected SingleQuadParticle.Layer getLayer() {
                                return SingleQuadParticle.Layer.TRANSLUCENT;
                            }

                            @Override
                            protected int getLightCoords(float partialTick) {
                                return LightCoordsUtil.FULL_BRIGHT;
                            }
                        });
    }
}
