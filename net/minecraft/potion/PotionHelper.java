package net.minecraft.potion;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.src.Config;
import net.minecraft.util.IntegerCache;
import net.optifine.CustomColors;

public class PotionHelper {
    public static final String unusedString = null;
    public static final String sugarEffect = "-0+1-2-3&4-4+13";
    public static final String ghastTearEffect = "+0-1-2-3&4-4+13";
    public static final String spiderEyeEffect = "-0-1+2-3&4-4+13";
    public static final String fermentedSpiderEyeEffect = "-0+3-4+13";
    public static final String speckledMelonEffect = "+0-1+2-3&4-4+13";
    public static final String blazePowderEffect = "+0-1-2+3&4-4+13";
    public static final String magmaCreamEffect = "+0+1-2-3&4-4+13";
    public static final String redstoneEffect = "-5+6-7";
    public static final String glowstoneEffect = "+5-6-7";
    public static final String gunpowderEffect = "+14&13-13";
    public static final String goldenCarrotEffect = "-0+1+2-3+13&4-4";
    public static final String pufferfishEffect = "+0-1+2+3+13&4-4";
    public static final String rabbitFootEffect = "+0+1-2+3&4-4+13";
    private static final Map<Integer, String> potionRequirements = Maps.newHashMap();
    private static final Map<Integer, String> potionAmplifiers = Maps.newHashMap();
    private static final Map<Integer, Integer> DATAVALUE_COLORS = Maps.newHashMap();
    private static final String[] potionPrefixes = new String[]{
        "potion.prefix.mundane",
        "potion.prefix.uninteresting",
        "potion.prefix.bland",
        "potion.prefix.clear",
        "potion.prefix.milky",
        "potion.prefix.diffuse",
        "potion.prefix.artless",
        "potion.prefix.thin",
        "potion.prefix.awkward",
        "potion.prefix.flat",
        "potion.prefix.bulky",
        "potion.prefix.bungling",
        "potion.prefix.buttered",
        "potion.prefix.smooth",
        "potion.prefix.suave",
        "potion.prefix.debonair",
        "potion.prefix.thick",
        "potion.prefix.elegant",
        "potion.prefix.fancy",
        "potion.prefix.charming",
        "potion.prefix.dashing",
        "potion.prefix.refined",
        "potion.prefix.cordial",
        "potion.prefix.sparkling",
        "potion.prefix.potent",
        "potion.prefix.foul",
        "potion.prefix.odorless",
        "potion.prefix.rank",
        "potion.prefix.harsh",
        "potion.prefix.acrid",
        "potion.prefix.gross",
        "potion.prefix.stinky"
    };

    public static boolean checkFlag(int par0, int par1) {
        return (par0 & 1 << par1) != 0;
    }

    private static int isFlagSet(int par0, int par1) {
        return checkFlag(par0, par1) ? 1 : 0;
    }

    private static int isFlagUnset(int par0, int par1) {
        return checkFlag(par0, par1) ? 0 : 1;
    }

    public static int getPotionPrefixIndex(int par0) {
        return getPotionPrefixIndexFlags(par0, 5, 4, 3, 2, 1);
    }

    public static int calcPotionLiquidColor(Collection<PotionEffect> par0) {
        int var1 = 3694022;
        if (par0 != null && !par0.isEmpty()) {
            float var2 = 0.0F;
            float var3 = 0.0F;
            float var4 = 0.0F;
            float var5 = 0.0F;

            for (PotionEffect var7 : par0) {
                if (var7.getIsShowParticles()) {
                    int var8 = Potion.potionTypes[var7.getPotionID()].getLiquidColor();
                    if (Config.isCustomColors()) {
                        var8 = CustomColors.getPotionColor(var7.getPotionID(), var8);
                    }

                    for (int var9 = 0; var9 <= var7.getAmplifier(); var9++) {
                        var2 += (var8 >> 16 & 0xFF) / 255.0F;
                        var3 += (var8 >> 8 & 0xFF) / 255.0F;
                        var4 += (var8 >> 0 & 0xFF) / 255.0F;
                        var5++;
                    }
                }
            }

            if (var5 == 0.0F) {
                return 0;
            }

            var2 = var2 / var5 * 255.0F;
            var3 = var3 / var5 * 255.0F;
            var4 = var4 / var5 * 255.0F;
            return (int)var2 << 16 | (int)var3 << 8 | (int)var4;
        } else {
            return Config.isCustomColors() ? CustomColors.getPotionColor(0, var1) : var1;
        }
    }

