package dev.tenacity;

import java.awt.Color;

public enum C134 {
    SUCCESS(new Color(20, 250, 90), "o"),
    DISABLE(new Color(255, 30, 30), "p"),
    INFO(Color.WHITE, "m"),
    WARNING(Color.YELLOW, "r");

    private final Color f791;
    private final String f792;

    public Color getColor() {
        return this.f791;
    }

    public String getIcon() {
        return this.f792;
    }

    C134(Color par2, String par3) {
        this.f791 = par2;
        this.f792 = par3;
    }
}
