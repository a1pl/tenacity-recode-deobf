package net.minecraft.command.server;

import io.netty.buffer.ByteBuf;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;

public abstract class CommandBlockLogic implements ICommandSender {
    private static final SimpleDateFormat timestampFormat = new SimpleDateFormat("HH:mm:ss");
    private int successCount;
    private boolean trackOutput = true;
    private IChatComponent lastOutput = null;
    private String commandStored = "";
    private String customName = "@";
    private final CommandResultStats resultStats = new CommandResultStats();

    public int getSuccessCount() {
        return this.successCount;
    }

    public IChatComponent getLastOutput() {
        return this.lastOutput;
    }

    public void writeDataToNBT(NBTTagCompound par0) {
        par0.setString("Command", this.commandStored);
        par0.setInteger("SuccessCount", this.successCount);
        par0.setString("CustomName", this.customName);
        par0.setBoolean("TrackOutput", this.trackOutput);
        if (this.lastOutput != null && this.trackOutput) {
            par0.setString("LastOutput", IChatComponent.Serializer.componentToJson(this.lastOutput));
        }

        this.resultStats.writeStatsToNBT(par0);
    }

    public void readDataFromNBT(NBTTagCompound par0) {
        this.commandStored = par0.getString("Command");
        this.successCount = par0.getInteger("SuccessCount");
        if (par0.hasKey("CustomName", 8)) {
            this.customName = par0.getString("CustomName");
        }

        if (par0.hasKey("TrackOutput", 1)) {
            this.trackOutput = par0.getBoolean("TrackOutput");
        }

        if (par0.hasKey("LastOutput", 8) && this.trackOutput) {
            this.lastOutput = IChatComponent.Serializer.jsonToComponent(par0.getString("LastOutput"));
        }

        this.resultStats.readStatsFromNBT(par0);
    }

    @Override
    public boolean canCommandSenderUseCommand(int par0, String par1) {
        return par0 <= 2;
    }

    public void setCommand(String par0) {
        this.commandStored = par0;
        this.successCount = 0;
    }

    public String getCommand() {
        return this.commandStored;
    }

    public void trigger(World par0) {
        if (par0.isRemote) {
            this.successCount = 0;
        }

        MinecraftServer var2 = MinecraftServer.getServer();
        if (var2 != null && var2.isAnvilFileSet() && var2.isCommandBlockEnabled()) {
            ICommandManager var3 = var2.getCommandManager();

            try {
                this.lastOutput = null;
                this.successCount = var3.executeCommand(this, this.commandStored);
            } catch (Throwable var7) {
                CrashReport var5 = CrashReport.makeCrashReport(var7, "Executing command block");
                CrashReportCategory var6 = var5.makeCategory("Command to be executed");
                var6.addCrashSectionCallable("Command", this::getCommand);
                var6.addCrashSectionCallable("Name", this::getName);
                throw new ReportedException(var5);
            }
        } else {
            this.successCount = 0;
        }
    }

    @Override
    public String getName() {
        return this.customName;
    }

    @Override
    public IChatComponent getDisplayName() {
        return new ChatComponentText(this.getName());
    }

    public void setName(String par0) {
        this.customName = par0;
    }

    @Override
    public void addChatMessage(IChatComponent par0) {
        if (this.trackOutput && this.getEntityWorld() != null && !this.getEntityWorld().isRemote) {
            this.lastOutput = new ChatComponentText("[" + timestampFormat.format(new Date()) + "] ")
                .appendSibling(par0);
            this.updateCommand();
        }
    }

    @Override
    public boolean sendCommandFeedback() {
        MinecraftServer var1 = MinecraftServer.getServer();
        return var1 == null
            || !var1.isAnvilFileSet()
            || var1.worldServers[0].getGameRules().getBoolean("commandBlockOutput");
    }

    @Override
    public void setCommandStat(CommandResultStats.Type par0, int par1) {
        this.resultStats.setCommandStatScore(this, par0, par1);
    }

    public abstract void updateCommand();

    public abstract int func_145751_f();

    public abstract void func_145757_a(ByteBuf par0);

    public void setLastOutput(IChatComponent par0) {
        this.lastOutput = par0;
    }

    public void setTrackOutput(boolean par0) {
        this.trackOutput = par0;
    }

    public boolean shouldTrackOutput() {
        return this.trackOutput;
    }

    public boolean tryOpenEditCommandBlock(EntityPlayer par0) {
        if (!par0.capabilities.isCreativeMode) {
            return false;
        }

        if (par0.getEntityWorld().isRemote) {
            par0.openEditCommandBlock(this);
        }

        return true;
    }

    public CommandResultStats getCommandResultStats() {
        return this.resultStats;
    }
}
