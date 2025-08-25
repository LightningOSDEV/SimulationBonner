
package com.emmett.humanlifemod;

import com.emmett.humanlifemod.registry.ModEntities;
import com.emmett.humanlifemod.registry.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("humanlifemod")
public class HumanLifeMod {
    public static final String MODID = "humanlifemod";

    public HumanLifeMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        MinecraftForge.EVENT_BUS.register(this);
    }
}
