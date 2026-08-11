package dev.tenacity;

import java.awt.Color;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class C240 extends C67 {
    private final CopyOnWriteArrayList<C240.AltRect> f1413 = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<C240.AltRect> f1414 = new CopyOnWriteArrayList<>();
    private final C434 f1415 = new C434();
    private static boolean f1416 = false;
    private boolean f1417 = false;
    private static boolean f1418 = false;
    private static C240.AltRect f1419;
    private static C240.AltRect f1420;
    public static C240.AltRect loadingAltRect;
    private static C179<C240.AltRect, C240.AltRect> f1421;
    private static final C313 f1422 = new C313();
    private boolean f1423 = false;
    private boolean f1424 = false;
    public static boolean refreshing = false;
    private boolean f1425 = false;
    private static C240.AltRect f1426;

    @Override
    public void initGui() {
        this.refreshAlts();
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (!C361.INSTANCE.getAltManager().isTyping()) {
            if (GuiScreen.isKeyComboCtrlA(par1)) {
                this.f1417 = !this.f1417;
                this.f1414.forEach(par0x -> par0x.setSelected(this.f1417));
            } else if (GuiScreen.isKeyComboCtrlV(par1)) {
                String[] var11 = C253.getClipboardString().split("\n");

                for (String var18 : var11) {
                    String[] var8 = var18.split(":");
                    if (var8.length == 2) {
                        C3 var9 = new C3(var8[0], var8[1]);
                        C420.getAlts().add(var9);
                    }
                }

                C420.markAltsDirty();
                this.refreshAlts();
            } else if (this.f1417) {
                if (GuiScreen.isKeyComboCtrlC(par1)) {
                    StringBuilder var10 = new StringBuilder();
                    int var12 = 0;

                    for (C240.AltRect var16 : this.f1414) {
                        if (var16.isSelected()) {
                            C3 var7 = var16.f1716;
                            if (var7.email != null) {
                                var10.append(var7.email).append(":").append(var7.password).append("\n");
                                var12++;
                            }
                        }
                    }

                    C435.post(C134.SUCCESS, "Success", "Copied " + var12 + " alts to clipboard");
                    C253.copy(var10.toString());
                } else if (par1 == 211) {
                    int var3 = 0;

                    for (C240.AltRect var5 : this.f1414) {
                        if (var5.isSelected()) {
                            C3 var6 = var5.f1716;
                            C420.removeAlt(var6);
                            var3++;
                        }
                    }

                    C420.saveAltsNow();
                    this.refreshAlts();
                    C435.post(C134.SUCCESS, "Success", "Removed " + var3 + " alts");
                }
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        ScaledResolution var3 = new ScaledResolution(mc);
        this.setWidth(var3.getScaledWidth() - (this.getX() + 16.0F));
        this.setHeight(var3.getScaledHeight() - 91);
        this.setY(75.0F);
        super.drawScreen(par0, par1);
        this.m1203();
        C62 var4 = C361.INSTANCE.getAltManager().searchField;
        boolean var5 = C361.INSTANCE.getAltManager().filterBanned.isEnabled();
        boolean var6 = var4.isFocused() || !var4.getText().trim().isEmpty();
        String var7 = var4.getText().toLowerCase();
        this.f1414.clear();
        this.f1413
            .stream()
            .filter(
                par3 -> {
                    C3 var4x = par3.getAlt();
                    if (var5
                        && var4x.hypixelBan != null
                        && var4x.hypixelBan.getUnbanDate() > System.currentTimeMillis()) {
                        return false;
                    } else {
                        return !var6
                            ? true
                            : var4x.username != null && var4x.username.toLowerCase().contains(var7)
                                || var4x.email != null && var4x.email.toLowerCase().contains(var7)
                                || var4x.uuid != null && var4x.uuid.toLowerCase().contains(var7);
                    }
                }
            )
            .forEach(this.f1414::add);
        this.f1417 = this.f1414.stream().anyMatch(C240.AltRect::isSelected);
        if (!refreshing) {
            if (C427.isHovering(this.getX(), this.getY(), this.getWidth(), this.getHeight(), par0, par1)) {
                this.f1415.onScroll(35);
            }

            float var8 = this.getWidth() - 30.0F;
            short var9 = 150;
            byte var10 = 10;
            int var11 = -1;

            for (short var12 = var10; var12 <= var8; var12 += var9) {
                var11++;
            }

            float var22 = var8 - var11 * (var9 + 10);
            float var13 = var9 + var22 / var11;
            float var14 = 40.0F;
            float var15 = this.getX() + 10.0F;
            float var16 = this.getY() + 10.0F;
            if (this.f1425) {
                float var17 = this.getHeight() - 10.0F;
                float var18 = this.getX() + this.getWidth() - 15.0F;
                float var19 = 7.0F;
                C441.drawRound(var18, this.getY() + 5.0F, var19, var17, 3.5F, C132.tripleColor(37));
                float var20 = this.f1415.getScroll() / this.f1415.getMaxScroll();
                this.f1423 = C427.isHovering(
                    var18, this.getY() + 5.0F - (var17 - 60.0F) * var20, var19, 60.0F, par0, par1
                );
                if (this.f1424) {
                    float var21 = Math.min(1.0F, Math.max(0.0F, (par1 - (this.getY() + 5.0F)) / var17));
                    this.f1415.setRawScroll(-this.f1415.getMaxScroll() * var21);
                }

                C441.drawRound(
                    var18,
                    this.getY() + 5.0F - (var17 - 60.0F) * var20,
                    var19,
                    60.0F,
                    3.5F,
                    C132.tripleColor(this.f1423 ? 65 : 55)
                );
            }

            C417.initStencilToWrite();
            C441.drawRound(this.getX(), this.getY(), this.getWidth(), this.getHeight(), 6.0F, Color.BLACK);
            C417.readStencilBuffer(1);

            for (C240.AltRect var24 : this.f1414) {
                var24.setWidth(var13);
                var24.setHeight(var14);
                if (var15 + var13 > this.getX() + (this.getWidth() - 10.0F)) {
                    var15 = this.getX() + 10.0F;
                    var16 += var24.getHeight() + 10.0F;
                }

                var24.setX(var15);
                var24.setY((float)(var16 + C42.roundToHalf(this.f1415.getScroll())));
                if (var24.getY() + var24.getHeight() > this.getY() && var24.getY() < this.getY() + this.getHeight()) {
                    var24.setClickable(true);
                    var24.drawScreen(par0, par1);
                } else {
                    var24.setClickable(false);
                }

                var15 += var13 + 10.0F;
            }

            this.f1415.setMaxScroll(Math.max(0.0F, var16 - this.getY() - this.getHeight() + var14 + 10.0F));
            this.f1425 = var16 + var14 > this.getY() + this.getHeight();
            C417.uninitStencilBuffer();
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (!C427.isHovering(this.getX(), this.getY(), this.getWidth(), this.getHeight(), par0, par1) && this.f1417) {
            this.f1414.forEach(par0x -> par0x.setSelected(false));
            this.f1417 = false;
        } else {
            if (this.f1423) {
                this.f1424 = true;
            }

            this.f1414.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f1424 = false;
    }

    public void refreshAlts() {
        refreshing = true;
        this.f1413.clear();
        this.f1414.clear();

        for (C3 var2 : C420.getAlts()) {
            this.f1413.add(new C240.AltRect(var2));
        }

        Collections.reverse(this.f1413);
        this.f1413.sort(Comparator.<C240.AltRect, Boolean>comparing(par0 -> par0.getAlt().favorite).reversed());
        refreshing = false;
    }

    private static void m1202(C240.AltRect par0, boolean par1) {
        boolean var2 = Mouse.isButtonDown(0) && f1416;
        if (!Mouse.isButtonDown(0)) {
            f1416 = false;
        }

        if (var2 && f1426 != par0 && par1) {
            par0.f1711 = !par0.f1711;
            f1426 = par0;
        }
    }

    private void m1203() {
        if (f1421 != null) {
            C240.AltRect var1 = f1421.getFirst();
            C240.AltRect var2 = f1421.getSecond();
            int var3 = this.f1414.indexOf(var1);
            int var4 = this.f1414.indexOf(var2);

            for (int var5 = Math.min(var3, var4); var5 <= Math.max(var3, var4); var5++) {
                if (var5 != -1) {
                    this.f1414.get(var5).setSelected(f1418);
                }
            }

            f1421 = null;
        }
    }

    public static class AltRect implements C294 {
        private float f1706;
        private float f1707;
        private float f1708;
        private float f1709;
        private Color f1710 = C132.tripleColor(37);
        private boolean f1711;
        private boolean f1712;
        private boolean f1713;
        private boolean f1714 = true;
        private boolean f1715;
        private C3 f1716;
        private final C445 f1717 = new C445("F", "G");
        private final C148 f1718 = new C326(250, 1.0);
        private final C148 f1719 = new C326(100, 1.0);
        private boolean f1720 = false;
        private boolean f1721 = false;
        private C148 f1722 = new C326(200, 1.0);

        public AltRect(C3 par0) {
            this.f1716 = par0;
            if (par0 != null) {
                this.f1717.setEnabled(par0.favorite);
            }
        }

        @Override
        public void initGui() {
        }

        @Override
        public void keyTyped(char par0, int par1) {
        }

        @Override
        public void drawScreen(int par0, int par1) {
            this.f1713 = C427.isHovering(this.f1706, this.f1707, this.f1708, this.f1709, par0, par1);
            this.f1718.setDirection(this.f1713 ? C155.FORWARDS : C155.BACKWARDS);
            this.f1718.setDuration(this.f1713 ? 200 : 350);
            C240.m1202(this, this.f1713);
            Color var3 = this.f1710;
            this.f1719.setDirection(this.f1711 ? C155.FORWARDS : C155.BACKWARDS);
            if (this.f1711 || !this.f1719.isDone()) {
                float var4 = this.f1719.getOutput().floatValue();
                Color var5 = C132.interpolateColorC(
                    var3.brighter().brighter().brighter(),
                    var3.brighter().brighter().brighter(),
                    this.f1718.getOutput().floatValue()
                );
                C441.drawRound(
                    this.f1706 - var4,
                    this.f1707 - var4,
                    this.f1708 + var4 * 2.0F,
                    this.f1709 + var4 * 2.0F,
                    6.0F,
                    var5
                );
            }

            C441.drawRound(
                this.f1706,
                this.f1707,
                this.f1708,
                this.f1709,
                5.0F,
                C132.interpolateColorC(var3, var3.brighter(), this.f1718.getOutput().floatValue())
            );
            float var19 = this.f1722.getOutput().floatValue();
            float var20 = this.f1709 - 10.0F;
            this.drawAltHead(this.f1706 + 3.0F, this.f1707 + this.f1709 / 2.0F - var20 / 2.0F, var20);
            C335.scaleStart(this.f1706 + this.f1708 / 2.0F, this.f1707 + this.f1709 / 2.0F, 1.0F - 0.5F * var19);
            if (!this.f1715) {
                this.f1717.setX(this.f1706 + this.f1708 - (this.f1717.getWidth() + 5.0F));
                this.f1717.setY(this.f1707 + 6.0F);
                this.f1717.setAccentColor(new Color(255, 186, 0));
                float var6 = this.f1717.isEnabled() ? 1.0F : this.f1717.getHoverAnimation().getOutput().floatValue();
                this.f1717.setAlpha((1.0F - var19) * var6);
                this.f1717.drawScreen(par0, par1);
            }

            int var21 = C132.applyOpacity(-1, 1.0F - var19);
            String var7 = "No username";
            if (this.f1716.username != null) {
                var7 = tenacityBoldFont16.trimStringToWidth(this.f1716.username, (int)(this.f1708 - (var20 + 10.0F)));
            }

            float var8 = tenacityBoldFont16.getHeight() + 6 + tenacityFont14.getHeight();
            boolean var9 = false;
            if (this.f1716.hypixelBan != null) {
                C115 var10 = this.f1716.hypixelBan;
                long var11 = var10.getUnbanDate() - System.currentTimeMillis();
                if (var11 > 0L || var10.getUnbanDate() == 0L) {
                    var9 = true;
                    var8 += tenacityBoldFont14.getHeight() + 4;
                }
            }

            float var22 = this.f1707 + this.getHeight() / 2.0F - var8 / 2.0F;
            C335.resetColor();
            tenacityBoldFont16.drawString(var7, this.f1706 + 3.0F + var20 + 3.5F, var22, var21);
            float var23 = this.f1706 + 7.0F + var20 + tenacityBoldFont16.getStringWidth(var7);
            float var12 = tenacityBoldFont16.getHeight() + 2;
            switch (this.f1716.getType()) {
                case "Microsoft":
                    C335.drawMicrosoftLogo(var23 + 2.0F, var22 - 1.0F, var12, 1.0F, 1.0F - var19);
                    break;
                case "Token":
                case "Mojang":
                    C335.resetColor();
                    C261.startBlend();
                    C335.color(-1, 1.0F - var19);
                    mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/mojang.png"));
                    Gui.drawModalRectWithCustomSizedTexture(
                        var23 + 2.0F, var22 - 1.0F, 0.0F, 0.0F, var12, var12, var12, var12
                    );
                    C335.resetColor();
                    break;
                case "Cracked":
                    Color var15 = C361.INSTANCE.getSideGui().getRedBadColor();
                    tenacityBoldFont14.drawString(
                        " Cracked", var23, var22 + 1.0F, C132.applyOpacity(var15, 1.0F - var19)
                    );
                    break;
                case "Not logged in":
                    tenacityBoldFont14.drawString(
                        "§bNot logged in", var23, var22 + 1.0F, C132.applyOpacity(-1, 1.0F - var19)
                    );
            }

            this.drawBan(this.f1706 + var20 + 6.5F, var22 + tenacityBoldFont16.getHeight() + 6.0F, 1.0F - var19);
            if (var9) {
                var22 += tenacityBoldFont14.getHeight() + 6;
            }

            C335.scaleEnd();
            String var24 = (this.f1721 ? "Hide" : "Show") + " credentials";
            this.f1720 = C427.isHovering(
                this.f1706 + 3.0F + var20 + 1.5F,
                var22 + tenacityBoldFont16.getHeight() + 6.0F - 2.0F,
                tenacityFont14.getStringWidth("§n" + var24) + 4.0F,
                tenacityFont14.getHeight() + 4,
                par0,
                par1
            );
            float var25 = this.f1721 ? (this.f1720 ? 0.75F : 0.5F) : (this.f1720 ? 0.5F : 0.35F);
            tenacityFont14.drawString(
                "§n" + var24,
                this.f1706 + 3.0F + var20 + 3.5F,
                var22 + tenacityBoldFont16.getHeight() + 6.0F,
                C132.applyOpacity(-1, var25)
            );
            this.f1722.setDirection(this.f1721 ? C155.FORWARDS : C155.BACKWARDS);
            if (this.f1721 || !this.f1722.isDone()) {
                float var26 = this.f1707 + 6.0F;
                float var16 = this.f1706 + 6.0F + var20;
                C335.scaleStart(this.f1706 + this.f1708 / 2.0F, this.f1707 + this.f1709 / 2.0F, 1.3F - 0.3F * var19);
                if (this.f1716.email != null) {
                    tenacityFont14.drawString("Email: " + this.f1716.email, var16, var26, C132.applyOpacity(-1, var19));
                    var26 += tenacityFont14.getHeight() + 4;
                }

                tenacityFont14.drawString(
                    "Password: " + this.f1716.password, var16, var26, C132.applyOpacity(-1, var19)
                );
                C335.scaleEnd();
            }

            if (!this.f1715) {
                if (C361.INSTANCE.getAltManager().currentSessionAlt == this.f1716) {
                    Color var27 = C361.INSTANCE.getSideGui().getGreenEnabledColor();
                    tenacityBoldFont14.drawString(
                        "Logged in",
                        this.f1706 + this.f1708 - (tenacityBoldFont14.getStringWidth("Logged in") + 5.0F),
                        this.f1707 + this.f1709 - (tenacityBoldFont14.getHeight() + 5),
                        var27
                    );
                } else if (C240.loadingAltRect == this) {
                    float var28 = iconFont16.getStringWidth("D");
                    float var30 = iconFont16.getHeight();
                    float var17 = this.f1706 + this.f1708 - (var28 + 5.0F);
                    float var18 = this.f1707 + this.f1709 - (var30 + 5.0F);
                    C335.rotateStartReal(
                        var17 + var28 / 2.0F,
                        var18 + var30 / 2.0F - 1.0F,
                        var28,
                        var30,
                        (float)(System.currentTimeMillis() % 1080L) / 3.0F
                    );
                    iconFont16.drawString("D", var17, var18, C132.applyOpacity(-1, 0.5F));
                    C335.rotateEnd();
                } else {
                    C3.AltState var29 = this.f1716.altState;
                    if (var29 == null) {
                        return;
                    }

                    String var31 = var29.getIcon();
                    iconFont16.drawString(
                        var31,
                        this.f1706 + this.f1708 - (iconFont16.getStringWidth(var31) + 5.0F),
                        this.f1707 + this.f1709 - (iconFont16.getHeight() + 5),
                        C132.applyOpacity(-1, 0.5F)
                    );
                }
            }
        }

        @Override
        public void mouseClicked(int par0, int par1, int par2) {
            if (this.f1714) {
                if (!this.f1721 && !this.f1715) {
                    if (this.f1716 == null) {
                        return;
                    }

                    boolean var4 = this.f1716.favorite;
                    this.f1717.mouseClicked(par0, par1, par2);
                    this.f1716.favorite = this.f1717.isEnabled();
                    if (this.f1716.favorite != var4) {
                        C420.markAltsDirty();
                    }
                }

                if (this.f1720) {
                    this.f1721 = !this.f1721;
                    return;
                }

                if (!this.f1717.isHovering() && this.f1713 && par2 == 0) {
                    if (!C240.f1422.hasTimeElapsed(400L) && C240.f1420 == this) {
                        C240.f1420.getAlt().loginAsync();
                        C240.loadingAltRect = this;
                        C240.f1420 = null;
                        return;
                    }

                    C240.f1420 = this;
                    C240.f1422.reset();
                    this.f1711 = !this.f1711;
                    C240.f1416 = true;
                    C240.f1426 = this;
                    if (Keyboard.isKeyDown(42) && C240.f1419 != null) {
                        C240.f1421 = C179.of(C240.f1419, this);
                    }

                    C240.f1418 = this.f1711;
                    C240.f1419 = C240.f1419 == this ? null : this;
                }
            }
        }

        @Override
        public void mouseReleased(int par0, int par1, int par2) {
        }

        public void drawAltHead(float par0, float par1, float par2) {
            C361.INSTANCE.getAltManager().getUtils().getHead(this.f1716);
            C261.startBlend();
            C335.setAlphaLimit(0.0F);
            mc.getTextureManager()
                .bindTexture(this.f1716.head != null ? this.f1716.head : new ResourceLocation("Tenacity/X-Steve.png"));
            Gui.drawModalRectWithCustomSizedTexture(par0, par1, 0.0F, 0.0F, par2, par2, par2, par2);
            C261.endBlend();
        }

        public void drawBan(float par0, float par1, float par2) {
            if (this.f1716.hypixelBan != null) {
                C115 var4 = this.f1716.hypixelBan;
                long var5 = var4.getUnbanDate() - System.currentTimeMillis();
                if (var5 > 0L) {
                    long var7 = var5 / 1000L % 60L;
                    long var9 = var5 / 60000L % 60L;
                    long var11 = var5 / 3600000L % 24L;
                    long var13 = var5 / 86400000L;
                    String var15 = var7 + "s";
                    if (var9 > 0L) {
                        var15 = var9 + "m " + var15;
                    }

                    if (var11 > 0L) {
                        var15 = var11 + "h " + var15;
                    }

                    if (var13 > 0L) {
                        var15 = var13 + "d " + var15;
                    }

                    tenacityFont14.drawString(
                        "§lBanned §ron Hypixel for §l" + var15, par0, par1, C132.applyOpacity(-1, par2 * 0.5F)
                    );
                } else if (var4.getUnbanDate() == 0L) {
                    tenacityFont14.drawString(
                        "§lBanned §ron Hypixel permanently", par0, par1, C132.applyOpacity(-1, par2 * 0.5F)
                    );
                }
            }
        }

        public float getX() {
            return this.f1706;
        }

        public float getY() {
            return this.f1707;
        }

        public float getWidth() {
            return this.f1708;
        }

        public float getHeight() {
            return this.f1709;
        }

        public Color getBackgroundColor() {
            return this.f1710;
        }

        public boolean isSelected() {
            return this.f1711;
        }

        public boolean isCurrentAccount() {
            return this.f1712;
        }

        public boolean isHovering() {
            return this.f1713;
        }

        public boolean isClickable() {
            return this.f1714;
        }

        public boolean isRemoveShit() {
            return this.f1715;
        }

        public C3 getAlt() {
            return this.f1716;
        }

        public C445 getFavoriteButton() {
            return this.f1717;
        }

        public C148 getHoverAnimation() {
            return this.f1718;
        }

        public C148 getSelectAnimation() {
            return this.f1719;
        }

        public boolean isHoveringCreds() {
            return this.f1720;
        }

        public boolean isShowCreds() {
            return this.f1721;
        }

        public C148 getCredsAnimation() {
            return this.f1722;
        }

        public void setX(float par0) {
            this.f1706 = par0;
        }

        public void setY(float par0) {
            this.f1707 = par0;
        }

        public void setWidth(float par0) {
            this.f1708 = par0;
        }

        public void setHeight(float par0) {
            this.f1709 = par0;
        }

        public void setBackgroundColor(Color par0) {
            this.f1710 = par0;
        }

        public void setSelected(boolean par0) {
            this.f1711 = par0;
        }

        public void setCurrentAccount(boolean par0) {
            this.f1712 = par0;
        }

        public void setHovering(boolean par0) {
            this.f1713 = par0;
        }

        public void setClickable(boolean par0) {
            this.f1714 = par0;
        }

        public void setRemoveShit(boolean par0) {
            this.f1715 = par0;
        }

        public void setAlt(C3 par0) {
            this.f1716 = par0;
        }

        public void setHoveringCreds(boolean par0) {
            this.f1720 = par0;
        }

        public void setShowCreds(boolean par0) {
            this.f1721 = par0;
        }

        public void setCredsAnimation(C148 par0) {
            this.f1722 = par0;
        }
    }
}
