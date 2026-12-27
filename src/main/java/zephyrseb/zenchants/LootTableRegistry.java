package zephyrseb.zenchants;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class LootTableRegistry {
    private static final ResourceKey<LootTable> SKELETON_LOOT_TABLE_ID = EntityTypes.SKELETON.getDefaultLootTable().isPresent() ? EntityTypes.SKELETON.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> STRAY_LOOT_TABLE_ID = EntityTypes.STRAY.getDefaultLootTable().isPresent() ? EntityTypes.STRAY.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> BOGGED_LOOT_TABLE_ID = EntityTypes.BOGGED.getDefaultLootTable().isPresent() ? EntityTypes.BOGGED.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> PARCHED_LOOT_TABLE_ID = EntityTypes.PARCHED.getDefaultLootTable().isPresent() ? EntityTypes.PARCHED.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> ZOMBIE_LOOT_TABLE_ID = EntityTypes.ZOMBIE.getDefaultLootTable().isPresent() ? EntityTypes.ZOMBIE.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> HUSK_LOOT_TABLE_ID = EntityTypes.HUSK.getDefaultLootTable().isPresent() ? EntityTypes.HUSK.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> FROSTBITE_LOOT_TABLE_ID = EntityTypes.FROSTBITE.getDefaultLootTable().isPresent() ? EntityTypes.FROSTBITE.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> GUARDIAN_LOOT_TABLE_ID = EntityTypes.GUARDIAN.getDefaultLootTable().isPresent() ? EntityTypes.GUARDIAN.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> ELDER_GUARDIAN_LOOT_TABLE_ID = EntityTypes.ELDER_GUARDIAN.getDefaultLootTable().isPresent() ? EntityTypes.ELDER_GUARDIAN.getDefaultLootTable().get() : null;
    private static final ResourceKey<LootTable> WITCH_LOOT_TABLE_ID = EntityTypes.WITCH.getDefaultLootTable().isPresent() ? EntityTypes.WITCH.getDefaultLootTable().get() : null;

    public static void registerLootTables() {
        //Adds mod-specific loot to loot tables
        LootTableEvents.MODIFY.register((id, table, setter, registries) -> {
            //Adds loot to structure chests
            if (BuiltInLootTables.SIMPLE_DUNGEON == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(registry.REINFORCED_PATCH).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))))
                        .add(LootItem.lootTableItem(registry.BLADE_FRAGMENT).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,5))))
                        .add(LootItem.lootTableItem(registry.BONE_SHARD).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,5))));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.IGLOO_CHEST == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(registry.SNOWFLAKE).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,2))));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.END_CITY_TREASURE == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(registry.REINFORCED_PATCH).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))))
                        .add(LootItem.lootTableItem(registry.SHINING_STAR).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))))
                        .add(LootItem.lootTableItem(registry.SULFUR_DIAMOND).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,4))))
                        .add(LootItem.lootTableItem(registry.FIRE_DIAMOND).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,4))))
                        .add(LootItem.lootTableItem(registry.EARTH_DIAMOND).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,4))));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.PILLAGER_OUTPOST == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(registry.ARROWBOROS).setWeight(1))
                        .add(LootItem.lootTableItem(registry.ARROW_WHEEL).setWeight(1))
                        .add(LootItem.lootTableItem(registry.POLISH).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))))
                        .add(LootItem.lootTableItem(registry.ARROW_HEAD).setWeight(4).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,5))));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.SHIPWRECK_TREASURE == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(registry.REINFORCED_PATCH).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))))
                        .add(LootItem.lootTableItem(registry.SULFUR_DIAMOND).setWeight(2))
                        .add(LootItem.lootTableItem(registry.FIRE_DIAMOND).setWeight(2))
                        .add(LootItem.lootTableItem(registry.EARTH_DIAMOND).setWeight(2));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.BURIED_TREASURE == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .when(LootItemRandomChanceCondition.randomChance(0.5f))
                        .add(LootItem.lootTableItem(registry.SHINING_STAR).setWeight(1))
                        .add(LootItem.lootTableItem(registry.SHARK_TOOTH).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))))
                        .add(LootItem.lootTableItem(registry.GUARDIAN_SPIKE).setWeight(1).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3))));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.DESERT_PYRAMID == id) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .when(LootItemRandomChanceCondition.randomChance(0.25f))
                        .add(LootItem.lootTableItem(registry.BONE_SHARD).apply(SetItemCountFunction.setCount(ContextIntProviders.between(3,6))));
                table.withPool(poolBuilder);
            }
            if (BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_COMMON == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.CLOTH_SCRAP).setWeight(2))));
            }
            if (BuiltInLootTables.FISHING_TREASURE == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.SHARK_TOOTH).setWeight(1))));
            }
            //Adds loot to appear in trial chambers
            if (BuiltInLootTables.TRIAL_CHAMBERS_CORRIDOR_POT == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(Items.LAPIS_LAZULI).setWeight(50).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,6))))));
            }
            if (BuiltInLootTables.SPAWNER_TRIAL_CHAMBER_CONSUMABLES == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.ARROW_HEAD).setWeight(3).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,5)))))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.REINFORCED_PATCH).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3)))))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.BLADE_FRAGMENT).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,5))))));
            }
            if (BuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.SHINING_STAR).setWeight(1)))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.ARROWBOROS).setWeight(1)))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.ARROW_HEAD).setWeight(3).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,5)))))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.REINFORCED_PATCH).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,3)))))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.BLADE_FRAGMENT).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1,5))))));
            }
            if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD_RARE == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.REINFORCED_PATCH).setWeight(3).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,6)))))
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.SHINING_STAR).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,4))))));
            }
            if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_RARE == id) {
                table.modifyPools(builder -> builder
                        .add(AlternativesEntry.alternatives(LootItem.lootTableItem(registry.SHINING_STAR).setWeight(2).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,4))))));
            }
            //Adds loot to be dropped by certain types of mob
            if (id == ZOMBIE_LOOT_TABLE_ID || id == HUSK_LOOT_TABLE_ID || id == FROSTBITE_LOOT_TABLE_ID) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(registries.lookupOrThrow(Registries.ENCHANTMENT), 0.1f, 0.05f))
                        .add(LootItem.lootTableItem(registry.BLADE_FRAGMENT));
                table.withPool(poolBuilder);
            }
            if (id == SKELETON_LOOT_TABLE_ID || id == STRAY_LOOT_TABLE_ID || id == BOGGED_LOOT_TABLE_ID || id == PARCHED_LOOT_TABLE_ID) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(registries.lookupOrThrow(Registries.ENCHANTMENT), 0.1f, 0.05f))
                        .add(LootItem.lootTableItem(registry.BONE_SHARD));
                table.withPool(poolBuilder);
            }
            if (id == GUARDIAN_LOOT_TABLE_ID || id == ELDER_GUARDIAN_LOOT_TABLE_ID) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(registries.lookupOrThrow(Registries.ENCHANTMENT), 0.1f, 0.05f))
                        .add(LootItem.lootTableItem(registry.GUARDIAN_SPIKE));
                table.withPool(poolBuilder);
            }
            if (id == WITCH_LOOT_TABLE_ID) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(registries.lookupOrThrow(Registries.ENCHANTMENT), 0.1f, 0.05f))
                        .add(LootItem.lootTableItem(registry.POLISH));
                table.withPool(poolBuilder);
            }
        });
    }
}
