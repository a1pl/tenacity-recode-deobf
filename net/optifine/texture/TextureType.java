package net.optifine.texture;

public enum TextureType {
   TEXTURE_1D(3552),
   TEXTURE_2D(3553),
   TEXTURE_3D(32879),
   TEXTURE_RECTANGLE(34037);

   private int id;

   private TextureType(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }
}
