package com.isensehostility.food_enhancements.smoke.fabric;

import com.isensehostility.food_enhancements.smoke.SmokeChecks;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

public class FabricSmokeChecks implements ModInitializer {

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(SmokeChecks::run);
    }
}
