package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityOtherPlayerMP extends AbstractClientPlayer {
    private boolean isItemInUse;
    private int otherPlayerMPPosRotationIncrements;
    private double otherPlayerMPX;
    private double otherPlayerMPY;
    private double otherPlayerMPZ;
    private double otherPlayerMPYaw;
    private double otherPlayerMPPitch;

    public EntityOtherPlayerMP(World par0, GameProfile par1) {
        super(par0, par1);
        this.stepHeight = 0.0F;
        this.noClip = true;
        this.renderOffsetY = 0.25F;
        this.renderDistanceWeight = 10.0;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        return true;
    }

    @Override
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        this.otherPlayerMPX = par0;
        this.otherPlayerMPY = par2;
        this.otherPlayerMPZ = (double)par4;
        this.otherPlayerMPYaw = par6;
        this.otherPlayerMPPitch = par4;
        this.otherPlayerMPPosRotationIncrements = par5;
    }

    @Override
    public void onUpdate() {
        this.renderOffsetY = 0.0F;
        super.onUpdate();
        this.prevLimbSwingAmount = this.limbSwingAmount;
        double var1 = this.posX - this.prevPosX;
        double var3 = this.posZ - this.prevPosZ;
        float var5 = MathHelper.sqrt_double(var1 * var1 + var3 * var3) * 4.0F;
        if (var5 > 1.0F) {
            var5 = 1.0F;
        }

        this.limbSwingAmount = this.limbSwingAmount + (var5 - this.limbSwingAmount) * 0.4F;
        this.limbSwing = this.limbSwing + this.limbSwingAmount;
        if (!this.isItemInUse && this.isEating() && this.inventory.mainInventory[this.inventory.currentItem] != null) {
            ItemStack var6 = this.inventory.mainInventory[this.inventory.currentItem];
            this.setItemInUse(
                this.inventory.mainInventory[this.inventory.currentItem], var6.getItem().getMaxItemUseDuration(var6)
            );
            this.isItemInUse = true;
        } else if (this.isItemInUse && !this.isEating()) {
            this.clearItemInUse();
            this.isItemInUse = false;
        }
    }

    @Override
    public void onLivingUpdate() {
        if (this.otherPlayerMPPosRotationIncrements > 0) {
            double var1 = this.posX + (this.otherPlayerMPX - this.posX) / this.otherPlayerMPPosRotationIncrements;
            double var3 = this.posY + (this.otherPlayerMPY - this.posY) / this.otherPlayerMPPosRotationIncrements;
            double var5 = this.posZ + (this.otherPlayerMPZ - this.posZ) / this.otherPlayerMPPosRotationIncrements;
            double var7 = this.otherPlayerMPYaw - this.rotationYaw;

            while (var7 < -180.0) {
                var7 += 360.0;
            }

            while (var7 >= 180.0) {
                var7 -= 360.0;
            }

            this.rotationYaw = (float)(this.rotationYaw + var7 / this.otherPlayerMPPosRotationIncrements);
            this.rotationPitch = (float)(
                this.rotationPitch
                    + (this.otherPlayerMPPitch - this.rotationPitch) / this.otherPlayerMPPosRotationIncrements
            );
            this.otherPlayerMPPosRotationIncrements--;
            this.setPosition(var1, var3, var5);
            this.setRotation(this.rotationYaw, this.rotationPitch);
        }

        this.prevCameraYaw = this.cameraYaw;
        this.updateArmSwingProgress();
    }

    @Override
    public void setCurrentItemOrArmor(int par0, ItemStack par1) {
        if (par0 == 0) {
            this.inventory.mainInventory[this.inventory.currentItem] = par1;
        } else {
            this.inventory.armorInventory[par0 - 1] = par1;
        }
    }

    @Override
    public void addChatMessage(IChatComponent par0) {
        Minecraft.getMinecraft().ingameGUI.getChatGUI().printChatMessage(par0);
    }

    @Override
    public boolean canCommandSenderUseCommand(int par0, String par1) {
        return false;
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5);
    }
}
