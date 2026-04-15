package com.github.relativobr.supreme.util;

import javax.annotation.Nonnull;

import org.bukkit.Location;

import com.github.relativobr.supreme.Supreme;

public final class FoliaSupport {

    private FoliaSupport() {
    }

    public static void runRegionLater(@Nonnull Location location, long delayTicks, @Nonnull Runnable runnable) {
        Supreme.inst().getServer().getRegionScheduler().runDelayed(
            Supreme.inst(),
            location,
            task -> runnable.run(),
            Math.max(0L, delayTicks)
        );
    }
}
