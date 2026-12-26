package com.isensehostility.food_enhancements.smoke.forge;

import com.isensehostility.food_enhancements.smoke.SmokeChecks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("food_enhancements_smoke")
public class ForgeSmokeChecks {

    public ForgeSmokeChecks() {
        MinecraftForge.EVENT_BUS.addListener((ServerStartedEvent event) -> SmokeChecks.run(event.getServer()));
    }
}
