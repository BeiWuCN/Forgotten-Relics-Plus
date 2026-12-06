package com.beiwu.forgottenrelicsplus.gametest;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import com.beiwu.forgottenrelicsplus.compat.botania.BotaniaCompat;
import java.util.List;
import com.google.gson.JsonParser;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(ForgottenRelics.MOD_ID)
@PrefixGameTestTemplate(false)
public final class BotaniaCompatGameTests {
    private BotaniaCompatGameTests() {}

    @GameTest(template = "omega_test", templateNamespace = ForgottenRelics.MOD_ID)
    public static void installedBotaniaAdapter(GameTestHelper helper) {
        var backend = BotaniaCompat.backend();
        for (var sound : List.of(backend.weaponSpawn(), backend.weaponAttack(), backend.missile())) {
            helper.assertTrue(BuiltInRegistries.SOUND_EVENT.getOptional(sound.getLocation()).orElse(null) == sound,
                    "Botania sound is not registered: " + sound.getLocation());
        }
        var bossType = BuiltInRegistries.ENTITY_TYPE.stream()
                .filter(type -> BuiltInRegistries.ENTITY_TYPE.getKey(type).getNamespace().equals("botania"))
                .filter(type -> {
                    var entity = type.create(helper.getLevel(), EntitySpawnReason.STRUCTURE);
                    return entity != null && backend.isGaiaGuardian(entity);
                }).findFirst();
        helper.assertTrue(bossType.isPresent(), "Botania Gaia Guardian detection failed");
        var first = EntityType.ZOMBIE.create(helper.getLevel(), EntitySpawnReason.STRUCTURE);
        var second = EntityType.ZOMBIE.create(helper.getLevel(), EntitySpawnReason.STRUCTURE);
        helper.assertTrue(!backend.isGaiaGuardian(first), "Ordinary mobs must not count as Gaia Guardians");
        backend.brainwash(first, List.of(first, second));
        helper.assertTrue(first.getLastHurtByMob() == second, "Terror Crown brainwashing did not select the other mob");
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        helper.assertTrue(!backend.requestMana(new ItemStack(Items.STICK), player, 100),
                "Terror Crown must not repair without a mana source");
        ForgottenRelics.LOGGER.info("Validated {} Botania adapter", BotaniaCompat.isRevived() ? "Revived" : "457");
        helper.succeed();
    }

    @GameTest(template = "omega_test", templateNamespace = ForgottenRelics.MOD_ID)
    public static void relicRecipesRemainLoaded(GameTestHelper helper) throws Exception {
        int checked = 0;
        var level = helper.getLevel();
        for (var resource : level.getServer().getResourceManager().listResources("recipe",
                id -> id.getNamespace().equals(ForgottenRelics.MOD_ID) && id.getPath().endsWith(".json")).entrySet()) {
            try (var reader = resource.getValue().openAsReader()) {
                var json = JsonParser.parseReader(reader).getAsJsonObject();
                if (json.has("neoforge:conditions")) continue;
                var path = resource.getKey().getPath();
                var id = Identifier.fromNamespaceAndPath(ForgottenRelics.MOD_ID,
                        path.substring("recipe/".length(), path.length() - ".json".length()));
                helper.assertTrue(level.getRecipeManager().byKey(id).isPresent(), "Missing loaded relic recipe: " + id);
                checked++;
            }
        }
        helper.assertTrue(checked == 35, "Expected 35 unconditional relic recipes, got " + checked);
        var aspectMap = Identifier.fromNamespaceAndPath("thaumaturge", "data_maps/item/base_aspects.json");
        try (var reader = level.getServer().getResourceManager().getResourceOrThrow(aspectMap).openAsReader()) {
            var values = JsonParser.parseReader(reader).getAsJsonObject().getAsJsonObject("values");
            for (var entry : values.entrySet()) {
                if (!entry.getKey().startsWith("botania:")) continue;
                if (entry.getValue().isJsonObject()
                        && entry.getValue().getAsJsonObject().has("neoforge:conditions")) continue;
                helper.assertTrue(BuiltInRegistries.ITEM.getOptional(Identifier.parse(entry.getKey())).isPresent(),
                        "Missing Botania aspect item: " + entry.getKey());
                var id = Identifier.parse(entry.getKey());
                if (BuiltInRegistries.ITEM.getOptional(id).orElse(null) instanceof BlockItem blockItem) {
                    var stateJson = new com.google.gson.JsonObject();
                    // Some 457 BlockItems (petals) use a different block ID than their item ID.
                    var savedId = BotaniaCompat.isRevived() ? id : BuiltInRegistries.BLOCK.getKey(blockItem.getBlock());
                    stateJson.addProperty("Name", savedId.toString());
                    var state = BlockState.CODEC.parse(RegistryOps.create(JsonOps.INSTANCE, level.registryAccess()), stateJson)
                            .getOrThrow();
                    helper.assertTrue(state.getBlock() == blockItem.getBlock(),
                            "Old saved block state did not resolve: " + id);
                }
            }
        }
        helper.succeed();
    }
}
