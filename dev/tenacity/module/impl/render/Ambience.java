package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.util.Random;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.WorldInfo;

public class Ambience extends Module {
    private final NumberSetting f1283 = new NumberSetting("Time", 12000.0, 24000.0, 0.0, 1000.0);
    private final ModeSetting f1284 = new ModeSetting("Weather", "Clear", "Rain", "Thunder", "Clear", "Snow", "Don't Change");
    public static boolean overrideSnow = false;
    private final int f1285 = (300 + new Random().nextInt(600)) * 20;
    String mode = "";

    public Ambience() {
        super("Ambience", Category.RENDER, "world time");
        this.addSettings(this.f1283, this.f1284);
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        if (mc.theWorld != null) {
            WorldInfo var2 = mc.theWorld.getWorldInfo();
            if (mc.isSingleplayer()) {
                WorldServer var3 = MinecraftServer.getServer().worldServers[0];
                var2 = var3.getWorldInfo();
            }

            mc.theWorld.setWorldTime(this.f1283.getValue().longValue());
            switch (this.f1284.getMode()) {
                case "Clear":
                    var2.setCleanWeatherTime(this.f1285);
                    var2.setRainTime(0);
                    var2.setThunderTime(0);
                    var2.setRaining(false);
                    var2.setThundering(false);
                    break;
                case "Rain":
                    var2.setRainTime(Integer.MAX_VALUE);
                    var2.setThunderTime(Integer.MAX_VALUE);
                    var2.setRaining(true);
                    var2.setThundering(false);
                    break;
                case "Thunder":
                    var2.setCleanWeatherTime(0);
                    var2.setRainTime(Integer.MAX_VALUE);
                    var2.setThunderTime(Integer.MAX_VALUE);
                    var2.setRaining(true);
                    var2.setThundering(true);
                    break;
                case "Don't Change":
                    this.mode = "Don't Change";
                    break;
                case "Snow":
                    var2.setCleanWeatherTime(0);
                    var2.setRainTime(Integer.MAX_VALUE);
                    var2.setThunderTime(Integer.MAX_VALUE);
                    var2.setRaining(true);
                    var2.setThundering(false);
            }

            overrideSnow = this.f1284.is("Snow");
        }
    }

    @Override
    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        if (par0.getPacket() instanceof S03PacketTimeUpdate) {
            par0.cancel();
        }
    }

    @Override
    public void onDisable() {
        overrideSnow = false;
        super.onDisable();
    }
}
