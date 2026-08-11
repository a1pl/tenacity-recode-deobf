package dev.tenacity;

import java.util.HashMap;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.EntityLivingBase;

public abstract class C480 implements C389 {
    protected C414 colorWheel;
    private float f3132;
    private float f3133;
    private final String f3134;
    private static final HashMap<Class<? extends C480>, C480> f3135 = new HashMap<>();

    public C480(String par0) {
        this.f3134 = par0;
    }

    public void setColorWheel(C414 par0) {
        this.colorWheel = par0;
    }

    protected void renderPlayer2D(float par0, float par1, float par2, float par3, AbstractClientPlayer par4) {
        C261.startBlend();
        mc.getTextureManager().bindTexture(par4.getLocationSkin());
        Gui.drawScaledCustomSizeModalRect(par0, par1, 8.0F, 8.0F, 8.0F, 8.0F, par2, par3, 64.0F, 64.0F);
        C261.endBlend();
    }

    public abstract void render(float par0, float par1, float par2, EntityLivingBase par3);

    public abstract void renderEffects(float par0, float par1, float par2, boolean par3);

    public static C480 get(String par0) {
        return f3135.values().stream().filter(par1 -> par1.getName().equals(par0)).findFirst().orElse(null);
    }

    public static <T extends C480> T get(Class<T> par0) {
        return (T)f3135.get(par0);
    }

    public static void init() {
        f3135.put(C69.class, new C69());
        f3135.put(C1.class, new C1());
        f3135.put(C92.class, new C92());
        f3135.put(C200.class, new C200());
        f3135.put(C330.class, new C330());
        f3135.put(C408.class, new C408());
        f3135.put(C181.class, new C181());
        f3135.put(C336.class, new C336());
        f3135.put(C116.class, new C116());
        f3135.put(C443.class, new C443());
        f3135.put(C262.class, new C262());
    }

    public void setWidth(float par0) {
        this.f3132 = par0;
    }

    public void setHeight(float par0) {
        this.f3133 = par0;
    }

    public float getWidth() {
        return this.f3132;
    }

    public float getHeight() {
        return this.f3133;
    }

    public String getName() {
        return this.f3134;
    }
}
