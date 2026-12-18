package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = PixelmonOneBlockAdventure.MODID)
public class ModBlocks {

    public static final Block PIXELMON_CORE = new PixelmonCore();

    public static final ItemBlock PIXELMON_CORE_ITEM =
        new ItemBlock(PIXELMON_CORE);

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(PIXELMON_CORE);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        PIXELMON_CORE_ITEM.setRegistryName(
            PIXELMON_CORE.getRegistryName()
        );

        event.getRegistry().register(PIXELMON_CORE_ITEM);
    }
}
