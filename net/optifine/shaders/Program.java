package net.optifine.shaders;

import java.nio.IntBuffer;
import java.util.Arrays;
import net.optifine.render.GlAlphaState;
import net.optifine.render.GlBlendState;
import net.optifine.shaders.config.RenderScale;

public class Program {
    private final int index;
    private final String name;
    private final ProgramStage programStage;
    private final Program programBackup;
    private GlAlphaState alphaState;
    private GlBlendState blendState;
    private RenderScale renderScale;
    private final Boolean[] buffersFlip = new Boolean[8];
    private int id;
    private int ref;
    private String drawBufSettings;
    private IntBuffer drawBuffers;
    private IntBuffer drawBuffersBuffer;
    private int compositeMipmapSetting;
    private int countInstances;
    private final boolean[] toggleColorTextures = new boolean[8];

    public Program(int par0, String par1, ProgramStage par2, Program par3) {
        this.index = par0;
        this.name = par1;
        this.programStage = par2;
        this.programBackup = par3;
    }

    public Program(int par0, String par1, ProgramStage par2, boolean par3) {
        this.index = par0;
        this.name = par1;
        this.programStage = par2;
        this.programBackup = par3 ? this : null;
    }

    public void resetProperties() {
        this.alphaState = null;
        this.blendState = null;
        this.renderScale = null;
        Arrays.fill(this.buffersFlip, null);
    }

    public void resetId() {
        this.id = 0;
        this.ref = 0;
    }

    public void resetConfiguration() {
        this.drawBufSettings = null;
        this.compositeMipmapSetting = 0;
        this.countInstances = 0;
        if (this.drawBuffersBuffer == null) {
            this.drawBuffersBuffer = Shaders.nextIntBuffer(8);
        }
    }

    public void copyFrom(Program par0) {
        this.id = par0.getId();
        this.alphaState = par0.getAlphaState();
        this.blendState = par0.getBlendState();
        this.renderScale = par0.getRenderScale();
        System.arraycopy(par0.getBuffersFlip(), 0, this.buffersFlip, 0, this.buffersFlip.length);
        this.drawBufSettings = par0.getDrawBufSettings();
        this.drawBuffers = par0.getDrawBuffers();
        this.compositeMipmapSetting = par0.getCompositeMipmapSetting();
        this.countInstances = par0.getCountInstances();
        System.arraycopy(par0.getToggleColorTextures(), 0, this.toggleColorTextures, 0, this.toggleColorTextures.length);
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public ProgramStage getProgramStage() {
        return this.programStage;
    }

    public Program getProgramBackup() {
        return this.programBackup;
    }

    public int getId() {
        return this.id;
    }

    public int getRef() {
        return this.ref;
    }

    public String getDrawBufSettings() {
        return this.drawBufSettings;
    }

    public IntBuffer getDrawBuffers() {
        return this.drawBuffers;
    }

    public IntBuffer getDrawBuffersBuffer() {
        return this.drawBuffersBuffer;
    }

    public int getCompositeMipmapSetting() {
        return this.compositeMipmapSetting;
    }

    public int getCountInstances() {
        return this.countInstances;
    }

    public GlAlphaState getAlphaState() {
        return this.alphaState;
    }

    public GlBlendState getBlendState() {
        return this.blendState;
    }

    public RenderScale getRenderScale() {
        return this.renderScale;
    }

    public Boolean[] getBuffersFlip() {
        return this.buffersFlip;
    }

    public boolean[] getToggleColorTextures() {
        return this.toggleColorTextures;
    }

    public void setId(int par0) {
        this.id = par0;
    }

    public void setRef(int par0) {
        this.ref = par0;
    }

    public void setDrawBufSettings(String par0) {
        this.drawBufSettings = par0;
    }

    public void setDrawBuffers(IntBuffer par0) {
        this.drawBuffers = par0;
    }

    public void setCompositeMipmapSetting(int par0) {
        this.compositeMipmapSetting = par0;
    }

    public void setCountInstances(int par0) {
        this.countInstances = par0;
    }

    public void setAlphaState(GlAlphaState par0) {
        this.alphaState = par0;
    }

    public void setBlendState(GlBlendState par0) {
        this.blendState = par0;
    }

    public void setRenderScale(RenderScale par0) {
        this.renderScale = par0;
    }

    public String getRealProgramName() {
        if (this.id == 0) {
            return "none";
        }

        Program var1;
        for (var1 = this; var1.getRef() != this.id; var1 = var1.getProgramBackup()) {
            if (var1.getProgramBackup() == null || var1.getProgramBackup() == var1) {
                return "unknown";
            }
        }

        return var1.getName();
    }

    @Override
    public String toString() {
        return "name: "
            + this.name
            + ", id: "
            + this.id
            + ", ref: "
            + this.ref
            + ", real: "
            + this.getRealProgramName();
    }
}
