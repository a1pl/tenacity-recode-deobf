package net.minecraft.entity;

import java.util.Collection;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SharedMonsterAttributes {
    private static final Logger logger = LogManager.getLogger();
    public static final IAttribute maxHealth = new RangedAttribute(
            (IAttribute)null, "generic.maxHealth", 20.0, 0.0, 1024.0
        )
        .setDescription("Max Health")
        .setShouldWatch(true);
    public static final IAttribute followRange = new RangedAttribute(
            (IAttribute)null, "generic.followRange", 32.0, 0.0, 2048.0
        )
        .setDescription("Follow Range");
    public static final IAttribute knockbackResistance = new RangedAttribute(
            (IAttribute)null, "generic.knockbackResistance", 0.0, 0.0, 1.0
        )
        .setDescription("Knockback Resistance");
    public static final IAttribute movementSpeed = new RangedAttribute(
            (IAttribute)null, "generic.movementSpeed", 0.7F, 0.0, 1024.0
        )
        .setDescription("Movement Speed")
        .setShouldWatch(true);
    public static final IAttribute attackDamage = new RangedAttribute(
        (IAttribute)null, "generic.attackDamage", 2.0, 0.0, 2048.0
    );

    public static NBTTagList writeBaseAttributeMapToNBT(BaseAttributeMap par0) {
        NBTTagList var1 = new NBTTagList();

        for (IAttributeInstance var3 : par0.getAllAttributes()) {
            var1.appendTag(writeAttributeInstanceToNBT(var3));
        }

        return var1;
    }

    private static NBTTagCompound writeAttributeInstanceToNBT(IAttributeInstance par0) {
        NBTTagCompound var1 = new NBTTagCompound();
        IAttribute var2 = par0.getAttribute();
        var1.setString("Name", var2.getAttributeUnlocalizedName());
        var1.setDouble("Base", par0.getBaseValue());
        Collection var3 = par0.func_111122_c();
        if (var3 != null && !var3.isEmpty()) {
            NBTTagList var4 = new NBTTagList();

            for (AttributeModifier var6 : var3) {
                if (var6.isSaved()) {
                    var4.appendTag(writeAttributeModifierToNBT(var6));
                }
            }

            var1.setTag("Modifiers", var4);
        }

        return var1;
    }

    private static NBTTagCompound writeAttributeModifierToNBT(AttributeModifier par0) {
        NBTTagCompound var1 = new NBTTagCompound();
        var1.setString("Name", par0.getName());
        var1.setDouble("Amount", par0.getAmount());
        var1.setInteger("Operation", par0.getOperation());
        var1.setLong("UUIDMost", par0.getID().getMostSignificantBits());
        var1.setLong("UUIDLeast", par0.getID().getLeastSignificantBits());
        return var1;
    }

    public static void setAttributeModifiers(BaseAttributeMap par0, NBTTagList par1) {
        for (int var2 = 0; var2 < par1.tagCount(); var2++) {
            NBTTagCompound var3 = par1.getCompoundTagAt(var2);
            IAttributeInstance var4 = par0.getAttributeInstanceByName(var3.getString("Name"));
            if (var4 != null) {
                applyModifiersToAttributeInstance(var4, var3);
            } else {
                logger.warn("Ignoring unknown attribute '" + var3.getString("Name") + "'");
            }
        }
    }

    private static void applyModifiersToAttributeInstance(IAttributeInstance par0, NBTTagCompound par1) {
        par0.setBaseValue(par1.getDouble("Base"));
        if (par1.hasKey("Modifiers", 9)) {
            NBTTagList var2 = par1.getTagList("Modifiers", 10);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                AttributeModifier var4 = readAttributeModifierFromNBT(var2.getCompoundTagAt(var3));
                if (var4 != null) {
                    AttributeModifier var5 = par0.getModifier(var4.getID());
                    if (var5 != null) {
                        par0.removeModifier(var5);
                    }

                    par0.applyModifier(var4);
                }
            }
        }
    }

    public static AttributeModifier readAttributeModifierFromNBT(NBTTagCompound par0) {
        UUID var1 = new UUID(par0.getLong("UUIDMost"), par0.getLong("UUIDLeast"));

        try {
            return new AttributeModifier(
                var1, par0.getString("Name"), par0.getDouble("Amount"), par0.getInteger("Operation")
            );
        } catch (Exception var3) {
            logger.warn("Unable to create attribute: " + var3.getMessage());
            return null;
        }
    }
}
