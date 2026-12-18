package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = PixelmonOneBlockAdventure.MODID)
public class OneBlockHandler {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {

        World world = event.getWorld();

        if (world.isRemote) {
            return;
        }

        if (event.getState().getBlock() != ModBlocks.PIXELMON_CORE) {
            return;
        }

        event.setCanceled(true);

        OneBlockData data = OneBlockData.get(world);
        data.addBreak();

        int breaks = data.getBreaks();

        if (breaks == 100) {
            event.getPlayer().sendMessage(
                new TextComponentString(
                    TextFormatting.GREEN + "FASE 2: MINERACAO!"
                )
            );
        }

        if (breaks == 200) {
            event.getPlayer().sendMessage(
                new TextComponentString(
                    TextFormatting.GOLD + "FASE 3: RIQUEZAS!"
                )
            );
        }

        if (breaks == 300) {
            event.getPlayer().sendMessage(
                new TextComponentString(
                    TextFormatting.LIGHT_PURPLE + "FASE 4: PIXELMON!"
                )
            );
        }

        Block generatedBlock = OneBlockPhases.getBlock(breaks - 1);

        Item item = Item.getItemFromBlock(generatedBlock);

        if (item != null && item != Item.getItemFromBlock(
            ModBlocks.PIXELMON_CORE
        )) {

            ItemStack stack = new ItemStack(item, 1);

            EntityItem drop = new EntityItem(
                world,
                event.getPos().getX() + 0.5,
                event.getPos().getY() + 0.5,
                event.getPos().getZ() + 0.5,
                stack
            );

            world.spawnEntity(drop);
        }
    }
}
