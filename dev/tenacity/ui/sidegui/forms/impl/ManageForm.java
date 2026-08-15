package dev.tenacity.ui.sidegui.forms.impl;
import dev.tenacity.ui.sidegui.utils.ActionButton;
import dev.tenacity.ui.sidegui.utils.CloudData;
import dev.tenacity.ui.sidegui.utils.DropdownObject;
import dev.tenacity.utils.objects.TextField;

import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.Client;
import dev.tenacity.utils.client.TenacityViaPlatform;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.ui.sidegui.forms.Form;
import dev.tenacity.ui.sidegui.utils.CloudDataAPI;
import java.awt.Color;

public class ManageForm extends Form {
    private boolean f755;
    private CloudData f756;
    private final ActionButton f757 = new ActionButton("Update");
    private final ActionButton f758 = new ActionButton("Delete");
    private final DropdownObject f759 = new DropdownObject("File");
    private final TextField f760 = new TextField(tenacityFont18);
    private final String f761;
    private boolean f762 = false;

    public ManageForm(String par0) {
        super("Edit " + par0);
        this.f761 = par0;
        this.setWidth(404.0F);
        this.setHeight(175.0F);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.f760.keyTyped(par0, par1);
    }

    @Override
    public void drawScreen(int par0, int par1) {
        super.drawScreen(par0, par1);
        float var3 = this.getX() + tenacityBoldFont40.getStringWidth(this.getTitle()) + 15.0F;
        float var4 = this.getY() + 3.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont40.getHeight()) + 2.0F;
        tenacityFont16.drawString(
            "Choose to either update or delete your " + this.f761.toLowerCase(),
            var3,
            var4,
            ColorUtil.applyOpacity(this.getTextColor(), 0.5F)
        );
        tenacityBoldFont16.drawString(
            this.f756.getName(),
            this.getX() + 5.0F,
            this.getY() + 5.5F + tenacityBoldFont40.getHeight(),
            this.getAccentColor()
        );
        float var5 = this.getSpacing() * 3.0F;
        float var6 = (this.getWidth() - var5) * 0.7F;
        float var7 = (this.getWidth() - var5) * 0.3F;
        float var8 = this.getX() + this.getSpacing();
        float var9 = this.getY() + 40.0F;
        float var10 = this.getHeight() - (40.0F + this.getSpacing());
        RoundedUtil.drawRound(
            this.getX() + this.getSpacing(),
            this.getY() + 40.0F,
            var6,
            var10,
            5.0F,
            ColorUtil.tripleColor(29, this.getAlpha())
        );
        tenacityBoldFont26.drawString("Update", var8 + 5.0F, var9 + 3.0F, this.getTextColor());
        Color var11 = ColorUtil.applyOpacity(Color.WHITE, 0.0F);
        this.f760.setWidth(var6 - 10.0F);
        this.f760.setXPosition(var8 + 5.0F);
        this.f760.setYPosition(var9 + (this.f755 ? 65 : 45));
        this.f760.setTextAlpha(this.getAlpha());
        this.f760.setMaxStringLength(210);
        this.f760.setHeight(this.f755 ? 18.0F : 20.0F);
        this.f760.setFont(tenacityFont16);
        this.f760.setFill(ColorUtil.tripleColor(17, this.getAlpha()));
        this.f760.setOutline(var11);
        this.f760.drawTextBox();
        tenacityFont18.drawString(
            "Description",
            this.f760.getXPosition(),
            this.f760.getYPosition() - (tenacityFont18.getHeight() + 5),
            this.getTextColor()
        );
        this.f757.setBypass(true);
        this.f757.setWidth(70.0F);
        this.f757.setHeight(15.0F);
        this.f757.setBold(true);
        this.f757.setX(var8 + var6 / 2.0F - this.f757.getWidth() / 2.0F);
        this.f757.setY(var9 + var10 - (this.f757.getHeight() + this.getSpacing()));
        this.f757.setAlpha(this.getAlpha());
        this.f757.setClickAction(() -> {
            this.getUploadAction().accept(this.f759.getSelection(), this.f760.getText());
            Client.INSTANCE.getSideGui().displayForm(null);
        });
        this.f757.drawScreen(par0, par1);
        if (this.f762) {
            tenacityFont16.drawCenteredStringWithShadow(
                "Error please fill out the required fields",
                this.f757.getX() + this.f757.getWidth() / 2.0F,
                this.f757.getY() - (tenacityFont16.getHeight() + 5),
                Client.INSTANCE.getSideGui().getRedBadColor().getRGB()
            );
        }

