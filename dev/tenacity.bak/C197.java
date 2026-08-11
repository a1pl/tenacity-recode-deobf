package dev.tenacity;

import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.BlockPos;

public class C197 implements C389 {
    public void playKillEffect(C80.Location par0) {
        switch (C80.killEffect.getMode()) {
            case "Blood Explosion":
                this.m974(par0.x, par0.y, par0.z, par0.eyeHeight, 152);
                break;
            case "Lightning Bolt":
                mc.theWorld.addWeatherEffect(new EntityLightningBolt(mc.theWorld, par0.x, par0.y, par0.z));
                mc.theWorld
                    .playSoundAtPos(new BlockPos(par0.x, par0.y, par0.z), "ambient.weather.thunder", 5.0F, 1.0F, false);
        }
    }

    private void m974(double par0, double par1, double par2, double par3, int par4) {
        mc.renderGlobal.playAuxSFX(mc.thePlayer, 2001, new BlockPos(par0, par2 + par3, (double)par4), par41);
    }
}
