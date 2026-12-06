package com.beiwu.forgottenrelicsplus.registry;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class FRArmorMaterials {

    public static final ArmorMaterial TERROR_CROWN = new ArmorMaterial(
            91,
            crownDefense(),
            1,
            SoundEvents.ARMOR_EQUIP_GOLD,
            0.0F,
            0.0F,
            ItemTags.GOLD_TOOL_MATERIALS,
            assetKey("terror_crown"));

    private static Map<ArmorType, Integer> crownDefense() {
        Map<ArmorType, Integer> defense = new EnumMap<>(ArmorType.class);
        defense.put(ArmorType.HELMET, 3);
        defense.put(ArmorType.CHESTPLATE, 0);
        defense.put(ArmorType.LEGGINGS, 0);
        defense.put(ArmorType.BOOTS, 0);
        defense.put(ArmorType.BODY, 0);
        return defense;
    }

    public static ResourceKey<EquipmentAsset> assetKey(String name) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath(ForgottenRelics.MOD_ID, name));
    }

    private FRArmorMaterials() {
    }
}
