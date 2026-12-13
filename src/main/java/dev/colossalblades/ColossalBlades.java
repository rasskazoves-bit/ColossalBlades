package dev.colossalblades;

import dev.colossalblades.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ColossalBlades.MOD_ID)
public class ColossalBlades {
    public static final String MOD_ID = "colossalblades";

    public ColossalBlades() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
    }
}
