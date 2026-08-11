package net.minecraft.network.play;

import net.minecraft.network.INetHandler;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;

public interface INetHandlerPlayServer extends INetHandler {
    void handleAnimation(C0APacketAnimation par0);

    void processChatMessage(C01PacketChatMessage par0);

    void processTabComplete(C14PacketTabComplete par0);

    void processClientStatus(C16PacketClientStatus par0);

    void processClientSettings(C15PacketClientSettings par0);

    void processConfirmTransaction(C0FPacketConfirmTransaction par0);

    void processEnchantItem(C11PacketEnchantItem par0);

    void processClickWindow(C0EPacketClickWindow par0);

    void processCloseWindow(C0DPacketCloseWindow par0);

    void processVanilla250Packet(C17PacketCustomPayload par0);

    void processUseEntity(C02PacketUseEntity par0);

    void processKeepAlive(C00PacketKeepAlive par0);

    void processPlayer(C03PacketPlayer par0);

    void processPlayerAbilities(C13PacketPlayerAbilities par0);

    void processPlayerDigging(C07PacketPlayerDigging par0);

    void processEntityAction(C0BPacketEntityAction par0);

    void processInput(C0CPacketInput par0);

    void processHeldItemChange(C09PacketHeldItemChange par0);

    void processCreativeInventoryAction(C10PacketCreativeInventoryAction par0);

    void processUpdateSign(C12PacketUpdateSign par0);

    void processPlayerBlockPlacement(C08PacketPlayerBlockPlacement par0);

    void handleSpectate(C18PacketSpectate par0);

    void handleResourcePackStatus(C19PacketResourcePackStatus par0);
}
