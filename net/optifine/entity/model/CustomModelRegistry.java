package net.optifine.entity.model;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.src.Config;

public class CustomModelRegistry {
    private static Map<String, ModelAdapter> mapModelAdapters = makeMapModelAdapters();

    private static Map<String, ModelAdapter> makeMapModelAdapters() {
        LinkedHashMap var0 = new LinkedHashMap();
        addModelAdapter(var0, new ModelAdapterArmorStand());
        addModelAdapter(var0, new ModelAdapterBat());
        addModelAdapter(var0, new ModelAdapterBlaze());
        addModelAdapter(var0, new ModelAdapterBoat());
        addModelAdapter(var0, new ModelAdapterCaveSpider());
        addModelAdapter(var0, new ModelAdapterChicken());
        addModelAdapter(var0, new ModelAdapterCow());
        addModelAdapter(var0, new ModelAdapterCreeper());
        addModelAdapter(var0, new ModelAdapterDragon());
        addModelAdapter(var0, new ModelAdapterEnderCrystal());
        addModelAdapter(var0, new ModelAdapterEnderman());
        addModelAdapter(var0, new ModelAdapterEndermite());
        addModelAdapter(var0, new ModelAdapterGhast());
        addModelAdapter(var0, new ModelAdapterGuardian());
        addModelAdapter(var0, new ModelAdapterHorse());
        addModelAdapter(var0, new ModelAdapterIronGolem());
        addModelAdapter(var0, new ModelAdapterLeadKnot());
        addModelAdapter(var0, new ModelAdapterMagmaCube());
        addModelAdapter(var0, new ModelAdapterMinecart());
        addModelAdapter(var0, new ModelAdapterMinecartTnt());
        addModelAdapter(var0, new ModelAdapterMinecartMobSpawner());
        addModelAdapter(var0, new ModelAdapterMooshroom());
        addModelAdapter(var0, new ModelAdapterOcelot());
        addModelAdapter(var0, new ModelAdapterPig());
        addModelAdapter(var0, new ModelAdapterPigZombie());
        addModelAdapter(var0, new ModelAdapterRabbit());
        addModelAdapter(var0, new ModelAdapterSheep());
        addModelAdapter(var0, new ModelAdapterSilverfish());
        addModelAdapter(var0, new ModelAdapterSkeleton());
        addModelAdapter(var0, new ModelAdapterSlime());
        addModelAdapter(var0, new ModelAdapterSnowman());
        addModelAdapter(var0, new ModelAdapterSpider());
        addModelAdapter(var0, new ModelAdapterSquid());
        addModelAdapter(var0, new ModelAdapterVillager());
        addModelAdapter(var0, new ModelAdapterWitch());
        addModelAdapter(var0, new ModelAdapterWither());
        addModelAdapter(var0, new ModelAdapterWitherSkull());
        addModelAdapter(var0, new ModelAdapterWolf());
        addModelAdapter(var0, new ModelAdapterZombie());
        addModelAdapter(var0, new ModelAdapterSheepWool());
        addModelAdapter(var0, new ModelAdapterBanner());
        addModelAdapter(var0, new ModelAdapterBook());
        addModelAdapter(var0, new ModelAdapterChest());
        addModelAdapter(var0, new ModelAdapterChestLarge());
        addModelAdapter(var0, new ModelAdapterEnderChest());
        addModelAdapter(var0, new ModelAdapterHeadHumanoid());
        addModelAdapter(var0, new ModelAdapterHeadSkeleton());
        addModelAdapter(var0, new ModelAdapterSign());
        return var0;
    }

    private static void addModelAdapter(Map<String, ModelAdapter> par0, ModelAdapter par1) {
        addModelAdapter(par0, par1, par1.getName());
        String[] var2 = par1.getAliases();
        if (var2 != null) {
            for (int var3 = 0; var3 < var2.length; var3++) {
                String var4 = var2[var3];
                addModelAdapter(par0, par1, var4);
            }
        }

        ModelBase var8 = par1.makeModel();
        String[] var9 = par1.getModelRendererNames();

        for (int var5 = 0; var5 < var9.length; var5++) {
            String var6 = var9[var5];
            ModelRenderer var7 = par1.getModelRenderer(var8, var6);
            if (var7 == null) {
                Config.warn("Model renderer not found, model: " + par1.getName() + ", name: " + var6);
            }
        }
    }

    private static void addModelAdapter(Map<String, ModelAdapter> par0, ModelAdapter par1, String par2) {
        if (par0.containsKey(par2)) {
            Config.warn(
                "Model adapter already registered for id: " + par2 + ", class: " + par1.getEntityClass().getName()
            );
        }

        par0.put(par2, par1);
    }

    public static ModelAdapter getModelAdapter(String par0) {
        return mapModelAdapters.get(par0);
    }

    public static String[] getModelNames() {
        Set var0 = mapModelAdapters.keySet();
        return var0.toArray(new String[var0.size()]);
    }
}
