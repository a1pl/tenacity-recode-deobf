package net.minecraft.world;

import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import net.minecraft.nbt.NBTTagCompound;

public class GameRules {
    private final TreeMap<String, GameRules.Value> theGameRules = new TreeMap<>();

    public GameRules() {
        this.addGameRule("doFireTick", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("mobGriefing", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("keepInventory", "false", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("doMobSpawning", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("doMobLoot", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("doTileDrops", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("doEntityDrops", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("commandBlockOutput", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("naturalRegeneration", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("doDaylightCycle", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("logAdminCommands", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("showDeathMessages", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("randomTickSpeed", "3", GameRules.ValueType.NUMERICAL_VALUE);
        this.addGameRule("sendCommandFeedback", "true", GameRules.ValueType.BOOLEAN_VALUE);
        this.addGameRule("reducedDebugInfo", "false", GameRules.ValueType.BOOLEAN_VALUE);
    }

    public void addGameRule(String par0, String par1, GameRules.ValueType par2) {
        this.theGameRules.put(par0, new GameRules.Value(par1, par2));
    }

    public void setOrCreateGameRule(String par0, String par1) {
        GameRules.Value var3 = this.theGameRules.get(par0);
        if (var3 != null) {
            var3.setValue(par1);
        } else {
            this.addGameRule(par0, par1, GameRules.ValueType.ANY_VALUE);
        }
    }

    public String getString(String par0) {
        GameRules.Value var2 = this.theGameRules.get(par0);
        return var2 != null ? var2.getString() : "";
    }

    public boolean getBoolean(String par0) {
        GameRules.Value var2 = this.theGameRules.get(par0);
        return var2 != null && var2.getBoolean();
    }

    public int getInt(String par0) {
        GameRules.Value var2 = this.theGameRules.get(par0);
        return var2 != null ? var2.getInt() : 0;
    }

    public NBTTagCompound writeToNBT() {
        NBTTagCompound var1 = new NBTTagCompound();

        for (String var3 : this.theGameRules.keySet()) {
            GameRules.Value var4 = this.theGameRules.get(var3);
            var1.setString(var3, var4.getString());
        }

        return var1;
    }

    public void readFromNBT(NBTTagCompound par0) {
        for (String var3 : par0.getKeySet()) {
            String var4 = par0.getString(var3);
            this.setOrCreateGameRule(var3, var4);
        }
    }

    public String[] getRules() {
        Set var1 = this.theGameRules.keySet();
        return var1.toArray(new String[var1.size()]);
    }

    public boolean hasRule(String par0) {
        return this.theGameRules.containsKey(par0);
    }

    public boolean areSameType(String par0, GameRules.ValueType par1) {
        GameRules.Value var3 = this.theGameRules.get(par0);
        return var3 != null && (var3.getType() == par1 || par1 == GameRules.ValueType.ANY_VALUE);
    }

    static class Value {
        private String valueString;
        private boolean valueBoolean;
        private int valueInteger;
        private double valueDouble;
        private final GameRules.ValueType type;

        public Value(String par0, GameRules.ValueType par1) {
            this.type = par1;
            this.setValue(par0);
        }

        public void setValue(String par0) {
            if (!Objects.equals(this.valueString, par0)) {
                this.valueString = par0;
                if (par0 != null) {
                    if (par0.equals("false")) {
                        this.valueBoolean = false;
                        return;
                    }

                    if (par0.equals("true")) {
                        this.valueBoolean = true;
                        return;
                    }
                }

                this.valueBoolean = Boolean.parseBoolean(par0);
                this.valueInteger = this.valueBoolean ? 1 : 0;

                try {
                    this.valueInteger = Integer.parseInt(par0);
                } catch (NumberFormatException var4) {
                }

                try {
                    this.valueDouble = Double.parseDouble(par0);
                } catch (NumberFormatException var3) {
                }
            }
        }

        public String getString() {
            return this.valueString;
        }

        public boolean getBoolean() {
            return this.valueBoolean;
        }

        public int getInt() {
            return this.valueInteger;
        }

        public GameRules.ValueType getType() {
            return this.type;
        }
    }

    public enum ValueType {
        ANY_VALUE,
        BOOLEAN_VALUE,
        NUMERICAL_VALUE;
    }
}
