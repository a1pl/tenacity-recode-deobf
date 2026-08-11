package dev.tenacity;

import java.util.ArrayList;
import java.util.List;

public class C182 extends C67 {
    private final List<C179<String, String>> f1071 = new ArrayList<>();

    public C182() {
        this.setHeight(135.0F);
        this.f1071.add(C179.of("1", "Type the email and password either as a combo or in each respective field"));
        this.f1071.add(C179.of("2", "Click the microsoft login button"));
        this.f1071.add(C179.of("3", "Your browser will open with a microsoft login panel"));
        this.f1071
            .add(
                C179.of(
                    "INFO",
                    "Make sure that you are logged out of all microsoft accounts so that you are prompted with a login panel"
                )
            );
        this.f1071.add(C179.of("4", "The email and password will be copied to the clipboard"));
        this.f1071.add(C179.of("5", "Follow all the steps Microsoft gives you to log into your account"));
        this.f1071.add(C179.of("6", "Enjoy! You are now logged in to your microsoft account"));
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.setHeight(119.0F);
        super.drawScreen(par0, par1);
        tenacityBoldFont26.drawCenteredString(
            "How to use Microsoft Login",
            this.getX() + this.getWidth() / 2.0F,
            this.getY() + 4.0F,
            C132.applyOpacity(-1, 0.75F)
        );
        float var3 = this.getY() + tenacityBoldFont32.getHeight() + 8.0F;

        for (C179 var5 : this.f1071) {
            if (((String)var5.getFirst()).equals("INFO")) {
                tenacityFont16.drawCenteredString(
                    "Make sure that you are logged out of all microsoft accounts so that you are",
                    this.getX() + this.getWidth() / 2.0F,
                    var3,
                    C132.applyOpacity(-1, 0.75F)
                );
                var3 += tenacityBoldFont16.getHeight() + 4;
                tenacityFont16.drawCenteredString(
                    "prompted with a new login panel",
                    this.getX() + this.getWidth() / 2.0F,
                    var3,
                    C132.applyOpacity(-1, 0.75F)
                );
                var3 += tenacityBoldFont16.getHeight() + 6;
            } else {
                tenacityBoldFont16.drawString(
                    (String)var5.getFirst() + ". ", this.getX() + 12.0F, var3, C132.applyOpacity(-1, 0.5F)
                );
                tenacityFont16.drawString(
                    (String)var5.getSecond(),
                    this.getX() + tenacityBoldFont16.getStringWidth((String)var5.getFirst() + ". ") + 14.0F,
                    var3,
                    C132.applyOpacity(-1, 0.35F)
                );
                var3 += tenacityBoldFont16.getHeight() + 6;
            }
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
