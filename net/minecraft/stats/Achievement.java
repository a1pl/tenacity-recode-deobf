package net.minecraft.stats;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IJsonSerializable;
import net.minecraft.util.StatCollector;

public class Achievement extends StatBase {
    public final int displayColumn;
    public final int displayRow;
    public final Achievement parentAchievement;
    private final String achievementDescription;
    private IStatStringFormat statStringFormatter;
    public final ItemStack theItemStack;
    private boolean isSpecial;

    public Achievement(String par0, String par1, int par2, int par3, Item par4, Achievement par5) {
        this(par0, par1, par2, par3, new ItemStack(par4), par5);
    }

    public Achievement(String par0, String par1, int par2, int par3, Block par4, Achievement par5) {
        this(par0, par1, par2, par3, new ItemStack(par4), par5);
    }

    public Achievement(String par0, String par1, int par2, int par3, ItemStack par4, Achievement par5) {
        super(par0, new ChatComponentTranslation("achievement." + par1));
        this.theItemStack = par4;
        this.achievementDescription = "achievement." + par1 + ".desc";
        this.displayColumn = par2;
        this.displayRow = par3;
        if (par2 < AchievementList.minDisplayColumn) {
            AchievementList.minDisplayColumn = par2;
        }

        if (par3 < AchievementList.minDisplayRow) {
            AchievementList.minDisplayRow = par3;
        }

        if (par2 > AchievementList.maxDisplayColumn) {
            AchievementList.maxDisplayColumn = par2;
        }

        if (par3 > AchievementList.maxDisplayRow) {
            AchievementList.maxDisplayRow = par3;
        }

        this.parentAchievement = par5;
    }

    public Achievement initIndependentStat() {
        this.isIndependent = true;
        return this;
    }

    public Achievement setSpecial() {
        this.isSpecial = true;
        return this;
    }

    public Achievement registerStat() {
        super.registerStat();
        AchievementList.achievementList.add(this);
        return this;
    }

    @Override
    public boolean isAchievement() {
        return true;
    }

    @Override
    public IChatComponent getStatName() {
        IChatComponent var1 = super.getStatName();
        var1.getChatStyle().setColor(this.getSpecial() ? EnumChatFormatting.DARK_PURPLE : EnumChatFormatting.GREEN);
        return var1;
    }

    public Achievement func_150953_b(Class<? extends IJsonSerializable> par0) {
        return (Achievement)super.func_150953_b(par0);
    }

    public String getDescription() {
        return this.statStringFormatter != null
            ? this.statStringFormatter.formatString(StatCollector.translateToLocal(this.achievementDescription))
            : StatCollector.translateToLocal(this.achievementDescription);
    }

    public Achievement setStatStringFormatter(IStatStringFormat par0) {
        this.statStringFormatter = par0;
        return this;
    }

    public boolean getSpecial() {
        return this.isSpecial;
    }
}
