package net.optifine.shaders.config;

public class ShaderMacro {
    private String name;
    private String value;

    public ShaderMacro(String par0, String par1) {
        this.name = par0;
        this.value = par1;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public String getSourceLine() {
        return "#define " + this.name + " " + this.value;
    }

    @Override
    public String toString() {
        return this.getSourceLine();
    }
}
