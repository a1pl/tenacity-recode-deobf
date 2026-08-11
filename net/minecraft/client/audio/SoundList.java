package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import java.util.List;

public class SoundList {
    private final List<SoundList.SoundEntry> soundList = Lists.newArrayList();
    private boolean replaceExisting;
    private SoundCategory category;

    public List<SoundList.SoundEntry> getSoundList() {
        return this.soundList;
    }

    public boolean canReplaceExisting() {
        return this.replaceExisting;
    }

    public void setReplaceExisting(boolean par0) {
        this.replaceExisting = par0;
    }

    public SoundCategory getSoundCategory() {
        return this.category;
    }

    public void setSoundCategory(SoundCategory par0) {
        this.category = par0;
    }

    public static class SoundEntry {
        private String name;
        private float volume = 1.0F;
        private float pitch = 1.0F;
        private int weight = 1;
        private SoundList$SoundEntry$Type type = SoundList$SoundEntry$Type.FILE;
        private boolean streaming = false;

        public String getSoundEntryName() {
            return this.name;
        }

        public void setSoundEntryName(String par0) {
            this.name = par0;
        }

        public float getSoundEntryVolume() {
            return this.volume;
        }

        public void setSoundEntryVolume(float par0) {
            this.volume = par0;
        }

        public float getSoundEntryPitch() {
            return this.pitch;
        }

        public void setSoundEntryPitch(float par0) {
            this.pitch = par0;
        }

        public int getSoundEntryWeight() {
            return this.weight;
        }

        public void setSoundEntryWeight(int par0) {
            this.weight = par0;
        }

        public SoundList$SoundEntry$Type getSoundEntryType() {
            return this.type;
        }

        public void setSoundEntryType(SoundList$SoundEntry$Type par0) {
            this.type = par0;
        }

        public boolean isStreaming() {
            return this.streaming;
        }

        public void setStreaming(boolean par0) {
            this.streaming = par0;
        }
    }
}
