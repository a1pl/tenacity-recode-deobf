package net.optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorRaw;
import net.optifine.util.IntegratedServerUtils;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;

public class RandomEntities {
    private static Map<String, RandomEntityProperties> mapProperties = new HashMap<>();
    private static boolean active = false;
    private static RenderGlobal renderGlobal;
    private static RandomEntity randomEntity = new RandomEntity();
    private static TileEntityRendererDispatcher tileEntityRendererDispatcher;
    private static RandomTileEntity randomTileEntity = new RandomTileEntity();
    private static boolean working = false;
    public static final String SUFFIX_PNG = ".png";
    public static final String SUFFIX_PROPERTIES = ".properties";
    public static final String PREFIX_TEXTURES_ENTITY = "textures/entity/";
    public static final String PREFIX_TEXTURES_PAINTING = "textures/painting/";
    public static final String PREFIX_TEXTURES = "textures/";
    public static final String PREFIX_OPTIFINE_RANDOM = "optifine/random/";
    public static final String PREFIX_MCPATCHER_MOB = "mcpatcher/mob/";
    private static final String[] DEPENDANT_SUFFIXES = new String[]{
        "_armor", "_eyes", "_exploding", "_shooting", "_fur", "_eyes", "_invulnerable", "_angry", "_tame", "_collar"
    };
    private static final String PREFIX_DYNAMIC_TEXTURE_HORSE = "horse/";
    private static final String[] HORSE_TEXTURES = (String[])ReflectorRaw.getFieldValue(
        null, EntityHorse.class, String[].class, 2
    );
    private static final String[] HORSE_TEXTURES_ABBR = (String[])ReflectorRaw.getFieldValue(
        null, EntityHorse.class, String[].class, 3
    );

    public static void entityLoaded(Entity par0, World par1) {
        if (par1 != null) {
            DataWatcher var2 = par0.getDataWatcher();
            var2.spawnPosition = par0.getPosition();
            var2.spawnBiome = par1.getBiomeGenForCoords(var2.spawnPosition);
            UUID var3 = par0.getUniqueID();
            if (par0 instanceof EntityVillager) {
                updateEntityVillager(var3, (EntityVillager)par0);
            }
        }
    }

    public static void entityUnloaded(Entity par0, World par1) {
    }

    private static void updateEntityVillager(UUID par0, EntityVillager par1) {
        Entity var2 = IntegratedServerUtils.getEntity(par0);
        if (var2 instanceof EntityVillager) {
            EntityVillager var3 = (EntityVillager)var2;
            int var4 = var3.getProfession();
            par1.setProfession(var4);
            int var5 = Reflector.getFieldValueInt(var3, Reflector.EntityVillager_careerId, 0);
            Reflector.setFieldValueInt(par1, Reflector.EntityVillager_careerId, var5);
            int var6 = Reflector.getFieldValueInt(var3, Reflector.EntityVillager_careerLevel, 0);
            Reflector.setFieldValueInt(par1, Reflector.EntityVillager_careerLevel, var6);
        }
    }

    public static void worldChanged(World par0, World par1) {
        if (par1 != null) {
            List var2 = par1.getLoadedEntityList();

            for (int var3 = 0; var3 < var2.size(); var3++) {
                Entity var4 = (Entity)var2.get(var3);
                entityLoaded(var4, par1);
            }
        }

        randomEntity.setEntity((Entity)null);
        randomTileEntity.setTileEntity((TileEntity)null);
    }

    public static ResourceLocation getTextureLocation(ResourceLocation par0) {
        if (!active) {
            return par0;
        }

        if (working) {
            return par0;
        }

        ResourceLocation var1;
        try {
            working = true;
            IRandomEntity var2 = getRandomEntityRendered();
            if (var2 != null) {
                String var3 = par0.getResourcePath();
                if (var3.startsWith("horse/")) {
                    var3 = getHorseTexturePath(var3, "horse/".length());
                }

                if (!var3.startsWith("textures/entity/") && !var3.startsWith("textures/painting/")) {
                    return par0;
                }

                RandomEntityProperties var4 = mapProperties.get(var3);
                if (var4 == null) {
                    return par0;
                }

                return var4.getTextureLocation(par0, var2);
            }

            var1 = par0;
        } finally {
            working = false;
        }

        return var1;
    }

    private static String getHorseTexturePath(String par0, int par1) {
        if (HORSE_TEXTURES != null && HORSE_TEXTURES_ABBR != null) {
            for (int var2 = 0; var2 < HORSE_TEXTURES_ABBR.length; var2++) {
                String var3 = HORSE_TEXTURES_ABBR[var2];
                if (par0.startsWith(var3, par1)) {
                    return HORSE_TEXTURES[var2];
                }
            }

            return par0;
        } else {
            return par0;
        }
    }

    private static IRandomEntity getRandomEntityRendered() {
        if (renderGlobal.renderedEntity != null) {
            randomEntity.setEntity(renderGlobal.renderedEntity);
            return randomEntity;
        }

        if (tileEntityRendererDispatcher.tileEntityRendered != null) {
            TileEntity var0 = tileEntityRendererDispatcher.tileEntityRendered;
            if (var0.getWorld() != null) {
                randomTileEntity.setTileEntity(var0);
                return randomTileEntity;
            }
        }

        return null;
    }

    private static RandomEntityProperties makeProperties(ResourceLocation par0, boolean par1) {
        String var2 = par0.getResourcePath();
        ResourceLocation var3 = getLocationProperties(par0, par1);
        if (var3 != null) {
            RandomEntityProperties var4 = parseProperties(var3, par0);
            if (var4 != null) {
                return var4;
            }
        }

        ResourceLocation[] var5 = getLocationsVariants(par0, par1);
        return var5 == null ? null : new RandomEntityProperties(var2, var5);
    }

