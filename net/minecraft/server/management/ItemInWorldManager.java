package net.minecraft.server.management;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;

public class ItemInWorldManager {
    public World theWorld;
    public EntityPlayerMP thisPlayerMP;
    private WorldSettings.GameType gameType = WorldSettings.GameType.NOT_SET;
    private boolean isDestroyingBlock;
    private int initialDamage;
    private BlockPos field_180240_f = BlockPos.ORIGIN;
    private int curblockDamage;
    private boolean receivedFinishDiggingPacket;
    private BlockPos field_180241_i = BlockPos.ORIGIN;
    private int initialBlockDamage;
    private int durabilityRemainingOnBlock = -1;

    public ItemInWorldManager(World par0) {
        this.theWorld = par0;
    }

    public void setGameType(WorldSettings.GameType par0) {
        this.gameType = par0;
        par0.configurePlayerCapabilities(this.thisPlayerMP.capabilities);
        this.thisPlayerMP.sendPlayerAbilities();
        this.thisPlayerMP
            .mcServer
            .getConfigurationManager()
            .sendPacketToAllPlayers(
                new S38PacketPlayerListItem(S38PacketPlayerListItem.Action.UPDATE_GAME_MODE, this.thisPlayerMP)
            );
    }

    public WorldSettings.GameType getGameType() {
        return this.gameType;
    }

    public boolean survivalOrAdventure() {
        return this.gameType.isSurvivalOrAdventure();
    }

    public boolean isCreative() {
        return this.gameType.isCreative();
    }

    public void initializeGameType(WorldSettings.GameType par0) {
        if (this.gameType == WorldSettings.GameType.NOT_SET) {
            this.gameType = par0;
        }

        this.setGameType(this.gameType);
    }

    public void updateBlockRemoving() {
        this.curblockDamage++;
        if (this.receivedFinishDiggingPacket) {
            int var1 = this.curblockDamage - this.initialBlockDamage;
            Block var2 = this.theWorld.getBlockState(this.field_180241_i).getBlock();
            if (var2.getMaterial() == Material.air) {
                this.receivedFinishDiggingPacket = false;
            } else {
                float var3 = var2.getPlayerRelativeBlockHardness(this.thisPlayerMP) * (var1 + 1);
                int var4 = (int)(var3 * 10.0F);
                if (var4 != this.durabilityRemainingOnBlock) {
                    this.theWorld.sendBlockBreakProgress(this.thisPlayerMP.getEntityId(), this.field_180241_i, var4);
                    this.durabilityRemainingOnBlock = var4;
                }

                if (var3 >= 1.0F) {
                    this.receivedFinishDiggingPacket = false;
                    this.tryHarvestBlock(this.field_180241_i);
                }
            }
        } else if (this.isDestroyingBlock) {
            Block var5 = this.theWorld.getBlockState(this.field_180240_f).getBlock();
            if (var5.getMaterial() == Material.air) {
                this.theWorld.sendBlockBreakProgress(this.thisPlayerMP.getEntityId(), this.field_180240_f, -1);
                this.durabilityRemainingOnBlock = -1;
                this.isDestroyingBlock = false;
            } else {
                int var6 = this.curblockDamage - this.initialDamage;
                float var7 = var5.getPlayerRelativeBlockHardness(this.thisPlayerMP) * (var6 + 1);
                int var8 = (int)(var7 * 10.0F);
                if (var8 != this.durabilityRemainingOnBlock) {
                    this.theWorld.sendBlockBreakProgress(this.thisPlayerMP.getEntityId(), this.field_180240_f, var8);
                    this.durabilityRemainingOnBlock = var8;
                }
            }
        }
    }

    public void onBlockClicked(BlockPos par0, EnumFacing par1) {
        if (this.isCreative()) {
            if (!this.theWorld.extinguishFire((EntityPlayer)null, par0, par1)) {
                this.tryHarvestBlock(par0);
            }
        } else {
            Block var3 = this.theWorld.getBlockState(par0).getBlock();
            if (this.gameType.isAdventure()) {
                if (this.gameType == WorldSettings.GameType.SPECTATOR) {
                    return;
                }

                if (!this.thisPlayerMP.isAllowEdit()) {
                    ItemStack var4 = this.thisPlayerMP.getCurrentEquippedItem();
                    if (var4 == null) {
                        return;
                    }

                    if (!var4.canDestroy(var3)) {
                        return;
                    }
                }
            }

            this.theWorld.extinguishFire((EntityPlayer)null, par0, par1);
            this.initialDamage = this.curblockDamage;
            float var6 = 1.0F;
            if (var3.getMaterial() != Material.air) {
                var3.onBlockClicked(this.theWorld, par0, this.thisPlayerMP);
                var6 = var3.getPlayerRelativeBlockHardness(this.thisPlayerMP);
            }

            if (var3.getMaterial() != Material.air && var6 >= 1.0F) {
                this.tryHarvestBlock(par0);
            } else {
                this.isDestroyingBlock = true;
                this.field_180240_f = par0;
                int var5 = (int)(var6 * 10.0F);
                this.theWorld.sendBlockBreakProgress(this.thisPlayerMP.getEntityId(), par0, var5);
                this.durabilityRemainingOnBlock = var5;
            }
        }
    }

