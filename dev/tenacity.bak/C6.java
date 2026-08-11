package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C6 extends GuiScreen {
    public static final C358 drag = new C358(40.0F, 40.0F);
    public static boolean searching = false;
    private final Color f28 = new Color(30, 31, 35);
    private final Color f29 = new Color(47, 49, 54);
    private final Color f30 = new Color(68, 71, 78);
    private final List<C455> f31 = new ArrayList<>();
    private final List<C444> f32 = new ArrayList() {
        {
            for (C16 var5 : C16.values()) {
                this.add(new C285(var5));
            }
        }
    };
    public float rectHeight = 255.0F;
    public float rectWidth = 370.0F;
    private C16 f33 = C16.COMBAT;
    private C148 f34;
    private C148 f35;
    private C306 f36;
    private HashMap<C16, ArrayList<C137>> f37;
    private boolean f38 = true;
    public boolean typing;
    private float f39 = 0.0F;
    private final List<C137> f40 = new ArrayList<>();
    private final List<String> f41 = new ArrayList<>();
    private String f42;

    public void drawBigRect() {
        float var1 = drag.getX();
        float var2 = drag.getY();
        if (!this.f34.isDone()) {
            var1 -= this.width + this.rectWidth / 2.0F;
            var1 += (this.width + this.rectWidth / 2.0F) * this.f34.getOutput().floatValue();
        } else if (this.f34.getDirection().equals(C155.BACKWARDS)) {
            return;
        }

        C441.drawRound(var1, var2, this.rectWidth, this.rectHeight, 10.0F, Color.BLACK);
    }

    @Override
    public void onDrag(int par0, int par1) {
        if (this.f38) {
            drag.setX(this.width / 2.0F - this.rectWidth / 2.0F);
            drag.setY(this.height / 2.0F - this.rectHeight / 2.0F);
            this.f38 = false;
        }

        drag.onDraw(par0, par1);
        C361.INSTANCE.getSideGui().onDrag(par0, par1);
    }

    @Override
    public void initGui() {
        if (this.f38) {
            drag.setX(this.width / 2.0F - this.rectWidth / 2.0F);
            drag.setY(this.height / 2.0F - this.rectHeight / 2.0F);
            this.f38 = false;
        }

        if (this.f36 == null) {
            this.f36 = new C306();
        }

        C361.INSTANCE.getSideGui().initGui();
        C361.INSTANCE.getSearchBar().initGui();
        C454 var1 = C361.INSTANCE.getModuleCollection().getModule(C454.class);
        this.f33 = var1.getActiveCategory();
        this.f32.forEach(C444::initGui);
        this.f34 = new C326(300, 1.0);
        this.f35 = new C326(250, 1.0);
        if (this.f37 != null) {
            this.f37.forEach((par0, par1) -> par1.forEach(C137::initGui));
        }

        this.f36.initGui();
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        if (par1 == 1 && !this.typing) {
            if (C361.INSTANCE.getSearchBar().isFocused()) {
                C361.INSTANCE.getSearchBar().getSearchField().setText("");
                C361.INSTANCE.getSearchBar().getSearchField().setFocused(false);
                return;
            }

            if (C361.INSTANCE.getSideGui().isFocused()) {
                C361.INSTANCE.getSideGui().setFocused(false);
                return;
            }

            C361.INSTANCE.getSearchBar().getOpenAnimation().setDirection(C155.BACKWARDS);
            this.f34.setDirection(C155.BACKWARDS);
            C454 var3 = C361.INSTANCE.getModuleCollection().getModule(C454.class);
            var3.setActiveCategory(this.f33);
        }

        C361.INSTANCE.getSideGui().keyTyped(par0, par1);
        C361.INSTANCE.getSearchBar().keyTyped(par0, par1);
        this.f36.keyTyped(par0, par1);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        if (!C344.reloadModules && this.f37 != null) {
            this.typing = this.f36.isTyping()
                || C361.INSTANCE.getSideGui().isFocused() && C361.INSTANCE.getSideGui().isTyping()
                || C361.INSTANCE.getSearchBar().isTyping();
            if (C454.walk.isEnabled() && !this.typing) {
                C232.updateStates();
            }

            boolean var19 = C361.INSTANCE.getSideGui().isFocused();
            int var20 = var19 ? 0 : par0;
            int var21 = var19 ? 0 : par1;
            this.f39 = 0.0F;
            drag.onDraw(var20, var21);
            float var22 = drag.getX();
            float var24 = drag.getY();
            if (!this.f34.isDone()) {
                var22 -= this.width + this.rectWidth / 2.0F;
                var22 += (this.width + this.rectWidth / 2.0F) * this.f34.getOutput().floatValue();
            } else if (this.f34.getDirection().equals(C155.BACKWARDS)) {
                mc.displayGuiScreen(null);
                return;
            }

            C441.drawRound(var22, var24, this.rectWidth, this.rectHeight, 10.0F, this.f28);
            float var25 = 100.0F - 55.0F * this.f35.getOutput().floatValue();
            boolean var26 = C427.isHovering(var22, var24, var25, this.rectHeight, var20, var21);
            boolean var11 = C361.INSTANCE.getSearchBar().isFocused();
            if (this.f35.isDone()) {
                this.f35.setDirection(var26 && !var11 ? C155.BACKWARDS : C155.FORWARDS);
            }

            C441.drawRound(
                var22, var24, 100.0F - 55.0F * this.f35.getOutput().floatValue(), this.rectHeight, 10.0F, this.f29
            );
            this.adjustWidth(55.0F - 55.0F * this.f35.getOutput().floatValue());
            C417.initStencilToWrite();
            Gui.drawRect2(var22, var24, 100.0F - 55.0F * this.f35.getOutput().floatValue(), this.rectHeight, -1);
            C417.readStencilBuffer(1);
            GL11.glEnable(3042);
            mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/modernlogo.png"));
            Gui.drawModalRectWithCustomSizedTexture(
                var22 + 9.0F + 3.0F * this.f35.getOutput().floatValue(),
                var24 + 6.0F,
                0.0F,
                0.0F,
                20.5F,
                20.5F,
                20.5F,
                20.5F
            );
            GL11.glDisable(3042);
            Gui.drawRect2(
                var22 + 10.0F, var24 + 35.0F, 80.0F - 55.0F * this.f35.getOutput().floatValue(), 1.0, this.f30.getRGB()
            );
            float var12 = 10.0F * this.f35.getOutput().floatValue();
            C150.tenacityFont20.drawString("Tenacity", var22 + 35.0F + var12, var24 + 13.0F, -1);
            C150.tenacityFont14
                .drawString(
                    "5.12.6",
                    var22 + 41.0F + C150.tenacityFont18.getStringWidth("Tenacity") + var12,
                    var24 + 15.5F,
                    new Color(98, 98, 98)
                );
            byte var13 = 0;

            for (C444 var15 : this.f32) {
                var15.x = var22 + 8.0F + 4.0F * this.f35.getOutput().floatValue();
                var15.y = var24 + 50.0F + var13;
                C285 var16 = (C285)var15;
                var16.expandAnimation = this.f35;
                var16.currentCategory = var11 ? null : this.f33;
                var15.drawScreen(var20, var21);
                var13 += 30;
            }

            C417.uninitStencilBuffer();
            float var27 = 100.0F - 55.0F * this.f35.getOutput().floatValue();
            C417.initStencilToWrite();
            C441.drawRound(var22, var24, this.rectWidth, this.rectHeight, 10.0F, this.f28);
            C417.readStencilBuffer(1);
            this.f36.x = var22 + var27 + 10.0F;
            this.f36.y = var24 + 20.0F;
            this.f36.bigRecty = var24;
            this.f36.modules = this.getModuleRects(this.f33);
            this.f36.currentCategory = var11 ? null : this.f33;
            this.f36.expandAnim = this.f35;
            this.f36.drawScreen(var20, var21);
            C417.uninitStencilBuffer();
            C165 var28 = C361.INSTANCE.getSideGui();
            var28.getOpenAnimation().setDirection(this.f34.getDirection());
            var28.drawScreen(par0, par1);
            C4 var29 = C361.INSTANCE.getSearchBar();
            var29.setAlpha(
                this.f34.getOutput().floatValue() * (1.0F - var28.getClickAnimation().getOutput().floatValue())
            );
            var29.drawScreen(var20, var21);

            for (C455 var18 : this.f31) {
                var18.drawScreen(var20, var21);
            }

            this.rectWidth = 370.0F + this.f39;
        } else {
            if (this.f37 == null) {
                this.f37 = new HashMap<>();
            } else {
                this.f37.clear();
            }

            for (C16 var7 : C16.values()) {
                ArrayList var8 = new ArrayList();

                for (C73 var10 : C361.INSTANCE.getModuleCollection().getModulesInCategory(var7)) {
                    var8.add(new C137(var10));
                }

                this.f37.put(var7, var8);
            }

            this.f37.forEach((par0x, par1x) -> par1x.forEach(C137::initGui));
            this.f36.refreshSettingMap();
            C344.reloadModules = false;
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        float var4 = 400.0F;
        double var5 = drag.getX();
        double var7 = drag.getY();
        boolean var9 = C427.isHovering((float)var5, (float)var7, var4, 20.0F, par0, par1);
        if (!C361.INSTANCE.getSideGui().isFocused()) {
            drag.onClick(par0, par1, par2, var9);
            this.f31
                .removeIf(
                    par0x -> par0x.fadeAnimation.isDone() && par0x.fadeAnimation.getDirection().equals(C155.BACKWARDS)
                );
            C455 var10 = new C455();
            var10.x = par0;
            var10.y = par1;
            this.f31.add(var10);

            for (C444 var12 : this.f32) {
                var12.mouseClicked(par0, par1, par2);
                if (var12.hovering) {
                    this.f33 = ((C285)var12).category;
                    return;
                }
            }

            this.f36.mouseClicked(par0, par1, par2);
        }

        C361.INSTANCE.getSideGui().mouseClicked(par0, par1, par2);
        C361.INSTANCE.getSearchBar().mouseClicked(par0, par1, par2);
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        if (!C361.INSTANCE.getSideGui().isFocused()) {
            drag.onRelease(par2);
            this.f36.mouseReleased(par0, par1, par2);
        }

        C361.INSTANCE.getSideGui().mouseReleased(par0, par1, par2);
        C361.INSTANCE.getSearchBar().mouseReleased(par0, par1, par2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    public void adjustWidth(float par0) {
        this.f39 += par0;
    }

    public List<C137> getModuleRects(C16 par0) {
        if (!C361.INSTANCE.getSearchBar().isFocused()) {
            return this.f37.get(par0);
        }

        String var2 = C361.INSTANCE.getSearchBar().getSearchField().getText();
        if (var2.equals(this.f42)) {
            return this.f40;
        }

        this.f42 = var2;
        List var3 = this.f37.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
        this.f40.clear();
        var3.forEach(par1 -> {
            this.f41.clear();
            C73 var3x = par1.module;
            this.f41.add(var3x.getName());
            this.f41.add(var3x.getCategory().name);
            if (!var3x.getAuthor().isEmpty()) {
                this.f41.add(var3x.getAuthor());
            }

            for (C41 var5 : var3x.getSettingsList()) {
                this.f41.add(var5.name);
            }

            par1.setSearchScore(FuzzySearch.extractOne(var2, this.f41).getScore());
        });
        this.f40
            .addAll(
                var3.stream()
                    .filter(par0x -> par0x.getSearchScore() > 60)
                    .sorted(Comparator.comparingInt(C137::getSearchScore).reversed())
                    .collect(Collectors.toList())
            );
        return this.f40;
    }
}
