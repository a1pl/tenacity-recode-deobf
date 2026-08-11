package dev.tenacity.utils.client.addons.api.packets;

import dev.tenacity.module.impl.mods.EntityCulling;
import dev.tenacity.module.Category;
import dev.tenacity.utils.text.TextStringBuilder;
import dev.tenacity.utils.client.addons.api.packets.clientbound.*;
import dev.tenacity.utils.client.addons.api.packets.serverbound.*;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.*;
import net.minecraft.network.play.server.*;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Maps a vanilla packet class to the script-facing wrapper class that represents it.
 * Note: {@code S3EPacketTeams} (team/scoreboard packets) is intentionally NOT mapped - this MCP
 * mapping leaves nearly every field of that class unmapped (raw {@code field_XXXXXX_X} SRG names,
 * no public getters), so it isn't safely wrappable; it falls through to the generic {@link SPacket}.
 */
public class PacketMappings {

    public static final Map<Class<? extends Packet<?>>, Class<? extends CPacket>> MINECRAFT_TO_SCRIPT_C = new LinkedHashMap<>();
    public static final Map<Class<? extends Packet<?>>, Class<? extends SPacket>> MINECRAFT_TO_SCRIPT_S = new LinkedHashMap<>();

    static {
        // serverbound
        MINECRAFT_TO_SCRIPT_C.put(C0APacketAnimation.class, C0A.class);
        MINECRAFT_TO_SCRIPT_C.put(C0BPacketEntityAction.class, C0B.class);
        MINECRAFT_TO_SCRIPT_C.put(C01PacketChatMessage.class, C01.class);
        MINECRAFT_TO_SCRIPT_C.put(C02PacketUseEntity.class, C02.class);
        MINECRAFT_TO_SCRIPT_C.put(C0FPacketConfirmTransaction.class, C0F.class);
        MINECRAFT_TO_SCRIPT_C.put(C0EPacketClickWindow.class, C0E.class);
        MINECRAFT_TO_SCRIPT_C.put(C03PacketPlayer.class, C03.class);
        MINECRAFT_TO_SCRIPT_C.put(C03PacketPlayer.C04PacketPlayerPosition.class, C03.class);
        MINECRAFT_TO_SCRIPT_C.put(C03PacketPlayer.C05PacketPlayerLook.class, C03.class);
        MINECRAFT_TO_SCRIPT_C.put(C03PacketPlayer.C06PacketPlayerPosLook.class, C03.class);
        MINECRAFT_TO_SCRIPT_C.put(C07PacketPlayerDigging.class, C07.class);
        MINECRAFT_TO_SCRIPT_C.put(C08PacketPlayerBlockPlacement.class, C08.class);
        MINECRAFT_TO_SCRIPT_C.put(C09PacketHeldItemChange.class, C09.class);
        MINECRAFT_TO_SCRIPT_C.put(C10PacketCreativeInventoryAction.class, EntityCulling.class);
        MINECRAFT_TO_SCRIPT_C.put(C13PacketPlayerAbilities.class, TextStringBuilder.class);
        MINECRAFT_TO_SCRIPT_C.put(C16PacketClientStatus.class, Category.class);
        MINECRAFT_TO_SCRIPT_C.put(C0DPacketCloseWindow.class, C0D.class);

        // clientbound
        MINECRAFT_TO_SCRIPT_S.put(S12PacketEntityVelocity.class, S12.class);
        MINECRAFT_TO_SCRIPT_S.put(S27PacketExplosion.class, S27.class);
        MINECRAFT_TO_SCRIPT_S.put(S08PacketPlayerPosLook.class, S08.class);
        MINECRAFT_TO_SCRIPT_S.put(S2APacketParticles.class, S2A.class);
        MINECRAFT_TO_SCRIPT_S.put(S25PacketBlockBreakAnim.class, S25.class);
        MINECRAFT_TO_SCRIPT_S.put(S06PacketUpdateHealth.class, S06.class);
        MINECRAFT_TO_SCRIPT_S.put(S23PacketBlockChange.class, S23.class);
        MINECRAFT_TO_SCRIPT_S.put(S29PacketSoundEffect.class, S29.class);
        MINECRAFT_TO_SCRIPT_S.put(S2FPacketSetSlot.class, S2F.class);
        MINECRAFT_TO_SCRIPT_S.put(S48PacketResourcePackSend.class, S48.class);
        MINECRAFT_TO_SCRIPT_S.put(S3APacketTabComplete.class, S3A.class);
        MINECRAFT_TO_SCRIPT_S.put(S02PacketChat.class, S02.class);
        MINECRAFT_TO_SCRIPT_S.put(S45PacketTitle.class, S45.class);
        MINECRAFT_TO_SCRIPT_S.put(S0BPacketAnimation.class, S0B.class);
        MINECRAFT_TO_SCRIPT_S.put(S14PacketEntity.class, S14.class);
        MINECRAFT_TO_SCRIPT_S.put(S14PacketEntity.S15PacketEntityRelMove.class, S14.class);
        MINECRAFT_TO_SCRIPT_S.put(S14PacketEntity.S16PacketEntityLook.class, S14.class);
        MINECRAFT_TO_SCRIPT_S.put(S14PacketEntity.S17PacketEntityLookMove.class, S14.class);
        MINECRAFT_TO_SCRIPT_S.put(S13PacketDestroyEntities.class, S13.class);
        MINECRAFT_TO_SCRIPT_S.put(S18PacketEntityTeleport.class, S18.class);
        MINECRAFT_TO_SCRIPT_S.put(S04PacketEntityEquipment.class, S04.class);
    }
}
