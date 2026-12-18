package br.com.pixelmononeblock;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

import java.util.Random;

public class OneBlockRewards {

    private static final Random RANDOM = new Random();

    public static void giveReward(World world, BlockPos pos, int breaks) {

        ItemStack reward;

        if (breaks < 100) {
            reward = new ItemStack(
                Items.STICK,
                1 + RANDOM.nextInt(3)
            );

        } else if (breaks < 200) {
            reward = new ItemStack(
                Items.COAL,
                1 + RANDOM.nextInt(3)
            );

        } else if (breaks < 300) {
            reward = new ItemStack(
                Items.DIAMOND,
                1
            );

        } else {
            reward = new ItemStack(
                Items.EMERALD,
                1
            );
        }

        EntityItem drop = new EntityItem(
            world,
            pos.getX() + 0.5,
            pos.getY() + 0.5,
            pos.getZ() + 0.5,
            reward
        );

        world.spawnEntity(drop);
    }
}
