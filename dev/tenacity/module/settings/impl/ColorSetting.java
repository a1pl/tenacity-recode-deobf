package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.module.settings.Setting;
import com.google.gson.JsonObject;
import java.awt.Color;

public class ColorSetting extends Setting {
    private float f2970 = 0.0F;
    private float f2971 = 1.0F;
    private float f2972 = 1.0F;
    private ColorSetting.Rainbow f2973 = null;

    public ColorSetting(String par0, Color par1) {
        this.name = par0;
        this.setColor(par1);
    }

    public Color getColor() {
        return this.isRainbow() ? this.getRainbow().getColor() : Color.getHSBColor(this.f2970, this.f2971, this.f2972);
    }

    public Color getAltColor() {
        return this.isRainbow() ? this.getRainbow().getColor(40) : ColorUtil.darker(this.getColor(), 0.6F);
    }

    public void setColor(Color par0) {
        float[] var2 = Color.RGBtoHSB(par0.getRed(), par0.getGreen(), par0.getBlue(), null);
        this.f2970 = var2[0];
        this.f2971 = var2[1];
        this.f2972 = var2[2];
        ConfigManager.notifyChange();
    }

    public void setColor(float par0, float par1, float par2) {
        this.f2970 = par0;
        this.f2971 = par1;
        this.f2972 = par2;
        ConfigManager.notifyChange();
    }

    public double getHue() {
        return this.f2970;
    }

    public void setHue(float par0) {
        this.f2970 = par0;
    }

    public double getSaturation() {
        return this.f2971;
    }

    public void setSaturation(float par0) {
        this.f2971 = par0;
    }

    public double getBrightness() {
        return this.f2972;
    }

    public void setBrightness(float par0) {
        this.f2972 = par0;
    }

    public String getHexCode() {
        Color var1 = this.getColor();
        return String.format("%02x%02x%02x", var1.getRed(), var1.getGreen(), var1.getBlue());
    }

    public ColorSetting.Rainbow getRainbow() {
        return this.f2973;
    }

    public void setRainbow(boolean par0) {
        if (par0) {
            this.f2973 = new ColorSetting.Rainbow();
        } else {
            this.f2973 = null;
        }

        ConfigManager.notifyChange();
    }

    public boolean isRainbow() {
        return this.f2973 != null;
    }

    @Override
    public Object getConfigValue() {
        return this.isRainbow() ? this.getRainbow().getJsonObject() : this.getColor().getRGB();
    }

    public static class Rainbow {
        private float f594 = 1.0F;
        private int f595 = 15;

        public Color getColor() {
            return this.getColor(0);
        }

        public Color getColor(int par0) {
            return ColorUtil.rainbow(this.f595, par0, this.f594, 1.0F, 1.0F);
        }

        public JsonObject getJsonObject() {
            JsonObject var1 = new JsonObject();
            var1.addProperty("saturation", this.f594);
            var1.addProperty("speed", this.f595);
            return var1;
        }

        public float getSaturation() {
            return Math.max(0.0F, Math.min(1.0F, this.f594));
        }

        public void setSaturation(float par0) {
            this.f594 = par0;
        }

        public int getSpeed() {
            return this.f595;
        }

        public void setSpeed(int par0) {
            this.f595 = par0;
        }
    }

    // .get()/.set() aliases - many UI files call these instead of the specific-named accessors.
    public Color get() { return getColor(); }
    public void set(Color value) { setColor(value); }
}
