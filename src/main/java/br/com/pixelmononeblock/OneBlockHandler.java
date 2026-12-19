package br.com.pixelmononeblock;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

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

        world.setBlockState(
            event.getPos(),
            ModBlocks.PIXELMON_CORE.getDefaultState().withProperty(
                PixelmonCore.VISUAL,
                OneBlockVisuals.getVisual(breaks)
            ),
            3
        );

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
            data.setMegaUnlocked(true);
            event.getPlayer().sendMessage(new TextComponentString(TextFormatting.LIGHT_PURPLE + "FASE 4: PIXELMON! MEGA EVOLUCAO DESBLOQUEADA PARA TODOS!"));
            unlockForAllPlayers(world);
        }

        OneBlockRewards.giveReward(
            world,
            event.getPos(),
            breaks
        );
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {

        if (!(event.player instanceof EntityPlayerMP)) {
            return;
        }

        EntityPlayerMP player = (EntityPlayerMP) event.player;
        World world = player.getServerWorld();

        if (world.provider.getDimension() != 0) {
            return;
        }

        OneBlockData data = OneBlockData.get(world);

        if (data.isMegaUnlocked()) {
            unlockPlayer(player);
        }
    }

    private static void unlockForAllPlayers(World world) {

        if (world.getMinecraftServer() == null) {
            return;
        }

        for (EntityPlayerMP player :
            world.getMinecraftServer().getPlayerList().getPlayers()) {

            unlockPlayer(player);
        }
    }

    private static void unlockPlayer(EntityPlayerMP player) {

        if (PixelmonIntegration.unlockMegaEvolution(player)) {
            player.sendMessage(
                new TextComponentString(
                    TextFormatting.LIGHT_PURPLE +
                    "Mega Evolucao desbloqueada! Seu Mega Ring esta pronto."
                )
            );
        } else if (!PixelmonIntegration.isPixelmonLoaded()) {
            player.sendMessage(
                new TextComponentString(
                    TextFormatting.RED +
                    "Pixelmon nao foi detectado. O desbloqueio sera tentado novamente."
                )
            );
        }
    }
}
