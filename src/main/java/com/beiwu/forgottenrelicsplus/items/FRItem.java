package com.beiwu.forgottenrelicsplus.items;

import com.beiwu.forgottenrelicsplus.api.FRRechargable;
import com.beiwu.forgottenrelicsplus.registry.FRDataComponents;
import com.beiwu.forgottenrelicsplus.utils.HandheldItemState;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import java.util.function.Consumer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

public class FRItem extends Item {

    public FRItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        if (!(this instanceof FRRechargable)) {
            return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
        }
        if (slotChanged || !ItemStack.isSameItem(oldStack, newStack) || oldStack.getCount() != newStack.getCount()) {
            return true;
        }
        return !HandheldItemState.sameVisibleComponents(oldStack.getComponents(), newStack.getComponents(),
                FRItem::isVisualComponent);
    }

    private static boolean isVisualComponent(DataComponentType<?> type) {
        return type != TTDataComponents.CHARGE.get() && type != TTDataComponents.RECHARGEABLE.get()
                && type != FRDataComponents.FATE_COOLDOWN.get() && type != FRDataComponents.DEVOURER_TARGET.get()
                && type != FRDataComponents.EDICT_TARGET.get() && type != FRDataComponents.VOID_GRIMOIRE_TARGET.get();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        appendShift(tooltip, () -> appendShiftTooltip(stack, context, display, tooltip, flag));
    }

    public static void appendShift(Consumer<Component> tooltip, Runnable expanded) {
        if (net.minecraft.client.Minecraft.getInstance().hasShiftDown()) {
            expanded.run();
            tooltip.accept(Component.translatable("item.FREmpty.lore"));
        } else {
            tooltip.accept(Component.translatable("item.FRShiftTooltip.lore"));
        }
    }

    protected void appendShiftTooltip(ItemStack stack, TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
    }
}
