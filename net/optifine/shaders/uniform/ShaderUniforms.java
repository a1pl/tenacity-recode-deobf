package net.optifine.shaders.uniform;

import java.util.ArrayList;
import java.util.List;

public class ShaderUniforms {
    private final List<ShaderUniformBase> listUniforms = new ArrayList<>();

    public void setProgram(int par0) {
        for (int var2 = 0; var2 < this.listUniforms.size(); var2++) {
            ShaderUniformBase var3 = this.listUniforms.get(var2);
            var3.setProgram(par0);
        }
    }

    public void reset() {
        for (int var1 = 0; var1 < this.listUniforms.size(); var1++) {
            ShaderUniformBase var2 = this.listUniforms.get(var1);
            var2.reset();
        }
    }

    public ShaderUniform1i make1i(String par0) {
        ShaderUniform1i var2 = new ShaderUniform1i(par0);
        this.listUniforms.add(var2);
        return var2;
    }

    public ShaderUniform2i make2i(String par0) {
        ShaderUniform2i var2 = new ShaderUniform2i(par0);
        this.listUniforms.add(var2);
        return var2;
    }

    public ShaderUniform4i make4i(String par0) {
        ShaderUniform4i var2 = new ShaderUniform4i(par0);
        this.listUniforms.add(var2);
        return var2;
    }

    public ShaderUniform1f make1f(String par0) {
        ShaderUniform1f var2 = new ShaderUniform1f(par0);
        this.listUniforms.add(var2);
        return var2;
    }

    public ShaderUniform3f make3f(String par0) {
        ShaderUniform3f var2 = new ShaderUniform3f(par0);
        this.listUniforms.add(var2);
        return var2;
    }

    public ShaderUniform4f make4f(String par0) {
        ShaderUniform4f var2 = new ShaderUniform4f(par0);
        this.listUniforms.add(var2);
        return var2;
    }

    public ShaderUniformM4 makeM4(String par0) {
        ShaderUniformM4 var2 = new ShaderUniformM4(par0);
        this.listUniforms.add(var2);
        return var2;
    }
}
