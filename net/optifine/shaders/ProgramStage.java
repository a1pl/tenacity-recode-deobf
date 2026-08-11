package net.optifine.shaders;

public enum ProgramStage {
    NONE(""),
    SHADOW("shadow"),
    GBUFFERS("gbuffers"),
    DEFERRED("deferred"),
    COMPOSITE("composite");

    private String name;

    ProgramStage(String par2) {
        this.name = par2;
    }

    public String getName() {
        return this.name;
    }
}
