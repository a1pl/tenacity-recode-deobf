package net.optifine.shaders.uniform;

import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionBool;
import net.optifine.expr.IExpressionFloat;
import net.optifine.expr.IExpressionFloatArray;

public enum UniformType {
    BOOL,
    INT,
    FLOAT,
    VEC2,
    VEC3,
    VEC4;

    public ShaderUniformBase makeShaderUniform(String par0) {
        switch (this) {
            case BOOL:
                return new ShaderUniform1i(par0);
            case INT:
                return new ShaderUniform1i(par0);
            case FLOAT:
                return new ShaderUniform1f(par0);
            case VEC2:
                return new ShaderUniform2f(par0);
            case VEC3:
                return new ShaderUniform3f(par0);
            case VEC4:
                return new ShaderUniform4f(par0);
            default:
                throw new RuntimeException("Unknown uniform type: " + this);
        }
    }

    public void updateUniform(IExpression par0, ShaderUniformBase par1) {
        switch (this) {
            case BOOL:
                this.updateUniformBool((IExpressionBool)par0, (ShaderUniform1i)par1);
                return;
            case INT:
                this.updateUniformInt((IExpressionFloat)par0, (ShaderUniform1i)par1);
                return;
            case FLOAT:
                this.updateUniformFloat((IExpressionFloat)par0, (ShaderUniform1f)par1);
                return;
            case VEC2:
                this.updateUniformFloat2((IExpressionFloatArray)par0, (ShaderUniform2f)par1);
                return;
            case VEC3:
                this.updateUniformFloat3((IExpressionFloatArray)par0, (ShaderUniform3f)par1);
                return;
            case VEC4:
                this.updateUniformFloat4((IExpressionFloatArray)par0, (ShaderUniform4f)par1);
                return;
            default:
                throw new RuntimeException("Unknown uniform type: " + this);
        }
    }

    private void updateUniformBool(IExpressionBool par0, ShaderUniform1i par1) {
        boolean var3 = par0.eval();
        int var4 = var3 ? 1 : 0;
        par1.setValue(var4);
    }

    private void updateUniformInt(IExpressionFloat par0, ShaderUniform1i par1) {
        int var3 = (int)par0.eval();
        par1.setValue(var3);
    }

    private void updateUniformFloat(IExpressionFloat par0, ShaderUniform1f par1) {
        float var3 = par0.eval();
        par1.setValue(var3);
    }

    private void updateUniformFloat2(IExpressionFloatArray par0, ShaderUniform2f par1) {
        float[] var3 = par0.eval();
        if (var3.length != 2) {
            throw new RuntimeException("Value length is not 2, length: " + var3.length);
        }

        par1.setValue(var3[0], var3[1]);
    }

    private void updateUniformFloat3(IExpressionFloatArray par0, ShaderUniform3f par1) {
        float[] var3 = par0.eval();
        if (var3.length != 3) {
            throw new RuntimeException("Value length is not 3, length: " + var3.length);
        }

        par1.setValue(var3[0], var3[1], var3[2]);
    }

    private void updateUniformFloat4(IExpressionFloatArray par0, ShaderUniform4f par1) {
        float[] var3 = par0.eval();
        if (var3.length != 4) {
            throw new RuntimeException("Value length is not 4, length: " + var3.length);
        }

        par1.setValue(var3[0], var3[1], var3[2], var3[3]);
    }

    public boolean matchesExpressionType(ExpressionType par0) {
        switch (this) {
            case BOOL:
                return par0 == ExpressionType.BOOL;
            case INT:
                return par0 == ExpressionType.FLOAT;
            case FLOAT:
                return par0 == ExpressionType.FLOAT;
            case VEC2:
            case VEC3:
            case VEC4:
                return par0 == ExpressionType.FLOAT_ARRAY;
            default:
                throw new RuntimeException("Unknown uniform type: " + this);
        }
    }

    public static UniformType parse(String par0) {
        UniformType[] var1 = values();

        for (int var2 = 0; var2 < var1.length; var2++) {
            UniformType var3 = var1[var2];
            if (var3.name().toLowerCase().equals(par0)) {
                return var3;
            }
        }

        return null;
    }
}
