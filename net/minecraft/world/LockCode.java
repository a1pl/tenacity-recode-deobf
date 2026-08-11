package net.minecraft.world;

import net.minecraft.nbt.NBTTagCompound;

public class LockCode {
    public static final LockCode EMPTY_CODE = new LockCode("");
    private final String lock;

    public LockCode(String par0) {
        this.lock = par0;
    }

    public boolean isEmpty() {
        return this.lock == null || this.lock.isEmpty();
    }

    public String getLock() {
        return this.lock;
    }

    public void toNBT(NBTTagCompound par0) {
        par0.setString("Lock", this.lock);
    }

    public static LockCode fromNBT(NBTTagCompound par0) {
        if (par0.hasKey("Lock", 8)) {
            String var1 = par0.getString("Lock");
            return new LockCode(var1);
        } else {
            return EMPTY_CODE;
        }
    }
}
