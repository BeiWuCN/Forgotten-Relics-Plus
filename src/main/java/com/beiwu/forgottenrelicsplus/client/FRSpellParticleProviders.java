package com.beiwu.forgottenrelicsplus.client;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

public final class FRSpellParticleProviders {
    private FRSpellParticleProviders() {}
    public static void register(RegisterParticleProvidersEvent event) {
        RevivedBotaniaParticles.register(event);
    }
}
