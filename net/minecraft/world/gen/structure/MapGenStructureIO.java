package net.minecraft.world.gen.structure;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MapGenStructureIO {
    private static final Logger logger = LogManager.getLogger();
    private static Map<String, Class<? extends StructureStart>> startNameToClassMap = Maps.newHashMap();
    private static Map<Class<? extends StructureStart>, String> startClassToNameMap = Maps.newHashMap();
    private static Map<String, Class<? extends StructureComponent>> componentNameToClassMap = Maps.newHashMap();
    private static Map<Class<? extends StructureComponent>, String> componentClassToNameMap = Maps.newHashMap();

    private static void registerStructure(Class<? extends StructureStart> par0, String par1) {
        startNameToClassMap.put(par1, par0);
        startClassToNameMap.put(par0, par1);
    }

    static void registerStructureComponent(Class<? extends StructureComponent> par0, String par1) {
        componentNameToClassMap.put(par1, par0);
        componentClassToNameMap.put(par0, par1);
    }

    public static String getStructureStartName(StructureStart par0) {
        return startClassToNameMap.get(par0.getClass());
    }

    public static String getStructureComponentName(StructureComponent par0) {
        return componentClassToNameMap.get(par0.getClass());
    }

    public static StructureStart getStructureStart(NBTTagCompound par0, World par1) {
        StructureStart var2 = null;

        try {
            Class var3 = startNameToClassMap.get(par0.getString("id"));
            if (var3 != null) {
                var2 = (StructureStart)var3.newInstance();
            }
        } catch (Exception var4) {
            logger.warn("Failed Start with id " + par0.getString("id"));
            var4.printStackTrace();
        }

        if (var2 != null) {
            var2.readStructureComponentsFromNBT(par1, par0);
        } else {
            logger.warn("Skipping Structure with id " + par0.getString("id"));
        }

        return var2;
    }

    public static StructureComponent getStructureComponent(NBTTagCompound par0, World par1) {
        StructureComponent var2 = null;

        try {
            Class var3 = componentNameToClassMap.get(par0.getString("id"));
            if (var3 != null) {
                var2 = (StructureComponent)var3.newInstance();
            }
        } catch (Exception var4) {
            logger.warn("Failed Piece with id " + par0.getString("id"));
            var4.printStackTrace();
        }

        if (var2 != null) {
            var2.readStructureBaseNBT(par1, par0);
        } else {
            logger.warn("Skipping Piece with id " + par0.getString("id"));
        }

        return var2;
    }

    static {
        registerStructure(StructureMineshaftStart.class, "Mineshaft");
        registerStructure(MapGenVillage.Start.class, "Village");
        registerStructure(MapGenNetherBridge.Start.class, "Fortress");
        registerStructure(MapGenStronghold.Start.class, "Stronghold");
        registerStructure(MapGenScatteredFeature.Start.class, "Temple");
        registerStructure(StructureOceanMonument.StartMonument.class, "Monument");
        StructureMineshaftPieces.registerStructurePieces();
        StructureVillagePieces.registerVillagePieces();
        StructureNetherBridgePieces.registerNetherFortressPieces();
        StructureStrongholdPieces.registerStrongholdPieces();
        ComponentScatteredFeaturePieces.registerScatteredFeaturePieces();
        StructureOceanMonumentPieces.registerOceanMonumentPieces();
    }
}