    public static boolean getAreAmbient(Collection<PotionEffect> par0) {
        for (PotionEffect var2 : par0) {
            if (!var2.getIsAmbient()) {
                return false;
            }
        }

        return true;
    }

    public static int getLiquidColor(int par0, boolean par1) {
        Integer var2 = IntegerCache.getInteger(par0);
        if (!par1) {
            if (DATAVALUE_COLORS.containsKey(var2)) {
                return DATAVALUE_COLORS.get(var2);
            }

            int var3 = calcPotionLiquidColor(getPotionEffects(var2, false));
            DATAVALUE_COLORS.put(var2, var3);
            return var3;
        } else {
            return calcPotionLiquidColor(getPotionEffects(var2, true));
        }
    }

    public static String getPotionPrefix(int par0) {
        int var1 = getPotionPrefixIndex(par0);
        return potionPrefixes[var1];
    }

    private static int getPotionEffect(boolean par0, boolean par1, boolean par2, int par3, int par4, int par5, int par6) {
        int var7 = 0;
        if (par0) {
            var7 = isFlagUnset(par6, par4);
        } else if (par3 != -1) {
            if (par3 == 0 && countSetFlags(par6) == par4) {
                var7 = 1;
            } else if (par3 == 1 && countSetFlags(par6) > par4) {
                var7 = 1;
            } else if (par3 == 2 && countSetFlags(par6) < par4) {
                var7 = 1;
            }
        } else {
            var7 = isFlagSet(par6, par4);
        }

        if (par1) {
            var7 *= par5;
        }

        if (par2) {
            var7 *= -1;
        }

        return var7;
    }

    private static int countSetFlags(int par0) {
        int var1;
        for (var1 = 0; par0 > 0; var1++) {
            par0 &= par0 - 1;
        }

        return var1;
    }

