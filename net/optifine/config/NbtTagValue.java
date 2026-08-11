package net.optifine.config;

import java.util.Arrays;
import java.util.regex.Pattern;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.src.Config;
import net.optifine.util.StrUtils;
import org.apache.commons.lang3.StringEscapeUtils;

public class NbtTagValue {
    private String[] parents = null;
    private String name = null;
    private boolean negative = false;
    private int type = 0;
    private String value = null;
    private int valueFormat = 0;
    private static final int TYPE_TEXT = 0;
    private static final int TYPE_PATTERN = 1;
    private static final int TYPE_IPATTERN = 2;
    private static final int TYPE_REGEX = 3;
    private static final int TYPE_IREGEX = 4;
    private static final String PREFIX_PATTERN = "pattern:";
    private static final String PREFIX_IPATTERN = "ipattern:";
    private static final String PREFIX_REGEX = "regex:";
    private static final String PREFIX_IREGEX = "iregex:";
    private static final int FORMAT_DEFAULT = 0;
    private static final int FORMAT_HEX_COLOR = 1;
    private static final String PREFIX_HEX_COLOR = "#";
    private static final Pattern PATTERN_HEX_COLOR = Pattern.compile("^#[0-9a-f]{6}+$");

    public NbtTagValue(String par0, String par1) {
        String[] var3 = Config.tokenize(par0, ".");
        this.parents = Arrays.copyOfRange(var3, 0, var3.length - 1);
        this.name = var3[var3.length - 1];
        if (par1.startsWith("!")) {
            this.negative = true;
            par1 = par1.substring(1);
        }

        if (par1.startsWith("pattern:")) {
            this.type = 1;
            par1 = par1.substring("pattern:".length());
        } else if (par1.startsWith("ipattern:")) {
            this.type = 2;
            par1 = par1.substring("ipattern:".length()).toLowerCase();
        } else if (par1.startsWith("regex:")) {
            this.type = 3;
            par1 = par1.substring("regex:".length());
        } else if (par1.startsWith("iregex:")) {
            this.type = 4;
            par1 = par1.substring("iregex:".length()).toLowerCase();
        } else {
            this.type = 0;
        }

        par1 = StringEscapeUtils.unescapeJava(par1);
        if (this.type == 0 && PATTERN_HEX_COLOR.matcher(par1).matches()) {
            this.valueFormat = 1;
        }

        this.value = par1;
    }

    public boolean matches(NBTTagCompound par0) {
        return this.negative ? !this.matchesCompound(par0) : this.matchesCompound(par0);
    }

    public boolean matchesCompound(NBTTagCompound par0) {
        if (par0 == null) {
            return false;
        }

        NBTBase var2 = par0;

        for (int var3 = 0; var3 < this.parents.length; var3++) {
            String var4 = this.parents[var3];
            var2 = getChildTag(var2, var4);
            if (var2 == null) {
                return false;
            }
        }

        if (this.name.equals("*")) {
            return this.matchesAnyChild(var2);
        }

        var2 = getChildTag(var2, this.name);
        return var2 == null ? false : this.matchesBase(var2);
    }

    private boolean matchesAnyChild(NBTBase par0) {
        if (par0 instanceof NBTTagCompound) {
            NBTTagCompound var2 = (NBTTagCompound)par0;

            for (String var4 : var2.getKeySet()) {
                NBTBase var5 = var2.getTag(var4);
                if (this.matchesBase(var5)) {
                    return true;
                }
            }
        }

        if (par0 instanceof NBTTagList) {
            NBTTagList var6 = (NBTTagList)par0;
            int var7 = var6.tagCount();

            for (int var8 = 0; var8 < var7; var8++) {
                NBTBase var9 = var6.get(var8);
                if (this.matchesBase(var9)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static NBTBase getChildTag(NBTBase par0, String par1) {
        if (par0 instanceof NBTTagCompound) {
            NBTTagCompound var4 = (NBTTagCompound)par0;
            return var4.getTag(par1);
        }

        if (par0 instanceof NBTTagList) {
            NBTTagList var2 = (NBTTagList)par0;
            if (par1.equals("count")) {
                return new NBTTagInt(var2.tagCount());
            }

            int var3 = Config.parseInt(par1, -1);
            return var3 >= 0 && var3 < var2.tagCount() ? var2.get(var3) : null;
        } else {
            return null;
        }
    }

    public boolean matchesBase(NBTBase par0) {
        if (par0 == null) {
            return false;
        }

        String var2 = getNbtString(par0, this.valueFormat);
        return this.matchesValue(var2);
    }

    public boolean matchesValue(String par0) {
        if (par0 == null) {
            return false;
        }

        switch (this.type) {
            case 0:
                return par0.equals(this.value);
            case 1:
                return this.matchesPattern(par0, this.value);
            case 2:
                return this.matchesPattern(par0.toLowerCase(), this.value);
            case 3:
                return this.matchesRegex(par0, this.value);
            case 4:
                return this.matchesRegex(par0.toLowerCase(), this.value);
            default:
                throw new IllegalArgumentException("Unknown NbtTagValue type: " + this.type);
        }
    }

    private boolean matchesPattern(String par0, String par1) {
        return StrUtils.equalsMask(par0, par1, '*', '?');
    }

    private boolean matchesRegex(String par0, String par1) {
        return par0.matches(par1);
    }

    private static String getNbtString(NBTBase par0, int par1) {
        if (par0 == null) {
            return null;
        } else if (par0 instanceof NBTTagString) {
            NBTTagString var8 = (NBTTagString)par0;
            return var8.getString();
        } else if (par0 instanceof NBTTagInt) {
            NBTTagInt var7 = (NBTTagInt)par0;
            return par1 == 1
                ? "#" + StrUtils.fillLeft(Integer.toHexString(var7.getInt()), 6, '0')
                : Integer.toString(var7.getInt());
        } else if (par0 instanceof NBTTagByte) {
            NBTTagByte var6 = (NBTTagByte)par0;
            return Byte.toString(var6.getByte());
        } else if (par0 instanceof NBTTagShort) {
            NBTTagShort var5 = (NBTTagShort)par0;
            return Short.toString(var5.getShort());
        } else if (par0 instanceof NBTTagLong) {
            NBTTagLong var4 = (NBTTagLong)par0;
            return Long.toString(var4.getLong());
        } else if (par0 instanceof NBTTagFloat) {
            NBTTagFloat var3 = (NBTTagFloat)par0;
            return Float.toString(var3.getFloat());
        } else if (par0 instanceof NBTTagDouble) {
            NBTTagDouble var2 = (NBTTagDouble)par0;
            return Double.toString(var2.getDouble());
        } else {
            return par0.toString();
        }
    }

    @Override
    public String toString() {
        StringBuffer var1 = new StringBuffer();

        for (int var2 = 0; var2 < this.parents.length; var2++) {
            String var3 = this.parents[var2];
            if (var2 > 0) {
                var1.append(".");
            }

            var1.append(var3);
        }

        if (var1.length() > 0) {
            var1.append(".");
        }

        var1.append(this.name);
        var1.append(" = ");
        var1.append(this.value);
        return var1.toString();
    }
}
