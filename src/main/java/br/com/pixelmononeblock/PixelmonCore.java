package br.com.pixelmononeblock;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;

public class PixelmonCore extends Block {

    public static final PropertyInteger VISUAL =
        PropertyInteger.create("visual", 0, 7);

    public PixelmonCore() {
        super(Material.ROCK);

        setRegistryName("pixelmon_core");
        setHardness(2.0F);
        setResistance(10.0F);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);

        setDefaultState(
            this.blockState.getBaseState().withProperty(VISUAL, 0)
        );
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, VISUAL);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(
            VISUAL,
            Math.max(0, Math.min(7, meta))
        );
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(VISUAL);
    }
}
