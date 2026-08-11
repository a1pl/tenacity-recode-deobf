package net.minecraft.entity.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class EntityPainting extends EntityHanging {
    public EntityPainting.EnumArt art;

    public EntityPainting(World par0) {
        super(par0);
    }

    public EntityPainting(World par0, BlockPos par1, EnumFacing par2) {
        super(par0, par1);
        ArrayList var4 = Lists.newArrayList();

        for (EntityPainting.EnumArt var8 : EntityPainting.EnumArt.values()) {
            this.art = var8;
            this.updateFacingWithBoundingBox(par2);
            if (this.onValidSurface()) {
                var4.add(var8);
            }
        }

        if (!var4.isEmpty()) {
            this.art = (EntityPainting.EnumArt)var4.get(this.rand.nextInt(var4.size()));
        }

        this.updateFacingWithBoundingBox(par2);
    }

    public EntityPainting(World par0, BlockPos par1, EnumFacing par2, String par3) {
        this(par0, par1, par2);

        for (EntityPainting.EnumArt var8 : EntityPainting.EnumArt.values()) {
            if (var8.title.equals(par3)) {
                this.art = var8;
                break;
            }
        }

        this.updateFacingWithBoundingBox(par2);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setString("Motive", this.art.title);
        super.writeEntityToNBT(par0);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        String var2 = par0.getString("Motive");

        for (EntityPainting.EnumArt var6 : EntityPainting.EnumArt.values()) {
            if (var6.title.equals(var2)) {
                this.art = var6;
            }
        }

        if (this.art == null) {
            this.art = EntityPainting.EnumArt.KEBAB;
        }

        super.readEntityFromNBT(par0);
    }

    @Override
    public int getWidthPixels() {
        return this.art.sizeX;
    }

    @Override
    public int getHeightPixels() {
        return this.art.sizeY;
    }

    @Override
    public void onBroken(Entity par0) {
        if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            if (par0 instanceof EntityPlayer) {
                EntityPlayer var2 = (EntityPlayer)par0;
                if (var2.capabilities.isCreativeMode) {
                    return;
                }
            }

            this.entityDropItem(new ItemStack(Items.painting), 0.0F);
        }
    }

    @Override
    public void setLocationAndAngles(double par0, double par1, double par2, float par3, float par4) {
        BlockPos var9 = this.hangingPosition.add(par0 - this.posX, par2 - this.posY, par4 - this.posZ);
        this.setPosition(var9.getX(), var9.getY(), var9.getZ());
    }

    @Override
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        BlockPos var11 = this.hangingPosition.add(par0 - this.posX, par2 - this.posY, par4 - this.posZ);
        this.setPosition(var11.getX(), var11.getY(), var11.getZ());
    }

    public enum EnumArt {
        KEBAB("Kebab", 16, 16, 0, 0),
        AZTEC("Aztec", 16, 16, 16, 0),
        ALBAN("Alban", 16, 16, 32, 0),
        AZTEC_2("Aztec2", 16, 16, 48, 0),
        BOMB("Bomb", 16, 16, 64, 0),
        PLANT("Plant", 16, 16, 80, 0),
        WASTELAND("Wasteland", 16, 16, 96, 0),
        POOL("Pool", 32, 16, 0, 32),
        COURBET("Courbet", 32, 16, 32, 32),
        SEA("Sea", 32, 16, 64, 32),
        SUNSET("Sunset", 32, 16, 96, 32),
        CREEBET("Creebet", 32, 16, 128, 32),
        WANDERER("Wanderer", 16, 32, 0, 64),
        GRAHAM("Graham", 16, 32, 16, 64),
        MATCH("Match", 32, 32, 0, 128),
        BUST("Bust", 32, 32, 32, 128),
        STAGE("Stage", 32, 32, 64, 128),
        VOID("Void", 32, 32, 96, 128),
        SKULL_AND_ROSES("SkullAndRoses", 32, 32, 128, 128),
        WITHER("Wither", 32, 32, 160, 128),
        FIGHTERS("Fighters", 64, 32, 0, 96),
        POINTER("Pointer", 64, 64, 0, 192),
        PIGSCENE("Pigscene", 64, 64, 64, 192),
        BURNING_SKULL("BurningSkull", 64, 64, 128, 192),
        SKELETON("Skeleton", 64, 48, 192, 64),
        DONKEY_KONG("DonkeyKong", 64, 48, 192, 112);

        public static final int field_180001_A = "SkullAndRoses".length();
        public final String title;
        public final int sizeX;
        public final int sizeY;
        public final int offsetX;
        public final int offsetY;

        EnumArt(String par2, int par3, int par4, int par5, int par6) {
            this.title = par2;
            this.sizeX = par3;
            this.sizeY = par4;
            this.offsetX = par5;
            this.offsetY = par6;
        }
    }
}
