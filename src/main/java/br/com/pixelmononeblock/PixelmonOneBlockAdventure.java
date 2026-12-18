package br.com.pixelmononeblock;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

@Mod(
    modid = PixelmonOneBlockAdventure.MODID,
    name = PixelmonOneBlockAdventure.NAME,
    version = PixelmonOneBlockAdventure.VERSION
)
public class PixelmonOneBlockAdventure {

    public static final String MODID = "pixelmononeblock";
    public static final String NAME = "Pixelmon OneBlock Adventure";
    public static final String VERSION = "0.1.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        event.getModLog().info("Pixelmon OneBlock Adventure iniciado!");
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandOneBlock());
    }
}
