package com.beiwu.forgottenrelicsplus.compat.botania;

import java.util.List;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import velrondevs.botania.registry.BotaniaSounds;
import velrondevs.botania.common.entity.GaiaGuardianEntity;
import velrondevs.botania.common.block.flower.functional.HeiseiDreamBlockEntity;
import velrondevs.botania.api.mana.ManaItemHandler;
import velrondevs.botania.registry.BotaniaItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

final class RevivedBotaniaBackend implements BotaniaCompat.Backend {
    /** Resolve existing recipe/research identifiers to the renamed Revived items. */
    static void registerLegacyAliases() {
        alias("white_tall_mystical_flower", "white_double_flower");
        alias("orange_tall_mystical_flower", "orange_double_flower");
        alias("magenta_tall_mystical_flower", "magenta_double_flower");
        alias("light_blue_tall_mystical_flower", "light_blue_double_flower");
        alias("yellow_tall_mystical_flower", "yellow_double_flower");
        alias("lime_tall_mystical_flower", "lime_double_flower");
        alias("pink_tall_mystical_flower", "pink_double_flower");
        alias("gray_tall_mystical_flower", "gray_double_flower");
        alias("light_gray_tall_mystical_flower", "light_gray_double_flower");
        alias("cyan_tall_mystical_flower", "cyan_double_flower");
        alias("purple_tall_mystical_flower", "purple_double_flower");
        alias("blue_tall_mystical_flower", "blue_double_flower");
        alias("brown_tall_mystical_flower", "brown_double_flower");
        alias("green_tall_mystical_flower", "green_double_flower");
        alias("red_tall_mystical_flower", "red_double_flower");
        alias("black_tall_mystical_flower", "black_double_flower");
        alias("white_mystical_petal", "white_petal");
        alias("orange_mystical_petal", "orange_petal");
        alias("magenta_mystical_petal", "magenta_petal");
        alias("light_blue_mystical_petal", "light_blue_petal");
        alias("yellow_mystical_petal", "yellow_petal");
        alias("lime_mystical_petal", "lime_petal");
        alias("pink_mystical_petal", "pink_petal");
        alias("gray_mystical_petal", "gray_petal");
        alias("light_gray_mystical_petal", "light_gray_petal");
        alias("cyan_mystical_petal", "cyan_petal");
        alias("purple_mystical_petal", "purple_petal");
        alias("blue_mystical_petal", "blue_petal");
        alias("brown_mystical_petal", "brown_petal");
        alias("green_mystical_petal", "green_petal");
        alias("red_mystical_petal", "red_petal");
        alias("black_mystical_petal", "black_petal");
        alias("mana_quartz", "quartz_mana");
        alias("will_of_ahrim", "ancient_will_ahrim");
        alias("white_shimmering_mushroom", "white_mushroom");
        alias("orange_shimmering_mushroom", "orange_mushroom");
        alias("magenta_shimmering_mushroom", "magenta_mushroom");
        alias("light_blue_shimmering_mushroom", "light_blue_mushroom");
        alias("yellow_shimmering_mushroom", "yellow_mushroom");
        alias("lime_shimmering_mushroom", "lime_mushroom");
        alias("pink_shimmering_mushroom", "pink_mushroom");
        alias("gray_shimmering_mushroom", "gray_mushroom");
        alias("light_gray_shimmering_mushroom", "light_gray_mushroom");
        alias("cyan_shimmering_mushroom", "cyan_mushroom");
        alias("purple_shimmering_mushroom", "purple_mushroom");
        alias("blue_shimmering_mushroom", "blue_mushroom");
        alias("brown_shimmering_mushroom", "brown_mushroom");
        alias("green_shimmering_mushroom", "green_mushroom");
        alias("red_shimmering_mushroom", "red_mushroom");
        alias("black_shimmering_mushroom", "black_mushroom");
        alias("dice_of_fate", "dice");
        alias("the_fruit_of_grisaia", "infinite_fruit");
        alias("eye_of_the_flugel", "flugel_eye");
        alias("ring_of_odin", "odin_ring");
        alias("ring_of_thor", "thor_ring");
        alias("ring_of_loki", "loki_ring");
        alias("managlass", "mana_glass");
        alias("alfglass", "elf_glass");
        alias("force_relay", "piston_relay");
        alias("mana_enchanter", "enchanter");
        alias("crafting_placeholder", "placeholder");
        alias("biscuit_of_totality", "mana_cookie");
        alias("lexica_botania", "lexicon");
        alias("mana_in_a_bottle", "mana_bottle");
        alias("the_pinkinator", "pinkinator");
        alias("gaia_spirit", BotaniaItems.lifeEssence);
        alias("key_of_the_kings_law", BotaniaItems.kingKey);
        alias("pure_ender_essence", BotaniaItems.enderAirBottle);
        alias("pyroclast_pendant", BotaniaItems.superLavaPendant);
        alias("ring_of_far_reach", BotaniaItems.reachRing);
        alias("rod_of_the_shaded_mesa", BotaniaItems.gravityRod);
        alias("rod_of_the_unstable_reservior", BotaniaItems.missileRod);
        alias("starcaller", BotaniaItems.starSword);
        alias("tainted_blood_pendant", BotaniaItems.bloodPendant);
        alias("rune_of_air", BotaniaItems.runeAir);
        alias("rune_of_water", BotaniaItems.runeWater);
        alias("rune_of_fire", BotaniaItems.runeFire);
        alias("rune_of_earth", BotaniaItems.runeEarth);
        alias("rune_of_spring", BotaniaItems.runeSpring);
        alias("rune_of_summer", BotaniaItems.runeSummer);
        alias("rune_of_autumn", BotaniaItems.runeAutumn);
        alias("rune_of_winter", BotaniaItems.runeWinter);
        alias("rune_of_mana", BotaniaItems.runeMana);
        alias("rune_of_lust", BotaniaItems.runeLust);
        alias("rune_of_gluttony", BotaniaItems.runeGluttony);
        alias("rune_of_greed", BotaniaItems.runeGreed);
        alias("rune_of_sloth", BotaniaItems.runeSloth);
        alias("rune_of_wrath", BotaniaItems.runeWrath);
        alias("rune_of_envy", BotaniaItems.runeEnvy);
        alias("rune_of_pride", BotaniaItems.runePride);
    }

