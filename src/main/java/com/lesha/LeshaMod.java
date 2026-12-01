package com.lesha;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.*;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.*;
import net.minecraft.util.Identifier;

public class LeshaMod implements ModInitializer {
    public static final RegistryKey<EntityType<?>> KEY =
        RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of("lesha", "lesha"));

    public static final EntityType<LeshaEntity> LESHA = Registry.register(
        Registries.ENTITY_TYPE, KEY.getValue(),
        EntityType.Builder.create(LeshaEntity::new, SpawnGroup.CREATURE)
            .dimensions(0.8f, 0.9f).build(KEY));

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(LESHA, LeshaEntity.createAttributes());

        RegistryKey<Item> eggKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of("lesha", "lesha_spawn_egg"));
        Registry.register(Registries.ITEM, eggKey,
            new SpawnEggItem(new Item.Settings().registryKey(eggKey).spawnEgg(LESHA)));
    }
}
