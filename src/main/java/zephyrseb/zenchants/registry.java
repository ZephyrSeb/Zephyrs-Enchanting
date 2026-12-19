package zephyrseb.zenchants;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class registry {

    //Item identifiers
    public static final Identifier REINFORCED_PATCH_ID = Identifier.fromNamespaceAndPath("zenchants", "reinforced_patch");
    public static final Identifier SHINING_STAR_ID = Identifier.fromNamespaceAndPath("zenchants", "shining_star");
    public static final Identifier GUARDIAN_SPIKE_ID = Identifier.fromNamespaceAndPath("zenchants", "guardian_spike");
    public static final Identifier SNOWFLAKE_ID = Identifier.fromNamespaceAndPath("zenchants", "snowflake");
    public static final Identifier BLADE_FRAGMENT_ID = Identifier.fromNamespaceAndPath("zenchants", "blade_fragment");
    public static final Identifier BONE_SHARD_ID = Identifier.fromNamespaceAndPath("zenchants", "bone_shard");
    public static final Identifier FIRE_DIAMOND_ID = Identifier.fromNamespaceAndPath("zenchants", "fire_diamond");
    public static final Identifier SULFUR_DIAMOND_ID = Identifier.fromNamespaceAndPath("zenchants", "sulfur_diamond");
    public static final Identifier EARTH_DIAMOND_ID = Identifier.fromNamespaceAndPath("zenchants", "earth_diamond");
    public static final Identifier SWEEPING_BLADE_ID = Identifier.fromNamespaceAndPath("zenchants", "sweeping_blade");
    public static final Identifier ARROW_HEAD_ID = Identifier.fromNamespaceAndPath("zenchants", "arrow_head");
    public static final Identifier ARROWBOROS_ID = Identifier.fromNamespaceAndPath("zenchants", "arrowboros");
    public static final Identifier SHARK_TOOTH_ID = Identifier.fromNamespaceAndPath("zenchants", "shark_tooth");
    public static final Identifier ARROW_WHEEL_ID = Identifier.fromNamespaceAndPath("zenchants", "arrow_wheel");
    public static final Identifier CLOTH_SCRAP_ID = Identifier.fromNamespaceAndPath("zenchants", "cloth_scrap");
    public static final Identifier POLISH_ID = Identifier.fromNamespaceAndPath("zenchants", "polish");
    public static final Identifier ENCHANTING_TABLE_ID = Identifier.fromNamespaceAndPath("zenchants", "enchanting_table");

    public static final ResourceKey<Item> REINFORCED_PATCH_KEY = ResourceKey.create(Registries.ITEM, REINFORCED_PATCH_ID);
    public static final ResourceKey<Item> SHINING_STAR_KEY = ResourceKey.create(Registries.ITEM, SHINING_STAR_ID);
    public static final ResourceKey<Item> GUARDIAN_SPIKE_KEY = ResourceKey.create(Registries.ITEM, GUARDIAN_SPIKE_ID);
    public static final ResourceKey<Item> SNOWFLAKE_KEY = ResourceKey.create(Registries.ITEM, SNOWFLAKE_ID);
    public static final ResourceKey<Item> BLADE_FRAGMENT_KEY = ResourceKey.create(Registries.ITEM, BLADE_FRAGMENT_ID);
    public static final ResourceKey<Item> BONE_SHARD_KEY = ResourceKey.create(Registries.ITEM, BONE_SHARD_ID);
    public static final ResourceKey<Item> FIRE_DIAMOND_KEY = ResourceKey.create(Registries.ITEM, FIRE_DIAMOND_ID);
    public static final ResourceKey<Item> SULFUR_DIAMOND_KEY = ResourceKey.create(Registries.ITEM, SULFUR_DIAMOND_ID);
    public static final ResourceKey<Item> EARTH_DIAMOND_KEY = ResourceKey.create(Registries.ITEM, EARTH_DIAMOND_ID);
    public static final ResourceKey<Item> SWEEPING_BLADE_KEY = ResourceKey.create(Registries.ITEM, SWEEPING_BLADE_ID);
    public static final ResourceKey<Item> ARROW_HEAD_KEY = ResourceKey.create(Registries.ITEM, ARROW_HEAD_ID);
    public static final ResourceKey<Item> ARROWBOROS_KEY = ResourceKey.create(Registries.ITEM, ARROWBOROS_ID);
    public static final ResourceKey<Item> SHARK_TOOTH_KEY = ResourceKey.create(Registries.ITEM, SHARK_TOOTH_ID);
    public static final ResourceKey<Item> ARROW_WHEEL_KEY = ResourceKey.create(Registries.ITEM, ARROW_WHEEL_ID);
    public static final ResourceKey<Item> CLOTH_SCRAP_KEY = ResourceKey.create(Registries.ITEM, CLOTH_SCRAP_ID);
    public static final ResourceKey<Item> POLISH_KEY = ResourceKey.create(Registries.ITEM, POLISH_ID);
    public static final ResourceKey<Block> ENCHANTING_TABLE_KEY = ResourceKey.create(Registries.BLOCK, ENCHANTING_TABLE_ID);
    public static final ResourceKey<Item> ENCHANTING_TABLE_KEY_ITEM = ResourceKey.create(Registries.ITEM, ENCHANTING_TABLE_ID);

    //Register items
    public static final Item REINFORCED_PATCH = new Item(new Item.Properties().rarity(Rarity.UNCOMMON).setId(REINFORCED_PATCH_KEY));
    public static final Item SHINING_STAR = new Item(new Item.Properties().rarity(Rarity.UNCOMMON).setId(SHINING_STAR_KEY));
    public static final Item GUARDIAN_SPIKE = new Item(new Item.Properties().setId(GUARDIAN_SPIKE_KEY));
    public static final Item SNOWFLAKE = new Item(new Item.Properties().rarity(Rarity.UNCOMMON).setId(SNOWFLAKE_KEY));
    public static final Item BLADE_FRAGMENT = new Item(new Item.Properties().setId(BLADE_FRAGMENT_KEY));
    public static final Item BONE_SHARD = new Item(new Item.Properties().setId(BONE_SHARD_KEY));
    public static final Item FIRE_DIAMOND = new Item(new Item.Properties().setId(FIRE_DIAMOND_KEY));
    public static final Item SULFUR_DIAMOND = new Item(new Item.Properties().setId(SULFUR_DIAMOND_KEY));
    public static final Item EARTH_DIAMOND = new Item(new Item.Properties().setId(EARTH_DIAMOND_KEY));
    public static final Item SWEEPING_BLADE = new Item(new Item.Properties().setId(SWEEPING_BLADE_KEY));
    public static final Item ARROW_HEAD = new Item(new Item.Properties().setId(ARROW_HEAD_KEY));
    public static final Item ARROWBOROS = new Item(new Item.Properties().rarity(Rarity.UNCOMMON).setId(ARROWBOROS_KEY));
    public static final Item SHARK_TOOTH = new Item(new Item.Properties().setId(SHARK_TOOTH_KEY));
    public static final Item ARROW_WHEEL = new Item(new Item.Properties().setId(ARROW_WHEEL_KEY));
    public static final Item CLOTH_SCRAP = new Item(new Item.Properties().rarity(Rarity.UNCOMMON).setId(CLOTH_SCRAP_KEY));
    public static final Item POLISH = new Item(new Item.Properties().setId(POLISH_KEY));
    public static final Block ENCHANTING_TABLE = new ZenchantingTableBlock(BlockBehaviour.Properties.of().strength(4.0f).setId(ENCHANTING_TABLE_KEY));

    //Enchanting table block entity and recipes
    public static final RecipeBookCategory ENCHANT = Registry.register(BuiltInRegistries.RECIPE_BOOK_CATEGORY, Identifier.fromNamespaceAndPath("zenchants", "enchant"), new RecipeBookCategory());
    public static final BlockEntityType<ZenchantingTableBlockEntity> ENCHANTING_TABLE_ENTITY = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Identifier.fromNamespaceAndPath("zenchants", "enchanting_table_entity"),
            FabricBlockEntityTypeBuilder.create(ZenchantingTableBlockEntity::new, ENCHANTING_TABLE).build()
    );
    public static final MenuType<ZenchantingScreenHandler> ENCHANTING_SCREEN_HANDLER = Registry.register(
            BuiltInRegistries.MENU,
            Identifier.fromNamespaceAndPath("zenchants", "enchanting"),
            new MenuType<>(ZenchantingScreenHandler::new, FeatureFlags.VANILLA_SET)
    );
    public static final RecipeType<EnchantingRecipe> ENCHANTING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Identifier.fromNamespaceAndPath("zenchants", "enchanting"),
            new RecipeType<EnchantingRecipe>() {
                @Override
                public String toString() {return "enchanting";}
            }
    );
    public static final RecipeSerializer<EnchantingTransformRecipe> ENCHANTING_TRANSFORM = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Identifier.fromNamespaceAndPath("zenchants", "enchanting"),
            new RecipeSerializer<>(EnchantingTransformRecipe.CODEC, EnchantingTransformRecipe.STREAM_CODEC)
    );

    //Tag registries
    public static final TagKey<Item> ZENCHANTING_ENCHANTABLE = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("zenchants", "zenchanting_enchantable"));
    public static final TagKey<Item> ZENCHANTING_INGREDIENTS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("zenchants", "zenchanting_ingredients"));
    public static final TagKey<Item> ZENCHANTING_CONDUITS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("zenchants", "zenchanting_conduits"));

    public static void register() {
        RecipeSynchronization.synchronizeRecipeSerializer((ENCHANTING_TRANSFORM));

        //Initialize item registries
        Registry.register(BuiltInRegistries.ITEM, REINFORCED_PATCH_ID, REINFORCED_PATCH);
        Registry.register(BuiltInRegistries.ITEM, SHINING_STAR_ID, SHINING_STAR);
        Registry.register(BuiltInRegistries.ITEM, GUARDIAN_SPIKE_ID, GUARDIAN_SPIKE);
        Registry.register(BuiltInRegistries.ITEM, SNOWFLAKE_ID, SNOWFLAKE);
        Registry.register(BuiltInRegistries.ITEM, BLADE_FRAGMENT_ID, BLADE_FRAGMENT);
        Registry.register(BuiltInRegistries.ITEM, BONE_SHARD_ID, BONE_SHARD);
        Registry.register(BuiltInRegistries.ITEM, FIRE_DIAMOND_ID, FIRE_DIAMOND);
        Registry.register(BuiltInRegistries.ITEM, SULFUR_DIAMOND_ID, SULFUR_DIAMOND);
        Registry.register(BuiltInRegistries.ITEM, EARTH_DIAMOND_ID, EARTH_DIAMOND);
        Registry.register(BuiltInRegistries.ITEM, SWEEPING_BLADE_ID, SWEEPING_BLADE);
        Registry.register(BuiltInRegistries.ITEM, ARROW_HEAD_ID, ARROW_HEAD);
        Registry.register(BuiltInRegistries.ITEM, ARROWBOROS_ID, ARROWBOROS);
        Registry.register(BuiltInRegistries.ITEM, SHARK_TOOTH_ID, SHARK_TOOTH);
        Registry.register(BuiltInRegistries.ITEM, ARROW_WHEEL_ID, ARROW_WHEEL);
        Registry.register(BuiltInRegistries.ITEM, CLOTH_SCRAP_ID, CLOTH_SCRAP);
        Registry.register(BuiltInRegistries.ITEM, POLISH_ID, POLISH);

        //Register enchanting table block
        Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath("zenchants","enchanting_table"), ENCHANTING_TABLE);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath("zenchants", "enchanting_table"), new BlockItem(ENCHANTING_TABLE, new Item.Properties().setId(ENCHANTING_TABLE_KEY_ITEM)));

        //Add items to creative inventory
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(content -> content.accept(ENCHANTING_TABLE));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(content -> {
            content.accept(CLOTH_SCRAP);
            content.accept(BONE_SHARD);
            content.accept(BLADE_FRAGMENT);
            content.accept(SWEEPING_BLADE);
            content.accept(ARROW_HEAD);
            content.accept(ARROW_WHEEL);
            content.accept(ARROWBOROS);
            content.accept(GUARDIAN_SPIKE);
            content.accept(SHARK_TOOTH);
            content.accept(POLISH);
            content.accept(REINFORCED_PATCH);
            content.accept(SHINING_STAR);
            content.accept(FIRE_DIAMOND);
            content.accept(SULFUR_DIAMOND);
            content.accept(EARTH_DIAMOND);
            content.accept(SNOWFLAKE);
        });
    }
}
