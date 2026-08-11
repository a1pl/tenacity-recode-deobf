package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;

public class C165 implements C294 {
    private boolean f964;
    private float f965;
    private float f966;
    private final C148 f967 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private final C148 f968 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private final C148 f969 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private C367 f970 = new C367();
    private HashMap<String, C224> f971;
    private HashMap<String, C290> f972;
    private static C290 f973;
    private final List<C24> f974 = new ArrayList<>();
    public boolean typing = false;
    private final Color f975 = new Color(70, 220, 130);
    private final Color f976 = new Color(209, 56, 56);
    private final C148 f977 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private C358 f978;
    private C313 f979;
    private float f980 = 0.0F;
    private boolean f981;

    @Override
    public void onDrag(int par0, int par1) {
        if (this.f978 != null) {
            this.f978.onDraw(par0, par1);
        }
    }

    @Override
    public void initGui() {
        if (this.f971 == null) {
            this.f971 = new HashMap<>();
            this.f971.put("Search", new C396());
            this.f971.put("Info", new C303());
            this.f971.put("Configs", new C362());
            this.f971.put("Scripts", new C260());
        }

        if (this.f972 == null) {
            this.f972 = new HashMap<>();
            this.f972.put("Upload Script", new C437("Script"));
            this.f972.put("Upload Config", new C437("Config"));
            this.f972.put("Edit Script", new C126("Script"));
            this.f972.put("Edit Config", new C126("Config"));
            this.f972.put("Save Config", new C252());
        }

        this.f970.initGui();
        this.f971.values().forEach(C294::initGui);
        this.f964 = false;
        f973 = null;
        this.f979 = new C313();
        this.f965 = 550.0F;
        this.f966 = 350.0F;
        ScaledResolution var1 = new ScaledResolution(mc);
        this.f978 = new C358(var1.getScaledWidth() - 40, var1.getScaledHeight() / 2.0F - this.f966 / 2.0F);
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.f964) {
            if (f973 != null) {
                f973.keyTyped(par0, par1);
                if (par1 == 1) {
                    this.f977.setDirection(C155.BACKWARDS);
                    f973.clear();
                }

                return;
            }

            this.f970.keyTyped(par0, par1);
            if (par1 == 1) {
                if (this.f970.searchField.isFocused() || !this.f970.searchField.getText().equals("")) {
                    this.f970.setCurrentPanel(this.f970.getCarouselButtons().getCurrentButton());
                }

                this.f970.searchField.setText("");
                this.f970.searchField.setFocused(false);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        ScaledResolution var3 = new ScaledResolution(mc);
        C298 var4 = (C298)C361.INSTANCE.getModuleCollection().get(C298.class);
        C179 var5 = C298.getClientColors();
        this.f969.setDirection(this.f964 ? C155.FORWARDS : C155.BACKWARDS);
        if (this.f980 == 0.0F) {
            this.f980 = this.f978.getX();
        } else if (this.f969.isDone()) {
            this.f980 = this.f978.getX();
        }

        if (this.f969.getDirection().forwards() && !this.f969.isDone()) {
            this.f978
                .setX(
                    C42.interpolateFloat(
                        this.f980, var3.getScaledWidth() / 2.0F - this.f965 / 2.0F, this.f969.getOutput()
                    )
                );
        } else {
            this.f978.setX(C42.interpolateFloat(this.f978.getInitialX(), this.f980, this.f969.getOutput()));
        }

        float var6 = C42.interpolateFloat(var3.getScaledWidth(), this.f978.getX(), this.f967.getOutput());
        float var7 = this.f978.getY();
        boolean var8 = isHovering(var6, var7, this.f965, this.f966, par0, par1);
        if (this.f969.isDone()) {
            this.f968.setDirection(!var8 && !this.f964 ? C155.BACKWARDS : C155.FORWARDS);
        }

        if (this.f969.finished(C155.FORWARDS)) {
            this.f981 = this.f978.getX() + this.f965 / 2.0F + this.f965 / 4.0F > var3.getScaledWidth();
            this.f968.setDirection(this.f981 ? C155.BACKWARDS : this.f968.getDirection());
        } else {
            this.f981 = false;
        }

        Color var9 = C132.tripleColor(
            35, 0.7F + 0.25F * this.f968.getOutput().floatValue() + 0.05F * this.f969.getOutput().floatValue()
        );
        C441.drawRound(var6 + 0.625F, var7 + 0.625F, this.f965 - 1.25F, this.f966 - 1.25F, 5.0F, var9);
        float var10 = 0.25F + 0.15F * this.f968.getOutput().floatValue() + 0.6F * this.f969.getOutput().floatValue();
        this.f970.x = var6;
        this.f970.y = var7;
        this.f970.width = this.f965;
        this.f970.height = 36.0F;
        this.f970.alpha = var10;
        this.f970.drawScreen(par0, par1);
        this.typing = this.f970.searchField.isFocused() || !this.f970.searchField.getText().equals("") || f973 != null;
        if (this.f964) {
            if (this.f971.containsKey(this.f970.getCurrentPanel())) {
                C224 var11 = this.f971.get(this.f970.getCurrentPanel());
                if (var11 instanceof C396) {
                    ((C396)var11).setSearchType(this.f970.searchType.getSelection());
                }

                var11.setX(var6);
                var11.setY(var7 + this.f970.height);
                var11.setWidth(this.f965);
                var11.setHeight(this.f966 - this.f970.height);
                var11.setAlpha(var10);
                var11.drawScreen(par0, par1);
            }

            if (this.f977.finished(C155.BACKWARDS)) {
                f973 = null;
            }

            if (!this.f977.isDone() || this.f977.finished(C155.FORWARDS)) {
                float var12 = this.f977.getOutput().floatValue();
                C441.drawRound(
                    var6 + 0.625F,
                    var7 + 0.625F,
                    this.f965 - 1.25F,
                    this.f966 - 1.25F,
                    5.0F,
                    C132.applyOpacity(Color.BLACK, 0.4F * var12)
                );
                f973.setX(var6 + this.f965 / 2.0F - f973.getWidth() / 2.0F);
                f973.setY(var7 + this.f966 / 2.0F - f973.getHeight() / 2.0F);
                f973.setAlpha(var10 * var12);
                f973.drawScreen(par0, par1);
            }

            if (!C361.INSTANCE.getCloudDataManager().isRefreshing()) {
                this.f974.forEach(par2 -> par2.drawScreen(par0, par1));
            }
        }
    }

    public void drawForEffects(boolean par0) {
        ScaledResolution var2 = new ScaledResolution(mc);
        float var3 = C42.interpolateFloat(var2.getScaledWidth(), this.f978.getX(), this.f967.getOutput());
        float var4 = this.f978.getY();
        C441.drawRound(var3 + 0.625F, var4 + 0.625F, this.f965 - 1.25F, this.f966 - 1.25F, 5.0F, Color.BLACK);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = isHovering(this.f978.getX(), this.f978.getY(), this.f965, this.f966, par0, par1);
        if (!this.f964 && var4) {
            this.f964 = true;
        } else if (this.f964) {
            if (f973 != null) {
                f973.mouseClicked(par0, par1, par2);
                return;
            }

            boolean var5 = isHovering(this.f978.getX(), this.f978.getY(), this.f965, 40.0F, par0, par1);
            if (!this.f970.searchField.isFocused() && !this.f970.getCarouselButtons().isHovering()) {
                this.f978.onClick(par0, par1, par2, var5);
            }

            this.f970.mouseClicked(par0, par1, par2);
            if (this.f971.containsKey(this.f970.getCurrentPanel())) {
                this.f971.get(this.f970.getCurrentPanel()).mouseClicked(par0, par1, par2);
            }
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f978.onRelease(par2);
        if (this.f981) {
            this.f964 = false;
        }
    }

    public C260 getScriptPanel() {
        return (C260)this.f971.get("Scripts");
    }

    public C362 getConfigPanel() {
        return (C362)this.f971.get("Configs");
    }

    public void addTooltip(C24 par0) {
        if (!this.f974.contains(par0)) {
            this.f974.add(par0);
        }
    }

    public C290 displayForm(String par0) {
        if (par0 == null) {
            f973.clear();
            this.f977.setDirection(C155.BACKWARDS);
            return null;
        } else {
            f973 = this.f972.get(par0);
            this.f977.setDirection(C155.FORWARDS);
            return f973;
        }
    }

    public static boolean isHovering(float par0, float par1, float par2, float par3, int par4, int par5) {
        return f973 == null && C427.isHovering(par0, par1, par2, par3, par4, par5);
    }

    public boolean isFocused() {
        return this.f964;
    }

    public float getRectWidth() {
        return this.f965;
    }

    public float getRectHeight() {
        return this.f966;
    }

    public C148 getOpenAnimation() {
        return this.f967;
    }

    public C148 getHoverAnimation() {
        return this.f968;
    }

    public C148 getClickAnimation() {
        return this.f969;
    }

    public C367 getHotbar() {
        return this.f970;
    }

    public HashMap<String, C224> getPanels() {
        return this.f971;
    }

    public HashMap<String, C290> getForms() {
        return this.f972;
    }

    public List<C24> getTooltips() {
        return this.f974;
    }

    public boolean isTyping() {
        return this.typing;
    }

    public Color getGreenEnabledColor() {
        return this.f975;
    }

    public Color getRedBadColor() {
        return this.f976;
    }

    public C148 getFormFadeAnimation() {
        return this.f977;
    }

    public C358 getDrag() {
        return this.f978;
    }

    public C313 getTimerUtil() {
        return this.f979;
    }

    public float getAnimateX() {
        return this.f980;
    }

    public boolean isCanSnap() {
        return this.f981;
    }

    public void setFocused(boolean par0) {
        this.f964 = par0;
    }
}
