package net.optifine.shaders;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class HFNoiseTexture implements ICustomTexture {
    private int texID = GL11.glGenTextures();
    private int textureUnit = 15;

    public HFNoiseTexture(int par0, int par1) {
        byte[] var3 = this.genHFNoiseImage(par0, par1);
        ByteBuffer var4 = BufferUtils.createByteBuffer(var3.length);
        var4.put(var3);
        ((Buffer)var4).flip();
        GlStateManager.bindTexture(this.texID);
        GL11.glTexImage2D(3553, 0, 6407, par0, par1, 0, 6407, 5121, var4);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10241, 9729);
        GlStateManager.bindTexture(0);
    }

    public int getID() {
        return this.texID;
    }

    @Override
    public void deleteTexture() {
        GlStateManager.deleteTexture(this.texID);
        this.texID = 0;
    }

    private int random(int par0) {
        par0 ^= par0 << 13;
        par0 ^= par0 >> 17;
        return par0 ^ par0 << 5;
    }

    private byte random(int par0, int par1, int par2) {
        int var4 = (this.random(par0) + this.random(par1 * 19)) * this.random(par2 * 23) - par2;
        return (byte)(this.random(var4) % 128);
    }

    private byte[] genHFNoiseImage(int par0, int par1) {
        byte[] var3 = new byte[par0 * par1 * 3];
        int var4 = 0;

        for (int var5 = 0; var5 < par1; var5++) {
            for (int var6 = 0; var6 < par0; var6++) {
                for (int var7 = 1; var7 < 4; var7++) {
                    var3[var4++] = this.random(var6, var5, var7);
                }
            }
        }

        return var3;
    }

    @Override
    public int getTextureId() {
        return this.texID;
    }

    @Override
    public int getTextureUnit() {
        return this.textureUnit;
    }

    @Override
    public int getTarget() {
        return 3553;
    }
}
