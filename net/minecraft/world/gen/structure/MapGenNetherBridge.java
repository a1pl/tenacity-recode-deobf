package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class MapGenNetherBridge extends MapGenStructure {
    private List<BiomeGenBase.SpawnListEntry> spawnList = Lists.newArrayList();

    public MapGenNetherBridge() {
        this.spawnList.add(new BiomeGenBase.SpawnListEntry(EntityBlaze.class, 10, 2, 3));
        this.spawnList.add(new BiomeGenBase.SpawnListEntry(EntityPigZombie.class, 5, 4, 4));
        this.spawnList.add(new BiomeGenBase.SpawnListEntry(EntitySkeleton.class, 10, 4, 4));
        this.spawnList.add(new BiomeGenBase.SpawnListEntry(EntityMagmaCube.class, 3, 4, 4));
    }

    @Override
    public String getStructureName() {
        return "Fortress";
    }

    public List<BiomeGenBase.SpawnListEntry> getSpawnList() {
        return this.spawnList;
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int par0, int par1) {
        int var3 = par0 >> 4;
        int var4 = par1 >> 4;
        this.rand.setSeed(var3 ^ var4 << 4 ^ this.worldObj.getSeed());
        this.rand.nextInt();
        return this.rand.nextInt(3) != 0
            ? false
            : (par0 != (var3 << 4) + 4 + this.rand.nextInt(8) ? false : par1 == (var4 << 4) + 4 + this.rand.nextInt(8));
    }

    @Override
    protected StructureStart getStructureStart(int par0, int par1) {
        return new MapGenNetherBridge.Start(this.worldObj, this.rand, par0, par1);
    }

    public static class Start extends StructureStart {
        public Start() {
        }

        public Start(World par0, Random par1, int par2, int par3) {
            super(par2, par3);
            StructureNetherBridgePieces.Start var5 = new StructureNetherBridgePieces.Start(
                par1, (par2 << 4) + 2, (par3 << 4) + 2
            );
            this.components.add(var5);
            var5.buildComponent(var5, this.components, par1);
            List var6 = var5.field_74967_d;

            while (!var6.isEmpty()) {
                int var7 = par1.nextInt(var6.size());
                StructureComponent var8 = (StructureComponent)var6.remove(var7);
                var8.buildComponent(var5, this.components, par1);
            }

            this.updateBoundingBox();
            this.setRandomHeight(par0, par1, 48, 70);
        }
    }
}
