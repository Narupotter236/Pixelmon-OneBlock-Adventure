package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class OneBlockPhases {

    public static Block getBlock(int breaks) {

        // FASE 1: INICIAL
        if (breaks < 100) {
            if (breaks % 3 == 0) return Blocks.STONE;
            if (breaks % 3 == 1) return Blocks.DIRT;
            return Blocks.LOG;
        }

        // FASE 2: MINERACAO
        if (breaks < 200) {
            if (breaks % 3 == 0) return Blocks.COAL_ORE;
            if (breaks % 3 == 1) return Blocks.IRON_ORE;
            return Blocks.GOLD_ORE;
        }

        // FASE 3: RIQUEZAS
        if (breaks < 300) {
            if (breaks % 2 == 0) return Blocks.DIAMOND_ORE;
            return Blocks.EMERALD_ORE;
        }

        // FASE 4: PIXELMON
        if (breaks % 2 == 0) {
            return Blocks.DIAMOND_ORE;
        }

        return Blocks.EMERALD_ORE;
    }
}
