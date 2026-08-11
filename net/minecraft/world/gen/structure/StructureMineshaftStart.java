package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class StructureMineshaftStart extends StructureStart {
    public StructureMineshaftStart() {
    }

    public StructureMineshaftStart(World par0, Random par1, int par2, int par3) {
        super(par2, par3);
        StructureMineshaftPieces.Room var5 = new StructureMineshaftPieces.Room(
            0, par1, (par2 << 4) + 2, (par3 << 4) + 2
        );
        this.components.add(var5);
        var5.buildComponent(var5, this.components, par1);
        this.updateBoundingBox();
        this.markAvailableHeight(par0, par1, 10);
    }
}
