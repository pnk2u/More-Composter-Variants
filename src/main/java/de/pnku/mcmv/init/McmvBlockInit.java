package de.pnku.mcmv.init;

import de.pnku.mcmv.MoreComposterVariants;
import de.pnku.mcmv.block.MoreComposterBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;

public class McmvBlockInit {
    public static final MoreComposterBlock OAK_COMPOSTER = new MoreComposterBlock(MapColor.WOOD, "oak");
    public static final MoreComposterBlock SPRUCE_COMPOSTER = new MoreComposterBlock(MapColor.PODZOL, "spruce");
    public static final MoreComposterBlock BIRCH_COMPOSTER = new MoreComposterBlock(MapColor.SAND, "birch");
    public static final MoreComposterBlock JUNGLE_COMPOSTER = new MoreComposterBlock(MapColor.DIRT, "jungle");
    public static final MoreComposterBlock ACACIA_COMPOSTER = new MoreComposterBlock(MapColor.COLOR_ORANGE, "acacia");
    public static final MoreComposterBlock DARK_OAK_COMPOSTER = new MoreComposterBlock(MapColor.COLOR_BROWN, "dark_oak");
    public static final MoreComposterBlock PALE_OAK_COMPOSTER = new MoreComposterBlock(MapColor.QUARTZ, "pale_oak");
    public static final MoreComposterBlock MANGROVE_COMPOSTER = new MoreComposterBlock(MapColor.COLOR_RED, "mangrove");
    public static final MoreComposterBlock CHERRY_COMPOSTER = new MoreComposterBlock(MapColor.TERRACOTTA_WHITE, BlockSoundSets.CHERRY_WOOD, "cherry");
    public static final MoreComposterBlock BAMBOO_COMPOSTER = new MoreComposterBlock(MapColor.COLOR_YELLOW, BlockSoundSets.BAMBOO_WOOD, "bamboo");
    public static final MoreComposterBlock CRIMSON_COMPOSTER = new MoreComposterBlock(MapColor.CRIMSON_STEM, BlockSoundSets.NETHER_WOOD, "crimson");
    public static final MoreComposterBlock WARPED_COMPOSTER = new MoreComposterBlock(MapColor.WARPED_STEM, BlockSoundSets.NETHER_WOOD, "warped");

    public static final List<Block> more_composters = new ArrayList<>();


    public static void registerBlocks() {
        registerBlock(OAK_COMPOSTER);
        registerBlock(SPRUCE_COMPOSTER);
        registerBlock(BIRCH_COMPOSTER);
        registerBlock(JUNGLE_COMPOSTER);
        registerBlock(ACACIA_COMPOSTER);
        registerBlock(DARK_OAK_COMPOSTER);
        registerBlock(PALE_OAK_COMPOSTER);
        registerBlock(MANGROVE_COMPOSTER);
        registerBlock(CHERRY_COMPOSTER);
        registerBlock(BAMBOO_COMPOSTER);
        registerBlock(CRIMSON_COMPOSTER);
        registerBlock(WARPED_COMPOSTER);

    }

    private static void registerBlock(MoreComposterBlock composter) {
        Registry.register(BuiltInRegistries.BLOCK, MoreComposterVariants.asId(composter.composterType + "_composter"), composter);
        more_composters.add(composter);
    }
}