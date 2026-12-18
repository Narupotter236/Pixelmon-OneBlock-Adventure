package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class PixelmonCore extends Block {

    public PixelmonCore() {
        super(Material.ROCK);

        setRegistryName("pixelmon_core");
        setUnlocalizedName("pixelmon_core");
        setHardness(2.0F);
        setResistance(10.0F);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }
}
