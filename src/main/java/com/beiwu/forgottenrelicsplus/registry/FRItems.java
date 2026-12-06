package com.beiwu.forgottenrelicsplus.registry;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import com.beiwu.forgottenrelicsplus.items.ItemAdvancedMiningCharm;
import com.beiwu.forgottenrelicsplus.items.ItemAncientAegis;
import com.beiwu.forgottenrelicsplus.items.ItemApotheosis;
import com.beiwu.forgottenrelicsplus.items.ItemDarkSunRing;
import com.beiwu.forgottenrelicsplus.items.ItemArcanum;
import com.beiwu.forgottenrelicsplus.items.ItemDeificAmulet;
import com.beiwu.forgottenrelicsplus.items.ItemDormantArcanum;
import com.beiwu.forgottenrelicsplus.items.ItemDevourerOfTheVoid;
import com.beiwu.forgottenrelicsplus.items.ItemEldritchSpell;
import com.beiwu.forgottenrelicsplus.items.ItemChaosCore;
import com.beiwu.forgottenrelicsplus.items.ItemChaosTome;
import com.beiwu.forgottenrelicsplus.items.ItemCrimsonSpell;
import com.beiwu.forgottenrelicsplus.items.ItemDimensionalMirror;
import com.beiwu.forgottenrelicsplus.items.ItemFalseJustice;
import com.beiwu.forgottenrelicsplus.items.ItemFateTome;
import com.beiwu.forgottenrelicsplus.items.ItemGhastlySkull;
import com.beiwu.forgottenrelicsplus.items.ItemLunarFlares;
import com.beiwu.forgottenrelicsplus.items.ItemMiningCharm;
import com.beiwu.forgottenrelicsplus.items.ItemNuclearFury;
import com.beiwu.forgottenrelicsplus.items.ItemOmegaCore;
import com.beiwu.forgottenrelicsplus.items.ItemOblivionAmulet;
import com.beiwu.forgottenrelicsplus.items.ItemOblivionStone;
import com.beiwu.forgottenrelicsplus.items.ItemOverthrower;
import com.beiwu.forgottenrelicsplus.items.ItemParadox;
import com.beiwu.forgottenrelicsplus.items.ItemRingOfDiscord;
import com.beiwu.forgottenrelicsplus.items.ItemShinyStone;
import com.beiwu.forgottenrelicsplus.items.ItemSoulTome;
import com.beiwu.forgottenrelicsplus.items.ItemSuperpositionRing;
import com.beiwu.forgottenrelicsplus.items.ItemTelekinesisTome;
import com.beiwu.forgottenrelicsplus.items.ItemTeleportationTome;
import com.beiwu.forgottenrelicsplus.items.ItemTerrorCrown;
import com.beiwu.forgottenrelicsplus.items.ItemThunderpeal;
import com.beiwu.forgottenrelicsplus.items.ItemVoidGrimoire;
import com.beiwu.forgottenrelicsplus.items.ItemWeatherStone;
import com.beiwu.forgottenrelicsplus.items.ItemXPTome;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class FRItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ForgottenRelics.MOD_ID);

    public static final DeferredItem<ItemMiningCharm> MINING_CHARM =
            ITEMS.register("mining_charm", () -> new ItemMiningCharm(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<ItemAdvancedMiningCharm> ADVANCED_MINING_CHARM =
            ITEMS.register("advanced_mining_charm", () -> new ItemAdvancedMiningCharm(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemDimensionalMirror> DIMENSIONAL_MIRROR =
            ITEMS.register("dimensional_mirror", () -> new ItemDimensionalMirror(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemSuperpositionRing> SUPERPOSITION_RING =
            ITEMS.register("superposition_ring", () -> new ItemSuperpositionRing(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemWeatherStone> WEATHER_STONE =
            ITEMS.register("weather_stone", () -> new ItemWeatherStone(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemXPTome> XP_TOME =
            ITEMS.register("xp_tome", () -> new ItemXPTome(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemAncientAegis> ANCIENT_AEGIS =
            ITEMS.register("ancient_aegis", () -> new ItemAncientAegis(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemDarkSunRing> DARK_SUN_RING =
            ITEMS.register("dark_sun_ring", () -> new ItemDarkSunRing(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemDeificAmulet> DEIFIC_AMULET =
            ITEMS.register("deific_amulet", () -> new ItemDeificAmulet(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemOblivionAmulet> OBLIVION_AMULET =
            ITEMS.register("oblivion_amulet", () -> new ItemOblivionAmulet(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemTerrorCrown> TERROR_CROWN =
            ITEMS.register("terror_crown",
                    () -> new ItemTerrorCrown(FRArmorMaterials.TERROR_CROWN, ArmorType.HELMET,
                            new Item.Properties().stacksTo(1).humanoidArmor(FRArmorMaterials.TERROR_CROWN, ArmorType.HELMET)
                                    .durability(1000)
                                    .rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemShinyStone> SHINY_STONE =
            ITEMS.register("shiny_stone", () -> new ItemShinyStone(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemArcanum> ARCANUM =
            ITEMS.register("arcanum", () -> new ItemArcanum(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemDormantArcanum> DORMANT_ARCANUM =
            ITEMS.register("dormant_arcanum", () -> new ItemDormantArcanum(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemRingOfDiscord> DISCORD_RING =
            ITEMS.register("discord_ring", () -> new ItemRingOfDiscord(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemGhastlySkull> GHASTLY_SKULL =
            ITEMS.register("ghastly_skull", () -> new ItemGhastlySkull(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemFalseJustice> FALSE_JUSTICE =
            ITEMS.register("false_justice", () -> new ItemFalseJustice(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemChaosCore> CHAOS_CORE =
            ITEMS.register("chaos_core", () -> new ItemChaosCore(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemOmegaCore> OMEGA_CORE =
            ITEMS.register("omega_core", () -> new ItemOmegaCore(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemParadox> PARADOX =
            ITEMS.register("paradox",
                    () -> new ItemParadox(FRToolTiers.PARADOX.applySwordProperties(
                            new Item.Properties().stacksTo(1).rarity(Rarity.EPIC), 3.0F, -2.4F)));

    public static final DeferredItem<ItemThunderpeal> THUNDERPEAL =
            ITEMS.register("thunderpeal", () -> new ItemThunderpeal(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemTeleportationTome> TELEPORTATION_TOME =
            ITEMS.register("tome_of_discord", () -> new ItemTeleportationTome(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemDevourerOfTheVoid> DEVOURER_OF_THE_VOID =
            ITEMS.register("devourer_of_the_void", () -> new ItemDevourerOfTheVoid(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemEldritchSpell> ELDRITCH_SPELL =
            ITEMS.register("eldritch_spell", () -> new ItemEldritchSpell(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemCrimsonSpell> CRIMSON_SPELL =
            ITEMS.register("crimson_spell", () -> new ItemCrimsonSpell(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemChaosTome> TOME_OF_PRIMAL_CHAOS =
            ITEMS.register("tome_of_primal_chaos", () -> new ItemChaosTome(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemNuclearFury> NUCLEAR_FURY =
            ITEMS.register("nuclear_fury", () -> new ItemNuclearFury(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemSoulTome> SOUL_TOME =
            ITEMS.register("soul_tome", () -> new ItemSoulTome(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemOverthrower> EDICT_OF_BANISHMENT =
            ITEMS.register("edict_of_banishment", () -> new ItemOverthrower(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemVoidGrimoire> VOID_GRIMOIRE =
            ITEMS.register("void_grimoire", () -> new ItemVoidGrimoire(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemTelekinesisTome> TOME_OF_PREDESTINY =
            ITEMS.register("tome_of_predestiny", () -> new ItemTelekinesisTome(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemLunarFlares> TOME_OF_LUNAR_FLARES =
            ITEMS.register("tome_of_lunar_flares", () -> new ItemLunarFlares(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemApotheosis> APOTHEOSIS =
            ITEMS.register("apotheosis", () -> new ItemApotheosis(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemFateTome> TOME_OF_BROKEN_FATES =
            ITEMS.register("tome_of_broken_fates", () -> new ItemFateTome(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemOblivionStone> OBLIVION_STONE =
            ITEMS.register("oblivion_stone", () -> new ItemOblivionStone(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }

    private FRItems() {
    }
}
