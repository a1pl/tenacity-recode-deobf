package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentDurability;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.HoverEvent;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public final class ItemStack {
    public static final DecimalFormat DECIMALFORMAT = new DecimalFormat("#.###");
    public int stackSize;
    public int animationsToGo;
    private Item item;
    private NBTTagCompound stackTagCompound;
    private int itemDamage;
    private EntityItemFrame itemFrame;
    private Block canDestroyCacheBlock = null;
    private boolean canDestroyCacheResult = false;
    private Block canPlaceOnCacheBlock = null;
    private boolean canPlaceOnCacheResult = false;
    private String cachedDisplayName;

    public ItemStack(Block par0) {
        this(par0, 1);
    }

    public ItemStack(Block par0, int par1) {
        this(par0, par1, 0);
    }

    public ItemStack(Block par0, int par1, int par2) {
        this(Item.getItemFromBlock(par0), par1, par2);
    }

    public ItemStack(Item par0) {
        this(par0, 1);
    }

    public ItemStack(Item par0, int par1) {
        this(par0, par1, 0);
    }

    public ItemStack(Item par0, int par1, int par2) {
        this.item = par0;
        this.stackSize = par1;
        this.itemDamage = par2;
        if (this.itemDamage < 0) {
            this.itemDamage = 0;
        }
    }

    public static ItemStack loadItemStackFromNBT(NBTTagCompound par0) {
        ItemStack var1 = new ItemStack();
        var1.readFromNBT(par0);
        return var1.getItem() != null ? var1 : null;
    }

    private ItemStack() {
    }

    public ItemStack splitStack(int par0) {
        ItemStack var2 = new ItemStack(this.item, par0, this.itemDamage);
        if (this.stackTagCompound != null) {
            var2.stackTagCompound = (NBTTagCompound)this.stackTagCompound.copy();
        }

        this.stackSize -= par0;
        return var2;
    }

    public Item getItem() {
        return this.item;
    }

    public boolean onItemUse(
        EntityPlayer par0, World par1, BlockPos par2, EnumFacing par3, float par4, float par5, float par6
    ) {
        boolean var8 = this.getItem().onItemUse(this, par0, par1, par2, par3, par4, par5, par6);
        if (var8) {
            par0.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this.item)]);
        }

        return var8;
    }

    public float getStrVsBlock(Block par0) {
        return this.getItem().getStrVsBlock(this, par0);
    }

    public ItemStack useItemRightClick(World par0, EntityPlayer par1) {
        return this.getItem().onItemRightClick(this, par0, par1);
    }

    public ItemStack onItemUseFinish(World par0, EntityPlayer par1) {
        return this.getItem().onItemUseFinish(this, par0, par1);
    }

    public NBTTagCompound writeToNBT(NBTTagCompound par0) {
        ResourceLocation var2 = Item.itemRegistry.getNameForObject(this.item);
        par0.setString("id", var2 == null ? "minecraft:air" : var2.toString());
        par0.setByte("Count", (byte)this.stackSize);
        par0.setShort("Damage", (short)this.itemDamage);
        if (this.stackTagCompound != null) {
            par0.setTag("tag", this.stackTagCompound);
        }

        return par0;
    }

    public void readFromNBT(NBTTagCompound par0) {
        this.cachedDisplayName = null;
        if (par0.hasKey("id", 8)) {
            this.item = Item.getByNameOrId(par0.getString("id"));
        } else {
            this.item = Item.getItemById(par0.getShort("id"));
        }

        this.stackSize = par0.getByte("Count");
        this.itemDamage = par0.getShort("Damage");
        if (this.itemDamage < 0) {
            this.itemDamage = 0;
        }

        if (par0.hasKey("tag", 10)) {
            this.stackTagCompound = par0.getCompoundTag("tag");
            if (this.item != null) {
                this.item.updateItemStackNBT(this.stackTagCompound);
            }
        }
    }

    public int getMaxStackSize() {
        return this.getItem().getItemStackLimit();
    }

    public boolean isStackable() {
        return this.getMaxStackSize() > 1 && (!this.isItemStackDamageable() || !this.isItemDamaged());
    }

    public boolean isItemStackDamageable() {
        return this.item == null
            ? false
            : (
                this.item.getMaxDamage() <= 0
                    ? false
                    : !this.hasTagCompound() || !this.getTagCompound().getBoolean("Unbreakable")
            );
    }

    public boolean getHasSubtypes() {
        return this.item.getHasSubtypes();
    }

    public boolean isItemDamaged() {
        return this.isItemStackDamageable() && this.itemDamage > 0;
    }

    public int getItemDamage() {
        return this.itemDamage;
    }

    public int getMetadata() {
        return this.itemDamage;
    }

    public void setItemDamage(int par0) {
        this.itemDamage = par0;
        if (this.itemDamage < 0) {
            this.itemDamage = 0;
        }
    }

    public int getMaxDamage() {
        return this.item.getMaxDamage();
    }

    public boolean attemptDamageItem(int par0, Random par1) {
        if (!this.isItemStackDamageable()) {
            return false;
        }

        if (par0 > 0) {
            int var3 = EnchantmentHelper.getEnchantmentLevel(Enchantment.unbreaking.effectId, this);
            int var4 = 0;

            for (int var5 = 0; var3 > 0 && var5 < par0; var5++) {
                if (EnchantmentDurability.negateDamage(this, var3, par1)) {
                    var4++;
                }
            }

            par0 -= var4;
            if (par0 <= 0) {
                return false;
            }
        }

        this.itemDamage += par0;
        return this.itemDamage > this.getMaxDamage();
    }

    public void damageItem(int par0, EntityLivingBase par1) {
        if ((!(par1 instanceof EntityPlayer) || !((EntityPlayer)par1).capabilities.isCreativeMode)
            && this.isItemStackDamageable()
            && this.attemptDamageItem(par0, par1.getRNG())) {
            par1.renderBrokenItemStack(this);
            this.stackSize--;
            if (par1 instanceof EntityPlayer) {
                EntityPlayer var3 = (EntityPlayer)par1;
                var3.triggerAchievement(StatList.objectBreakStats[Item.getIdFromItem(this.item)]);
                if (this.stackSize == 0 && this.getItem() instanceof ItemBow) {
                    var3.destroyCurrentEquippedItem();
                }
            }

            if (this.stackSize < 0) {
                this.stackSize = 0;
            }

            this.itemDamage = 0;
        }
    }

    public void hitEntity(EntityLivingBase par0, EntityPlayer par1) {
        boolean var3 = this.item.hitEntity(this, par0, par1);
        if (var3) {
            par1.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this.item)]);
        }
    }

    public void onBlockDestroyed(World par0, Block par1, BlockPos par2, EntityPlayer par3) {
        boolean var5 = this.item.onBlockDestroyed(this, par0, par1, par2, par3);
        if (var5) {
            par3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this.item)]);
        }
    }

    public boolean canHarvestBlock(Block par0) {
        return this.item.canHarvestBlock(par0);
    }

    public boolean interactWithEntity(EntityPlayer par0, EntityLivingBase par1) {
        return this.item.itemInteractionForEntity(this, par0, par1);
    }

    public ItemStack copy() {
        ItemStack var1 = new ItemStack(this.item, this.stackSize, this.itemDamage);
        if (this.stackTagCompound != null) {
            var1.stackTagCompound = (NBTTagCompound)this.stackTagCompound.copy();
        }

        return var1;
    }

    public static boolean areItemStackTagsEqual(ItemStack par0, ItemStack par1) {
        return par0 == null && par1 == null
            || par0 != null
                && par1 != null
                && (par0.stackTagCompound != null || par1.stackTagCompound == null)
                && (par0.stackTagCompound == null || par0.stackTagCompound.equals(par1.stackTagCompound));
    }

    public static boolean areItemStacksEqual(ItemStack par0, ItemStack par1) {
        return par0 == null && par1 == null || par0 != null && par1 != null && par0.isItemStackEqual(par1);
    }

    private boolean isItemStackEqual(ItemStack par0) {
        return this.stackSize == par0.stackSize
            && this.item == par0.item
            && this.itemDamage == par0.itemDamage
            && (this.stackTagCompound != null || par0.stackTagCompound == null)
            && (this.stackTagCompound == null || this.stackTagCompound.equals(par0.stackTagCompound));
    }

    public static boolean areItemsEqual(ItemStack par0, ItemStack par1) {
        return par0 == null && par1 == null || par0 != null && par0.isItemEqual(par1);
    }

    public boolean isItemEqual(ItemStack par0) {
        return par0 != null && this.item == par0.item && this.itemDamage == par0.itemDamage;
    }

    public String getUnlocalizedName() {
        return this.item.getUnlocalizedName(this);
    }

    public static ItemStack copyItemStack(ItemStack par0) {
        return par0 == null ? null : par0.copy();
    }

    @Override
    public String toString() {
        return this.stackSize + "x" + this.item.getUnlocalizedName() + "@" + this.itemDamage;
    }

    public void updateAnimation(World par0, Entity par1, int par2, boolean par3) {
        if (this.animationsToGo > 0) {
            this.animationsToGo--;
        }

        this.item.onUpdate(this, par0, par1, par2, par3);
    }

    public void onCrafting(World par0, EntityPlayer par1, int par2) {
        par1.addStat(StatList.objectCraftStats[Item.getIdFromItem(this.item)], par2);
        this.item.onCreated(this, par0, par1);
    }

    public boolean getIsItemStackEqual(ItemStack par0) {
        return this.isItemStackEqual(par0);
    }

    public int getMaxItemUseDuration() {
        return this.getItem().getMaxItemUseDuration(this);
    }

    public EnumAction getItemUseAction() {
        return this.getItem().getItemUseAction(this);
    }

    public void onPlayerStoppedUsing(World par0, EntityPlayer par1, int par2) {
        this.getItem().onPlayerStoppedUsing(this, par0, par1, par2);
    }

    public boolean hasTagCompound() {
        return this.stackTagCompound != null;
    }

    public NBTTagCompound getTagCompound() {
        return this.stackTagCompound;
    }

    public NBTTagCompound getSubCompound(String par0, boolean par1) {
        if (this.stackTagCompound != null && this.stackTagCompound.hasKey(par0, 10)) {
            return this.stackTagCompound.getCompoundTag(par0);
        } else if (par1) {
            NBTTagCompound var3 = new NBTTagCompound();
            this.setTagInfo(par0, var3);
            return var3;
        } else {
            return null;
        }
    }

    public NBTTagList getEnchantmentTagList() {
        return this.stackTagCompound == null ? null : this.stackTagCompound.getTagList("ench", 10);
    }

    public void setTagCompound(NBTTagCompound par0) {
        this.stackTagCompound = par0;
        this.cachedDisplayName = null;
    }

    public String getDisplayName() {
        if (this.cachedDisplayName != null) {
            return this.cachedDisplayName;
        }

        String var1 = this.getItem().getItemStackDisplayName(this);
        if (this.stackTagCompound != null && this.stackTagCompound.hasKey("display", 10)) {
            NBTTagCompound var2 = this.stackTagCompound.getCompoundTag("display");
            if (var2.hasKey("Name", 8)) {
                var1 = var2.getString("Name");
            }
        }

        this.cachedDisplayName = var1;
        return var1;
    }

    public ItemStack setStackDisplayName(String par0) {
        this.cachedDisplayName = null;
        if (this.stackTagCompound == null) {
            this.stackTagCompound = new NBTTagCompound();
        }

        if (!this.stackTagCompound.hasKey("display", 10)) {
            this.stackTagCompound.setTag("display", new NBTTagCompound());
        }

        this.stackTagCompound.getCompoundTag("display").setString("Name", par0);
        return this;
    }

    public void clearCustomName() {
        if (this.stackTagCompound != null && this.stackTagCompound.hasKey("display", 10)) {
            NBTTagCompound var1 = this.stackTagCompound.getCompoundTag("display");
            var1.removeTag("Name");
            if (var1.hasNoTags()) {
                this.stackTagCompound.removeTag("display");
                if (this.stackTagCompound.hasNoTags()) {
                    this.setTagCompound((NBTTagCompound)null);
                }
            }

            this.cachedDisplayName = null;
        }
    }

    public boolean hasDisplayName() {
        return this.stackTagCompound == null
            ? false
            : (
                !this.stackTagCompound.hasKey("display", 10)
                    ? false
                    : this.stackTagCompound.getCompoundTag("display").hasKey("Name", 8)
            );
    }

    public List<String> getTooltip(EntityPlayer par0, boolean par1) {
        ArrayList var3 = Lists.newArrayList();
        String var4 = this.getDisplayName();
        if (this.hasDisplayName()) {
            var4 = EnumChatFormatting.ITALIC + var4;
        }

        var4 = var4 + EnumChatFormatting.RESET;
        if (par1) {
            String var5 = "";
            if (var4.length() > 0) {
                var4 = var4 + " (";
                var5 = ")";
            }

            int var6 = Item.getIdFromItem(this.item);
            if (this.getHasSubtypes()) {
                var4 = var4 + String.format("#%04d/%d%s", var6, this.itemDamage, var5);
            } else {
                var4 = var4 + String.format("#%04d%s", var6, var5);
            }
        } else if (!this.hasDisplayName() && this.item == Items.filled_map) {
            var4 = var4 + " #" + this.itemDamage;
        }

        var3.add(var4);
        int var15 = 0;
        if (this.hasTagCompound() && this.stackTagCompound.hasKey("HideFlags", 99)) {
            var15 = this.stackTagCompound.getInteger("HideFlags");
        }

        if ((var15 & 32) == 0) {
            this.item.addInformation(this, par0, var3, par1);
        }

        if (this.hasTagCompound()) {
            if ((var15 & 1) == 0) {
                NBTTagList var16 = this.getEnchantmentTagList();
                if (var16 != null) {
                    for (int var7 = 0; var7 < var16.tagCount(); var7++) {
                        short var8 = var16.getCompoundTagAt(var7).getShort("id");
                        short var9 = var16.getCompoundTagAt(var7).getShort("lvl");
                        if (Enchantment.getEnchantmentById(var8) != null) {
                            var3.add(Enchantment.getEnchantmentById(var8).getTranslatedName(var9));
                        }
                    }
                }
            }

            if (this.stackTagCompound.hasKey("display", 10)) {
                NBTTagCompound var17 = this.stackTagCompound.getCompoundTag("display");
                if (var17.hasKey("color", 3)) {
                    if (par1) {
                        var3.add("Color: #" + Integer.toHexString(var17.getInteger("color")).toUpperCase());
                    } else {
                        var3.add(EnumChatFormatting.ITALIC + StatCollector.translateToLocal("item.dyed"));
                    }
                }

                if (var17.getTagId("Lore") == 9) {
                    NBTTagList var19 = var17.getTagList("Lore", 8);
                    if (var19.tagCount() > 0) {
                        for (int var23 = 0; var23 < var19.tagCount(); var23++) {
                            var3.add(
                                EnumChatFormatting.DARK_PURPLE
                                    + ""
                                    + EnumChatFormatting.ITALIC
                                    + var19.getStringTagAt(var23)
                            );
                        }
                    }
                }
            }
        }

        Multimap var18 = this.getAttributeModifiers();
        if (!var18.isEmpty() && (var15 & 2) == 0) {
            var3.add("");

            for (Entry var24 : var18.entries()) {
                AttributeModifier var27 = (AttributeModifier)var24.getValue();
                double var10 = var27.getAmount();
                if (var27.getID() == Item.itemModifierUUID) {
                    var10 += EnchantmentHelper.getModifierForCreature(this, EnumCreatureAttribute.UNDEFINED);
                }

                double var12;
                if (var27.getOperation() != 1 && var27.getOperation() != 2) {
                    var12 = var10;
                } else {
                    var12 = var10 * 100.0;
                }

                if (var10 > 0.0) {
                    var3.add(
                        EnumChatFormatting.BLUE
                            + StatCollector.translateToLocalFormatted(
                                "attribute.modifier.plus." + var27.getOperation(),
                                DECIMALFORMAT.format(var12),
                                StatCollector.translateToLocal("attribute.name." + (String)var24.getKey())
                            )
                    );
                } else if (var10 < 0.0) {
                    var12 *= -1.0;
                    var3.add(
                        EnumChatFormatting.RED
                            + StatCollector.translateToLocalFormatted(
                                "attribute.modifier.take." + var27.getOperation(),
                                DECIMALFORMAT.format(var12),
                                StatCollector.translateToLocal("attribute.name." + (String)var24.getKey())
                            )
                    );
                }
            }
        }

        if (this.hasTagCompound() && this.getTagCompound().getBoolean("Unbreakable") && (var15 & 4) == 0) {
            var3.add(EnumChatFormatting.BLUE + StatCollector.translateToLocal("item.unbreakable"));
        }

        if (this.hasTagCompound() && this.stackTagCompound.hasKey("CanDestroy", 9) && (var15 & 8) == 0) {
            NBTTagList var21 = this.stackTagCompound.getTagList("CanDestroy", 8);
            if (var21.tagCount() > 0) {
                var3.add("");
                var3.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("item.canBreak"));

                for (int var25 = 0; var25 < var21.tagCount(); var25++) {
                    Block var28 = Block.getBlockFromName(var21.getStringTagAt(var25));
                    if (var28 != null) {
                        var3.add(EnumChatFormatting.DARK_GRAY + var28.getLocalizedName());
                    } else {
                        var3.add(EnumChatFormatting.DARK_GRAY + "missingno");
                    }
                }
            }
        }

        if (this.hasTagCompound() && this.stackTagCompound.hasKey("CanPlaceOn", 9) && (var15 & 16) == 0) {
            NBTTagList var22 = this.stackTagCompound.getTagList("CanPlaceOn", 8);
            if (var22.tagCount() > 0) {
                var3.add("");
                var3.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("item.canPlace"));

                for (int var26 = 0; var26 < var22.tagCount(); var26++) {
                    Block var29 = Block.getBlockFromName(var22.getStringTagAt(var26));
                    if (var29 != null) {
                        var3.add(EnumChatFormatting.DARK_GRAY + var29.getLocalizedName());
                    } else {
                        var3.add(EnumChatFormatting.DARK_GRAY + "missingno");
                    }
                }
            }
        }

        if (par1) {
            if (this.isItemDamaged()) {
                var3.add("Durability: " + (this.getMaxDamage() - this.getItemDamage()) + " / " + this.getMaxDamage());
            }

            var3.add(EnumChatFormatting.DARK_GRAY + Item.itemRegistry.getNameForObject(this.item).toString());
            if (this.hasTagCompound()) {
                var3.add(EnumChatFormatting.DARK_GRAY + "NBT: " + this.getTagCompound().getKeySet().size() + " tag(s)");
            }
        }

        return var3;
    }

    public boolean hasEffect() {
        return this.getItem().hasEffect(this);
    }

    public EnumRarity getRarity() {
        return this.getItem().getRarity(this);
    }

    public boolean isItemEnchantable() {
        return !this.getItem().isItemTool(this) ? false : !this.isItemEnchanted();
    }

    public boolean isItemTool() {
        return this.getItem().isItemTool(this);
    }

    public void addEnchantment(Enchantment par0, int par1) {
        if (this.stackTagCompound == null) {
            this.setTagCompound(new NBTTagCompound());
        }

        if (!this.stackTagCompound.hasKey("ench", 9)) {
            this.stackTagCompound.setTag("ench", new NBTTagList());
        }

        NBTTagList var3 = this.stackTagCompound.getTagList("ench", 10);
        NBTTagCompound var4 = new NBTTagCompound();
        var4.setShort("id", (short)par0.effectId);
        var4.setShort("lvl", (byte)par1);
        var3.appendTag(var4);
    }

    public boolean isItemEnchanted() {
        return this.stackTagCompound != null && this.stackTagCompound.hasKey("ench", 9);
    }

    public void setTagInfo(String par0, NBTBase par1) {
        if (this.stackTagCompound == null) {
            this.setTagCompound(new NBTTagCompound());
        }

        this.stackTagCompound.setTag(par0, par1);
    }

    public boolean canEditBlocks() {
        return this.getItem().canItemEditBlocks();
    }

    public boolean isOnItemFrame() {
        return this.itemFrame != null;
    }

    public void setItemFrame(EntityItemFrame par0) {
        this.itemFrame = par0;
    }

    public EntityItemFrame getItemFrame() {
        return this.itemFrame;
    }

    public int getRepairCost() {
        return this.hasTagCompound() && this.stackTagCompound.hasKey("RepairCost", 3)
            ? this.stackTagCompound.getInteger("RepairCost")
            : 0;
    }

    public void setRepairCost(int par0) {
        if (!this.hasTagCompound()) {
            this.stackTagCompound = new NBTTagCompound();
        }

        this.stackTagCompound.setInteger("RepairCost", par0);
    }

    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        Object var1;
        if (this.hasTagCompound() && this.stackTagCompound.hasKey("AttributeModifiers", 9)) {
            var1 = HashMultimap.create();
            NBTTagList var2 = this.stackTagCompound.getTagList("AttributeModifiers", 10);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                NBTTagCompound var4 = var2.getCompoundTagAt(var3);
                AttributeModifier var5 = SharedMonsterAttributes.readAttributeModifierFromNBT(var4);
                if (var5 != null
                    && var5.getID().getLeastSignificantBits() != 0L
                    && var5.getID().getMostSignificantBits() != 0L) {
                    var1.put(var4.getString("AttributeName"), var5);
                }
            }
        } else {
            var1 = this.getItem().getItemAttributeModifiers();
        }

        return (Multimap<String, AttributeModifier>)var1;
    }

    public void setItem(Item par0) {
        this.item = par0;
        this.cachedDisplayName = null;
    }

    public IChatComponent getChatComponent() {
        ChatComponentText var1 = new ChatComponentText(this.getDisplayName());
        if (this.hasDisplayName()) {
            var1.getChatStyle().setItalic(true);
        }

        IChatComponent var2 = new ChatComponentText("[").appendSibling(var1).appendText("]");
        if (this.item != null) {
            NBTTagCompound var3 = new NBTTagCompound();
            this.writeToNBT(var3);
            var2.getChatStyle()
                .setChatHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ITEM, new ChatComponentText(var3.toString())));
            var2.getChatStyle().setColor(this.getRarity().rarityColor);
        }

        return var2;
    }

    public boolean canDestroy(Block par0) {
        if (par0 == this.canDestroyCacheBlock) {
            return this.canDestroyCacheResult;
        }

        this.canDestroyCacheBlock = par0;
        if (this.hasTagCompound() && this.stackTagCompound.hasKey("CanDestroy", 9)) {
            NBTTagList var2 = this.stackTagCompound.getTagList("CanDestroy", 8);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                Block var4 = Block.getBlockFromName(var2.getStringTagAt(var3));
                if (var4 == par0) {
                    this.canDestroyCacheResult = true;
                    return true;
                }
            }
        }

        this.canDestroyCacheResult = false;
        return false;
    }

    public boolean canPlaceOn(Block par0) {
        if (par0 == this.canPlaceOnCacheBlock) {
            return this.canPlaceOnCacheResult;
        }

        this.canPlaceOnCacheBlock = par0;
        if (this.hasTagCompound() && this.stackTagCompound.hasKey("CanPlaceOn", 9)) {
            NBTTagList var2 = this.stackTagCompound.getTagList("CanPlaceOn", 8);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                Block var4 = Block.getBlockFromName(var2.getStringTagAt(var3));
                if (var4 == par0) {
                    this.canPlaceOnCacheResult = true;
                    return true;
                }
            }
        }

        this.canPlaceOnCacheResult = false;
        return false;
    }
}
