package com.beiwu.forgottenrelicsplus.client;

import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import velrondevs.botania.client.core.handler.MiscellaneousModels;

final class RevivedBotaniaModels {
    private RevivedBotaniaModels() {}

    static BlockStateModelPart[] weapons() {
        MiscellaneousModels models = MiscellaneousModels.INSTANCE;
        return models == null ? null : models.kingKeyWeaponModels;
    }
}
