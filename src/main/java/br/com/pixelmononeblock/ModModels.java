package br.com.pixelmononeblock;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(
    modid = PixelmonOneBlockAdventure.MODID,
    value = Side.CLIENT
)
public class ModModels {

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {

        ModelLoader.setCustomModelResourceLocation(
            ModBlocks.PIXELMON_CORE_ITEM,
            0,
            new ModelResourceLocation(
                ModBlocks.PIXELMON_CORE.getRegistryName(),
                "inventory"
            )
        );
    }
}
