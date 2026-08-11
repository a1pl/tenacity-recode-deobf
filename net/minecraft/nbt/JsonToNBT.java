package net.minecraft.nbt;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.Stack;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class JsonToNBT {
    private static final Logger logger = LogManager.getLogger();
    private static final Pattern field_179273_b = Pattern.compile("\\[[-+\\d|,\\s]+\\]");

    public static NBTTagCompound getTagFromJson(String par0) throws NBTException {
        par0 = par0.trim();
        if (!par0.startsWith("{")) {
            throw new NBTException("Invalid tag encountered, expected '{' as first char.");
        } else if (func_150310_b(par0) != 1) {
            throw new NBTException("Encountered multiple top tags, only one expected");
        } else {
            return (NBTTagCompound)func_150316_a("tag", par0).parse();
        }
    }

    static int func_150310_b(String par0) throws NBTException {
        int var1 = 0;
        boolean var2 = false;
        Stack var3 = new Stack();

        for (int var4 = 0; var4 < par0.length(); var4++) {
            char var5 = par0.charAt(var4);
            if (var5 == '"') {
                if (func_179271_b(par0, var4)) {
                    if (!var2) {
                        throw new NBTException("Illegal use of \\\": " + par0);
                    }
                } else {
                    var2 = !var2;
                }
            } else if (!var2) {
                if (var5 != '{' && var5 != '[') {
                    if (var5 == '}' && (var3.isEmpty() || (Character)var3.pop() != '{')) {
                        throw new NBTException("Unbalanced curly brackets {}: " + par0);
                    }

                    if (var5 == ']' && (var3.isEmpty() || (Character)var3.pop() != '[')) {
                        throw new NBTException("Unbalanced square brackets []: " + par0);
                    }
                } else {
                    if (var3.isEmpty()) {
                        var1++;
                    }

                    var3.push(var5);
                }
            }
        }

        if (var2) {
            throw new NBTException("Unbalanced quotation: " + par0);
        }

        if (!var3.isEmpty()) {
            throw new NBTException("Unbalanced brackets: " + par0);
        }

        if (var1 == 0 && !par0.isEmpty()) {
            var1 = 1;
        }

        return var1;
    }

    static JsonToNBT.Any func_179272_a(String... par0) throws NBTException {
        return func_150316_a(par0[0], par0[1]);
    }

    static JsonToNBT.Any func_150316_a(String par0, String par1) throws NBTException {
        par1 = par1.trim();
        if (par1.startsWith("{")) {
            par1 = par1.substring(1, par1.length() - 1);
            JsonToNBT.Compound var8 = new JsonToNBT.Compound(par0);

            while (par1.length() > 0) {
                String var9 = func_150314_a(par1, true);
                if (var9.length() > 0) {
                    boolean var11 = false;
                    var8.field_150491_b.add(func_179270_a(var9, var11));
                }

                if (par1.length() < var9.length() + 1) {
                    break;
                }

                char var12 = par1.charAt(var9.length());
                if (var12 != ',' && var12 != '{' && var12 != '}' && var12 != '[' && var12 != ']') {
                    throw new NBTException("Unexpected token '" + var12 + "' at: " + par1.substring(var9.length()));
                }

                par1 = par1.substring(var9.length() + 1);
            }

            return var8;
        } else if (par1.startsWith("[") && !field_179273_b.matcher(par1).matches()) {
            par1 = par1.substring(1, par1.length() - 1);
            JsonToNBT.List var2 = new JsonToNBT.List(par0);

            while (par1.length() > 0) {
                String var3 = func_150314_a(par1, false);
                if (var3.length() > 0) {
                    boolean var4 = true;
                    var2.field_150492_b.add(func_179270_a(var3, var4));
                }

                if (par1.length() < var3.length() + 1) {
                    break;
                }

                char var10 = par1.charAt(var3.length());
                if (var10 != ',' && var10 != '{' && var10 != '}' && var10 != '[' && var10 != ']') {
                    throw new NBTException("Unexpected token '" + var10 + "' at: " + par1.substring(var3.length()));
                }

                par1 = par1.substring(var3.length() + 1);
            }

            return var2;
        } else {
            return new JsonToNBT.Primitive(par0, par1);
        }
    }

    private static JsonToNBT.Any func_179270_a(String par0, boolean par1) throws NBTException {
        String var2 = func_150313_b(par0, par1);
        String var3 = func_150311_c(par0, par1);
        return func_179272_a(var2, var3);
    }

    private static String func_150314_a(String par0, boolean par1) throws NBTException {
        int var2 = func_150312_a(par0, ':');
        int var3 = func_150312_a(par0, ',');
        if (par1) {
            if (var2 == -1) {
                throw new NBTException("Unable to locate name/value separator for string: " + par0);
            }

            if (var3 != -1 && var3 < var2) {
                throw new NBTException("Name error at: " + par0);
            }
        } else if (var2 == -1 || var2 > var3) {
            var2 = -1;
        }

        return func_179269_a(par0, var2);
    }

    private static String func_179269_a(String par0, int par1) throws NBTException {
        Stack var2 = new Stack();
        int var3 = par1 + 1;
        boolean var4 = false;
        boolean var5 = false;
        boolean var6 = false;
        int var7 = 0;

        while (var3 < par0.length()) {
            char var8 = par0.charAt(var3);
            if (var8 == '"') {
                if (func_179271_b(par0, var3)) {
                    if (!var4) {
                        throw new NBTException("Illegal use of \\\": " + par0);
                    }
                } else {
                    var4 = !var4;
                    if (var4 && !var6) {
                        var5 = true;
                    }

                    if (!var4) {
                        var7 = var3;
                    }
                }
            } else if (!var4) {
                if (var8 != '{' && var8 != '[') {
                    if (var8 == '}' && (var2.isEmpty() || (Character)var2.pop() != '{')) {
                        throw new NBTException("Unbalanced curly brackets {}: " + par0);
                    }

                    if (var8 == ']' && (var2.isEmpty() || (Character)var2.pop() != '[')) {
                        throw new NBTException("Unbalanced square brackets []: " + par0);
                    }

                    if (var8 == ',' && var2.isEmpty()) {
                        return par0.substring(0, var3);
                    }
                } else {
                    var2.push(var8);
                }
            }

            if (!Character.isWhitespace(var8)) {
                if (!var4 && var5 && var7 != var3) {
                    return par0.substring(0, var7 + 1);
                }

                var6 = true;
            }

            var3++;
        }

        return par0.substring(0, var3);
    }

    private static String func_150313_b(String par0, boolean par1) throws NBTException {
        if (par1) {
            par0 = par0.trim();
            if (par0.startsWith("{") || par0.startsWith("[")) {
                return "";
            }
        }

        int var2 = func_150312_a(par0, ':');
        if (var2 != -1) {
            return par0.substring(0, var2).trim();
        } else if (par1) {
            return "";
        } else {
            throw new NBTException("Unable to locate name/value separator for string: " + par0);
        }
    }

    private static String func_150311_c(String par0, boolean par1) throws NBTException {
        if (par1) {
            par0 = par0.trim();
            if (par0.startsWith("{") || par0.startsWith("[")) {
                return par0;
            }
        }

        int var2 = func_150312_a(par0, ':');
        if (var2 != -1) {
            return par0.substring(var2 + 1).trim();
        } else if (par1) {
            return par0;
        } else {
            throw new NBTException("Unable to locate name/value separator for string: " + par0);
        }
    }

    private static int func_150312_a(String par0, char par1) {
        int var2 = 0;
        boolean var3 = true;

        while (var2 < par0.length()) {
            char var4 = par0.charAt(var2);
            if (var4 == '"') {
                if (!func_179271_b(par0, var2)) {
                    var3 = !var3;
                }
            } else if (var3) {
                if (var4 == par1) {
                    return var2;
                }

                if (var4 == '{' || var4 == '[') {
                    return -1;
                }
            }

            var2++;
        }

        return -1;
    }

    private static boolean func_179271_b(String par0, int par1) {
        return par1 > 0 && par0.charAt(par1 - 1) == '\\' && !func_179271_b(par0, par1 - 1);
    }

    abstract static class Any {
        protected String json;

        public abstract NBTBase parse() throws NBTException;
    }

    static class Compound extends JsonToNBT.Any {
        protected java.util.List<JsonToNBT.Any> field_150491_b = Lists.newArrayList();

        public Compound(String par0) {
            this.json = par0;
        }

        @Override
        public NBTBase parse() throws NBTException {
            NBTTagCompound var1 = new NBTTagCompound();

            for (JsonToNBT.Any var3 : this.field_150491_b) {
                var1.setTag(var3.json, var3.parse());
            }

            return var1;
        }
    }

    static class List extends JsonToNBT.Any {
        protected java.util.List<JsonToNBT.Any> field_150492_b = Lists.newArrayList();

        public List(String par0) {
            this.json = par0;
        }

        @Override
        public NBTBase parse() throws NBTException {
            NBTTagList var1 = new NBTTagList();

            for (JsonToNBT.Any var3 : this.field_150492_b) {
                var1.appendTag(var3.parse());
            }

            return var1;
        }
    }

    static class Primitive extends JsonToNBT.Any {
        private static final Pattern DOUBLE = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[d|D]");
        private static final Pattern FLOAT = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[f|F]");
        private static final Pattern BYTE = Pattern.compile("[-+]?[0-9]+[b|B]");
        private static final Pattern LONG = Pattern.compile("[-+]?[0-9]+[l|L]");
        private static final Pattern SHORT = Pattern.compile("[-+]?[0-9]+[s|S]");
        private static final Pattern INTEGER = Pattern.compile("[-+]?[0-9]+");
        private static final Pattern DOUBLE_UNTYPED = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+");
        private static final Splitter SPLITTER = Splitter.on(',').omitEmptyStrings();
        protected String jsonValue;

        public Primitive(String par0, String par1) {
            this.json = par0;
            this.jsonValue = par1;
        }

        @Override
        public NBTBase parse() throws NBTException {
            try {
                if (DOUBLE.matcher(this.jsonValue).matches()) {
                    return new NBTTagDouble(
                        Double.parseDouble(this.jsonValue.substring(0, this.jsonValue.length() - 1))
                    );
                }

                if (FLOAT.matcher(this.jsonValue).matches()) {
                    return new NBTTagFloat(Float.parseFloat(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }

                if (BYTE.matcher(this.jsonValue).matches()) {
                    return new NBTTagByte(Byte.parseByte(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }

                if (LONG.matcher(this.jsonValue).matches()) {
                    return new NBTTagLong(Long.parseLong(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }

                if (SHORT.matcher(this.jsonValue).matches()) {
                    return new NBTTagShort(Short.parseShort(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }

                if (INTEGER.matcher(this.jsonValue).matches()) {
                    return new NBTTagInt(Integer.parseInt(this.jsonValue));
                }

                if (DOUBLE_UNTYPED.matcher(this.jsonValue).matches()) {
                    return new NBTTagDouble(Double.parseDouble(this.jsonValue));
                }

                if (this.jsonValue.equalsIgnoreCase("true") || this.jsonValue.equalsIgnoreCase("false")) {
                    return new NBTTagByte((byte)(Boolean.parseBoolean(this.jsonValue) ? 1 : 0));
                }
            } catch (NumberFormatException var6) {
                this.jsonValue = this.jsonValue.replaceAll("\\\\\"", "\"");
                return new NBTTagString(this.jsonValue);
            }

            if (this.jsonValue.startsWith("[") && this.jsonValue.endsWith("]")) {
                String var7 = this.jsonValue.substring(1, this.jsonValue.length() - 1);
                String[] var8 = (String[])Iterables.toArray(SPLITTER.split(var7), String.class);

                try {
                    int[] var3 = new int[var8.length];

                    for (int var4 = 0; var4 < var8.length; var4++) {
                        var3[var4] = Integer.parseInt(var8[var4].trim());
                    }

                    return new NBTTagIntArray(var3);
                } catch (NumberFormatException var5) {
                    return new NBTTagString(this.jsonValue);
                }
            } else {
                if (this.jsonValue.startsWith("\"") && this.jsonValue.endsWith("\"")) {
                    this.jsonValue = this.jsonValue.substring(1, this.jsonValue.length() - 1);
                }

                this.jsonValue = this.jsonValue.replaceAll("\\\\\"", "\"");
                StringBuilder var1 = new StringBuilder();

                for (int var2 = 0; var2 < this.jsonValue.length(); var2++) {
                    if (var2 < this.jsonValue.length() - 1
                        && this.jsonValue.charAt(var2) == '\\'
                        && this.jsonValue.charAt(var2 + 1) == '\\') {
                        var1.append('\\');
                        var2++;
                    } else {
                        var1.append(this.jsonValue.charAt(var2));
                    }
                }

                return new NBTTagString(var1.toString());
            }
        }
    }
}
