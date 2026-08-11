package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemPotion extends Item {
    private Map<Integer, List<PotionEffect>> effectCache = Maps.newHashMap();
    private static final Map<List<PotionEffect>, Integer> SUB_ITEMS_CACHE = Maps.newLinkedHashMap();

    public ItemPotion() {
        this.setMaxStackSize(1);
        this.setHasSubtypes(true);
        this.setMaxDamage(0);
        this.setCreativeTab(CreativeTabs.tabBrewing);
    }

    public List<PotionEffect> getEffects(ItemStack par0) {
        if (par0.hasTagCompound() && par0.getTagCompound().hasKey("CustomPotionEffects", 9)) {
            ArrayList var7 = Lists.newArrayList();
            NBTTagList var3 = par0.getTagCompound().getTagList("CustomPotionEffects", 10);

            for (int var4 = 0; var4 < var3.tagCount(); var4++) {
                NBTTagCompound var5 = var3.getCompoundTagAt(var4);
                PotionEffect var6 = PotionEffect.readCustomPotionEffectFromNBT(var5);
                if (var6 != null) {
                    var7.add(var6);
                }
            }

            return var7;
        } else {
            List var2 = this.effectCache.get(par0.getMetadata());
            if (var2 == null) {
                var2 = PotionHelper.getPotionEffects(par0.getMetadata(), false);
                this.effectCache.put(par0.getMetadata(), var2);
            }

            return var2;
        }
    }

    public List<PotionEffect> getEffects(int par0) {
        List var2 = this.effectCache.get(par0);
        if (var2 == null) {
            var2 = PotionHelper.getPotionEffects(par0, false);
            this.effectCache.put(par0, var2);
        }

        return var2;
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack par0, World par1, EntityPlayer par2) {
        if (!par2.capabilities.isCreativeMode) {
            par0.stackSize--;
        }

        if (!par1.isRemote) {
            List var4 = this.getEffects(par0);
            if (var4 != null) {
                for (PotionEffect var6 : var4) {
                    par2.addPotionEffect(new PotionEffect(var6));
                }
            }
        }

        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        if (!par2.capabilities.isCreativeMode) {
            if (par0.stackSize <= 0) {
                return new ItemStack(Items.glass_bottle);
            }

            par2.inventory.addItemStackToInventory(new ItemStack(Items.glass_bottle));
        }

        return par0;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack par0) {
        return 32;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack par0) {
        return EnumAction.DRINK;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (isSplash(par0.getMetadata())) {
            if (!par2.capabilities.isCreativeMode) {
                par0.stackSize--;
            }

            par1.playSoundAtEntity(par2, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
            if (!par1.isRemote) {
                par1.spawnEntityInWorld(new EntityPotion(par1, par2, par0));
            }

            par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            return par0;
        } else {
            par2.setItemInUse(par0, this.getMaxItemUseDuration(par0));
            return par0;
        }
    }

    public static boolean isSplash(int par0) {
        return (par0 & 16384) != 0;
    }

    public int getColorFromDamage(int par0) {
        return PotionHelper.getLiquidColor(par0, false);
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        return par1 > 0 ? 16777215 : this.getColorFromDamage(par0.getMetadata());
    }

    public boolean isEffectInstant(int par0) {
        List var2 = this.getEffects(par0);
        if (var2 != null && !var2.isEmpty()) {
            for (PotionEffect var4 : var2) {
                if (Potion.potionTypes[var4.getPotionID()].isInstant()) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    @Override
    public String getItemStackDisplayName(ItemStack par0) {
        if (par0.getMetadata() == 0) {
            return StatCollector.translateToLocal("item.emptyPotion.name").trim();
        }

        String var2 = "";
        if (isSplash(par0.getMetadata())) {
            var2 = StatCollector.translateToLocal("potion.prefix.grenade").trim() + " ";
        }

        List var3 = Items.potionitem.getEffects(par0);
        if (var3 != null && !var3.isEmpty()) {
            String var5 = ((PotionEffect)var3.get(0)).getEffectName();
            var5 = var5 + ".postfix";
            return var2 + StatCollector.translateToLocal(var5).trim();
        } else {
            String var4 = PotionHelper.getPotionPrefix(par0.getMetadata());
            return StatCollector.translateToLocal(var4).trim() + " " + super.getItemStackDisplayName(par0);
        }
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        if (par0.getMetadata() != 0) {
            List var5 = Items.potionitem.getEffects(par0);
            HashMultimap var6 = HashMultimap.create();
            if (var5 != null && !var5.isEmpty()) {
                for (PotionEffect var8 : var5) {
                    Serializable var9 = StatCollector.translateToLocal(var8.getEffectName()).trim();
                    Potion var10 = Potion.potionTypes[var8.getPotionID()];
                    Map var11 = var10.getAttributeModifierMap();
                    if (var11 != null && var11.size() > 0) {
                        for (Entry var13 : var11.entrySet()) {
                            AttributeModifier var14 = (AttributeModifier)var13.getValue();
                            AttributeModifier var15 = new AttributeModifier(
                                var14.getName(),
                                var10.getAttributeModifierAmount(var8.getAmplifier(), var14),
                                var14.getOperation()
                            );
                            var6.put(((IAttribute)var13.getKey()).getAttributeUnlocalizedName(), var15);
                        }
                    }

                    if (var8.getAmplifier() > 0) {
                        var9 = var9
                            + " "
                            + StatCollector.translateToLocal("potion.potency." + var8.getAmplifier()).trim();
                    }

                    if (var8.getDuration() > 20) {
                        var9 = var9 + " (" + Potion.getDurationString(var8) + ")";
                    }

                    if (var10.isBadEffect()) {
                        par2.add(EnumChatFormatting.RED + var9);
                    } else {
                        par2.add(EnumChatFormatting.GRAY + var9);
                    }
                }
            } else {
                Serializable var7 = StatCollector.translateToLocal("potion.empty").trim();
                par2.add(EnumChatFormatting.GRAY + var7);
            }

            if (!var6.isEmpty()) {
                par2.add("");
                par2.add(EnumChatFormatting.DARK_PURPLE + StatCollector.translateToLocal("potion.effects.whenDrank"));

                for (Entry var18 : var6.entries()) {
                    AttributeModifier var19 = (AttributeModifier)var18.getValue();
                    double var20 = var19.getAmount();
                    double var21;
                    if (var19.getOperation() != 1 && var19.getOperation() != 2) {
                        var21 = var19.getAmount();
                    } else {
                        var21 = var19.getAmount() * 100.0;
                    }

                    if (var20 > 0.0) {
                        par2.add(
                            EnumChatFormatting.BLUE
                                + StatCollector.translateToLocalFormatted(
                                    "attribute.modifier.plus." + var19.getOperation(),
                                    ItemStack.DECIMALFORMAT.format(var21),
                                    StatCollector.translateToLocal("attribute.name." + (String)var18.getKey())
                                )
                        );
                    } else if (var20 < 0.0) {
                        var21 *= -1.0;
                        par2.add(
                            EnumChatFormatting.RED
                                + StatCollector.translateToLocalFormatted(
                                    "attribute.modifier.take." + var19.getOperation(),
                                    ItemStack.DECIMALFORMAT.format(var21),
                                    StatCollector.translateToLocal("attribute.name." + (String)var18.getKey())
                                )
                        );
                    }
                }
            }
        }
    }

    @Override
    public boolean hasEffect(ItemStack par0) {
        List var2 = this.getEffects(par0);
        return var2 != null && !var2.isEmpty();
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        super.getSubItems(par0, par1, par2);
        if (SUB_ITEMS_CACHE.isEmpty()) {
            for (int var4 = 0; var4 <= 15; var4++) {
                for (int var5 = 0; var5 <= 1; var5++) {
                    int var6;
                    if (var5 == 0) {
                        var6 = var4 | 8192;
                    } else {
                        var6 = var4 | 16384;
                    }

                    for (int var7 = 0; var7 <= 2; var7++) {
                        int var8 = var6;
                        if (var7 != 0) {
                            if (var7 == 1) {
                                var8 = var6 | 32;
                            } else if (var7 == 2) {
                                var8 = var6 | 64;
                            }
                        }

                        List var9 = PotionHelper.getPotionEffects(var8, false);
                        if (var9 != null && !var9.isEmpty()) {
                            SUB_ITEMS_CACHE.put(var9, var8);
                        }
                    }
                }
            }
        }

        for (int var11 : SUB_ITEMS_CACHE.values()) {
            par2.add(new ItemStack(par0, 1, var11));
        }
    }
}
