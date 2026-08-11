package net.minecraft.network.play;

import net.minecraft.network.INetHandler;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S46PacketSetCompressionLevel;
import net.minecraft.network.play.server.S47PacketPlayerListHeaderFooter;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;

public interface INetHandlerPlayClient extends INetHandler {
    void handleSpawnObject(S0EPacketSpawnObject par0);

    void handleSpawnExperienceOrb(S11PacketSpawnExperienceOrb par0);

    void handleSpawnGlobalEntity(S2CPacketSpawnGlobalEntity par0);

    void handleSpawnMob(S0FPacketSpawnMob par0);

    void handleScoreboardObjective(S3BPacketScoreboardObjective par0);

    void handleSpawnPainting(S10PacketSpawnPainting par0);

    void handleSpawnPlayer(S0CPacketSpawnPlayer par0);

    void handleAnimation(S0BPacketAnimation par0);

    void handleStatistics(S37PacketStatistics par0);

    void handleBlockBreakAnim(S25PacketBlockBreakAnim par0);

    void handleSignEditorOpen(S36PacketSignEditorOpen par0);

    void handleUpdateTileEntity(S35PacketUpdateTileEntity par0);

    void handleBlockAction(S24PacketBlockAction par0);

    void handleBlockChange(S23PacketBlockChange par0);

    void handleChat(S02PacketChat par0);

    void handleTabComplete(S3APacketTabComplete par0);

    void handleMultiBlockChange(S22PacketMultiBlockChange par0);

    void handleMaps(S34PacketMaps par0);

    void handleConfirmTransaction(S32PacketConfirmTransaction par0);

    void handleCloseWindow(S2EPacketCloseWindow par0);

    void handleWindowItems(S30PacketWindowItems par0);

    void handleOpenWindow(S2DPacketOpenWindow par0);

    void handleWindowProperty(S31PacketWindowProperty par0);

    void handleSetSlot(S2FPacketSetSlot par0);

    void handleCustomPayload(S3FPacketCustomPayload par0);

    void handleDisconnect(S40PacketDisconnect par0);

    void handleUseBed(S0APacketUseBed par0);

    void handleEntityStatus(S19PacketEntityStatus par0);

    void handleEntityAttach(S1BPacketEntityAttach par0);

    void handleExplosion(S27PacketExplosion par0);

    void handleChangeGameState(S2BPacketChangeGameState par0);

    void handleKeepAlive(S00PacketKeepAlive par0);

    void handleChunkData(S21PacketChunkData par0);

    void handleMapChunkBulk(S26PacketMapChunkBulk par0);

    void handleEffect(S28PacketEffect par0);

    void handleJoinGame(S01PacketJoinGame par0);

    void handleEntityMovement(S14PacketEntity par0);

    void handlePlayerPosLook(S08PacketPlayerPosLook par0);

    void handlePlayerPosLookHypixel(S08PacketPlayerPosLook par0);

    void handleParticles(S2APacketParticles par0);

    void handlePlayerAbilities(S39PacketPlayerAbilities par0);

    void handlePlayerListItem(S38PacketPlayerListItem par0);

    void handleDestroyEntities(S13PacketDestroyEntities par0);

    void handleRemoveEntityEffect(S1EPacketRemoveEntityEffect par0);

    void handleRespawn(S07PacketRespawn par0);

    void handleEntityHeadLook(S19PacketEntityHeadLook par0);

    void handleHeldItemChange(S09PacketHeldItemChange par0);

    void handleDisplayScoreboard(S3DPacketDisplayScoreboard par0);

    void handleEntityMetadata(S1CPacketEntityMetadata par0);

    void handleEntityVelocity(S12PacketEntityVelocity par0);

    void handleEntityEquipment(S04PacketEntityEquipment par0);

    void handleSetExperience(S1FPacketSetExperience par0);

    void handleUpdateHealth(S06PacketUpdateHealth par0);

    void handleTeams(S3EPacketTeams par0);

    void handleUpdateScore(S3CPacketUpdateScore par0);

    void handleSpawnPosition(S05PacketSpawnPosition par0);

    void handleTimeUpdate(S03PacketTimeUpdate par0);

    void handleUpdateSign(S33PacketUpdateSign par0);

    void handleSoundEffect(S29PacketSoundEffect par0);

    void handleCollectItem(S0DPacketCollectItem par0);

    void handleEntityTeleport(S18PacketEntityTeleport par0);

    void handleEntityProperties(S20PacketEntityProperties par0);

    void handleEntityEffect(S1DPacketEntityEffect par0);

    void handleCombatEvent(S42PacketCombatEvent par0);

    void handleServerDifficulty(S41PacketServerDifficulty par0);

    void handleCamera(S43PacketCamera par0);

    void handleWorldBorder(S44PacketWorldBorder par0);

    void handleTitle(S45PacketTitle par0);

    void handleSetCompressionLevel(S46PacketSetCompressionLevel par0);

    void handlePlayerListHeaderFooter(S47PacketPlayerListHeaderFooter par0);

    void handleResourcePack(S48PacketResourcePackSend par0);

    void handleEntityNBT(S49PacketUpdateEntityNBT par0);
}