    private static int parsePotionEffects(String par0, int par1, int par2, int par3) {
        if (par1 < par0.length() && par2 >= 0 && par1 < par2) {
            int var4 = par0.indexOf(124, par1);
            if (var4 >= 0 && var4 < par2) {
                int var17 = parsePotionEffects(par0, par1, var4 - 1, par3);
                if (var17 > 0) {
                    return var17;
                }

                int var19 = parsePotionEffects(par0, var4 + 1, par2, par3);
                return var19 > 0 ? var19 : 0;
            } else {
                int var5 = par0.indexOf(38, par1);
                if (var5 >= 0 && var5 < par2) {
                    int var18 = parsePotionEffects(par0, par1, var5 - 1, par3);
                    if (var18 <= 0) {
                        return 0;
                    }

                    int var20 = parsePotionEffects(par0, var5 + 1, par2, par3);
                    return var20 <= 0 ? 0 : (var18 > var20 ? var18 : var20);
                } else {
                    boolean var6 = false;
                    boolean var7 = false;
                    boolean var8 = false;
                    boolean var9 = false;
                    boolean var10 = false;
                    byte var11 = -1;
                    int var12 = 0;
                    int var13 = 0;
                    int var14 = 0;

                    for (int var15 = par1; var15 < par2; var15++) {
                        char var16 = par0.charAt(var15);
                        if (var16 >= '0' && var16 <= '9') {
                            if (var6) {
                                var13 = var16 - '0';
                                var7 = true;
                            } else {
                                var12 *= 10;
                                var12 += var16 - '0';
                                var8 = true;
                            }
                        } else if (var16 == '*') {
                            var6 = true;
                        } else if (var16 == '!') {
                            if (var8) {
                                var14 += getPotionEffect(var9, var7, var10, var11, var12, var13, par3);
                                var9 = false;
                                var10 = false;
                                var6 = false;
                                var7 = false;
                                var8 = false;
                                var13 = 0;
                                var12 = 0;
                                var11 = -1;
                            }

                            var9 = true;
                        } else if (var16 == '-') {
                            if (var8) {
                                var14 += getPotionEffect(var9, var7, var10, var11, var12, var13, par3);
                                var9 = false;
                                var10 = false;
                                var6 = false;
                                var7 = false;
                                var8 = false;
                                var13 = 0;
                                var12 = 0;
                                var11 = -1;
                            }

                            var10 = true;
                        } else if (var16 != '=' && var16 != '<' && var16 != '>') {
                            if (var16 == '+' && var8) {
                                var14 += getPotionEffect(var9, var7, var10, var11, var12, var13, par3);
                                var9 = false;
                                var10 = false;
                                var6 = false;
                                var7 = false;
                                var8 = false;
                                var13 = 0;
                                var12 = 0;
                                var11 = -1;
                            }
                        } else {
                            if (var8) {
                                var14 += getPotionEffect(var9, var7, var10, var11, var12, var13, par3);
                                var9 = false;
                                var10 = false;
                                var6 = false;
                                var7 = false;
                                var8 = false;
                                var13 = 0;
                                var12 = 0;
                                var11 = -1;
                            }

                            if (var16 == '=') {
                                var11 = 0;
                            } else if (var16 == '<') {
                                var11 = 2;
                            } else if (var16 == '>') {
                                var11 = 1;
                            }
                        }
                    }

                    if (var8) {
                        var14 += getPotionEffect(var9, var7, var10, var11, var12, var13, par3);
                    }

                    return var14;
                }
            }
        } else {
            return 0;
        }
    }

    public static List<PotionEffect> getPotionEffects(int par0, boolean par1) {
        ArrayList var2 = null;

        for (Potion var6 : Potion.potionTypes) {
            if (var6 != null && (!var6.isUsable() || par1)) {
                String var7 = potionRequirements.get(var6.getId());
                if (var7 != null) {
                    int var8 = parsePotionEffects(var7, 0, var7.length(), par0);
                    if (var8 > 0) {
                        int var9 = 0;
                        String var10 = potionAmplifiers.get(var6.getId());
                        if (var10 != null) {
                            var9 = parsePotionEffects(var10, 0, var10.length(), par0);
                            if (var9 < 0) {
                                var9 = 0;
                            }
                        }

                        if (var6.isInstant()) {
                            var8 = 1;
                        } else {
                            var8 = 1200 * (var8 * 3 + (var8 - 1) * 2);
                            var8 >>= var9;
                            var8 = (int)Math.round(var8 * var6.getEffectiveness());
                            if ((par0 & 16384) != 0) {
                                var8 = (int)Math.round(var8 * 0.75 + 0.5);
                            }
                        }

                        if (var2 == null) {
                            var2 = Lists.newArrayList();
                        }

                        PotionEffect var11 = new PotionEffect(var6.getId(), var8, var9);
                        if ((par0 & 16384) != 0) {
                            var11.setSplashPotion(true);
                        }

                        var2.add(var11);
                    }
                }
            }
        }

        return var2;
    }

    private static int brewBitOperations(int par0, int par1, boolean par2, boolean par3, boolean par4) {
        if (par4) {
            if (!checkFlag(par0, par1)) {
                return 0;
            }
        } else if (par2) {
            par0 &= ~(1 << par1);
        } else if (par3) {
            if ((par0 & 1 << par1) == 0) {
                par0 |= 1 << par1;
            } else {
                par0 &= ~(1 << par1);
            }
        } else {
            par0 |= 1 << par1;
        }

        return par0;
    }

