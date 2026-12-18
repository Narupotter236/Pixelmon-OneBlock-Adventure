package br.com.pixelmononeblock;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

public class CommandOneBlock extends CommandBase {

    @Override
    public String getName() {
        return "oneblock";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/oneblock ou /oneblock status";
    }

    @Override
    public void execute(
        net.minecraft.server.MinecraftServer server,
        ICommandSender sender,
        String[] args
    ) throws CommandException {

        if (!(sender instanceof EntityPlayerMP)) {
            throw new CommandException(
                "Este comando precisa ser usado por um jogador."
            );
        }

        EntityPlayerMP player = (EntityPlayerMP) sender;

        if (args.length > 0 && args[0].equalsIgnoreCase("status")) {

            OneBlockData data = OneBlockData.get(player.world);
            int breaks = data.getBreaks();

            int phase;
            String phaseName;
            int next;

            if (breaks < 100) {
                phase = 1;
                phaseName = "Inicial";
                next = 100;
            } else if (breaks < 200) {
                phase = 2;
                phaseName = "Mineracao";
                next = 200;
            } else if (breaks < 300) {
                phase = 3;
                phaseName = "Riquezas";
                next = 300;
            } else {
                phase = 4;
                phaseName = "Pixelmon";
                next = -1;
            }

            player.sendMessage(new TextComponentString(
                TextFormatting.GOLD + "=== PIXELMON ONEBLOCK ==="
            ));

            player.sendMessage(new TextComponentString(
                "Blocos quebrados: " + breaks
            ));

            player.sendMessage(new TextComponentString(
                "Fase atual: " + phase + " - " + phaseName
            ));

            if (next != -1) {
                player.sendMessage(new TextComponentString(
                    "Faltam " + (next - breaks) +
                    " blocos para a proxima fase."
                ));
            } else {
                player.sendMessage(new TextComponentString(
                    TextFormatting.GREEN + "Voce chegou a ultima fase!"
                ));
            }

            return;
        }

        BlockPos pos = player.getPosition().up();

        player.world.setBlockState(
            pos,
            ModBlocks.PIXELMON_CORE.getDefaultState()
        );

        sender.sendMessage(
            new TextComponentString(
                "Seu Pixelmon OneBlock foi criado!"
            )
        );
    }
}
