package com.mcabutt.main;

import com.mcabutt.main.entitydata.MCAButtockGenes;
import com.mojang.logging.LogUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(MCAButtocks.MOD_ID)
public class MCAButtocks {

    public static final String MOD_ID = "mcabutt";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MCAButtocks() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(this::commonSetup);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            modBus.addListener(this::clientSetup);
        }
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("MCA: Buttocks Physics loading");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            if (!ModList.get().isLoaded("mca")) {
                LOGGER.error("MCA is not loaded – mcabutt will not function.");
            }
            if (!ModList.get().isLoaded("mcabp")) {
                LOGGER.error("MCA Female Gender Physics (mcabp) is not loaded – mcabutt requires it.");
            }
            MCAButtockGenes.bootstrap();
            LOGGER.info("mcabutt common setup complete");
        });
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() ->
                LOGGER.info("mcabutt client ready – open Villager Editor → Buttocks tab for sliders"));
    }
}
