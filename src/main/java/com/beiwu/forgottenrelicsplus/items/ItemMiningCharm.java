package com.beiwu.forgottenrelicsplus.items;

import com.beiwu.forgottenrelicsplus.api.BreakSpeedBehaviour;
import com.beiwu.forgottenrelicsplus.config.FRConfig;
import com.google.common.collect.Multimap;
import java.util.function.Consumer;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import top.theillusivec4.curios.api.SlotContext;

public class ItemMiningCharm extends FRCurioItem implements BreakSpeedBehaviour {

    public ItemMiningCharm(Properties properties) {
        super(properties);
    }

    @Override
    protected void fillAttributeModifiers(Multimap<Holder<Attribute>, AttributeModifier> modifiers,
                                          SlotContext slotContext, ItemStack stack, Identifier id) {
        modifiers.put(Attributes.BLOCK_INTERACTION_RANGE,
                new AttributeModifier(id, FRConfig.MINING_CHARM_REACH.get(), AttributeModifier.Operation.ADD_VALUE));
    }

    @Override
    public float breakSpeedBoost(net.minecraft.world.entity.player.Player player, ItemStack stack) {
        return FRConfig.MINING_CHARM_BOOST.get().floatValue();
    }

    @Override
    protected void appendShiftTooltip(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {

        tooltip.accept(Component.translatable("item.ItemMiningCharm1.lore", Math.round(FRConfig.MINING_CHARM_BOOST.get() * 100.0D)));
        tooltip.accept(Component.translatable("item.ItemMiningCharm2.lore", FRConfig.MINING_CHARM_REACH.get()));
        tooltip.accept(Component.translatable("item.FRRing.lore"));
    }
}