    public void blockRemoving(BlockPos par0) {
        if (par0.equals(this.field_180240_f)) {
            int var2 = this.curblockDamage - this.initialDamage;
            Block var3 = this.theWorld.getBlockState(par0).getBlock();
            if (var3.getMaterial() != Material.air) {
                float var4 = var3.getPlayerRelativeBlockHardness(this.thisPlayerMP) * (var2 + 1);
                if (var4 >= 0.7F) {
                    this.isDestroyingBlock = false;
                    this.theWorld.sendBlockBreakProgress(this.thisPlayerMP.getEntityId(), par0, -1);
                    this.tryHarvestBlock(par0);
                } else if (!this.receivedFinishDiggingPacket) {
                    this.isDestroyingBlock = false;
                    this.receivedFinishDiggingPacket = true;
                    this.field_180241_i = par0;
                    this.initialBlockDamage = this.initialDamage;
                }
            }
        }
    }

    public void cancelDestroyingBlock() {
        this.isDestroyingBlock = false;
        this.theWorld.sendBlockBreakProgress(this.thisPlayerMP.getEntityId(), this.field_180240_f, -1);
    }

    private boolean removeBlock(BlockPos par0) {
        IBlockState var2 = this.theWorld.getBlockState(par0);
        var2.getBlock().onBlockHarvested(this.theWorld, par0, var2, this.thisPlayerMP);
        boolean var3 = this.theWorld.setBlockToAir(par0);
        if (var3) {
            var2.getBlock().onBlockDestroyedByPlayer(this.theWorld, par0, var2);
        }

        return var3;
    }

    public boolean tryHarvestBlock(BlockPos par0) {
        if (this.gameType.isCreative()
            && this.thisPlayerMP.getHeldItem() != null
            && this.thisPlayerMP.getHeldItem().getItem() instanceof ItemSword) {
            return false;
        }

        IBlockState var2 = this.theWorld.getBlockState(par0);
        TileEntity var3 = this.theWorld.getTileEntity(par0);
        if (this.gameType.isAdventure()) {
            if (this.gameType == WorldSettings.GameType.SPECTATOR) {
                return false;
            }

            if (!this.thisPlayerMP.isAllowEdit()) {
                ItemStack var4 = this.thisPlayerMP.getCurrentEquippedItem();
                if (var4 == null) {
                    return false;
                }

                if (!var4.canDestroy(var2.getBlock())) {
                    return false;
                }
            }
        }

        this.theWorld.playAuxSFXAtEntity(this.thisPlayerMP, 2001, par0, Block.getStateId(var2));
        boolean var7 = this.removeBlock(par0);
        if (this.isCreative()) {
            this.thisPlayerMP.playerNetServerHandler.sendPacket(new S23PacketBlockChange(this.theWorld, par0));
        } else {
            ItemStack var5 = this.thisPlayerMP.getCurrentEquippedItem();
            boolean var6 = this.thisPlayerMP.canHarvestBlock(var2.getBlock());
            if (var5 != null) {
                var5.onBlockDestroyed(this.theWorld, var2.getBlock(), par0, this.thisPlayerMP);
                if (var5.stackSize == 0) {
                    this.thisPlayerMP.destroyCurrentEquippedItem();
                }
            }

            if (var7 && var6) {
                var2.getBlock().harvestBlock(this.theWorld, this.thisPlayerMP, par0, var2, var3);
            }
        }

        return var7;
    }

    public boolean tryUseItem(EntityPlayer par0, World par1, ItemStack par2) {
        if (this.gameType == WorldSettings.GameType.SPECTATOR) {
            return false;
        }

        int var4 = par2.stackSize;
        int var5 = par2.getMetadata();
        ItemStack var6 = par2.useItemRightClick(par1, par0);
        if (var6 != par2
            || var6 != null
                && (var6.stackSize != var4 || var6.getMaxItemUseDuration() > 0 || var6.getMetadata() != var5)) {
            par0.inventory.mainInventory[par0.inventory.currentItem] = var6;
            if (this.isCreative()) {
                var6.stackSize = var4;
                if (var6.isItemStackDamageable()) {
                    var6.setItemDamage(var5);
                }
            }

            if (var6.stackSize == 0) {
                par0.inventory.mainInventory[par0.inventory.currentItem] = null;
            }

            if (!par0.isUsingItem()) {
                ((EntityPlayerMP)par0).sendContainerToPlayer(par0.inventoryContainer);
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean activateBlockOrUseItem(
        EntityPlayer par0,
        World par1,
        ItemStack par2,
        BlockPos par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (this.gameType == WorldSettings.GameType.SPECTATOR) {
            TileEntity var13 = par1.getTileEntity(par3);
            if (var13 instanceof ILockableContainer) {
                Block var14 = par1.getBlockState(par3).getBlock();
                ILockableContainer var15 = (ILockableContainer)var13;
                if (var15 instanceof TileEntityChest && var14 instanceof BlockChest) {
                    var15 = ((BlockChest)var14).getLockableContainer(par1, par3);
                }

                if (var15 != null) {
                    par0.displayGUIChest(var15);
                    return true;
                }
            } else if (var13 instanceof IInventory) {
                par0.displayGUIChest((IInventory)var13);
                return true;
            }

            return false;
        } else {
            if (!par0.isSneaking() || par0.getHeldItem() == null) {
                IBlockState var9 = par1.getBlockState(par3);
                if (var9.getBlock().onBlockActivated(par1, par3, var9, par0, par4, par5, par6, par7)) {
                    return true;
                }
            }

            if (par2 == null) {
                return false;
            } else if (this.isCreative()) {
                int var12 = par2.getMetadata();
                int var10 = par2.stackSize;
                boolean var11 = par2.onItemUse(par0, par1, par3, par4, par5, par6, par7);
                par2.setItemDamage(var12);
                par2.stackSize = var10;
                return var11;
            } else {
                return par2.onItemUse(par0, par1, par3, par4, par5, par6, par7);
            }
        }
    }

    public void setWorld(WorldServer par0) {
        this.theWorld = par0;
    }
}
