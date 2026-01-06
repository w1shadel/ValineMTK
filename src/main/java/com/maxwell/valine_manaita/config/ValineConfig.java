package com.maxwell.valine_manaita.config;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ValineConfig {
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    static {
        final Pair<Common, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }

    public static class Common {
        public final ForgeConfigSpec.IntValue maxSpawnEntities;
        public final ForgeConfigSpec.BooleanValue enableScatter;

        public Common(ForgeConfigSpec.Builder builder) {
            builder.push("Performance Settings");
            maxSpawnEntities = builder
                    .comment("Maximum number of item entities to spawn when inventory is full.",
                            "Setting this too high (e.g., > 1000) may cause severe lag or server crash.",
                            "Default: 200")
                    .defineInRange("maxSpawnEntities", 200, 0, Integer.MAX_VALUE);
            enableScatter = builder
                    .comment("Whether to scatter items when inventory is full.",
                            "If false, overflow items will simply be voided.")
                    .define("enableScatter", true);
            builder.pop();
        }
    }
}