package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec4b;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;

public class MapData extends WorldSavedData {
    public int xCenter;
    public int zCenter;
    public byte dimension;
    public byte scale;
    public byte[] colors = new byte[16384];
    public List<MapData.MapInfo> playersArrayList = Lists.newArrayList();
    private Map<EntityPlayer, MapData.MapInfo> playersHashMap = Maps.newHashMap();
    public Map<String, Vec4b> mapDecorations = Maps.newLinkedHashMap();

    public MapData(String par0) {
        super(par0);
    }

    public void calculateMapCenter(double par0, double par1, int par2) {
        int var6 = 128 * (1 << par2);
        int var7 = MathHelper.floor_double((par0 + 64.0) / var6);
        int var8 = MathHelper.floor_double((par2 + 64.0) / var6);
        this.xCenter = var7 * var6 + var6 / 2 - 64;
        this.zCenter = var8 * var6 + var6 / 2 - 64;
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        this.dimension = par0.getByte("dimension");
        this.xCenter = par0.getInteger("xCenter");
        this.zCenter = par0.getInteger("zCenter");
        this.scale = par0.getByte("scale");
        this.scale = (byte)MathHelper.clamp_int(this.scale, 0, 4);
        short var2 = par0.getShort("width");
        short var3 = par0.getShort("height");
        if (var2 == 128 && var3 == 128) {
            this.colors = par0.getByteArray("colors");
        } else {
            byte[] var4 = par0.getByteArray("colors");
            this.colors = new byte[16384];
            int var5 = (128 - var2) / 2;
            int var6 = (128 - var3) / 2;

            for (int var7 = 0; var7 < var3; var7++) {
                int var8 = var7 + var6;
                if (var8 >= 0 || var8 < 128) {
                    for (int var9 = 0; var9 < var2; var9++) {
                        int var10 = var9 + var5;
                        if (var10 >= 0 || var10 < 128) {
                            this.colors[var10 + var8 * 128] = var4[var9 + var7 * var2];
                        }
                    }
                }
            }
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        par0.setByte("dimension", this.dimension);
        par0.setInteger("xCenter", this.xCenter);
        par0.setInteger("zCenter", this.zCenter);
        par0.setByte("scale", this.scale);
        par0.setShort("width", (short)128);
        par0.setShort("height", (short)128);
        par0.setByteArray("colors", this.colors);
    }

    public void updateVisiblePlayers(EntityPlayer par0, ItemStack par1) {
        if (!this.playersHashMap.containsKey(par0)) {
            MapData.MapInfo var3 = new MapData.MapInfo(par0);
            this.playersHashMap.put(par0, var3);
            this.playersArrayList.add(var3);
        }

        if (!par0.inventory.hasItemStack(par1)) {
            this.mapDecorations.remove(par0.getName());
        }

        for (int var6 = 0; var6 < this.playersArrayList.size(); var6++) {
            MapData.MapInfo var4 = this.playersArrayList.get(var6);
            if (!var4.entityplayerObj.isDead
                && (var4.entityplayerObj.inventory.hasItemStack(par1) || par1.isOnItemFrame())) {
                if (!par1.isOnItemFrame() && var4.entityplayerObj.dimension == this.dimension) {
                    this.updateDecorations(
                        0,
                        var4.entityplayerObj.worldObj,
                        var4.entityplayerObj.getName(),
                        var4.entityplayerObj.posX,
                        var4.entityplayerObj.posZ,
                        var4.entityplayerObj.rotationYaw
                    );
                }
            } else {
                this.playersHashMap.remove(var4.entityplayerObj);
                this.playersArrayList.remove(var4);
            }
        }

        if (par1.isOnItemFrame()) {
            EntityItemFrame var7 = par1.getItemFrame();
            BlockPos var9 = var7.getHangingPosition();
            this.updateDecorations(
                1,
                par0.worldObj,
                "frame-" + var7.getEntityId(),
                var9.getX(),
                var9.getZ(),
                var7.facingDirection.getHorizontalIndex() * 90
            );
        }

        if (par1.hasTagCompound() && par1.getTagCompound().hasKey("Decorations", 9)) {
            NBTTagList var8 = par1.getTagCompound().getTagList("Decorations", 10);

            for (int var10 = 0; var10 < var8.tagCount(); var10++) {
                NBTTagCompound var5 = var8.getCompoundTagAt(var10);
                if (!this.mapDecorations.containsKey(var5.getString("id"))) {
                    this.updateDecorations(
                        var5.getByte("type"),
                        par0.worldObj,
                        var5.getString("id"),
                        var5.getDouble("x"),
                        var5.getDouble("z"),
                        var5.getDouble("rot")
                    );
                }
            }
        }
    }

    private void updateDecorations(int par0, World par1, String par2, double par3, double par4, double par5) {
        int var10 = 1 << this.scale;
        float var11 = (float)(par3 - this.xCenter) / var10;
        float var12 = (float)(par5 - this.zCenter) / var10;
        byte var13 = (byte)(var11 * 2.0F + 0.5);
        byte var14 = (byte)(var12 * 2.0F + 0.5);
        byte var15 = 63;
        byte var16;
        if (var11 >= -var15 && var12 >= -var15 && var11 <= var15 && var12 <= var15) {
            par5 += par5 < 0.0 ? -8.0 : 8.0;
            var16 = (byte)(par5 * 16.0 / 360.0);
            if (this.dimension < 0) {
                int var17 = (int)(par1.getWorldInfo().getWorldTime() / 10L);
                var16 = (byte)(var17 * var17 * 34187121 + var17 * 121 >> 15 & 15);
            }
        } else {
            if (Math.abs(var11) >= 320.0F || Math.abs(var12) >= 320.0F) {
                this.mapDecorations.remove(par2);
                return;
            }

            par0 = 6;
            var16 = 0;
            if (var11 <= -var15) {
                var13 = (byte)(var15 * 2 + 2.5);
            }

            if (var12 <= -var15) {
                var14 = (byte)(var15 * 2 + 2.5);
            }

            if (var11 >= var15) {
                var13 = (byte)(var15 * 2 + 1);
            }

            if (var12 >= var15) {
                var14 = (byte)(var15 * 2 + 1);
            }
        }

        this.mapDecorations.put(par2, new Vec4b((byte)par0, var13, var14, var16));
    }

    public Packet getMapPacket(ItemStack par0, World par1, EntityPlayer par2) {
        MapData.MapInfo var4 = this.playersHashMap.get(par2);
        return var4 == null ? null : var4.getPacket(par0);
    }

    public void updateMapData(int par0, int par1) {
        super.markDirty();

        for (MapData.MapInfo var4 : this.playersArrayList) {
            var4.update(par0, par1);
        }
    }

    public MapData.MapInfo getMapInfo(EntityPlayer par0) {
        MapData.MapInfo var2 = this.playersHashMap.get(par0);
        if (var2 == null) {
            var2 = new MapData.MapInfo(par0);
            this.playersHashMap.put(par0, var2);
            this.playersArrayList.add(var2);
        }

        return var2;
    }

    public class MapInfo {
        public final EntityPlayer entityplayerObj;
        private boolean field_176105_d = true;
        private int minX = 0;
        private int minY = 0;
        private int maxX = 127;
        private int maxY = 127;
        private int field_176109_i;
        public int field_82569_d;

        public MapInfo(EntityPlayer par1) {
            this.entityplayerObj = par1;
        }

        public Packet getPacket(ItemStack par0) {
            if (this.field_176105_d) {
                this.field_176105_d = false;
                return new S34PacketMaps(
                    par0.getMetadata(),
                    MapData.this.scale,
                    MapData.this.mapDecorations.values(),
                    MapData.this.colors,
                    this.minX,
                    this.minY,
                    this.maxX + 1 - this.minX,
                    this.maxY + 1 - this.minY
                );
            } else {
                return this.field_176109_i++ % 5 == 0
                    ? new S34PacketMaps(
                        par0.getMetadata(),
                        MapData.this.scale,
                        MapData.this.mapDecorations.values(),
                        MapData.this.colors,
                        0,
                        0,
                        0,
                        0
                    )
                    : null;
            }
        }

        public void update(int par0, int par1) {
            if (this.field_176105_d) {
                this.minX = Math.min(this.minX, par0);
                this.minY = Math.min(this.minY, par1);
                this.maxX = Math.max(this.maxX, par0);
                this.maxY = Math.max(this.maxY, par1);
            } else {
                this.field_176105_d = true;
                this.minX = par0;
                this.minY = par1;
                this.maxX = par0;
                this.maxY = par1;
            }
        }
    }
}
