package br.com.pixelmononeblock;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;

public class CommandOneBlock extends CommandBase {

    @Override
    public String getName() {
        return "oneblock";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/oneblock";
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
