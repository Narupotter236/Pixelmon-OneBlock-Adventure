package br.com.pixelmononeblock;

import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;

public class OneBlockData extends WorldSavedData {

    private int breaks = 0;
    private boolean megaUnlocked = false;

    public OneBlockData() {
        super("pixelmon_oneblock_data");
    }

    public OneBlockData(String name) {
        super(name);
    }

    public int getBreaks() {
        return breaks;
    }

    public void addBreak() {
        breaks++;
        markDirty();
    }

    public boolean isMegaUnlocked() {
        return megaUnlocked;
    }

    public void setMegaUnlocked(boolean unlocked) {
        megaUnlocked = unlocked;
        markDirty();
    }

    @Override
    public void readFromNBT(
        net.minecraft.nbt.NBTTagCompound nbt
    ) {
        breaks = nbt.getInteger("breaks");
        megaUnlocked = nbt.getBoolean("megaUnlocked");
    }

    @Override
    public net.minecraft.nbt.NBTTagCompound writeToNBT(
        net.minecraft.nbt.NBTTagCompound nbt
    ) {
        nbt.setInteger("breaks", breaks);
        nbt.setBoolean("megaUnlocked", megaUnlocked);
        return nbt;
    }

    public static OneBlockData get(World world) {
        OneBlockData data = (OneBlockData)
            world.getPerWorldStorage().getOrLoadData(
                OneBlockData.class,
                "pixelmon_oneblock_data"
            );

        if (data == null) {
            data = new OneBlockData();
            world.getPerWorldStorage().setData(
                "pixelmon_oneblock_data",
                data
            );
        }

        return data;
    }
}
