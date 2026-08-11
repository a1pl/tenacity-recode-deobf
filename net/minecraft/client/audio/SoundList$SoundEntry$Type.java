package net.minecraft.client.audio;

public enum SoundList$SoundEntry$Type {
    FILE("file"),
    SOUND_EVENT("event");

    private final String field_148583_c;

    SoundList$SoundEntry$Type(String par2) {
        this.field_148583_c = par2;
    }

    public static SoundList$SoundEntry$Type getType(String par0) {
        for (SoundList$SoundEntry$Type var4 : values()) {
            if (var4.field_148583_c.equals(par0)) {
                return var4;
            }
        }

        return null;
    }
}