    private static void alias(String legacyName, String revivedName) {
        var id = ResourceLocation.fromNamespaceAndPath("botania", revivedName);
        alias(legacyName, BuiltInRegistries.ITEM.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Missing Botania Revived item: " + id)));
    }

    private static void alias(String legacyName, Item item) {
        var legacyId = ResourceLocation.fromNamespaceAndPath("botania", legacyName);
        var registry = BuiltInRegistries.ITEM;
        if (!registry.containsKey(legacyId)) {
            registry.addAlias(legacyId, registry.getKey(item));
        }
        if (item instanceof BlockItem blockItem && !BuiltInRegistries.BLOCK.containsKey(legacyId)) {
            BuiltInRegistries.BLOCK.addAlias(legacyId, BuiltInRegistries.BLOCK.getKey(blockItem.getBlock()));
        }
    }
    @Override public SoundEvent weaponSpawn() { return BotaniaSounds.babylonSpawn; }
    @Override public SoundEvent weaponAttack() { return BotaniaSounds.babylonAttack; }
    @Override public SoundEvent missile() { return BotaniaSounds.missile; }
    @Override public boolean isGaiaGuardian(Entity entity) { return entity instanceof GaiaGuardianEntity; }
    @Override public void brainwash(Mob mob, List<Mob> targets) { HeiseiDreamBlockEntity.brainwashEntity(mob, targets); }
    @Override public boolean requestMana(ItemStack stack, Player player, int cost) {
        return ManaItemHandler.instance().requestManaExact(stack, player, cost, true);
    }
}
