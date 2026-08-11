package net.minecraft.client.multiplayer;

import dev.tenacity.module.impl.misc.DelayRemover;
import dev.tenacity.event.impl.player.CancelUseEvent;
import dev.tenacity.utils.mixin.IPlayerControllerMP;
import dev.tenacity.Client;
import dev.tenacity.utils.player.ActionScheduler;
import dev.tenacity.module.impl.movement.Flight;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;

public class PlayerControllerMP implements IPlayerControllerMP {
    private Minecraft mc;
    private final NetHandlerPlayClient netClientHandler;
    private BlockPos currentBlock = new BlockPos(-1, -1, -1);
    private ItemStack currentItemHittingBlock;
    public float curBlockDamageMP;
    private float stepSoundTickCounter;
    public int blockHitDelay;
    public boolean isHittingBlock;
    private WorldSettings.GameType currentGameType = WorldSettings.GameType.SURVIVAL;
    public int currentPlayerItem;

    public PlayerControllerMP(Minecraft par0, NetHandlerPlayClient par1) {
        this.mc = par0;
        this.netClientHandler = par1;
    }

    public static void clickBlockCreative(Minecraft par0, PlayerControllerMP par1, BlockPos par2, EnumFacing par3) {
        if (!par0.theWorld.extinguishFire(par0.thePlayer, par2, par3)) {
            par1.onPlayerDestroyBlock(par2, par3);
        }
    }

    public void setPlayerCapabilities(EntityPlayer par0) {
        this.currentGameType.configurePlayerCapabilities(par0.capabilities);
    }

    public boolean isSpectator() {
        return this.currentGameType == WorldSettings.GameType.SPECTATOR;
    }

    public void setGameType(WorldSettings.GameType par0) {
        this.currentGameType = par0;
        this.currentGameType.configurePlayerCapabilities(this.mc.thePlayer.capabilities);
    }

    public void flipPlayer(EntityPlayer par0) {
        par0.rotationYaw = -180.0F;
    }

    public boolean shouldDrawHUD() {
        return this.currentGameType.isSurvivalOrAdventure();
    }

    public boolean onPlayerDestroyBlock(BlockPos par0, EnumFacing par1) {
        if (this.currentGameType.isAdventure()) {
            if (this.currentGameType == WorldSettings.GameType.SPECTATOR) {
                return false;
            }

            if (!this.mc.thePlayer.isAllowEdit()) {
                Block var3 = this.mc.theWorld.getBlockState(par0).getBlock();
                ItemStack var4 = this.mc.thePlayer.getCurrentEquippedItem();
                if (var4 == null) {
                    return false;
                }

                if (!var4.canDestroy(var3)) {
                    return false;
                }
            }
        }

        if (this.currentGameType.isCreative()
            && this.mc.thePlayer.getHeldItem() != null
            && this.mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
            return false;
        }

        WorldClient var8 = this.mc.theWorld;
        IBlockState var9 = var8.getBlockState(par0);
        Block var5 = var9.getBlock();
        if (var5.getMaterial() == Material.air) {
            return false;
        }

        var8.playAuxSFX(2001, par0, Block.getStateId(var9));
        boolean var6 = var8.setBlockToAir(par0);
        if (var6) {
            var5.onBlockDestroyedByPlayer(var8, par0, var9);
        }

        this.currentBlock = new BlockPos(this.currentBlock.getX(), -1, this.currentBlock.getZ());
        if (!this.currentGameType.isCreative()) {
            ItemStack var7 = this.mc.thePlayer.getCurrentEquippedItem();
            if (var7 != null) {
                var7.onBlockDestroyed(var8, var5, par0, this.mc.thePlayer);
                if (var7.stackSize == 0) {
                    this.mc.thePlayer.destroyCurrentEquippedItem();
                }
            }
        }

        return var6;
    }

