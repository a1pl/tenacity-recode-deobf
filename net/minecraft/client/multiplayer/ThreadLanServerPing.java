package net.minecraft.client.multiplayer;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ThreadLanServerPing extends Thread {
    private static final AtomicInteger field_148658_a = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    private final String motd;
    private final DatagramSocket socket;
    private boolean isStopping = true;
    private final String address;

    public ThreadLanServerPing(String par0, String par1) throws IOException {
        super("LanServerPinger #" + field_148658_dev.tenacity.incrementAndGet());
        this.motd = par0;
        this.address = par1;
        this.setDaemon(true);
        this.socket = new DatagramSocket();
    }

    @Override
    public void run() {
        String var1 = getPingResponse(this.motd, this.address);
        byte[] var2 = var1.getBytes();

        while (!this.isInterrupted() && this.isStopping) {
            try {
                InetAddress var3 = InetAddress.getByName("224.0.2.60");
                DatagramPacket var4 = new DatagramPacket(var2, var2.length, var3, 4445);
                this.socket.send(var4);
            } catch (IOException var6) {
                logger.warn("LanServerPinger: " + var6.getMessage());
                break;
            }

            try {
                sleep(1500L);
            } catch (InterruptedException var5) {
            }
        }
    }

    @Override
    public void interrupt() {
        super.interrupt();
        this.isStopping = false;
    }

    public static String getPingResponse(String par0, String par1) {
        return "[MOTD]" + par0 + "[/MOTD][AD]" + par1 + "[/AD]";
    }

    public static String getMotdFromPingResponse(String par0) {
        int var1 = par0.indexOf("[MOTD]");
        if (var1 < 0) {
            return "missing no";
        }

        int var2 = par0.indexOf("[/MOTD]", var1 + "[MOTD]".length());
        return var2 < var1 ? "missing no" : par0.substring(var1 + "[MOTD]".length(), var2);
    }

    public static String getAdFromPingResponse(String par0) {
        int var1 = par0.indexOf("[/MOTD]");
        if (var1 < 0) {
            return null;
        }

        int var2 = par0.indexOf("[/MOTD]", var1 + "[/MOTD]".length());
        if (var2 >= 0) {
            return null;
        }

        int var3 = par0.indexOf("[AD]", var1 + "[/MOTD]".length());
        if (var3 < 0) {
            return null;
        }

        int var4 = par0.indexOf("[/AD]", var3 + "[AD]".length());
        return var4 < var3 ? null : par0.substring(var3 + "[AD]".length(), var4);
    }
}
