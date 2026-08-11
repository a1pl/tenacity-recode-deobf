package net.minecraft.command;

import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandDebug extends CommandBase {
    private static final Logger logger = LogManager.getLogger();
    private long profileStartTime;
    private int profileStartTick;

    @Override
    public String getCommandName() {
        return "debug";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.debug.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.debug.usage");
        }

        if (par1[0].equals("start")) {
            if (par1.length != 1) {
                throw new WrongUsageException("commands.debug.usage");
            }

            notifyOperators(par0, this, "commands.debug.start");
            MinecraftServer.getServer().enableProfiling();
            this.profileStartTime = MinecraftServer.getCurrentTimeMillis();
            this.profileStartTick = MinecraftServer.getServer().getTickCounter();
        } else {
            if (!par1[0].equals("stop")) {
                throw new WrongUsageException("commands.debug.usage");
            }

            if (par1.length != 1) {
                throw new WrongUsageException("commands.debug.usage");
            }

            if (!MinecraftServer.getServer().theProfiler.profilingEnabled) {
                throw new CommandException("commands.debug.notStarted");
            }

            long var3 = MinecraftServer.getCurrentTimeMillis();
            int var5 = MinecraftServer.getServer().getTickCounter();
            long var6 = var3 - this.profileStartTime;
            int var8 = var5 - this.profileStartTick;
            this.saveProfileResults(var6, var8);
            MinecraftServer.getServer().theProfiler.profilingEnabled = false;
            notifyOperators(par0, this, "commands.debug.stop", (float)var6 / 1000.0F, var8);
        }
    }

    private void saveProfileResults(long par0, int par1) {
        File var4 = new File(
            MinecraftServer.getServer().getFile("debug"),
            "profile-results-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".txt"
        );
        var4.getParentFile().mkdirs();

        try {
            FileWriter var5 = new FileWriter(var4);
            var5.write(this.getProfileResults(par0, par1));
            var5.close();
        } catch (Throwable var6) {
            logger.error("Could not save profiler results to " + var4, var6);
        }
    }

    private String getProfileResults(long par0, int par1) {
        StringBuilder var4 = new StringBuilder();
        var4.append("---- Minecraft Profiler Results ----\n");
        var4.append("// ");
        var4.append(getWittyComment());
        var4.append("\n\n");
        var4.append("Time span: ").append(par0).append(" ms\n");
        var4.append("Tick span: ").append(par1).append(" ticks\n");
        var4.append("// This is approximately ")
            .append(String.format("%.2f", par1 / ((float)par0 / 1000.0F)))
            .append(" ticks per second. It should be ")
            .append(20)
            .append(" ticks per second\n\n");
        var4.append("--- BEGIN PROFILE DUMP ---\n\n");
        this.func_147202_a(0, "root", var4);
        var4.append("--- END PROFILE DUMP ---\n\n");
        return var4.toString();
    }

    private void func_147202_a(int par0, String par1, StringBuilder par2) {
        List var4 = MinecraftServer.getServer().theProfiler.getProfilingData(par1);
        if (var4 != null && var4.size() >= 3) {
            for (int var5 = 1; var5 < var4.size(); var5++) {
                Profiler.Result var6 = (Profiler.Result)var4.get(var5);
                par2.append(String.format("[%02d] ", par0));

                for (int var7 = 0; var7 < par0; var7++) {
                    par2.append(" ");
                }

                par2.append(var6.field_76331_c)
                    .append(" - ")
                    .append(String.format("%.2f", var6.field_76332_a))
                    .append("%/")
                    .append(String.format("%.2f", var6.field_76330_b))
                    .append("%\n");
                if (!var6.field_76331_c.equals("unspecified")) {
                    try {
                        this.func_147202_a(par0 + 1, par1 + "." + var6.field_76331_c, par2);
                    } catch (Exception var8) {
                        par2.append("[[ EXCEPTION ").append(var8).append(" ]]");
                    }
                }
            }
        }
    }

    private static String getWittyComment() {
        String[] var0 = new String[]{
            "Shiny numbers!",
            "Am I not running fast enough? :(",
            "I'm working as hard as I can!",
            "Will I ever be good enough for you? :(",
            "Speedy. Zoooooom!",
            "Hello world",
            "40% better than a crash report.",
            "Now with extra numbers",
            "Now with less numbers",
            "Now with the same numbers",
            "You should add flames to things, it makes them go faster!",
            "Do you feel the need for... optimization?",
            "*cracks redstone whip*",
            "Maybe if you treated it better then it'll have more motivation to work faster! Poor server."
        };

        try {
            return var0[(int)(System.nanoTime() % var0.length)];
        } catch (Throwable var2) {
            return "Witty comment unavailable :(";
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1 ? getListOfStringsMatchingLastWord(par1, "start", "stop") : null;
    }
}