    public static int applyIngredient(int par0, String par1) {
        byte var2 = 0;
        int var3 = par1.length();
        boolean var4 = false;
        boolean var5 = false;
        boolean var6 = false;
        boolean var7 = false;
        int var8 = 0;

        for (int var9 = var2; var9 < var3; var9++) {
            char var10 = par1.charAt(var9);
            if (var10 >= '0' && var10 <= '9') {
                var8 *= 10;
                var8 += var10 - '0';
                var4 = true;
            } else if (var10 == '!') {
                if (var4) {
                    par0 = brewBitOperations(par0, var8, var6, var5, var7);
                    var7 = false;
                    var5 = false;
                    var6 = false;
                    var4 = false;
                    var8 = 0;
                }

                var5 = true;
            } else if (var10 == '-') {
                if (var4) {
                    par0 = brewBitOperations(par0, var8, var6, var5, var7);
                    var7 = false;
                    var5 = false;
                    var6 = false;
                    var4 = false;
                    var8 = 0;
                }

                var6 = true;
            } else if (var10 == '+') {
                if (var4) {
                    par0 = brewBitOperations(par0, var8, var6, var5, var7);
                    var7 = false;
                    var5 = false;
                    var6 = false;
                    var4 = false;
                    var8 = 0;
                }
            } else if (var10 == '&') {
                if (var4) {
                    par0 = brewBitOperations(par0, var8, var6, var5, var7);
                    var7 = false;
                    var5 = false;
                    var6 = false;
                    var4 = false;
                    var8 = 0;
                }

                var7 = true;
            }
        }

        if (var4) {
            par0 = brewBitOperations(par0, var8, var6, var5, var7);
        }

        return par0 & 32767;
    }

    public static int getPotionPrefixIndexFlags(int par0, int par1, int par2, int par3, int par4, int par5) {
        return (checkFlag(par0, par1) ? 16 : 0)
            | (checkFlag(par0, par2) ? 8 : 0)
            | (checkFlag(par0, par3) ? 4 : 0)
            | (checkFlag(par0, par4) ? 2 : 0)
            | (checkFlag(par0, par5) ? 1 : 0);
    }

    static {
        potionRequirements.put(Potion.regeneration.getId(), "0 & !1 & !2 & !3 & 0+6");
        potionRequirements.put(Potion.moveSpeed.getId(), "!0 & 1 & !2 & !3 & 1+6");
        potionRequirements.put(Potion.fireResistance.getId(), "0 & 1 & !2 & !3 & 0+6");
        potionRequirements.put(Potion.heal.getId(), "0 & !1 & 2 & !3");
        potionRequirements.put(Potion.poison.getId(), "!0 & !1 & 2 & !3 & 2+6");
        potionRequirements.put(Potion.weakness.getId(), "!0 & !1 & !2 & 3 & 3+6");
        potionRequirements.put(Potion.harm.getId(), "!0 & !1 & 2 & 3");
        potionRequirements.put(Potion.moveSlowdown.getId(), "!0 & 1 & !2 & 3 & 3+6");
        potionRequirements.put(Potion.damageBoost.getId(), "0 & !1 & !2 & 3 & 3+6");
        potionRequirements.put(Potion.nightVision.getId(), "!0 & 1 & 2 & !3 & 2+6");
        potionRequirements.put(Potion.invisibility.getId(), "!0 & 1 & 2 & 3 & 2+6");
        potionRequirements.put(Potion.waterBreathing.getId(), "0 & !1 & 2 & 3 & 2+6");
        potionRequirements.put(Potion.jump.getId(), "0 & 1 & !2 & 3 & 3+6");
        potionAmplifiers.put(Potion.moveSpeed.getId(), "5");
        potionAmplifiers.put(Potion.digSpeed.getId(), "5");
        potionAmplifiers.put(Potion.damageBoost.getId(), "5");
        potionAmplifiers.put(Potion.regeneration.getId(), "5");
        potionAmplifiers.put(Potion.harm.getId(), "5");
        potionAmplifiers.put(Potion.heal.getId(), "5");
        potionAmplifiers.put(Potion.resistance.getId(), "5");
        potionAmplifiers.put(Potion.poison.getId(), "5");
        potionAmplifiers.put(Potion.jump.getId(), "5");
    }
}
