package net.minecraft.world.demo;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class DemoWorldManager extends ItemInWorldManager {
    private boolean field_73105_c;
    private boolean demoTimeExpired;
    private int field_73104_e;
    private int field_73102_f;

    public DemoWorldManager(World par0) {
        super(par0);
    }

    @Override
    public void updateBlockRemoving() {
        super.updateBlockRemoving();
        this.field_73102_f++;
        long var1 = this.theWorld.getTotalWorldTime();
        long var3 = var1 / 24000L + 1L;
        if (!this.field_73105_c && this.field_73102_f > 20) {
            this.field_73105_c = true;
            this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 0.0F));
        }

        this.demoTimeExpired = var1 > 120500L;
        if (this.demoTimeExpired) {
            this.field_73104_e++;
        }

        if (var1 % 24000L == 500L) {
            if (var3 <= 6L) {
                this.thisPlayerMP.addChatMessage(new ChatComponentTranslation("demo.day." + var3));
            }
        } else if (var3 == 1L) {
            if (var1 == 100L) {
                this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 101.0F));
            } else if (var1 == 175L) {
                this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 102.0F));
            } else if (var1 == 250L) {
                this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 103.0F));
            }
        } else if (var3 == 5L && var1 % 24000L == 22000L) {
            this.thisPlayerMP.addChatMessage(new ChatComponentTranslation("demo.day.warning"));
        }
    }

    private void sendDemoReminder() {
        if (this.field_73104_e > 100) {
            this.thisPlayerMP.addChatMessage(new ChatComponentTranslation("demo.reminder"));
            this.field_73104_e = 0;
        }
    }

    @Override
    public void onBlockClicked(BlockPos par0, EnumFacing par1) {
        if (this.demoTimeExpired) {
            this.sendDemoReminder();
        } else {
            super.onBlockClicked(par0, par1);
        }
    }

    @Override
    public void blockRemoving(BlockPos par0) {
        if (!this.demoTimeExpired) {
            super.blockRemoving(par0);
        }
    }

    @Override
    public boolean tryHarvestBlock(BlockPos par0) {
        return this.demoTimeExpired ? false : super.tryHarvestBlock(par0);
    }

    @Override
    public boolean tryUseItem(EntityPlayer par0, World par1, ItemStack par2) {
        if (this.demoTimeExpired) {
            this.sendDemoReminder();
            return false;
        } else {
            return super.tryUseItem(par0, par1, par2);
        }
    }

    @Override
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
        if (this.demoTimeExpired) {
            this.sendDemoReminder();
            return false;
        } else {
            return super.activateBlockOrUseItem(par0, par1, par2, par3, par4, par5, par6, par7);
        }
    }
}
