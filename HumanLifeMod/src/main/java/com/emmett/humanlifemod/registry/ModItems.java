package com.emmett.humanlifemod.registry;

import com.emmett.humanlifemod.HumanLifeMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = HumanLifeMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HumanLifeMod.MODID);

    public static final RegistryObject<Item> HUMAN_SPAWN_EGG = ITEMS.register(
            "human_spawn_egg",
            () -> new SpawnEggItem((EntityType<? extends Mob>)(EntityType<?>)ModEntities.HUMAN.get(), 0x8b6d4d, 0x4a3b2a, new Item.Properties())
    );

    @SubscribeEvent
    public static void addCreative(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey().equals(CreativeModeTabs.SPAWN_EGGS)) {
            e.accept(HUMAN_SPAWN_EGG);
        }
    }
}
