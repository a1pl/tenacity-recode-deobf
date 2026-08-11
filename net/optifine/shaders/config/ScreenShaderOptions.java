package net.optifine.shaders.config;

public class ScreenShaderOptions {
    private String name;
    private ShaderOption[] shaderOptions;
    private int columns;

    public ScreenShaderOptions(String par0, ShaderOption[] par1, int par2) {
        this.name = par0;
        this.shaderOptions = par1;
        this.columns = par2;
    }

    public String getName() {
        return this.name;
    }

    public ShaderOption[] getShaderOptions() {
        return this.shaderOptions;
    }

    public int getColumns() {
        return this.columns;
    }
}
