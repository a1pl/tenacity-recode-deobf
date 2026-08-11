package net.minecraft.command;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class CommandExecuteAt extends CommandBase {
    @Override
    public String getCommandName() {
        return "execute";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.execute.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 5) {
            throw new WrongUsageException("commands.execute.usage");
        }

        final Entity var3 = getEntity(par0, par1[0], Entity.class);
        final double var4 = parseDouble(var3.posX, par1[1], false);
        final double var6 = parseDouble(var3.posY, par1[2], false);
        final double var8 = parseDouble(var3.posZ, par1[3], false);
        final BlockPos var10 = new BlockPos(var4, var6, var8);
        byte var11 = 4;
        if ("detect".equals(par1[4]) && par1.length > 10) {
            World var12 = var3.getEntityWorld();
            double var13 = parseDouble(var4, par1[5], false);
            double var15 = parseDouble(var6, par1[6], false);
            double var17 = parseDouble(var8, par1[7], false);
            Block var19 = getBlockByText(par0, par1[8]);
            int var20 = parseInt(par1[9], -1, 15);
            BlockPos var21 = new BlockPos(var13, var15, var17);
            IBlockState var22 = var12.getBlockState(var21);
            if (var22.getBlock() != var19 || var20 >= 0 && var22.getBlock().getMetaFromState(var22) != var20) {
                throw new CommandException("commands.execute.failed", "detect", var3.getName());
            }

            var11 = 10;
        }

        String var24 = buildString(par1, var11);
        ICommandSender var25 = new ICommandSender() {
            @Override
            public String getName() {
                return var3.getName();
            }

            @Override
            public IChatComponent getDisplayName() {
                return var3.getDisplayName();
            }

            @Override
            public void addChatMessage(IChatComponent par0) {
                par0.addChatMessage(par0);
            }

            @Override
            public boolean canCommandSenderUseCommand(int par0, String par1x) {
                return par0.canCommandSenderUseCommand(par0, par1x);
            }

            @Override
            public BlockPos getPosition() {
                return var10;
            }

            @Override
            public Vec3 getPositionVector() {
                return new Vec3(var4, var6, var8);
            }

            @Override
            public World getEntityWorld() {
                return var3.worldObj;
            }

            @Override
            public Entity getCommandSenderEntity() {
                return var3;
            }

            @Override
            public boolean sendCommandFeedback() {
                MinecraftServer var1 = MinecraftServer.getServer();
                return var1 == null || var1.worldServers[0].getGameRules().getBoolean("commandBlockOutput");
            }

            @Override
            public void setCommandStat(CommandResultStats.Type par0, int par1x) {
                var3.setCommandStat(par0, par1x);
            }
        };
        ICommandManager var14 = MinecraftServer.getServer().getCommandManager();

        try {
            int var26 = var14.executeCommand(var25, var24);
            if (var26 < 1) {
                throw new CommandException("commands.execute.allInvocationsFailed", var24);
            }
        } catch (Throwable var23) {
            throw new CommandException("commands.execute.failed", var24, var3.getName());
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : (
                par1.length > 1 && par1.length <= 4
                    ? func_175771_a(par1, 1, par2)
                    : (
                        par1.length > 5 && par1.length <= 8 && "detect".equals(par1[4])
                            ? func_175771_a(par1, 5, par2)
                            : (
                                par1.length == 9 && "detect".equals(par1[4])
                                    ? getListOfStringsMatchingLastWord(par1, Block.blockRegistry.getKeys())
                                    : null
                            )
                    )
            );
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
