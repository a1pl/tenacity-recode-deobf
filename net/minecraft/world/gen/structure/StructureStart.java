package net.minecraft.world.gen.structure;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;

public abstract class StructureStart {
    protected LinkedList<StructureComponent> components = new LinkedList<>();
    protected StructureBoundingBox boundingBox;
    private int chunkPosX;
    private int chunkPosZ;

    public StructureStart() {
    }

    public StructureStart(int par0, int par1) {
        this.chunkPosX = par0;
        this.chunkPosZ = par1;
    }

    public StructureBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public LinkedList<StructureComponent> getComponents() {
        return this.components;
    }

    public void generateStructure(World par0, Random par1, StructureBoundingBox par2) {
        Iterator var4 = this.components.iterator();

        while (var4.hasNext()) {
            StructureComponent var5 = (StructureComponent)var4.next();
            if (var5.getBoundingBox().intersectsWith(par2) && !var5.addComponentParts(par0, par1, par2)) {
                var4.remove();
            }
        }
    }

    protected void updateBoundingBox() {
        this.boundingBox = StructureBoundingBox.getNewBoundingBox();

        for (StructureComponent var2 : this.components) {
            this.boundingBox.expandTo(var2.getBoundingBox());
        }
    }

    public NBTTagCompound writeStructureComponentsToNBT(int par0, int par1) {
        NBTTagCompound var3 = new NBTTagCompound();
        var3.setString("id", MapGenStructureIO.getStructureStartName(this));
        var3.setInteger("ChunkX", par0);
        var3.setInteger("ChunkZ", par1);
        var3.setTag("BB", this.boundingBox.toNBTTagIntArray());
        NBTTagList var4 = new NBTTagList();

        for (StructureComponent var6 : this.components) {
            var4.appendTag(var6.createStructureBaseNBT());
        }

        var3.setTag("Children", var4);
        this.writeToNBT(var3);
        return var3;
    }

    public void writeToNBT(NBTTagCompound par0) {
    }

    public void readStructureComponentsFromNBT(World par0, NBTTagCompound par1) {
        this.chunkPosX = par1.getInteger("ChunkX");
        this.chunkPosZ = par1.getInteger("ChunkZ");
        if (par1.hasKey("BB")) {
            this.boundingBox = new StructureBoundingBox(par1.getIntArray("BB"));
        }

        NBTTagList var3 = par1.getTagList("Children", 10);

        for (int var4 = 0; var4 < var3.tagCount(); var4++) {
            this.components.add(MapGenStructureIO.getStructureComponent(var3.getCompoundTagAt(var4), par0));
        }

        this.readFromNBT(par1);
    }

    public void readFromNBT(NBTTagCompound par0) {
    }

    protected void markAvailableHeight(World par0, Random par1, int par2) {
        int var4 = par0.getSeaLevel() - par2;
        int var5 = this.boundingBox.getYSize() + 1;
        if (var5 < var4) {
            var5 += par1.nextInt(var4 - var5);
        }

        int var6 = var5 - this.boundingBox.maxY;
        this.boundingBox.offset(0, var6, 0);

        for (StructureComponent var8 : this.components) {
            var8.func_181138_a(0, var6, 0);
        }
    }

    protected void setRandomHeight(World par0, Random par1, int par2, int par3) {
        int var5 = par3 - par2 + 1 - this.boundingBox.getYSize();
        int var6 = 1;
        if (var5 > 1) {
            var6 = par2 + par1.nextInt(var5);
        } else {
            var6 = par2;
        }

        int var7 = var6 - this.boundingBox.minY;
        this.boundingBox.offset(0, var7, 0);

        for (StructureComponent var9 : this.components) {
            var9.func_181138_a(0, var7, 0);
        }
    }

    public boolean isSizeableStructure() {
        return true;
    }

    public boolean func_175788_a(ChunkCoordIntPair par0) {
        return true;
    }

    public void func_175787_b(ChunkCoordIntPair par0) {
    }

    public int getChunkPosX() {
        return this.chunkPosX;
    }

    public int getChunkPosZ() {
        return this.chunkPosZ;
    }
}
