package dev.tenacity;

public class C113 {
    public static String getLastEditedTime(String par0) {
        long var1 = Long.parseLong(par0);
        long var3 = System.currentTimeMillis() / 1000L - var1;
        if (var3 < 60L) {
            return "Just now";
        }

        var3 = (long)C42.round((float)var3 / 60.0F, 0);
        if (var3 < 60L) {
            return var3 + (var3 > 1L ? " minutes " : " minute ") + "ago";
        }

        var3 = (long)C42.round((float)var3 / 60.0F, 0);
        if (var3 < 24L) {
            return var3 + (var3 > 1L ? " hours " : " hour ") + "ago";
        }

        var3 = (long)C42.round((float)var3 / 24.0F, 0);
        return var3 + (var3 > 1L ? " days " : " day ") + "ago";
    }

    public static void refreshCloud() {
        if (C361.INSTANCE.getSideGui().getPanels() != null) {
            C362 var0 = (C362)C361.INSTANCE.getSideGui().getPanels().get("Configs");
            var0.refresh();
            C260 var1 = (C260)C361.INSTANCE.getSideGui().getPanels().get("Scripts");
            var1.refresh();
        }
    }
}
