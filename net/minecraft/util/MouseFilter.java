package net.minecraft.util;

public class MouseFilter {
    private float field_76336_a;
    private float field_76334_b;
    private float field_76335_c;

    public float smooth(float par0, float par1) {
        this.field_76336_a += par0;
        par0 = (this.field_76336_a - this.field_76334_b) * par1;
        this.field_76335_c = this.field_76335_c + (par0 - this.field_76335_c) * 0.5F;
        if (par0 > 0.0F && par0 > this.field_76335_c || par0 < 0.0F && par0 < this.field_76335_c) {
            par0 = this.field_76335_c;
        }

        this.field_76334_b += par0;
        return par0;
    }

    public void reset() {
        this.field_76336_a = 0.0F;
        this.field_76334_b = 0.0F;
        this.field_76335_c = 0.0F;
    }
}
