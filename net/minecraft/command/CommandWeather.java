package net.minecraft.command;

import java.util.List;
import java.util.Random;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.WorldInfo;

public class CommandWeather extends CommandBase {
    @Override
    public String getCommandName() {
        return "weather";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.weather.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length >= 1 && par1.length <= 2) {
            int var3 = (300 + new Random().nextInt(600)) * 20;
            if (par1.length >= 2) {
                var3 = parseInt(par1[1], 1, 1000000) * 20;
            }

            WorldServer var4 = MinecraftServer.getServer().worldServers[0];
            WorldInfo var5 = var4.getWorldInfo();
            if ("clear".equalsIgnoreCase(par1[0])) {
                var5.setCleanWeatherTime(var3);
                var5.setRainTime(0);
                var5.setThunderTime(0);
                var5.setRaining(false);
                var5.setThundering(false);
                notifyOperators(par0, this, "commands.weather.clear");
            } else if ("rain".equalsIgnoreCase(par1[0])) {
                var5.setCleanWeatherTime(0);
                var5.setRainTime(var3);
                var5.setThunderTime(var3);
                var5.setRaining(true);
                var5.setThundering(false);
                notifyOperators(par0, this, "commands.weather.rain");
            } else {
                if (!"thunder".equalsIgnoreCase(par1[0])) {
                    throw new WrongUsageException("commands.weather.usage");
                }

                var5.setCleanWeatherTime(0);
                var5.setRainTime(var3);
                var5.setThunderTime(var3);
                var5.setRaining(true);
                var5.setThundering(true);
                notifyOperators(par0, this, "commands.weather.thunder");
            }
        } else {
            throw new WrongUsageException("commands.weather.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1 ? getListOfStringsMatchingLastWord(par1, "clear", "rain", "thunder") : null;
    }
}
