package net.optifine.override;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class PlayerControllerOF extends PlayerControllerMP {
    private boolean acting = false;
    private BlockPos lastClickBlockPos = null;
    private Entity lastClickEntity = null;

    public PlayerControllerOF(Minecraft par0, NetHandlerPlayClient par1) {
        super(par0, par1);
    }

    @Override
    public boolean clickBlock(BlockPos par0, EnumFacing par1) {
        this.acting = true;
        this.lastClickBlockPos = par0;
        boolean var3 = super.clickBlock(par0, par1);
        this.acting = false;
        return var3;
    }

    @Override
    public boolean onPlayerDamageBlock(BlockPos par0, EnumFacing par1) {
        this.acting = true;
        this.lastClickBlockPos = par0;
        boolean var3 = super.onPlayerDamageBlock(par0, par1);
        this.acting = false;
        return var3;
    }

    @Override
    public boolean sendUseItem(EntityPlayer par0, World par1, ItemStack par2) {
        this.acting = true;
        boolean var4 = super.sendUseItem(par0, par1, par2);
        this.acting = false;
        return var4;
    }

    @Override
    public boolean onPlayerRightClick(
        EntityPlayerSP par0, WorldClient par1, ItemStack par2, BlockPos par3, EnumFacing par4, Vec3 par5
    ) {
        this.acting = true;
        this.lastClickBlockPos = par3;
        boolean var7 = super.onPlayerRightClick(par0, par1, par2, par3, par4, par5);
        this.acting = false;
        return var7;
    }

    @Override
    public boolean interactWithEntitySendPacket(EntityPlayer par0, Entity par1) {
        this.lastClickEntity = par1;
        return super.interactWithEntitySendPacket(par0, par1);
    }

    @Override
    public boolean isPlayerRightClickingOnEntity(EntityPlayer par0, Entity par1, MovingObjectPosition par2) {
        this.lastClickEntity = par1;
        return super.isPlayerRightClickingOnEntity(par0, par1, par2);
    }

    public boolean isActing() {
        return this.acting;
    }

    public BlockPos getLastClickBlockPos() {
        return this.lastClickBlockPos;
    }

    public Entity getLastClickEntity() {
        return this.lastClickEntity;
    }
}
