package com.enderdevelopment.cobblemonservertools;

import net.fabricmc.api.ModInitializer;

public class CobblemonServerToolsMod implements ModInitializer {
    public static final String MOD_ID = "cobblemon_server_tools";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
