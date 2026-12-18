package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class OneBlockPhases {

    public static Block getBlock(int breaks) {

        if (breaks < 10) {
            return Blocks.STONE;
        }

        if (breaks < 20) {
            return Blocks.DIRT;
        }

        if (breaks < 30) {
            return Blocks.LOG;
        }

        if (breaks < 40) {
            return Blocks.SAND;
        }

        if (breaks < 50) {
            return Blocks.COAL_ORE;
        }

        if (breaks < 60) {
            return Blocks.IRON_ORE;
        }

        if (breaks < 70) {
            return Blocks.GOLD_ORE;
        }

        return Blocks.DIAMOND_ORE;
    }
}
