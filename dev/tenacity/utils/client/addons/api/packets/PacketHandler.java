package dev.tenacity.utils.client.addons.api.packets;

import dev.tenacity.module.impl.mods.EntityCulling;
import dev.tenacity.module.Category;
import dev.tenacity.utils.text.TextStringBuilder;
import dev.tenacity.utils.client.addons.api.packets.clientbound.*;
import dev.tenacity.utils.client.addons.api.packets.serverbound.*;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.*;
import net.minecraft.network.play.server.*;

public class PacketHandler {

    public static CPacket convertServerBound(Packet<?> packet) {
        if (packet == null || packet.getClass().getSimpleName().startsWith("S")) {
            return null;
        }

        Class<?> mappedClass = PacketMappings.MINECRAFT_TO_SCRIPT_C.get(packet.getClass());
        if (mappedClass == null) {
            return new CPacket(packet);
        }

        if (packet instanceof C03PacketPlayer) {
            return new C03((C03PacketPlayer) packet);
        } else if (packet instanceof C01PacketChatMessage) {
            return new C01((C01PacketChatMessage) packet);
        } else if (packet instanceof C09PacketHeldItemChange) {
            return new C09((C09PacketHeldItemChange) packet);
        }

        try {
            return (CPacket) mappedClass.getConstructor(packet.getClass()).newInstance(packet);
        } catch (Exception e) {
            return new CPacket(packet);
        }
    }

    public static SPacket convertClientBound(Packet<?> packet) {
        Class<?> mappedClass = PacketMappings.MINECRAFT_TO_SCRIPT_S.get(packet.getClass());
        if (mappedClass == null) {
            return new SPacket(packet);
        }

        if (packet instanceof S3APacketTabComplete) {
            return new S3A((S3APacketTabComplete) packet);
        } else if (packet instanceof S23PacketBlockChange) {
            return new S23((S23PacketBlockChange) packet);
        }

        try {
            return (SPacket) mappedClass.getConstructor(packet.getClass()).newInstance(packet);
        } catch (Exception e) {
            return new SPacket(packet);
        }
    }

    public static Packet<?> convertCPacket(CPacket cPacket) {
        if (cPacket == null) {
            return null;
        }

        try {
            if (cPacket instanceof C0A) {
                return new C0APacketAnimation();
            } else if (cPacket instanceof C0B) {
                return ((C0B) cPacket).convert();
            } else if (cPacket instanceof C0D) {
                return ((C0D) cPacket).convert();
            } else if (cPacket instanceof C09) {
                return ((C09) cPacket).convert();
            } else if (cPacket instanceof C0E) {
                return ((C0E) cPacket).convert();
            } else if (cPacket instanceof C0F) {
                return ((C0F) cPacket).convert();
            } else if (cPacket instanceof C08) {
                return ((C08) cPacket).convert();
            } else if (cPacket instanceof C07) {
                return ((C07) cPacket).convert();
            } else if (cPacket instanceof C01) {
                return ((C01) cPacket).convert();
            } else if (cPacket instanceof C02) {
                return ((C02) cPacket).convert();
            } else if (cPacket instanceof C03) {
                return cPacket.packet;
            } else if (cPacket instanceof EntityCulling) {
                return ((EntityCulling) cPacket).convert();
            } else if (cPacket instanceof TextStringBuilder) {
                return ((TextStringBuilder) cPacket).convert();
            } else if (cPacket instanceof Category) {
                return ((Category) cPacket).convert();
            }
        } catch (Exception e) {
            if (cPacket.packet != null && cPacket.name != null && !cPacket.name.startsWith("S")) {
                return cPacket.packet;
            }
            return null;
        }

        return cPacket.packet;
    }
}
