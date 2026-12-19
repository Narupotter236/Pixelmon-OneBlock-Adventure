package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class OneBlockVisuals {

    public static int getVisual(int breaks) {
        Block block = OneBlockPhases.getBlock(breaks);

        if (block == Blocks.STONE) return 0;
        if (block == Blocks.DIRT) return 1;
        if (block == Blocks.LOG) return 2;
        if (block == Blocks.COAL_ORE) return 3;
        if (block == Blocks.IRON_ORE) return 4;
        if (block == Blocks.GOLD_ORE) return 5;
        if (block == Blocks.DIAMOND_ORE) return 6;
        if (block == Blocks.EMERALD_ORE) return 7;

        return 0;
    }
}
