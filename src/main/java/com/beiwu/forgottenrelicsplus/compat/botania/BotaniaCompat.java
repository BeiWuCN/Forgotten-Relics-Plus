package com.beiwu.forgottenrelicsplus.compat.botania;

import java.util.List;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Loads the adapter for the only Botania distribution available on this line. */
public final class BotaniaCompat {
    private BotaniaCompat() {}
    public static boolean isRevived() { return true; }
    public static Backend backend() { return Selection.BACKEND; }
    public static void onRegisterItems(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.ITEM)) {
            RevivedBotaniaBackend.registerLegacyAliases();
        }
    }
    private static final class Selection {
        private static final Backend BACKEND = new RevivedBotaniaBackend();
    }
    public interface Backend {
        SoundEvent weaponSpawn();
        SoundEvent weaponAttack();
        SoundEvent missile();
        boolean isGaiaGuardian(Entity entity);
        void brainwash(Mob mob, List<Mob> targets);
        boolean requestMana(ItemStack stack, Player player, int cost);
    }
}
