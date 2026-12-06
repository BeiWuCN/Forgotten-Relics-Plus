package com.beiwu.forgottenrelicsplus.client;

import com.beiwu.forgottenrelicsplus.ForgottenRelics;
import com.beiwu.forgottenrelicsplus.items.ItemTelekinesisTome;
import com.beiwu.forgottenrelicsplus.network.TelekinesisLeftClickPayload;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

@EventBusSubscriber(modid = ForgottenRelics.MOD_ID, value = Dist.CLIENT)
public final class FRClientEvents {

    @SubscribeEvent
    public static void onLeftClickEmpty(PlayerInteractEvent.LeftClickEmpty event) {
        sendIfHoldingTome(event);
    }

    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        sendIfHoldingTome(event);
    }

    private static void sendIfHoldingTome(PlayerInteractEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (!(player.getMainHandItem().getItem() instanceof ItemTelekinesisTome)) {
            return;
        }
        ClientPacketDistributor.sendToServer(new TelekinesisLeftClickPayload());
    }

    private FRClientEvents() {
    }
}
