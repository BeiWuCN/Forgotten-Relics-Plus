package com.beiwu.forgottenrelicsplus.compat.botania;

import java.util.List;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Lazily loads only the adapter for the installed Botania distribution. */
public final class BotaniaCompat {
    private BotaniaCompat() {}
    public static boolean isRevived() { return Selection.REVIVED; }
    public static Backend backend() { return Selection.BACKEND; }
    public static void onRegisterItems(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.ITEM) && isRevived()) {
            RevivedBotaniaBackend.registerLegacyAliases();
        }
    }
    private static final class Selection {
        private static final boolean REVIVED = hasRevived();
        private static final Backend BACKEND = REVIVED ? new RevivedBotaniaBackend() : new LegacyBotaniaBackend();
        private static boolean hasRevived() {
            try {
                Class.forName("velrondevs.botania.api.mana.ManaItemHandler", false, BotaniaCompat.class.getClassLoader());
                return true;
            } catch (ClassNotFoundException absent) { return false; }
        }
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
