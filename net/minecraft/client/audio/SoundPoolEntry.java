package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public class SoundPoolEntry {
    private final ResourceLocation location;
    private final boolean streamingSound;
    private double pitch;
    private double volume;

    public SoundPoolEntry(ResourceLocation par0, double par1, double par2, boolean par3) {
        this.location = par0;
        this.pitch = par1;
        this.volume = (double)par3;
        this.streamingSound = par3;
    }

    public SoundPoolEntry(SoundPoolEntry par0) {
        this.location = par0.location;
        this.pitch = par0.pitch;
        this.volume = par0.volume;
        this.streamingSound = par0.streamingSound;
    }

    public ResourceLocation getSoundPoolEntryLocation() {
        return this.location;
    }

    public double getPitch() {
        return this.pitch;
    }

    public void setPitch(double par0) {
        this.pitch = par0;
    }

    public double getVolume() {
        return this.volume;
    }

    public void setVolume(double par0) {
        this.volume = par0;
    }

    public boolean isStreamingSound() {
        return this.streamingSound;
    }
}
