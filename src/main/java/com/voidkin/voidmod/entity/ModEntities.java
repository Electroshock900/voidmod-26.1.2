package com.voidkin.voidmod.entity;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.entity.custom.Cactus_Buddy;
import com.voidkin.voidmod.entity.projectiles.AresArrow;
import com.voidkin.voidmod.entity.projectiles.Cactus_Spine;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister.Entities ENTITIES =
            DeferredRegister.createEntities(VoidMod.MODID);

    //public static final Supplier<EntityType<Cactus_Buddy>> CACTUS_BUDDY = ENTITIES.registerEntityType("cactus_buddy", Cactus_Buddy::new,MobCategory.MISC);
    public static final Supplier<EntityType<Cactus_Spine>> CACTUS_SPINE =
            ENTITIES.register("cactus_spine",
                    () -> EntityType.Builder.<Cactus_Spine>of(Cactus_Spine::new, MobCategory.MISC)
                            .noLootTable()
                            .sized(0.25f, 0.25f)
                            .clientTrackingRange(6)
                            .build(
                                    ResourceKey.create(
                                            Registries.ENTITY_TYPE,
                                            Identifier.fromNamespaceAndPath(VoidMod.MODID, "cactus_spine")
                                    )
                            )
            );

    public static final Supplier<EntityType<Cactus_Buddy>> CACTUS_BUDDY = ENTITIES.register("cactus_buddy",
            ()-> EntityType.Builder.of(
                    Cactus_Buddy::new,
                    MobCategory.AMBIENT
            ).sized(2f,2f)
                    .spawnDimensionsScale(4.0f)
                    .eyeHeight(1.8f)
                    .fireImmune()
                    .immuneTo(Blocks.CACTUS)
                    .canSpawnFarFromPlayer()
                    .clientTrackingRange(6)
                    .updateInterval(10)
                    .build(ResourceKey.create(
                            Registries.ENTITY_TYPE,
                            Identifier.fromNamespaceAndPath(VoidMod.MODID, "cactus_buddy")
                    ))
    );
    public static final Supplier<EntityType<AresArrow>> ARES_ARROW = ENTITIES.register("ares_arrow",
            () -> EntityType.Builder.<AresArrow>of(AresArrow::new, MobCategory.MISC)
            .noLootTable().sized(0.25f, 0.25f)
            .build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(VoidMod.MODID,"ares_arrow")))
    );

    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> id, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
    }

    private static ResourceKey<EntityType<?>> moddedEntityId(String vanillaId) {
        return ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(VoidMod.MODID,vanillaId));
    }

    private static <T extends Entity> EntityType<T> register(String vanillaId, EntityType.Builder<T> builder) {
        return register(moddedEntityId(vanillaId), builder);
    }




}
