
package com.emmett.humanlifemod.registry;

import com.emmett.humanlifemod.HumanLifeMod;
import com.emmett.humanlifemod.entity.HumanEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HumanLifeMod.MODID);

    public static final RegistryObject<EntityType<HumanEntity>> HUMAN = ENTITIES.register(
            "human",
            () -> EntityType.Builder.<HumanEntity>of(HumanEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.95f)
                    .build(HumanLifeMod.MODID + ":human")
    );
}
