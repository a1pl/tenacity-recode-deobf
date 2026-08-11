package net.optifine.shaders.gui;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.gui.GuiScreenOF;
import net.optifine.gui.TooltipManager;
import net.optifine.gui.TooltipProviderEnumShaderOptions;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersTex;
import net.optifine.shaders.config.EnumShaderOption;
import org.lwjglx.Sys;

public class GuiShaders extends GuiScreenOF {
    protected GuiScreen parentGui;
    protected String screenTitle = "Shaders";
    private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderEnumShaderOptions());
    private int updateTimer = -1;
    private GuiSlotShaders shaderList;
    private boolean saved = false;
    private static float[] QUALITY_MULTIPLIERS = new float[]{
        0.5F, 0.6F, 0.6666667F, 0.75F, 0.8333333F, 0.9F, 1.0F, 1.1666666F, 1.3333334F, 1.5F, 1.6666666F, 1.8F, 2.0F
    };
    private static String[] QUALITY_MULTIPLIER_NAMES = new String[]{
        "0.5x", "0.6x", "0.66x", "0.75x", "0.83x", "0.9x", "1x", "1.16x", "1.33x", "1.5x", "1.66x", "1.8x", "2x"
    };
    private static float QUALITY_MULTIPLIER_DEFAULT = 1.0F;
    private static float[] HAND_DEPTH_VALUES = new float[]{0.0625F, 0.125F, 0.25F};
    private static String[] HAND_DEPTH_NAMES = new String[]{"0.5x", "1x", "2x"};
    private static float HAND_DEPTH_DEFAULT = 0.125F;
    public static final int EnumOS_UNKNOWN = 0;
    public static final int EnumOS_WINDOWS = 1;
    public static final int EnumOS_OSX = 2;
    public static final int EnumOS_SOLARIS = 3;
    public static final int EnumOS_LINUX = 4;

    public GuiShaders(GuiScreen par0, GameSettings par1) {
        this.parentGui = par0;
    }

    @Override
    public void initGui() {
        this.screenTitle = I18n.format("of.options.shadersTitle");
        if (Shaders.shadersConfig == null) {
            Shaders.loadConfig();
        }

        byte var1 = 120;
        byte var2 = 20;
        int var3 = this.width - var1 - 10;
        byte var4 = 30;
        byte var5 = 20;
        int var6 = this.width - var1 - 20;
        this.shaderList = new GuiSlotShaders(this, var6, this.height, var4, this.height - 50, 16);
        this.shaderList.registerScrollButtons(7, 8);
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.ANTIALIASING, var3, 0 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.NORMAL_MAP, var3, 1 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.SPECULAR_MAP, var3, 2 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.RENDER_RES_MUL, var3, 3 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.SHADOW_RES_MUL, var3, 4 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.HAND_DEPTH_MUL, var3, 5 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_HAND_LIGHT, var3, 6 * var5 + var4, var1, var2));
        this.buttonList
            .add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_LIGHTING, var3, 7 * var5 + var4, var1, var2));
        int var7 = Math.min(150, var6 / 2 - 10);
        int var8 = var6 / 4 - var7 / 2;
        int var9 = this.height - 25;
        this.buttonList
            .add(new GuiButton(201, var8, var9, var7 - 22 + 1, var2, Lang.get("of.options.shaders.shadersFolder")));
        this.buttonList.add(new GuiButtonDownloadShaders(210, var8 + var7 - 22 - 1, var9));
        this.buttonList
            .add(new GuiButton(202, var6 / 4 * 3 - var7 / 2, this.height - 25, var7, var2, I18n.format("gui.done")));
        this.buttonList
            .add(new GuiButton(203, var3, this.height - 25, var1, var2, Lang.get("of.options.shaders.shaderOptions")));
        this.updateButtons();
    }

    public void updateButtons() {
        boolean var1 = Config.isShaders();

        for (GuiButton var3 : this.buttonList) {
            if (var3.id != 201
                && var3.id != 202
                && var3.id != 210
                && var3.id != EnumShaderOption.ANTIALIASING.ordinal()) {
                var3.enabled = var1;
            }
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.shaderList.handleMouseInput();
    }

    @Override
    protected void actionPerformed(GuiButton par0) {
        this.actionPerformed(par0, false);
    }

    @Override
    protected void actionPerformedRightClick(GuiButton par0) {
        this.actionPerformed(par0, true);
    }

    private void actionPerformed(GuiButton par0, boolean par1) {
        if (par0.enabled) {
            if (!(par0 instanceof GuiButtonEnumShaderOption)) {
                if (!par1) {
                    switch (par0.id) {
                        case 201:
                            switch (getOSType()) {
                                case 1:
                                    String var3 = String.format(
                                        "cmd.exe /C start \"Open file\" \"%s\"",
                                        Shaders.shaderPacksDir.getAbsolutePath()
                                    );

                                    try {
                                        Runtime.getRuntime().exec(var3);
                                        return;
                                    } catch (IOException var10) {
                                        var10.printStackTrace();
                                        break;
                                    }
                                case 2:
                                    try {
                                        Runtime.getRuntime()
                                            .exec(
                                                new String[]{"/usr/bin/open", Shaders.shaderPacksDir.getAbsolutePath()}
                                            );
                                        return;
                                    } catch (IOException var9) {
                                        var9.printStackTrace();
                                    }
                            }

                            boolean var11 = false;

                            try {
                                Class var13 = Class.forName("java.tenacity.awt.Desktop");
                                Object var14 = var13.getMethod("getDesktop").invoke(null);
                                var13.getMethod("browse", URI.class)
                                    .invoke(var14, new File(this.mc2.mcDataDir, "shaderpacks").toURI());
                            } catch (Throwable var8) {
                                var8.printStackTrace();
                                var11 = true;
                            }

                            if (var11) {
                                Config.dbg("Opening via system class!");
                                Sys.openURL("file://" + Shaders.shaderPacksDir.getAbsolutePath());
                            }
                            break;
                        case 202:
                            Shaders.storeConfig();
                            this.saved = true;
                            this.mc2.displayGuiScreen(this.parentGui);
                            break;
                        case 203:
                            GuiShaderOptions var4 = new GuiShaderOptions(this, Config.getGameSettings());
                            Config.getMinecraft().displayGuiScreen(var4);
                            break;
                        case 210:
                            try {
                                Class var5 = Class.forName("java.tenacity.awt.Desktop");
                                Object var6 = var5.getMethod("getDesktop").invoke(null);
                                var5.getMethod("browse", URI.class)
                                    .invoke(var6, new URI("http://optifine.net/shaderPacks"));
                            } catch (Throwable var7) {
                                var7.printStackTrace();
                            }
                        case 204:
                        case 205:
                        case 206:
                        case 207:
                        case 208:
                        case 209:
                        default:
                            this.shaderList.actionPerformed(par0);
                    }
                }
            } else {
                GuiButtonEnumShaderOption var12 = (GuiButtonEnumShaderOption)par0;
                switch (var12.getEnumShaderOption()) {
                    case ANTIALIASING:
                        Shaders.nextAntialiasingLevel(!par1);
                        if (this.hasShiftDown()) {
                            Shaders.configAntialiasingLevel = 0;
                        }

                        Shaders.uninit();
                        break;
                    case NORMAL_MAP:
                        Shaders.configNormalMap = !Shaders.configNormalMap;
                        if (this.hasShiftDown()) {
                            Shaders.configNormalMap = true;
                        }

                        Shaders.uninit();
                        this.mc2.scheduleResourcesRefresh();
                        break;
                    case SPECULAR_MAP:
                        Shaders.configSpecularMap = !Shaders.configSpecularMap;
                        if (this.hasShiftDown()) {
                            Shaders.configSpecularMap = true;
                        }

                        Shaders.uninit();
                        this.mc2.scheduleResourcesRefresh();
                        break;
                    case RENDER_RES_MUL:
                        Shaders.configRenderResMul = this.getNextValue(
                            Shaders.configRenderResMul,
                            QUALITY_MULTIPLIERS,
                            QUALITY_MULTIPLIER_DEFAULT,
                            !par1,
                            this.hasShiftDown()
                        );
                        Shaders.uninit();
                        Shaders.scheduleResize();
                        break;
                    case SHADOW_RES_MUL:
                        Shaders.configShadowResMul = this.getNextValue(
                            Shaders.configShadowResMul,
                            QUALITY_MULTIPLIERS,
                            QUALITY_MULTIPLIER_DEFAULT,
                            !par1,
                            this.hasShiftDown()
                        );
                        Shaders.uninit();
                        Shaders.scheduleResizeShadow();
                        break;
                    case HAND_DEPTH_MUL:
                        Shaders.configHandDepthMul = this.getNextValue(
                            Shaders.configHandDepthMul,
                            HAND_DEPTH_VALUES,
                            HAND_DEPTH_DEFAULT,
                            !par1,
                            this.hasShiftDown()
                        );
                        Shaders.uninit();
                        break;
                    case OLD_HAND_LIGHT:
                        Shaders.configOldHandLight.nextValue(!par1);
                        if (this.hasShiftDown()) {
                            Shaders.configOldHandLight.resetValue();
                        }

                        Shaders.uninit();
                        break;
                    case OLD_LIGHTING:
                        Shaders.configOldLighting.nextValue(!par1);
                        if (this.hasShiftDown()) {
                            Shaders.configOldLighting.resetValue();
                        }

                        Shaders.updateBlockLightLevel();
                        Shaders.uninit();
                        this.mc2.scheduleResourcesRefresh();
                        break;
                    case TWEAK_BLOCK_DAMAGE:
                        Shaders.configTweakBlockDamage = !Shaders.configTweakBlockDamage;
                        break;
                    case CLOUD_SHADOW:
                        Shaders.configCloudShadow = !Shaders.configCloudShadow;
                        break;
                    case TEX_MIN_FIL_B:
                        Shaders.configTexMinFilB = (Shaders.configTexMinFilB + 1) % 3;
                        Shaders.configTexMinFilN = Shaders.configTexMinFilS = Shaders.configTexMinFilB;
                        par0.displayString = "Tex Min: " + Shaders.texMinFilDesc[Shaders.configTexMinFilB];
                        ShadersTex.updateTextureMinMagFilter();
                        break;
                    case TEX_MAG_FIL_N:
                        Shaders.configTexMagFilN = (Shaders.configTexMagFilN + 1) % 2;
                        par0.displayString = "Tex_n Mag: " + Shaders.texMagFilDesc[Shaders.configTexMagFilN];
                        ShadersTex.updateTextureMinMagFilter();
                        break;
                    case TEX_MAG_FIL_S:
                        Shaders.configTexMagFilS = (Shaders.configTexMagFilS + 1) % 2;
                        par0.displayString = "Tex_s Mag: " + Shaders.texMagFilDesc[Shaders.configTexMagFilS];
                        ShadersTex.updateTextureMinMagFilter();
                        break;
                    case SHADOW_CLIP_FRUSTRUM:
                        Shaders.configShadowClipFrustrum = !Shaders.configShadowClipFrustrum;
                        par0.displayString = "ShadowClipFrustrum: " + toStringOnOff(Shaders.configShadowClipFrustrum);
                        ShadersTex.updateTextureMinMagFilter();
                }

                var12.updateButtonText();
            }
        }
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        if (!this.saved) {
            Shaders.storeConfig();
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.shaderList.drawScreen(par0, par1, par2);
        if (this.updateTimer <= 0) {
            this.shaderList.updateList();
            this.updateTimer += 20;
        }

        this.drawCenteredString(this.fontRendererObj, this.screenTitle + " ", this.width / 2, 15, 16777215);
        String var4 = "OpenGL: "
            + Shaders.glVersionString
            + ", "
            + Shaders.glVendorString
            + ", "
            + Shaders.glRendererString;
        int var5 = (int)this.fontRendererObj.getStringWidth(var4);
        if (var5 < this.width - 5) {
            this.drawCenteredString(this.fontRendererObj, var4, this.width / 2, this.height - 40, 8421504);
        } else {
            this.drawString(this.fontRendererObj, var4, 5, this.height - 40, 8421504);
        }

        super.drawScreen(par0, par1, par2);
        this.tooltipManager.drawTooltips(par0, par1, this.buttonList);
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        this.updateTimer--;
    }

    public Minecraft getMc() {
        return this.mc2;
    }

    public void drawCenteredString(String par0, int par1, int par2, int par3) {
        this.drawCenteredString(this.fontRendererObj, par0, par1, par2, par3);
    }

    public static String toStringOnOff(boolean par0) {
        String var1 = Lang.getOn();
        String var2 = Lang.getOff();
        return par0 ? var1 : var2;
    }

    public static String toStringAa(int par0) {
        return par0 == 2 ? "FXAA 2x" : (par0 == 4 ? "FXAA 4x" : Lang.getOff());
    }

    public static String toStringValue(float par0, float[] par1, String[] par2) {
        int var3 = getValueIndex(par0, par1);
        return par2[var3];
    }

    private float getNextValue(float par0, float[] par1, float par2, boolean par3, boolean par4) {
        if (par4) {
            return par2;
        }

        int var6 = getValueIndex(par0, par1);
        if (par3) {
            if (++var6 >= par1.length) {
                var6 = 0;
            }
        } else if (--var6 < 0) {
            var6 = par1.length - 1;
        }

        return par1[var6];
    }

    public static int getValueIndex(float par0, float[] par1) {
        for (int var2 = 0; var2 < par1.length; var2++) {
            float var3 = par1[var2];
            if (var3 >= par0) {
                return var2;
            }
        }

        return par1.length - 1;
    }

    public static String toStringQuality(float par0) {
        return toStringValue(par0, QUALITY_MULTIPLIERS, QUALITY_MULTIPLIER_NAMES);
    }

    public static String toStringHandDepth(float par0) {
        return toStringValue(par0, HAND_DEPTH_VALUES, HAND_DEPTH_NAMES);
    }

    public static int getOSType() {
        String var0 = System.getProperty("os.name").toLowerCase();
        return var0.contains("win")
            ? 1
            : (
                var0.contains("mac")
                    ? 2
                    : (
                        var0.contains("solaris")
                            ? 3
                            : (
                                var0.contains("sunos")
                                    ? 3
                                    : (var0.contains("linux") ? 4 : (var0.contains("unix") ? 4 : 0))
                            )
                    )
            );
    }

    public boolean hasShiftDown() {
        return isShiftKeyDown();
    }
}
