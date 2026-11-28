package com.beiwu.forgottenrelicsplus.client;

import com.beiwu.forgottenrelicsplus.compat.botania.BotaniaCompat;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

public final class FRSpellParticleProviders {
    private FRSpellParticleProviders() {}
    public static void register(RegisterParticleProvidersEvent event) {
        if (BotaniaCompat.isRevived()) { RevivedBotaniaParticles.register(event); }
        else { LegacyBotaniaParticles.register(event); }
    }
}
