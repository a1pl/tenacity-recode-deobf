package net.optifine.shaders;

import java.nio.ByteBuffer;
import net.optifine.texture.InternalFormat;
import net.optifine.texture.PixelFormat;
import net.optifine.texture.PixelType;
import net.optifine.texture.TextureType;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class CustomTextureRaw implements ICustomTexture {
    private TextureType type;
    private int textureUnit;
    private int textureId;

    public CustomTextureRaw(
        TextureType par0,
        InternalFormat par1,
        int par2,
        int par3,
        int par4,
        PixelFormat par5,
        PixelType par6,
        ByteBuffer par7,
        int par8,
        boolean par9,
        boolean par10
    ) {
        this.type = par0;
        this.textureUnit = par8;
        this.textureId = GL11.glGenTextures();
        GL11.glBindTexture(this.getTarget(), this.textureId);
        int var12 = par10 ? 33071 : 10497;
        int var13 = par9 ? 9729 : 9728;
        switch (par0) {
            case TEXTURE_1D:
                GL11.glTexImage1D(3552, 0, par1.getId(), par2, 0, par5.getId(), par6.getId(), par7);
                GL11.glTexParameteri(3552, 10242, var12);
                GL11.glTexParameteri(3552, 10240, var13);
                GL11.glTexParameteri(3552, 10241, var13);
                break;
            case TEXTURE_2D:
                GL11.glTexImage2D(3553, 0, par1.getId(), par2, par3, 0, par5.getId(), par6.getId(), par7);
                GL11.glTexParameteri(3553, 10242, var12);
                GL11.glTexParameteri(3553, 10243, var12);
                GL11.glTexParameteri(3553, 10240, var13);
                GL11.glTexParameteri(3553, 10241, var13);
                break;
            case TEXTURE_3D:
                GL12.glTexImage3D(32879, 0, par1.getId(), par2, par3, par4, 0, par5.getId(), par6.getId(), par7);
                GL11.glTexParameteri(32879, 10242, var12);
                GL11.glTexParameteri(32879, 10243, var12);
                GL11.glTexParameteri(32879, 32882, var12);
                GL11.glTexParameteri(32879, 10240, var13);
                GL11.glTexParameteri(32879, 10241, var13);
                break;
            case TEXTURE_RECTANGLE:
                GL11.glTexImage2D(34037, 0, par1.getId(), par2, par3, 0, par5.getId(), par6.getId(), par7);
                GL11.glTexParameteri(34037, 10242, var12);
                GL11.glTexParameteri(34037, 10243, var12);
                GL11.glTexParameteri(34037, 10240, var13);
                GL11.glTexParameteri(34037, 10241, var13);
        }

        GL11.glBindTexture(this.getTarget(), 0);
    }

    @Override
    public int getTarget() {
        return this.type.getId();
    }

    @Override
    public int getTextureId() {
        return this.textureId;
    }

    @Override
    public int getTextureUnit() {
        return this.textureUnit;
    }

    @Override
    public void deleteTexture() {
        if (this.textureId > 0) {
            GL11.glDeleteTextures(this.textureId);
            this.textureId = 0;
        }
    }
}
