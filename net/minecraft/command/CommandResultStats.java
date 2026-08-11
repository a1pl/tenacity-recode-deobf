package net.minecraft.command;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class CommandResultStats {
    private static final int NUM_RESULT_TYPES = CommandResultStats.Type.values().length;
    private static final String[] STRING_RESULT_TYPES = new String[NUM_RESULT_TYPES];
    private String[] entitiesID = STRING_RESULT_TYPES;
    private String[] objectives = STRING_RESULT_TYPES;

    public void setCommandStatScore(ICommandSender par0, CommandResultStats.Type par1, int par2) {
        String var4 = this.entitiesID[par1.getTypeID()];
        if (var4 != null) {
            ICommandSender var5 = new ICommandSender() {
                @Override
                public String getName() {
                    return par0.getName();
                }

                @Override
                public IChatComponent getDisplayName() {
                    return par0.getDisplayName();
                }

                @Override
                public void addChatMessage(IChatComponent par0) {
                    par0.addChatMessage(par0);
                }

                @Override
                public boolean canCommandSenderUseCommand(int par0, String par1x) {
                    return true;
                }

                @Override
                public BlockPos getPosition() {
                    return par0.getPosition();
                }

                @Override
                public Vec3 getPositionVector() {
                    return par0.getPositionVector();
                }

                @Override
                public World getEntityWorld() {
                    return par0.getEntityWorld();
                }

                @Override
                public Entity getCommandSenderEntity() {
                    return par0.getCommandSenderEntity();
                }

                @Override
                public boolean sendCommandFeedback() {
                    return par0.sendCommandFeedback();
                }

                @Override
                public void setCommandStat(CommandResultStats.Type par0, int par1x) {
                    par0.setCommandStat(par0, par1x);
                }
            };

            String var6;
            try {
                var6 = CommandBase.getEntityName(var5, var4);
            } catch (EntityNotFoundException var11) {
                return;
            }

            String var7 = this.objectives[par1.getTypeID()];
            if (var7 != null) {
                Scoreboard var8 = par0.getEntityWorld().getScoreboard();
                ScoreObjective var9 = var8.getObjective(var7);
                if (var9 != null && var8.entityHasObjective(var6, var9)) {
                    Score var10 = var8.getValueFromObjective(var6, var9);
                    var10.setScorePoints(par2);
                }
            }
        }
    }

    public void readStatsFromNBT(NBTTagCompound par0) {
        if (par0.hasKey("CommandStats", 10)) {
            NBTTagCompound var2 = par0.getCompoundTag("CommandStats");

            for (CommandResultStats.Type var6 : CommandResultStats.Type.values()) {
                String var7 = var6.getTypeName() + "Name";
                String var8 = var6.getTypeName() + "Objective";
                if (var2.hasKey(var7, 8) && var2.hasKey(var8, 8)) {
                    String var9 = var2.getString(var7);
                    String var10 = var2.getString(var8);
                    setScoreBoardStat(this, var6, var9, var10);
                }
            }
        }
    }

    public void writeStatsToNBT(NBTTagCompound par0) {
        NBTTagCompound var2 = new NBTTagCompound();

        for (CommandResultStats.Type var6 : CommandResultStats.Type.values()) {
            String var7 = this.entitiesID[var6.getTypeID()];
            String var8 = this.objectives[var6.getTypeID()];
            if (var7 != null && var8 != null) {
                var2.setString(var6.getTypeName() + "Name", var7);
                var2.setString(var6.getTypeName() + "Objective", var8);
            }
        }

        if (!var2.hasNoTags()) {
            par0.setTag("CommandStats", var2);
        }
    }

    public static void setScoreBoardStat(
        CommandResultStats par0, CommandResultStats.Type par1, String par2, String par3
    ) {
        if (par2 != null && par2.length() != 0 && par3 != null && par3.length() != 0) {
            if (par0.entitiesID == STRING_RESULT_TYPES || par0.objectives == STRING_RESULT_TYPES) {
                par0.entitiesID = new String[NUM_RESULT_TYPES];
                par0.objectives = new String[NUM_RESULT_TYPES];
            }

            par0.entitiesID[par1.getTypeID()] = par2;
            par0.objectives[par1.getTypeID()] = par3;
        } else {
            removeScoreBoardStat(par0, par1);
        }
    }

    private static void removeScoreBoardStat(CommandResultStats par0, CommandResultStats.Type par1) {
        if (par0.entitiesID != STRING_RESULT_TYPES && par0.objectives != STRING_RESULT_TYPES) {
            par0.entitiesID[par1.getTypeID()] = null;
            par0.objectives[par1.getTypeID()] = null;
            boolean var2 = true;

            for (CommandResultStats.Type var6 : CommandResultStats.Type.values()) {
                if (par0.entitiesID[var6.getTypeID()] != null && par0.objectives[var6.getTypeID()] != null) {
                    var2 = false;
                    break;
                }
            }

            if (var2) {
                par0.entitiesID = STRING_RESULT_TYPES;
                par0.objectives = STRING_RESULT_TYPES;
            }
        }
    }

    public void addAllStats(CommandResultStats par0) {
        for (CommandResultStats.Type var5 : CommandResultStats.Type.values()) {
            setScoreBoardStat(this, var5, par0.entitiesID[var5.getTypeID()], par0.objectives[var5.getTypeID()]);
        }
    }

    public enum Type {
        SUCCESS_COUNT(0, "SuccessCount"),
        AFFECTED_BLOCKS(1, "AffectedBlocks"),
        AFFECTED_ENTITIES(2, "AffectedEntities"),
        AFFECTED_ITEMS(3, "AffectedItems"),
        QUERY_RESULT(4, "QueryResult");

        final int typeID;
        final String typeName;

        Type(int par2, String par3) {
            this.typeID = par2;
            this.typeName = par3;
        }

        public int getTypeID() {
            return this.typeID;
        }

        public String getTypeName() {
            return this.typeName;
        }

        public static String[] getTypeNames() {
            String[] var0 = new String[values().length];
            int var1 = 0;

            for (CommandResultStats.Type var5 : values()) {
                var0[var1++] = var5.getTypeName();
            }

            return var0;
        }

        public static CommandResultStats.Type getTypeByName(String par0) {
            for (CommandResultStats.Type var4 : values()) {
                if (var4.getTypeName().equals(par0)) {
                    return var4;
                }
            }

            return null;
        }
    }
}
