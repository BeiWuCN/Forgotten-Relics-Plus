package com.beiwu.forgottenrelicsplus.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;

public final class FRToolTiers {

    public static final ToolMaterial PARADOX = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            3000,
            16.0F,
            -4.0F,
            100,
            ItemTags.NETHERITE_TOOL_MATERIALS);

    private FRToolTiers() {
    }
}
