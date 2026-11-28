package net.numericalk.meo.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.numericalk.meo.MorsEstOptio;
import net.numericalk.meo.blocks.MEOBlockItemIds;
import net.numericalk.meo.items.MEOItemIds;

import java.util.concurrent.CompletableFuture;

public class MEOItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public static final TagKey<Item> FOODS_THAT_SPOIL = TagKey.create(Registries.ITEM, MorsEstOptio.id("foods_that_spoil"));

    public static final TagKey<Item> CAMPFIRE_FUELS = TagKey.create(Registries.ITEM, MorsEstOptio.id("campfire_fuels"));
    public static final TagKey<Item> LOG_BARKS = TagKey.create(Registries.ITEM, MorsEstOptio.id("log_barks"));

    public static final TagKey<Item> RAW_FOOD = TagKey.create(Registries.ITEM, MorsEstOptio.id("raw_food"));

    public static final TagKey<Item> REPAIRS_FLINT_TOOL = TagKey.create(Registries.ITEM, MorsEstOptio.id("repairs_flint_tool"));
    public static final TagKey<Item> STEEL_MATERIAL = TagKey.create(Registries.ITEM, MorsEstOptio.id("repairs_steel_tool"));

    public static final TagKey<Item> WOOD_LEVEL_AXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("wood_level_axe"));
    public static final TagKey<Item> COPPER_LEVEL_AXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("copper_level_axe"));
    public static final TagKey<Item> IRON_LEVEL_AXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("iron_level_axe"));
    public static final TagKey<Item> DIAMOND_LEVEL_AXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("diamond_level_axe"));

    public static final TagKey<Item> WOOD_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("wood_level_pickaxe"));
    public static final TagKey<Item> COPPER_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("copper_level_pickaxe"));
    public static final TagKey<Item> IRON_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("iron_level_pickaxe"));
    public static final TagKey<Item> DIAMOND_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MorsEstOptio.id("diamond_level_pickaxe"));

    public static final TagKey<Item> CAP = TagKey.create(Registries.ITEM, MorsEstOptio.id("cap"));
    public static final TagKey<Item> TUNIC = TagKey.create(Registries.ITEM, MorsEstOptio.id("tunic"));
    public static final TagKey<Item> PANTS = TagKey.create(Registries.ITEM, MorsEstOptio.id("pants"));
    public static final TagKey<Item> BOOTS = TagKey.create(Registries.ITEM, MorsEstOptio.id("boots"));

    public MEOItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(LOG_BARKS)
                .add(MEOItemIds.OAK_BARK)
                .add(MEOItemIds.SPRUCE_BARK)
                .add(MEOItemIds.BIRCH_BARK)
                .add(MEOItemIds.JUNGLE_BARK)
                .add(MEOItemIds.ACACIA_BARK)
                .add(MEOItemIds.DARK_OAK_BARK)
                .add(MEOItemIds.MANGROVE_BARK)
                .add(MEOItemIds.CHERRY_BARK)
                .add(MEOItemIds.PALE_OAK_BARK)
                .add(MEOItemIds.CRIMSON_BARK)
                .add(MEOItemIds.WARPED_BARK);
        builder(CAMPFIRE_FUELS)
                .addTag(LOG_BARKS)
                .add(MEOItemIds.WOOD_CHIP);
        builder(RAW_FOOD)
                .add(ItemIds.BEEF)
                .add(ItemIds.PORKCHOP)
                .add(ItemIds.RABBIT)
                .add(ItemIds.CHICKEN)
                .add(ItemIds.COD)
                .add(ItemIds.MUTTON)
                .add(ItemIds.SALMON)
                .add(BlockItemIds.KELP.item())
                .add(BlockItemIds.POTATO_CROP.item());

        builder(FOODS_THAT_SPOIL)
                .add(BlockItemIds.CAKE.item())
                .add(ItemIds.SUSPICIOUS_STEW)
                .add(ItemIds.RABBIT_STEW)
                .add(ItemIds.COOKED_PORKCHOP)
                .add(ItemIds.PUMPKIN_PIE)
                .add(ItemIds.COOKED_BEEF)
                .add(ItemIds.BEETROOT_SOUP)
                .add(ItemIds.COOKED_CHICKEN)
                .add(ItemIds.COOKED_MUTTON)
                .add(ItemIds.COOKED_SALMON)
                .add(ItemIds.MUSHROOM_STEW)
                .add(ItemIds.BAKED_POTATO)
                .add(ItemIds.BREAD)
                .add(ItemIds.COOKED_COD)
                .add(ItemIds.COOKED_RABBIT)
                .add(ItemIds.APPLE)
                .add(ItemIds.CHORUS_FRUIT)
                .add(BlockItemIds.CARROT_CROP.item())
                .add(ItemIds.BEEF)
                .add(ItemIds.PORKCHOP)
                .add(ItemIds.RABBIT)
                .add(ItemIds.COOKIE)
                .add(BlockItemIds.GLOW_BERRY_CROP.item())
                .add(ItemIds.MELON_SLICE)
                .add(ItemIds.CHICKEN)
                .add(ItemIds.COD)
                .add(ItemIds.MUTTON)
                .add(ItemIds.SALMON)
                .add(BlockItemIds.SWEET_BERRY_CROP.item())
                .add(ItemIds.BEETROOT)
                .add(ItemIds.DRIED_KELP)
                .add(BlockItemIds.POTATO_CROP.item())
                .add(ItemIds.PUFFERFISH)
                .add(ItemIds.TROPICAL_FISH);

        builder(STEEL_MATERIAL)
                .add(MEOItemIds.STEEL_INGOT);

        builder(ItemTags.HEAD_ARMOR)
                .add(MEOItemIds.STEEL_HELMET);
        builder(ItemTags.CHEST_ARMOR)
                .add(MEOItemIds.STEEL_CHESTPLATE);
        builder(ItemTags.LEG_ARMOR)
                .add(MEOItemIds.STEEL_LEGGINGS);
        builder(ItemTags.FOOT_ARMOR)
                .add(MEOItemIds.STEEL_BOOTS);

        builder(ItemTags.SWORDS)
                .add(MEOItemIds.STEEL_SWORD);
        builder(ItemTags.PICKAXES)
                .add(MEOItemIds.FLINT_PICK)
                .add(MEOItemIds.STEEL_PICKAXE);
        builder(ItemTags.AXES)
                .add(MEOItemIds.FLINT_FLAKE)
                .add(MEOItemIds.FLINT_HATCHET)
                .add(MEOItemIds.STEEL_AXE);
        builder(ItemTags.SPEARS)
                .add(MEOItemIds.STEEL_SPEAR);
        builder(ItemTags.HOES)
                .add(MEOItemIds.STEEL_HOE);
        builder(ItemTags.SHOVELS)
                .add(MEOItemIds.STEEL_SHOVEL);

        builder(WOOD_LEVEL_AXE)
                .add(MEOItemIds.FLINT_FLAKE)
                .add(MEOItemIds.FLINT_HATCHET)
                .add(ItemIds.WOODEN_AXE)
                .add(ItemIds.GOLDEN_AXE);
        builder(COPPER_LEVEL_AXE)
                .add(ItemIds.COPPER_AXE)
                .add(ItemIds.STONE_AXE);
        builder(IRON_LEVEL_AXE)
                .add(ItemIds.IRON_AXE);
        builder(DIAMOND_LEVEL_AXE)
                .add(ItemIds.DIAMOND_AXE)
                .add(MEOItemIds.STEEL_AXE)
                .add(ItemIds.NETHERITE_AXE);

        builder(WOOD_LEVEL_PICKAXE)
                .add(MEOItemIds.FLINT_PICK)
                .add(ItemIds.WOODEN_PICKAXE)
                .add(ItemIds.GOLDEN_PICKAXE);
        builder(COPPER_LEVEL_PICKAXE)
                .add(ItemIds.COPPER_PICKAXE)
                .add(ItemIds.STONE_PICKAXE);
        builder(IRON_LEVEL_PICKAXE)
                .add(ItemIds.IRON_PICKAXE);
        builder(DIAMOND_LEVEL_PICKAXE)
                .add(ItemIds.DIAMOND_PICKAXE)
                .add(MEOItemIds.STEEL_PICKAXE)
                .add(ItemIds.NETHERITE_PICKAXE);

        builder(ItemTags.LOGS_THAT_BURN)
                .add(MEOBlockItemIds.BREAKING_OAK_LOG)
                .add(MEOBlockItemIds.BREAKING_SPRUCE_LOG)
                .add(MEOBlockItemIds.BREAKING_BIRCH_LOG)
                .add(MEOBlockItemIds.BREAKING_JUNGLE_LOG)
                .add(MEOBlockItemIds.BREAKING_ACACIA_LOG)
                .add(MEOBlockItemIds.BREAKING_DARK_OAK_LOG)
                .add(MEOBlockItemIds.BREAKING_CHERRY_LOG)
                .add(MEOBlockItemIds.BREAKING_PALE_OAK_LOG);

        builder(CAP).add(ItemIds.LEATHER_HELMET);
        builder(TUNIC).add(ItemIds.LEATHER_CHESTPLATE);
        builder(PANTS).add(ItemIds.LEATHER_LEGGINGS);
        builder(BOOTS).add(ItemIds.LEATHER_BOOTS);

        builder(REPAIRS_FLINT_TOOL).add(ItemIds.FLINT);
    }
}