    public boolean clickBlock(BlockPos par0, EnumFacing par1) {
        if (this.currentGameType.isAdventure()) {
            if (this.currentGameType == WorldSettings.GameType.SPECTATOR) {
                return false;
            }

            if (!this.mc.thePlayer.isAllowEdit()) {
                Block var3 = this.mc.theWorld.getBlockState(par0).getBlock();
                ItemStack var4 = this.mc.thePlayer.getCurrentEquippedItem();
                if (var4 == null) {
                    return false;
                }

                if (!var4.canDestroy(var3)) {
                    return false;
                }
            }
        }

        if (!this.mc.theWorld.getWorldBorder().contains(par0)) {
            return false;
        }

        if (this.currentGameType.isCreative()) {
            this.netClientHandler
                .addToSendQueue(
                    new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, par0, par1)
                );
            clickBlockCreative(this.mc, this, par0, par1);
            this.blockHitDelay = 5;
        } else if (!this.isHittingBlock || !this.isHittingPosition(par0)) {
            if (this.isHittingBlock) {
                this.netClientHandler
                    .addToSendQueue(
                        new C07PacketPlayerDigging(
                            C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, this.currentBlock, par1
                        )
                    );
            }

            this.netClientHandler
                .addToSendQueue(
                    new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, par0, par1)
                );
            Block var6 = this.mc.theWorld.getBlockState(par0).getBlock();
            boolean var7 = var6.getMaterial() != Material.air;
            if (var7 && this.curBlockDamageMP == 0.0F) {
                var6.onBlockClicked(this.mc.theWorld, par0, this.mc.thePlayer);
            }

