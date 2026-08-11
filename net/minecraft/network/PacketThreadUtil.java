package net.minecraft.network;

import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.src.Config;
import net.minecraft.util.IThreadListener;

public class PacketThreadUtil {
    public static int lastDimensionId = Integer.MIN_VALUE;

    public static <T extends INetHandler> void checkThreadAndEnqueue(Packet<T> par0, T par1, IThreadListener par2) throws ThreadQuickExitException {
        if (!par2.isCallingFromMinecraftThread()) {
            par2.addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    PacketThreadUtil.clientPreProcessPacket(par0);
                    par0.processPacket(par1);
                }
            });
            throw ThreadQuickExitException.INSTANCE;
        }

        clientPreProcessPacket(par0);
    }

    protected static void clientPreProcessPacket(Packet par0) {
        if (par0 instanceof S08PacketPlayerPosLook) {
            Config.getRenderGlobal().onPlayerPositionSet();
        }

        if (par0 instanceof S07PacketRespawn) {
            S07PacketRespawn var1 = (S07PacketRespawn)par0;
            lastDimensionId = var1.getDimensionID();
        } else if (par0 instanceof S01PacketJoinGame) {
            S01PacketJoinGame var2 = (S01PacketJoinGame)par0;
            lastDimensionId = var2.getDimension();
        } else {
            lastDimensionId = Integer.MIN_VALUE;
        }
    }
}