    private static RandomEntityProperties parseProperties(ResourceLocation par0, ResourceLocation par1) {
        try {
            String var2 = par0.getResourcePath();
            dbg(par1.getResourcePath() + ", properties: " + var2);
            InputStream var3 = Config.getResourceStream(par0);
            if (var3 == null) {
                warn("Properties not found: " + var2);
                return null;
            } else {
                PropertiesOrdered var4 = new PropertiesOrdered();
                var4.load(var3);
                var3.close();
                RandomEntityProperties var5 = new RandomEntityProperties(var4, var2, par1);
                return !var5.isValid(var2) ? null : var5;
            }
        } catch (FileNotFoundException var6) {
            warn("File not found: " + par1.getResourcePath());
            return null;
        } catch (IOException var7) {
            var7.printStackTrace();
            return null;
        }
    }

    private static ResourceLocation getLocationProperties(ResourceLocation par0, boolean par1) {
        ResourceLocation var2 = getLocationRandom(par0, par1);
        if (var2 == null) {
            return null;
        }

        String var3 = var2.getResourceDomain();
        String var4 = var2.getResourcePath();
        String var5 = StrUtils.removeSuffix(var4, ".png");
        String var6 = var5 + ".properties";
        ResourceLocation var7 = new ResourceLocation(var3, var6);
        if (Config.hasResource(var7)) {
            return var7;
        }

        String var8 = getParentTexturePath(var5);
        if (var8 == null) {
            return null;
        }

        ResourceLocation var9 = new ResourceLocation(var3, var8 + ".properties");
        return Config.hasResource(var9) ? var9 : null;
    }

    protected static ResourceLocation getLocationRandom(ResourceLocation par0, boolean par1) {
        String var2 = par0.getResourceDomain();
        String var3 = par0.getResourcePath();
        String var4 = "textures/";
        String var5 = "optifine/random/";
        if (par1) {
            var4 = "textures/entity/";
            var5 = "mcpatcher/mob/";
        }

        if (!var3.startsWith(var4)) {
            return null;
        }

        String var6 = StrUtils.replacePrefix(var3, var4, var5);
        return new ResourceLocation(var2, var6);
    }

    private static String getPathBase(String par0) {
        return par0.startsWith("optifine/random/")
            ? StrUtils.replacePrefix(par0, "optifine/random/", "textures/")
            : (
                par0.startsWith("mcpatcher/mob/")
                    ? StrUtils.replacePrefix(par0, "mcpatcher/mob/", "textures/entity/")
                    : null
            );
    }

    protected static ResourceLocation getLocationIndexed(ResourceLocation par0, int par1) {
        if (par0 == null) {
            return null;
        }

        String var2 = par0.getResourcePath();
        int var3 = var2.lastIndexOf(46);
        if (var3 < 0) {
            return null;
        }

        String var4 = var2.substring(0, var3);
        String var5 = var2.substring(var3);
        String var6 = var4 + par1 + var5;
        return new ResourceLocation(par0.getResourceDomain(), var6);
    }

    private static String getParentTexturePath(String par0) {
        for (int var1 = 0; var1 < DEPENDANT_SUFFIXES.length; var1++) {
            String var2 = DEPENDANT_SUFFIXES[var1];
            if (par0.endsWith(var2)) {
                return StrUtils.removeSuffix(par0, var2);
            }
        }

        return null;
    }

    private static ResourceLocation[] getLocationsVariants(ResourceLocation par0, boolean par1) {
        ArrayList var2 = new ArrayList();
        var2.add(par0);
        ResourceLocation var3 = getLocationRandom(par0, par1);
        if (var3 == null) {
            return null;
        }

        for (int var4 = 1; var4 < var2.size() + 10; var4++) {
            int var5 = var4 + 1;
            ResourceLocation var6 = getLocationIndexed(var3, var5);
            if (Config.hasResource(var6)) {
                var2.add(var6);
            }
        }

        if (var2.size() <= 1) {
            return null;
        }

        ResourceLocation[] var7 = var2.toArray(new ResourceLocation[var2.size()]);
        dbg(par0.getResourcePath() + ", variants: " + var7.length);
        return var7;
    }

    public static void update() {
        mapProperties.clear();
        active = false;
        if (Config.isRandomEntities()) {
            initialize();
        }
    }

    private static void initialize() {
        renderGlobal = Config.getRenderGlobal();
        tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
        String[] var0 = new String[]{"optifine/random/", "mcpatcher/mob/"};
        String[] var1 = new String[]{".png", ".properties"};
        String[] var2 = ResUtils.collectFiles(var0, var1);
        HashSet var3 = new HashSet();

        for (int var4 = 0; var4 < var2.length; var4++) {
            String var5 = var2[var4];
            var5 = StrUtils.removeSuffix(var5, var1);
            var5 = StrUtils.trimTrailing(var5, "0123456789");
            var5 = var5 + ".png";
            String var6 = getPathBase(var5);
            if (!var3.contains(var6)) {
                var3.add(var6);
                ResourceLocation var7 = new ResourceLocation(var6);
                if (Config.hasResource(var7)) {
                    RandomEntityProperties var8 = mapProperties.get(var6);
                    if (var8 == null) {
                        var8 = makeProperties(var7, false);
                        if (var8 == null) {
                            var8 = makeProperties(var7, true);
                        }

                        if (var8 != null) {
                            mapProperties.put(var6, var8);
                        }
                    }
                }
            }
        }

        active = !mapProperties.isEmpty();
    }

    public static void dbg(String par0) {
        Config.dbg("RandomEntities: " + par0);
    }

    public static void warn(String par0) {
        Config.warn("RandomEntities: " + par0);
    }
}