        if (this.f755) {
            tenacityFont16.drawString(
                "Update the script with one of your local scripts",
                var8 + 10.0F + tenacityBoldFont26.getStringWidth("Update"),
                var9 + 4.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont26.getHeight()),
                ColorUtil.applyOpacity(this.getTextColor(), 0.5F)
            );
            this.f759.setWidth(160.0F);
            this.f759.setHeight(18.0F);
            this.f759.setY(var9 + 25.0F);
            this.f759.setX(var8 + var6 / 2.0F - this.f759.getWidth() / 2.0F);
            this.f759.setAlpha(this.getAlpha());
            this.f759.setBypass(true);
            this.f759.setAccentColor(this.getAccentColor());
            this.f759.drawScreen(par0, par1);
        } else {
            tenacityFont16.drawString(
                "Update the config with your current settings",
                var8 + 10.0F + tenacityBoldFont26.getStringWidth("Update"),
                var9 + 4.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont26.getHeight()),
                ColorUtil.applyOpacity(this.getTextColor(), 0.5F)
            );
        }

        float var12 = this.getX() + this.getSpacing() * 2.0F + var6;
        float var13 = this.getY() + 40.0F;
        float var14 = this.getHeight() - (40.0F + this.getSpacing());
        RoundedUtil.drawRound(
            var12, var13, var7, var14, 5.0F, new Color(251, 14, 14, (int)(255.0F * (0.22F * this.getAlpha())))
        );
        tenacityBoldFont26.drawString("Delete", var12 + 5.0F, var13 + 3.0F, this.getTextColor());
        iconFont26.drawString(
            "q", var12 + 10.0F + tenacityBoldFont26.getStringWidth("Delete"), var13 + 4.5F, this.getTextColor()
        );
        tenacityFont16.drawString(
            "Delete the " + this.f761.toLowerCase() + " from the",
            var12 + 5.0F,
            var13 + 22.0F,
            ColorUtil.applyOpacity(this.getTextColor(), 0.5F)
        );
        tenacityFont16.drawString(
            "cloud",
            var12 + 5.0F,
            var13 + 22.0F + tenacityFont16.getHeight() + 3.0F,
            ColorUtil.applyOpacity(this.getTextColor(), 0.5F)
        );
        this.f758.setWidth(70.0F);
        this.f758.setX(var12 + var7 / 2.0F - this.f758.getWidth() / 2.0F);
        this.f758.setHeight(15.0F);
        this.f758.setY(var13 + var14 - (this.f758.getHeight() + this.getSpacing()));
        this.f758.setAlpha(this.getAlpha());
        this.f758.setBypass(true);
        this.f758.setBold(true);
        this.f758.setColor(Client.INSTANCE.getSideGui().getRedBadColor());
        this.f758.setClickAction(() -> TenacityViaPlatform.runAsync(() -> {
            if (CloudDataAPI.deleteData(this.f756.getShareCode())) {
                NotificationManager.post(NotificationType.SUCCESS, "Success", "Deleted " + this.f761 + " from the cloud");
            } else {
                NotificationManager.post(NotificationType.DISABLE, "Error", "Failed to delete " + this.f761 + " from the cloud");
            }

            Client.INSTANCE.getSideGui().displayForm(null);
            Client.INSTANCE.getCloudDataManager().refreshData();
        }));
        this.f758.drawScreen(par0, par1);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.f759.mouseClicked(par0, par1, par2);
        this.f758.mouseClicked(par0, par1, par2);
        if (this.f759.isClosed()) {
            super.mouseClicked(par0, par1, par2);
            this.f760.mouseClicked(par0, par1, par2);
            if (HoveringUtil.isHovering(
                this.f757.getX(), this.f757.getY(), this.f757.getWidth(), this.f757.getHeight(), par0, par1
            )) {
                String var4 = this.f760.getText();
                String[] var5 = var4.split(" ");
                boolean var6 = var4.length() > 35 && var5.length <= 1;
                if (!this.f760.getText().isEmpty() && !var6) {
                    this.f762 = false;
                    this.f757.mouseClicked(par0, par1, par2);
                } else {
                    this.f762 = true;
                }
            }
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    @Override
    public void clear() {
    }

    public void setup(CloudData par0, boolean par1) {
        this.f755 = par1;
        this.f756 = par0;
        this.f760.setMaxStringLength(210);
        this.f760.setText(par0.getDescription());
        if (par1) {
            this.f759.setupOptions(Client.INSTANCE.getScriptManager().getScriptFileNameList());
        }
    }
}
