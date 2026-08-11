package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public class PositionedSoundRecord extends PositionedSound {
    public static PositionedSoundRecord create(ResourceLocation par0, float par1) {
        return new PositionedSoundRecord(par0, 0.25F, par1, false, 0, ISound.AttenuationType.NONE, 0.0F, 0.0F, 0.0F);
    }

    public static PositionedSoundRecord create(ResourceLocation par0) {
        return new PositionedSoundRecord(par0, 1.0F, 1.0F, false, 0, ISound.AttenuationType.NONE, 0.0F, 0.0F, 0.0F);
    }

    public static PositionedSoundRecord create(ResourceLocation par0, float par1, float par2, float par3) {
        return new PositionedSoundRecord(par0, 4.0F, 1.0F, false, 0, ISound.AttenuationType.LINEAR, par1, par2, par3);
    }

    public PositionedSoundRecord(ResourceLocation par0, float par1, float par2, float par3, float par4, float par5) {
        this(par0, par1, par2, false, 0, ISound.AttenuationType.LINEAR, par3, par4, par5);
    }

    private PositionedSoundRecord(
        ResourceLocation par0,
        float par1,
        float par2,
        boolean par3,
        int par4,
        ISound.AttenuationType par5,
        float par6,
        float par7,
        float par8
    ) {
        super(par0);
        this.volume = par1;
        this.pitch = par2;
        this.xPosF = par6;
        this.yPosF = par7;
        this.zPosF = par8;
        this.repeat = par3;
        this.repeatDelay = par4;
        this.attenuationType = par5;
    }
}
