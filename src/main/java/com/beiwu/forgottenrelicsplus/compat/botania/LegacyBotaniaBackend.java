package com.beiwu.forgottenrelicsplus.compat.botania;

import java.util.List;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import vazkii.botania.common.handler.BotaniaSounds;
import vazkii.botania.common.entity.GaiaGuardianEntity;
import vazkii.botania.common.block.block_entity.flower.functional.HeiseiDreamBlockEntity;
import vazkii.botania.api.mana.ManaItemHandler;

final class LegacyBotaniaBackend implements BotaniaCompat.Backend {
    @Override public SoundEvent weaponSpawn() { return BotaniaSounds.TREASURE_WEAPON_SPAWN; }
    @Override public SoundEvent weaponAttack() { return BotaniaSounds.TREASURE_WEAPON_ATTACK; }
    @Override public SoundEvent missile() { return BotaniaSounds.MISSILE; }
    @Override public boolean isGaiaGuardian(Entity entity) { return entity instanceof GaiaGuardianEntity; }
    @Override public void brainwash(Mob mob, List<Mob> targets) { HeiseiDreamBlockEntity.brainwashEntity(mob, targets); }
    @Override public boolean requestMana(ItemStack stack, Player player, int cost) {
        return ManaItemHandler.instance().requestManaExact(stack, player, cost, true);
    }
}
