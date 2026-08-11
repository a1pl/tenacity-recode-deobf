package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MathHelper;
import net.minecraft.world.border.WorldBorder;

public class CommandWorldBorder extends CommandBase {
    @Override
    public String getCommandName() {
        return "worldborder";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.worldborder.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.worldborder.usage");
        }

        WorldBorder var3 = this.getWorldBorder();
        if (par1[0].equals("set")) {
            if (par1.length != 2 && par1.length != 3) {
                throw new WrongUsageException("commands.worldborder.set.usage");
            }

            double var4 = var3.getTargetSize();
            double var6 = parseDouble(par1[1], 1.0, 6.0E7);
            long var8 = par1.length > 2 ? parseLong(par1[2], 0L, 9223372036854775L) * 1000L : 0L;
            if (var8 > 0L) {
                var3.setTransition(var4, var6, var8);
                if (var4 > var6) {
                    notifyOperators(
                        par0,
                        this,
                        "commands.worldborder.setSlowly.shrink.success",
                        String.format("%.1f", var6),
                        String.format("%.1f", var4),
                        Long.toString(var8 / 1000L)
                    );
                } else {
                    notifyOperators(
                        par0,
                        this,
                        "commands.worldborder.setSlowly.grow.success",
                        String.format("%.1f", var6),
                        String.format("%.1f", var4),
                        Long.toString(var8 / 1000L)
                    );
                }
            } else {
                var3.setTransition(var6);
                notifyOperators(
                    par0,
                    this,
                    "commands.worldborder.set.success",
                    String.format("%.1f", var6),
                    String.format("%.1f", var4)
                );
            }
        } else if (par1[0].equals("add")) {
            if (par1.length != 2 && par1.length != 3) {
                throw new WrongUsageException("commands.worldborder.add.usage");
            }

            double var10 = var3.getDiameter();
            double var18 = var10 + parseDouble(par1[1], -var10, 6.0E7 - var10);
            long var21 = var3.getTimeUntilTarget()
                + (par1.length > 2 ? parseLong(par1[2], 0L, 9223372036854775L) * 1000L : 0L);
            if (var21 > 0L) {
                var3.setTransition(var10, var18, var21);
                if (var10 > var18) {
                    notifyOperators(
                        par0,
                        this,
                        "commands.worldborder.setSlowly.shrink.success",
                        String.format("%.1f", var18),
                        String.format("%.1f", var10),
                        Long.toString(var21 / 1000L)
                    );
                } else {
                    notifyOperators(
                        par0,
                        this,
                        "commands.worldborder.setSlowly.grow.success",
                        String.format("%.1f", var18),
                        String.format("%.1f", var10),
                        Long.toString(var21 / 1000L)
                    );
                }
            } else {
                var3.setTransition(var18);
                notifyOperators(
                    par0,
                    this,
                    "commands.worldborder.set.success",
                    String.format("%.1f", var18),
                    String.format("%.1f", var10)
                );
            }
        } else if (par1[0].equals("center")) {
            if (par1.length != 3) {
                throw new WrongUsageException("commands.worldborder.center.usage");
            }

            BlockPos var11 = par0.getPosition();
            double var5 = parseDouble(var11.getX() + 0.5, par1[1], true);
            double var7 = parseDouble(var11.getZ() + 0.5, par1[2], true);
            var3.setCenter(var5, var7);
            notifyOperators(par0, this, "commands.worldborder.center.success", var5, var7);
        } else if (par1[0].equals("damage")) {
            if (par1.length < 2) {
                throw new WrongUsageException("commands.worldborder.damage.usage");
            }

            if (par1[1].equals("buffer")) {
                if (par1.length != 3) {
                    throw new WrongUsageException("commands.worldborder.damage.buffer.usage");
                }

                double var12 = parseDouble(par1[2], 0.0);
                double var19 = var3.getDamageBuffer();
                var3.setDamageBuffer(var12);
                notifyOperators(
                    par0,
                    this,
                    "commands.worldborder.damage.buffer.success",
                    String.format("%.1f", var12),
                    String.format("%.1f", var19)
                );
            } else if (par1[1].equals("amount")) {
                if (par1.length != 3) {
                    throw new WrongUsageException("commands.worldborder.damage.amount.usage");
                }

                double var13 = parseDouble(par1[2], 0.0);
                double var20 = var3.getDamageAmount();
                var3.setDamageAmount(var13);
                notifyOperators(
                    par0,
                    this,
                    "commands.worldborder.damage.amount.success",
                    String.format("%.2f", var13),
                    String.format("%.2f", var20)
                );
            }
        } else if (par1[0].equals("warning")) {
            if (par1.length < 2) {
                throw new WrongUsageException("commands.worldborder.warning.usage");
            }

            int var14 = parseInt(par1[2], 0);
            if (par1[1].equals("time")) {
                if (par1.length != 3) {
                    throw new WrongUsageException("commands.worldborder.warning.time.usage");
                }

                int var16 = var3.getWarningTime();
                var3.setWarningTime(var14);
                notifyOperators(par0, this, "commands.worldborder.warning.time.success", var14, var16);
            } else if (par1[1].equals("distance")) {
                if (par1.length != 3) {
                    throw new WrongUsageException("commands.worldborder.warning.distance.usage");
                }

                int var17 = var3.getWarningDistance();
                var3.setWarningDistance(var14);
                notifyOperators(par0, this, "commands.worldborder.warning.distance.success", var14, var17);
            }
        } else {
            if (!par1[0].equals("get")) {
                throw new WrongUsageException("commands.worldborder.usage");
            }

            double var15 = var3.getDiameter();
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, MathHelper.floor_double(var15 + 0.5));
            par0.addChatMessage(
                new ChatComponentTranslation("commands.worldborder.get.success", String.format("%.0f", var15))
            );
        }
    }

    protected WorldBorder getWorldBorder() {
        return MinecraftServer.getServer().worldServers[0].getWorldBorder();
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, "set", "center", "damage", "warning", "add", "get")
            : (
                par1.length == 2 && par1[0].equals("damage")
                    ? getListOfStringsMatchingLastWord(par1, "buffer", "amount")
                    : (
                        par1.length >= 2 && par1.length <= 3 && par1[0].equals("center")
                            ? func_181043_b(par1, 1, par2)
                            : (
                                par1.length == 2 && par1[0].equals("warning")
                                    ? getListOfStringsMatchingLastWord(par1, "time", "distance")
                                    : null
                            )
                    )
            );
    }
}
