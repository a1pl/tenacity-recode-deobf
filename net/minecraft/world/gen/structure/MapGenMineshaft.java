package net.minecraft.world.gen.structure;

import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.MathHelper;

public class MapGenMineshaft extends MapGenStructure {
    private double field_82673_e = 0.004;

    public MapGenMineshaft() {
    }

    @Override
    public String getStructureName() {
        return "Mineshaft";
    }

    public MapGenMineshaft(Map<String, String> par0) {
        for (Entry var3 : par0.entrySet()) {
            if (((String)var3.getKey()).equals("chance")) {
                this.field_82673_e = MathHelper.parseDoubleWithDefault((String)var3.getValue(), this.field_82673_e);
            }
        }
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int par0, int par1) {
        return this.rand.nextDouble() < this.field_82673_e
            && this.rand.nextInt(80) < Math.max(Math.abs(par0), Math.abs(par1));
    }

    @Override
    protected StructureStart getStructureStart(int par0, int par1) {
        return new StructureMineshaftStart(this.worldObj, this.rand, par0, par1);
    }
}
