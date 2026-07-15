package net.optifine.shaders;

public enum ProgramStage {
   NONE(""),
   SHADOW("shadow"),
   GBUFFERS("gbuffers"),
   DEFERRED("deferred"),
   COMPOSITE("composite");

   private String name;

   private ProgramStage(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }
}