            float var5 = var7 ? var6.getPlayerRelativeBlockHardness(this.mc.thePlayer) : 0.0F;
            if (var7 && var5 >= 1.0F) {
                this.onPlayerDestroyBlock(par0, par1);
            } else {
                this.isHittingBlock = true;
                this.currentBlock = par0;
                this.currentItemHittingBlock = this.mc.thePlayer.getHeldItem();
                this.curBlockDamageMP = DelayRemover.isDelayEnabled("FastBreakStart") ? var5 : 0.0F;
                this.stepSoundTickCounter = 0.0F;
                this.mc
                    .theWorld
                    .sendBlockBreakProgress(
                        this.mc.thePlayer.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0F) - 1
                    );
            }
        }

        return true;
    }

    public void resetBlockRemoving() {
        if (this.isHittingBlock) {
            this.netClientHandler
                .addToSendQueue(
                    new C07PacketPlayerDigging(
                        C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, this.currentBlock, EnumFacing.DOWN
                    )
                );
            this.isHittingBlock = false;
            this.curBlockDamageMP = 0.0F;
            this.mc.theWorld.sendBlockBreakProgress(this.mc.thePlayer.getEntityId(), this.currentBlock, -1);
        }
    }

    public boolean onPlayerDamageBlock(BlockPos par0, EnumFacing par1) {
        this.syncCurrentPlayItem();
        if (this.blockHitDelay > 0 && !DelayRemover.isDelayEnabled("FastBreakStart")) {
            this.blockHitDelay--;
            return true;
        }

        if (this.currentGameType.isCreative() && this.mc.theWorld.getWorldBorder().contains(par0)) {
            this.blockHitDelay = 5;
            this.netClientHandler
                .addToSendQueue(
                    new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, par0, par1)
                );
            clickBlockCreative(this.mc, this, par0, par1);
            return true;
        }

        if (this.isHittingPosition(par0)) {
            Block var3 = this.mc.theWorld.getBlockState(par0).getBlock();
            if (var3.getMaterial() == Material.air) {
                this.isHittingBlock = false;
                return false;
            }

            this.curBlockDamageMP = this.curBlockDamageMP + var3.getPlayerRelativeBlockHardness(this.mc.thePlayer);
            if (this.stepSoundTickCounter % 4.0F == 0.0F && !Flight.hiddenBlocks.contains(par0)) {
                this.mc
                    .getSoundHandler()
                    .playSound(
                        new PositionedSoundRecord(
                            new ResourceLocation(var3.stepSound.getStepSound()),
                            (var3.stepSound.getVolume() + 1.0F) / 8.0F,
                            var3.stepSound.getFrequency() * 0.5F,
                            par0.getX() + 0.5F,
                            par0.getY() + 0.5F,
                            par0.getZ() + 0.5F
                        )
                    );
            }

            this.stepSoundTickCounter++;
            if (this.curBlockDamageMP >= 1.0F) {
                this.isHittingBlock = false;
                this.netClientHandler
                    .addToSendQueue(
                        new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, par0, par1)
                    );
                this.onPlayerDestroyBlock(par0, par1);
                this.curBlockDamageMP = 0.0F;
                this.stepSoundTickCounter = 0.0F;
                this.blockHitDelay = 5;
            }

            this.mc
                .theWorld
                .sendBlockBreakProgress(
                    this.mc.thePlayer.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0F) - 1
                );
            return true;
        } else {
            return this.clickBlock(par0, par1);
        }
    }

    public float getBlockReachDistance() {
        return this.currentGameType.isCreative() ? 5.0F : 4.5F;
    }

    public void updateController() {
        this.syncCurrentPlayItem();
        if (this.netClientHandler.getNetworkManager().isChannelOpen()) {
            this.netClientHandler.getNetworkManager().processReceivedPackets();
        } else {
            this.netClientHandler.getNetworkManager().checkDisconnected();
        }
    }

    private boolean isHittingPosition(BlockPos par0) {
        ItemStack var2 = this.mc.thePlayer.getHeldItem();
        boolean var3 = this.currentItemHittingBlock == null && var2 == null;
        if (this.currentItemHittingBlock != null && var2 != null) {
            var3 = var2.getItem() == this.currentItemHittingBlock.getItem()
                && ItemStack.areItemStackTagsEqual(var2, this.currentItemHittingBlock)
                && (var2.isItemStackDamageable() || var2.getMetadata() == this.currentItemHittingBlock.getMetadata());
        }

        return par0.equals(this.currentBlock) && var3;
    }

    public void syncCurrentPlayItem() {
        int var1 = this.mc.thePlayer.inventory.currentItem;
        if (var1 != this.currentPlayerItem) {
            this.currentPlayerItem = var1;
            this.netClientHandler.addToSendQueue(new C09PacketHeldItemChange(this.currentPlayerItem));
        }
    }

    public boolean onPlayerRightClick(
        EntityPlayerSP par0, WorldClient par1, ItemStack par2, BlockPos par3, EnumFacing par4, Vec3 par5
    ) {
        this.syncCurrentPlayItem();
        float var7 = (float)(par5.xCoord - par3.getX());
        float var8 = (float)(par5.yCoord - par3.getY());
        float var9 = (float)(par5.zCoord - par3.getZ());
        boolean var10 = false;
        if (!this.mc.theWorld.getWorldBorder().contains(par3)) {
            return false;
        }

        if (this.currentGameType != WorldSettings.GameType.SPECTATOR) {
            IBlockState var11 = par1.getBlockState(par3);
            if ((!par0.isSneaking() || par0.getHeldItem() == null)
                && var11.getBlock().onBlockActivated(par1, par3, var11, par0, par4, var7, var8, var9)) {
                var10 = true;
            }

            if (!var10 && par2 != null && par2.getItem() instanceof ItemBlock) {
                ItemBlock var12 = (ItemBlock)par2.getItem();
                if (!var12.canPlaceBlockOnSide(par1, par3, par4, par0, par2)) {
                    return false;
                }
            }
        }

        this.netClientHandler
            .addToSendQueue(
                new C08PacketPlayerBlockPlacement(
                    par3, par4.getIndex(), par0.inventory.getCurrentItem(), var7, var8, var9
                )
            );
        if (var10 || this.currentGameType == WorldSettings.GameType.SPECTATOR) {
            return true;
        } else if (par2 == null) {
            return false;
        } else if (this.currentGameType.isCreative()) {
            int var14 = par2.getMetadata();
            int var15 = par2.stackSize;
            boolean var13 = par2.onItemUse(par0, par1, par3, par4, var7, var8, var9);
            par2.setItemDamage(var14);
            par2.stackSize = var15;
            return var13;
        } else {
            return par2.onItemUse(par0, par1, par3, par4, var7, var8, var9);
        }
    }

    public boolean sendUseItem(EntityPlayer par0, World par1, ItemStack par2) {
        if (this.currentGameType == WorldSettings.GameType.SPECTATOR) {
            return false;
        }

        this.syncCurrentPlayItem();
        this.netClientHandler.addToSendQueue(new C08PacketPlayerBlockPlacement(par0.inventory.getCurrentItem()));
        int var4 = par2.stackSize;
        ItemStack var5 = par2.useItemRightClick(par1, par0);
        if (var5 == par2 && var5.stackSize == var4) {
            return false;
        }

        par0.inventory.mainInventory[par0.inventory.currentItem] = var5;
        if (var5.stackSize == 0) {
            par0.inventory.mainInventory[par0.inventory.currentItem] = null;
        }

        return true;
    }

    public EntityPlayerSP func_178892_a(World par0, StatFileWriter par1) {
        return new EntityPlayerSP(this.mc, par0, this.netClientHandler, par1);
    }

    public void attackEntity(EntityPlayer par0, Entity par1) {
        ActionScheduler.runAttack(par1, () -> {
            this.syncCurrentPlayItem();
            this.netClientHandler.addToSendQueue(new C02PacketUseEntity(par1, C02PacketUseEntity.Action.ATTACK));
            if (this.currentGameType != WorldSettings.GameType.SPECTATOR) {
                par0.attackTargetEntityWithCurrentItem(par1);
            }
        });
    }

    public boolean interactWithEntitySendPacket(EntityPlayer par0, Entity par1) {
        this.syncCurrentPlayItem();
        this.netClientHandler.addToSendQueue(new C02PacketUseEntity(par1, C02PacketUseEntity.Action.INTERACT));
        return this.currentGameType != WorldSettings.GameType.SPECTATOR && par0.interactWith(par1);
    }

    public boolean isPlayerRightClickingOnEntity(EntityPlayer par0, Entity par1, MovingObjectPosition par2) {
        this.syncCurrentPlayItem();
        Vec3 var4 = new Vec3(
            par2.hitVec.xCoord - par1.posX, par2.hitVec.yCoord - par1.posY, par2.hitVec.zCoord - par1.posZ
        );
        this.netClientHandler.addToSendQueue(new C02PacketUseEntity(par1, var4));
        return this.currentGameType != WorldSettings.GameType.SPECTATOR && par1.interactAt(par0, var4);
    }

    public ItemStack windowClick(int par0, int par1, int par2, int par3, EntityPlayer par4) {
        short var6 = par4.openContainer.getNextTransactionID(par4.inventory);
        ItemStack var7 = par4.openContainer.slotClick(par1, par2, par3, par4);
        this.netClientHandler.addToSendQueue(new C0EPacketClickWindow(par0, par1, par2, par3, var7, var6));
        return var7;
    }

    public void sendEnchantPacket(int par0, int par1) {
        this.netClientHandler.addToSendQueue(new C11PacketEnchantItem(par0, par1));
    }

    public void sendSlotPacket(ItemStack par0, int par1) {
        if (this.currentGameType.isCreative()) {
            this.netClientHandler.addToSendQueue(new C10PacketCreativeInventoryAction(par1, par0));
        }
    }

    public void sendPacketDropItem(ItemStack par0) {
        if (this.currentGameType.isCreative() && par0 != null) {
            this.netClientHandler.addToSendQueue(new C10PacketCreativeInventoryAction(-1, par0));
        }
    }

    public void onStoppedUsingItem(EntityPlayer par0) {
        CancelUseEvent var2 = new CancelUseEvent();
        Client.INSTANCE.getEventProtocol().handleEvent(var2);
        if (!var2.isCancelled()) {
            this.syncCurrentPlayItem();
            this.netClientHandler
                .addToSendQueue(
                    new C07PacketPlayerDigging(
                        C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN
                    )
                );
            par0.stopUsingItem();
        }
    }

    public boolean gameIsSurvivalOrAdventure() {
        return this.currentGameType.isSurvivalOrAdventure();
    }

    public boolean isNotCreative() {
        return !this.currentGameType.isCreative();
    }

    public boolean isInCreativeMode() {
        return this.currentGameType.isCreative();
    }

    public boolean extendedReach() {
        return this.currentGameType.isCreative();
    }

    public boolean isRidingHorse() {
        return this.mc.thePlayer.isRiding() && this.mc.thePlayer.ridingEntity instanceof EntityHorse;
    }

    public boolean isSpectatorMode() {
        return this.currentGameType == WorldSettings.GameType.SPECTATOR;
    }

    public WorldSettings.GameType getCurrentGameType() {
        return this.currentGameType;
    }

    @Override
    public float getCurBlockDamageMP() {
        return this.curBlockDamageMP;
    }

    @Override
    public void setCurBlockDamageMP(float par0) {
        this.curBlockDamageMP = par0;
    }

    @Override
    public int getBlockHitDelay() {
        return this.blockHitDelay;
    }

    @Override
    public void setBlockHitDelay(int par0) {
        this.blockHitDelay = par0;
    }

    @Override
    public boolean getIsHittingBlock() {
        return this.isHittingBlock;
    }

    @Override
    public int getCurrentPlayerItem() {
        return this.currentPlayerItem;
    }

    @Override
    public void setCurrentPlayerItem(int par0) {
        this.currentPlayerItem = par0;
    }

    @Override
    public void callSyncCurrentPlayItem() {
        this.syncCurrentPlayItem();
    }

    public void setMc(Minecraft par0) {
        this.mc = par0;
    }
}
