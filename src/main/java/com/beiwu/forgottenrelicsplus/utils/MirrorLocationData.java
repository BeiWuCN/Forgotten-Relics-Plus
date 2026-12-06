package com.beiwu.forgottenrelicsplus.utils;

import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;

public final class MirrorLocationData {
    private MirrorLocationData() {}

    public static boolean isValid(CompoundTag tag) {
        if (tag.getInt("IStoredX").isEmpty()
                || tag.getInt("IStoredY").isEmpty()
                || tag.getInt("IStoredZ").isEmpty()) {
            return false;
        }
        Optional<String> dimension = tag.getString("IDimensionID");
        return dimension.isEmpty() || Identifier.tryParse(dimension.get()) != null;
    }

    public static void clear(CompoundTag tag) {
        tag.remove("IStoredX");
        tag.remove("IStoredY");
        tag.remove("IStoredZ");
        tag.remove("IDimensionID");
    }
}
