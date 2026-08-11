package net.optifine.shaders.config;

import net.minecraft.src.Config;
import net.optifine.util.StrUtils;
import org.lwjglx.util.vector.Vector4f;

public class ShaderLine {
    private int type;
    private String name;
    private String value;
    private String line;
    public static final int TYPE_UNIFORM = 1;
    public static final int TYPE_ATTRIBUTE = 2;
    public static final int TYPE_CONST_INT = 3;
    public static final int TYPE_CONST_FLOAT = 4;
    public static final int TYPE_CONST_BOOL = 5;
    public static final int TYPE_PROPERTY = 6;
    public static final int TYPE_EXTENSION = 7;
    public static final int TYPE_CONST_VEC4 = 8;

    public ShaderLine(int par0, String par1, String par2, String par3) {
        this.type = par0;
        this.name = par1;
        this.value = par2;
        this.line = par3;
    }

    public int getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isUniform() {
        return this.type == 1;
    }

    public boolean isUniform(String par0) {
        return this.isUniform() && par0.equals(this.name);
    }

    public boolean isAttribute() {
        return this.type == 2;
    }

    public boolean isAttribute(String par0) {
        return this.isAttribute() && par0.equals(this.name);
    }

    public boolean isProperty() {
        return this.type == 6;
    }

    public boolean isConstInt() {
        return this.type == 3;
    }

    public boolean isConstFloat() {
        return this.type == 4;
    }

    public boolean isConstBool() {
        return this.type == 5;
    }

    public boolean isExtension() {
        return this.type == 7;
    }

    public boolean isConstVec4() {
        return this.type == 8;
    }

    public boolean isProperty(String par0) {
        return this.isProperty() && par0.equals(this.name);
    }

    public boolean isProperty(String par0, String par1) {
        return this.isProperty(par0) && par1.equals(this.value);
    }

    public boolean isConstInt(String par0) {
        return this.isConstInt() && par0.equals(this.name);
    }

    public boolean isConstIntSuffix(String par0) {
        return this.isConstInt() && this.name.endsWith(par0);
    }

    public boolean isConstFloat(String par0) {
        return this.isConstFloat() && par0.equals(this.name);
    }

    public boolean isConstBool(String par0) {
        return this.isConstBool() && par0.equals(this.name);
    }

    public boolean isExtension(String par0) {
        return this.isExtension() && par0.equals(this.name);
    }

    public boolean isConstBoolSuffix(String par0) {
        return this.isConstBool() && this.name.endsWith(par0);
    }

    public boolean isConstBoolSuffix(String par0, boolean par1) {
        return this.isConstBoolSuffix(par0) && this.getValueBool() == par1;
    }

    public boolean isConstBool(String par0, String par1) {
        return this.isConstBool(par0) || this.isConstBool(par1);
    }

    public boolean isConstBool(String par0, String par1, String par2) {
        return this.isConstBool(par0) || this.isConstBool(par1) || this.isConstBool(par2);
    }

    public boolean isConstBool(String par0, boolean par1) {
        return this.isConstBool(par0) && this.getValueBool() == par1;
    }

    public boolean isConstBool(String par0, String par1, boolean par2) {
        return this.isConstBool(par0, par1) && this.getValueBool() == par2;
    }

    public boolean isConstBool(String par0, String par1, String par2, boolean par3) {
        return this.isConstBool(par0, par1, par2) && this.getValueBool() == par3;
    }

    public boolean isConstVec4Suffix(String par0) {
        return this.isConstVec4() && this.name.endsWith(par0);
    }

    public int getValueInt() {
        try {
            return Integer.parseInt(this.value);
        } catch (NumberFormatException var2) {
            throw new NumberFormatException("Invalid integer: " + this.value + ", line: " + this.line);
        }
    }

    public float getValueFloat() {
        try {
            return Float.parseFloat(this.value);
        } catch (NumberFormatException var2) {
            throw new NumberFormatException("Invalid float: " + this.value + ", line: " + this.line);
        }
    }

    public Vector4f getValueVec4() {
        if (this.value == null) {
            return null;
        }

        String var1 = this.value.trim();
        var1 = StrUtils.removePrefix(var1, "vec4");
        var1 = StrUtils.trim(var1, " ()");
        String[] var2 = Config.tokenize(var1, ", ");
        if (var2.length != 4) {
            return null;
        }

        float[] var3 = new float[4];

        for (int var4 = 0; var4 < var2.length; var4++) {
            String var5 = var2[var4];
            var5 = StrUtils.removeSuffix(var5, new String[]{"F", "f"});
            float var6 = Config.parseFloat(var5, Float.MAX_VALUE);
            if (var6 == Float.MAX_VALUE) {
                return null;
            }

            var3[var4] = var6;
        }

        return new Vector4f(var3[0], var3[1], var3[2], var3[3]);
    }

    public boolean getValueBool() {
        String var1 = this.value.toLowerCase();
        if (!var1.equals("true") && !var1.equals("false")) {
            throw new RuntimeException("Invalid boolean: " + this.value + ", line: " + this.line);
        } else {
            return Boolean.valueOf(this.value);
        }
    }
}
