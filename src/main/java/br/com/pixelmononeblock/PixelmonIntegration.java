package br.com.pixelmononeblock;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.Loader;

public class PixelmonIntegration {

    public static boolean isPixelmonLoaded() {
        return Loader.isModLoaded("pixelmon");
    }

    public static boolean unlockMegaEvolution(EntityPlayerMP player) {

        if (player == null || !isPixelmonLoaded()) {
            return false;
        }

        try {
            Class<?> pixelmonClass = Class.forName(
                "com.pixelmonmod.pixelmon.Pixelmon"
            );

            Field storageField = pixelmonClass.getField("storageManager");
            Object storageManager = storageField.get(null);

            if (storageManager == null) {
                return false;
            }

            Class<?> storageInterface = Class.forName(
                "com.pixelmonmod.pixelmon.api.storage.IStorageManager"
            );

            Method getParty = storageInterface.getMethod(
                "getParty",
                UUID.class
            );

            Object party = getParty.invoke(
                storageManager,
                player.getUniqueID()
            );

            if (party == null) {
                return false;
            }

            Class<?> partyClass = Class.forName(
                "com.pixelmonmod.pixelmon.storage.PlayerPartyStorage"
            );

            Class<?> megaItemClass = Class.forName(
                "com.pixelmonmod.pixelmon.enums.EnumMegaItem"
            );

            Object bracelet = Enum.valueOf(
                (Class<Enum>) megaItemClass,
                "BraceletORAS"
            );

            Method setMegaItem = partyClass.getMethod(
                "setMegaItem",
                megaItemClass,
                boolean.class
            );

            setMegaItem.invoke(party, bracelet, false);

            Method unlockMega = partyClass.getMethod("unlockMega");
            unlockMega.invoke(party);

            return true;

        } catch (Exception e) {
            System.err.println(
                "[Pixelmon OneBlock] Erro ao desbloquear Mega Evolucao:"
            );
            e.printStackTrace();
            return false;
        }
    }
}
