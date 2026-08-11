package dev.tenacity;

import net.minecraft.util.IChatComponent;

public class C239 extends C121 {
    public final byte type;
    public IChatComponent message;
    private final String f1412;

    public C239(byte par0, IChatComponent par1) {
        this.type = par0;
        this.message = par1;
        this.f1412 = par1.getUnformattedText();
    }

    public String getRawMessage() {
        return this.f1412;
    }
}
