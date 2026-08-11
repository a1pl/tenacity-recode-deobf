package dev.tenacity.module.impl.display;


import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.Module;
import java.awt.Color;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public class PlayerList extends Module {
    private final Dragging f2425 = Client.INSTANCE.createDrag(this, "playerList", 4.0F, 30.0F);

    public PlayerList() {
        super("PlayerList", Category.RENDER, "Displays a list of players in your world");
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        if (mc.thePlayer != null && mc.theWorld != null) {
            List var2 = mc.theWorld
                .playerEntities
                .stream()
                .filter(par0x -> par0x != null && !par0x.isDead)
                .collect(Collectors.toList());
            float var3 = 35 + (var2.size() - 1) * (tenacityFont16.getHeight() + 8);
            float var4 = 175.0F;
            float var5 = this.f2425.getX();
            float var6 = this.f2425.getY();
            this.f2425.setWidth(var4 - 6.0F);
            this.f2425.setHeight(var3);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            Gui.drawRect2(var5, var6, var4 - 6.0F, var3, new Color(0, 0, 0, 60).getRGB());
            Gui.drawRect2(var5, var6, var4 - 6.0F, 1.0, HUDMod.getClientColors().getFirst().getRGB());
            Gui.drawRect2(var5 + 4.0F, var6 + 17.0F, var4 - 14.0F, 0.5, -5592406);
            tenacityBoldFont22.drawString("Player List", var5 + 4.0F, var6 + 5.0F, -1, true);
            tenacityFont18.drawString(
                String.valueOf(var2.size() + 1),
                var5 + var4 - tenacityFont18.getStringWidth(String.valueOf(var2.size() + 1)) - 10.0F,
                var6 + 6.0F,
                -1,
                true
            );
            var6 += 18.0F;

            for (int var7 = 0; var7 < var2.size(); var7++) {
                EntityPlayer var8 = (EntityPlayer)var2.get(var7);
                this.m2442(var8, var7, var5, var6);
            }
        }
    }

    private void m2442(EntityPlayer par0, int par1, float par2, float par3) {
        float var5 = tenacityFont16.getHeight() + 8;
        float var6 = par1 * var5;
        float var7 = MathHelper.clamp_float(
            (par0.getHealth() + par0.getAbsorptionAmount()) / (par0.getMaxHealth() + par0.getAbsorptionAmount()),
            0.0F,
            1.0F
        );
        Color var8 = var7 > 0.75
            ? new Color(66, 246, 123)
            : (var7 > 0.5 ? new Color(228, 255, 105) : (var7 > 0.35 ? new Color(236, 100, 64) : new Color(255, 65, 68)));
        String var9 = (int)MathUtils.round(var7 * 100.0F, 0.01) + "%";
        tenacityFont16.drawStringWithShadow(
            "§f§l" + par0.getName() + "§r " + var9,
            par2 + 18.0F,
            par3 + var6 + tenacityFont16.getMiddleOfBox(var5),
            var8
        );
        float var10 = par2 + 4.0F;
        float var11 = 32.0F;
        float var12 = par3 + var6 + var5 / 2.0F - 6.0F;
        float var13 = 0.35F;
        RenderUtil.resetColor();
        RenderUtil.scaleStart(var10, var12, var13);
        mc.getTextureManager().bindTexture(((AbstractClientPlayer)par0).getLocationSkin());
        Gui.drawTexturedModalRect(var10, var12, (int)var11, (int)var11, (int)var11, (int)var11);
        RenderUtil.scaleEnd();
        if (par0 == mc.thePlayer) {
            tenacityFont18.drawStringWithShadow(
                "*",
                par2 + 139.0F - tenacityFont18.getStringWidth("*"),
                par3 + var6 + 6.75F,
                HUDMod.getClientColors().getFirst().getRGB()
            );
        }
    }
}
