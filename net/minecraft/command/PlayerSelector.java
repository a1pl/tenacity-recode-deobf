package net.minecraft.command;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;

public class PlayerSelector {
    private static final Pattern tokenPattern = Pattern.compile("^@([pare])(?:\\[([\\w=,!-]*)\\])?$");
    private static final Pattern intListPattern = Pattern.compile("\\G([-!]?[\\w-]*)(?:$|,)");
    private static final Pattern keyValueListPattern = Pattern.compile("\\G(\\w+)=([-!]?[\\w-]*)(?:$|,)");
    private static final Set<String> WORLD_BINDING_ARGS = Sets.newHashSet(
        new String[]{"x", "y", "z", "dx", "dy", "dz", "rm", "r"}
    );

    public static EntityPlayerMP matchOnePlayer(ICommandSender par0, String par1) {
        return matchOneEntity(par0, par1, EntityPlayerMP.class);
    }

    public static <T extends Entity> T matchOneEntity(ICommandSender par0, String par1, Class<? extends T> par2) {
        List var3 = matchEntities(par0, par1, par2);
        return (T)(var3.size() == 1 ? var3.get(0) : null);
    }

    public static IChatComponent matchEntitiesToChatComponent(ICommandSender par0, String par1) {
        List var2 = matchEntities(par0, par1, Entity.class);
        if (var2.isEmpty()) {
            return null;
        }

        ArrayList var3 = Lists.newArrayList();

        for (Entity var5 : var2) {
            var3.add(var5.getDisplayName());
        }

        return CommandBase.join(var3);
    }

    public static <T extends Entity> List<T> matchEntities(ICommandSender par0, String par1, Class<? extends T> par2) {
        Matcher var3 = tokenPattern.matcher(par1);
        if (var3.matches() && par0.canCommandSenderUseCommand(1, "@")) {
            Map var4 = getArgumentMap(var3.group(2));
            if (!isEntityTypeValid(par0, var4)) {
                return Collections.emptyList();
            }

            String var5 = var3.group(1);
            BlockPos var6 = func_179664_b(var4, par0.getPosition());
            List var7 = getWorlds(par0, var4);
            ArrayList var8 = Lists.newArrayList();

            for (World var10 : var7) {
                if (var10 != null) {
                    ArrayList var11 = Lists.newArrayList();
                    var11.addAll(func_179663_a(var4, var5));
                    var11.addAll(getXpLevelPredicates(var4));
                    var11.addAll(getGamemodePredicates(var4));
                    var11.addAll(getTeamPredicates(var4));
                    var11.addAll(getScorePredicates(var4));
                    var11.addAll(getNamePredicates(var4));
                    var11.addAll(func_180698_a(var4, var6));
                    var11.addAll(getRotationsPredicates(var4));
                    var8.addAll(filterResults(var4, par2, var11, var5, var10, var6));
                }
            }

            return func_179658_a(var8, var4, par0, par2, var5, var6);
        } else {
            return Collections.emptyList();
        }
    }

    private static List<World> getWorlds(ICommandSender par0, Map<String, String> par1) {
        ArrayList var2 = Lists.newArrayList();
        if (func_179665_h(par1)) {
            var2.add(par0.getEntityWorld());
        } else {
            Collections.addAll(var2, MinecraftServer.getServer().worldServers);
        }

        return var2;
    }

    private static <T extends Entity> boolean isEntityTypeValid(ICommandSender par0, Map<String, String> par1) {
        String var2 = func_179651_b(par1, "type");
        var2 = var2 != null && var2.startsWith("!") ? var2.substring(1) : var2;
        if (var2 != null && !EntityList.isStringValidEntityName(var2)) {
            ChatComponentTranslation var3 = new ChatComponentTranslation("commands.generic.entity.invalidType", var2);
            var3.getChatStyle().setColor(EnumChatFormatting.RED);
            par0.addChatMessage(var3);
            return false;
        } else {
            return true;
        }
    }

    private static List<Predicate<Entity>> func_179663_a(Map<String, String> par0, String par1) {
        ArrayList var2 = Lists.newArrayList();
        String var3 = func_179651_b(par0, "type");
        final boolean var4 = var3 != null && var3.startsWith("!");
        if (var4) {
            var3 = var3.substring(1);
        }

        boolean var5 = !par1.equals("e");
        boolean var6 = par1.equals("r") && var3 != null;
        if ((var3 == null || !par1.equals("e")) && !var6) {
            if (var5) {
                var2.add(new Predicate<Entity>() {
                    public boolean apply(Entity par0) {
                        return par0 instanceof EntityPlayer;
                    }
                });
            }
        } else {
            final String var7 = var3;
            var2.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    return EntityList.isStringEntityName(par0, var7) != var4;
                }
            });
        }

        return var2;
    }

    private static List<Predicate<Entity>> getXpLevelPredicates(Map<String, String> par0) {
        ArrayList var1 = Lists.newArrayList();
        final int var2 = parseIntWithDefault(par0, "lm", -1);
        final int var3 = parseIntWithDefault(par0, "l", -1);
        if (var2 > -1 || var3 > -1) {
            var1.add(
                new Predicate<Entity>() {
                    public boolean apply(Entity par0) {
                        if (!(par0 instanceof EntityPlayerMP)) {
                            return false;
                        }

                        EntityPlayerMP var2x = (EntityPlayerMP)par0;
                        return (var2 <= -1 || var2x.experienceLevel >= var2)
                            && (var3 <= -1 || var2x.experienceLevel <= var3);
                    }
                }
            );
        }

        return var1;
    }

    private static List<Predicate<Entity>> getGamemodePredicates(Map<String, String> par0) {
        ArrayList var1 = Lists.newArrayList();
        final int var2 = parseIntWithDefault(par0, "m", WorldSettings.GameType.NOT_SET.getID());
        if (var2 != WorldSettings.GameType.NOT_SET.getID()) {
            var1.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    if (!(par0 instanceof EntityPlayerMP)) {
                        return false;
                    }

                    EntityPlayerMP var2x = (EntityPlayerMP)par0;
                    return var2x.theItemInWorldManager.getGameType().getID() == var2;
                }
            });
        }

        return var1;
    }

    private static List<Predicate<Entity>> getTeamPredicates(Map<String, String> par0) {
        ArrayList var1 = Lists.newArrayList();
        String var2 = func_179651_b(par0, "team");
        final boolean var3 = var2 != null && var2.startsWith("!");
        if (var3) {
            var2 = var2.substring(1);
        }

        if (var2 != null) {
            final String var4 = var2;
            var1.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    if (!(par0 instanceof EntityLivingBase)) {
                        return false;
                    }

                    EntityLivingBase var2x = (EntityLivingBase)par0;
                    Team var3x = var2x.getTeam();
                    String var4x = var3x == null ? "" : var3x.getRegisteredName();
                    return var4x.equals(var4) != var3;
                }
            });
        }

        return var1;
    }

    private static List<Predicate<Entity>> getScorePredicates(Map<String, String> par0) {
        ArrayList var1 = Lists.newArrayList();
        final Map var2 = func_96560_a(par0);
        if (var2 != null && var2.size() > 0) {
            var1.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    Scoreboard var2x = MinecraftServer.getServer().worldServerForDimension(0).getScoreboard();

                    for (Entry var4 : var2.entrySet()) {
                        String var5 = (String)var4.getKey();
                        boolean var6 = false;
                        if (var5.endsWith("_min") && var5.length() > 4) {
                            var6 = true;
                            var5 = var5.substring(0, var5.length() - 4);
                        }

                        ScoreObjective var7 = var2x.getObjective(var5);
                        if (var7 == null) {
                            return false;
                        }

                        String var8 = par0 instanceof EntityPlayerMP ? par0.getName() : par0.getUniqueID().toString();
                        if (!var2x.entityHasObjective(var8, var7)) {
                            return false;
                        }

                        Score var9 = var2x.getValueFromObjective(var8, var7);
                        int var10 = var9.getScorePoints();
                        if (var10 < (Integer)var4.getValue() && var6) {
                            return false;
                        }

                        if (var10 > (Integer)var4.getValue() && !var6) {
                            return false;
                        }
                    }

                    return true;
                }
            });
        }

        return var1;
    }

    private static List<Predicate<Entity>> getNamePredicates(Map<String, String> par0) {
        ArrayList var1 = Lists.newArrayList();
        String var2 = func_179651_b(par0, "name");
        final boolean var3 = var2 != null && var2.startsWith("!");
        if (var3) {
            var2 = var2.substring(1);
        }

        if (var2 != null) {
            final String var4 = var2;
            var1.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    return par0.getName().equals(var4) != var3;
                }
            });
        }

        return var1;
    }

    private static List<Predicate<Entity>> func_180698_a(Map<String, String> par0, BlockPos par1) {
        ArrayList var2 = Lists.newArrayList();
        final int var3 = parseIntWithDefault(par0, "rm", -1);
        final int var4 = parseIntWithDefault(par0, "r", -1);
        if (par1 != null && (var3 >= 0 || var4 >= 0)) {
            final int var5 = var3 * var3;
            final int var6 = var4 * var4;
            var2.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    int var2x = (int)par0.getDistanceSqToCenter(par1);
                    return (var3 < 0 || var2x >= var5) && (var4 < 0 || var2x <= var6);
                }
            });
        }

        return var2;
    }

    private static List<Predicate<Entity>> getRotationsPredicates(Map<String, String> par0) {
        ArrayList var1 = Lists.newArrayList();
        if (par0.containsKey("rym") || par0.containsKey("ry")) {
            final int var2 = func_179650_a(parseIntWithDefault(par0, "rym", 0));
            final int var3 = func_179650_a(parseIntWithDefault(par0, "ry", 359));
            var1.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    int var2x = PlayerSelector.func_179650_a((int)Math.floor(par0.rotationYaw));
                    return var2 > var3 ? var2x >= var2 || var2x <= var3 : var2x >= var2 && var2x <= var3;
                }
            });
        }

        if (par0.containsKey("rxm") || par0.containsKey("rx")) {
            final int var4 = func_179650_a(parseIntWithDefault(par0, "rxm", 0));
            final int var5 = func_179650_a(parseIntWithDefault(par0, "rx", 359));
            var1.add(new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    int var2 = PlayerSelector.func_179650_a((int)Math.floor(par0.rotationPitch));
                    return var4 > var5 ? var2 >= var4 || var2 <= var5 : var2 >= var4 && var2 <= var5;
                }
            });
        }

        return var1;
    }

    private static <T extends Entity> List<T> filterResults(
        Map<String, String> par0,
        Class<? extends T> par1,
        List<Predicate<Entity>> par2,
        String par3,
        World par4,
        BlockPos par5
    ) {
        ArrayList var6 = Lists.newArrayList();
        String var7 = func_179651_b(par0, "type");
        var7 = var7 != null && var7.startsWith("!") ? var7.substring(1) : var7;
        boolean var8 = !par3.equals("e");
        boolean var9 = par3.equals("r") && var7 != null;
        int var10 = parseIntWithDefault(par0, "dx", 0);
        int var11 = parseIntWithDefault(par0, "dy", 0);
        int var12 = parseIntWithDefault(par0, "dz", 0);
        int var13 = parseIntWithDefault(par0, "r", -1);
        Predicate var14 = Predicates.and(par2);
        Predicate var15 = Predicates.and(EntitySelectors.selectAnything, var14);
        if (par5 != null) {
            int var16 = par4.playerEntities.size();
            int var17 = par4.loadedEntityList.size();
            boolean var18 = var16 < var17 / 16;
            if (par0.containsKey("dx") || par0.containsKey("dy") || par0.containsKey("dz")) {
                final AxisAlignedBB var22 = func_179661_a(par5, var10, var11, var12);
                if (var8 && var18 && !var9) {
                    Predicate var20 = new Predicate<Entity>() {
                        public boolean apply(Entity par0) {
                            return par0.posX >= var22.minX && par0.posY >= var22.minY && par0.posZ >= var22.minZ
                                ? par0.posX < var22.maxX && par0.posY < var22.maxY && par0.posZ < var22.maxZ
                                : false;
                        }
                    };
                    var6.addAll(par4.getPlayers(par1, Predicates.and(var15, var20)));
                } else {
                    var6.addAll(par4.getEntitiesWithinAABB(par1, var22, var15));
                }
            } else if (var13 >= 0) {
                AxisAlignedBB var19 = new AxisAlignedBB(
                    par5.getX() - var13,
                    par5.getY() - var13,
                    par5.getZ() - var13,
                    par5.getX() + var13 + 1,
                    par5.getY() + var13 + 1,
                    par5.getZ() + var13 + 1
                );
                if (var8 && var18 && !var9) {
                    var6.addAll(par4.getPlayers(par1, var15));
                } else {
                    var6.addAll(par4.getEntitiesWithinAABB(par1, var19, var15));
                }
            } else if (par3.equals("a")) {
                var6.addAll(par4.getPlayers(par1, var14));
            } else if (par3.equals("p") || par3.equals("r") && !var9) {
                var6.addAll(par4.getPlayers(par1, var15));
            } else {
                var6.addAll(par4.getEntities(par1, var15));
            }
        } else if (par3.equals("a")) {
            var6.addAll(par4.getPlayers(par1, var14));
        } else if (par3.equals("p") || par3.equals("r") && !var9) {
            var6.addAll(par4.getPlayers(par1, var15));
        } else {
            var6.addAll(par4.getEntities(par1, var15));
        }

        return var6;
    }

    private static <T extends Entity> List<T> func_179658_a(
        List<T> par0,
        Map<String, String> par1,
        ICommandSender par2,
        Class<? extends T> par3,
        String par4,
        BlockPos par5
    ) {
        int var6 = parseIntWithDefault(par1, "c", !par4.equals("a") && !par4.equals("e") ? 1 : 0);
        if (!par4.equals("p") && !par4.equals("a") && !par4.equals("e")) {
            if (par4.equals("r")) {
                Collections.shuffle(par0);
            }
        } else if (par5 != null) {
            Collections.sort(
                par0,
                new Comparator<Entity>() {
                    public int compare(Entity par0, Entity par1x) {
                        return ComparisonChain.start()
                            .compare(par0.getDistanceSq(par5), par1x.getDistanceSq(par5))
                            .result();
                    }
                }
            );
        }

        Entity var7 = par2.getCommandSenderEntity();
        if (var7 != null
            && par3.isAssignableFrom(var7.getClass())
            && var6 == 1
            && par0.contains(var7)
            && !"r".equals(par4)) {
            par0 = Lists.newArrayList(new Entity[]{var7});
        }

        if (var6 != 0) {
            if (var6 < 0) {
                Collections.reverse(par0);
            }

            par0 = par0.subList(0, Math.min(Math.abs(var6), par0.size()));
        }

        return par0;
    }

    private static AxisAlignedBB func_179661_a(BlockPos par0, int par1, int par2, int par3) {
        boolean var4 = par1 < 0;
        boolean var5 = par2 < 0;
        boolean var6 = par3 < 0;
        int var7 = par0.getX() + (var4 ? par1 : 0);
        int var8 = par0.getY() + (var5 ? par2 : 0);
        int var9 = par0.getZ() + (var6 ? par3 : 0);
        int var10 = par0.getX() + (var4 ? 0 : par1) + 1;
        int var11 = par0.getY() + (var5 ? 0 : par2) + 1;
        int var12 = par0.getZ() + (var6 ? 0 : par3) + 1;
        return new AxisAlignedBB(var7, var8, var9, var10, var11, var12);
    }

    public static int func_179650_a(int par0) {
        par0 %= 360;
        if (par0 >= 160) {
            par0 -= 360;
        }

        if (par0 < 0) {
            par0 += 360;
        }

        return par0;
    }

    private static BlockPos func_179664_b(Map<String, String> par0, BlockPos par1) {
        return new BlockPos(
            parseIntWithDefault(par0, "x", par1.getX()),
            parseIntWithDefault(par0, "y", par1.getY()),
            parseIntWithDefault(par0, "z", par1.getZ())
        );
    }

    private static boolean func_179665_h(Map<String, String> par0) {
        for (String var2 : WORLD_BINDING_ARGS) {
            if (par0.containsKey(var2)) {
                return true;
            }
        }

        return false;
    }

    private static int parseIntWithDefault(Map<String, String> par0, String par1, int par2) {
        return par0.containsKey(par1) ? MathHelper.parseIntWithDefault((String)par0.get(par1), par2) : par2;
    }

    private static String func_179651_b(Map<String, String> par0, String par1) {
        return (String)par0.get(par1);
    }

    public static Map<String, Integer> func_96560_a(Map<String, String> par0) {
        HashMap var1 = Maps.newHashMap();

        for (String var3 : par0.keySet()) {
            if (var3.startsWith("score_") && var3.length() > "score_".length()) {
                var1.put(var3.substring("score_".length()), MathHelper.parseIntWithDefault((String)par0.get(var3), 1));
            }
        }

        return var1;
    }

    public static boolean matchesMultiplePlayers(String par0) {
        Matcher var1 = tokenPattern.matcher(par0);
        if (!var1.matches()) {
            return false;
        }

        Map var2 = getArgumentMap(var1.group(2));
        String var3 = var1.group(1);
        int var4 = !"a".equals(var3) && !"e".equals(var3) ? 1 : 0;
        return parseIntWithDefault(var2, "c", var4) != 1;
    }

    public static boolean hasArguments(String par0) {
        return tokenPattern.matcher(par0).matches();
    }

    private static Map<String, String> getArgumentMap(String par0) {
        HashMap var1 = Maps.newHashMap();
        if (par0 == null) {
            return var1;
        }

        int var2 = 0;
        int var3 = -1;

        for (Matcher var4 = intListPattern.matcher(par0); var4.find(); var3 = var4.end()) {
            String var5 = null;
            switch (var2++) {
                case 0:
                    var5 = "x";
                    break;
                case 1:
                    var5 = "y";
                    break;
                case 2:
                    var5 = "z";
                    break;
                case 3:
                    var5 = "r";
            }

            if (var5 != null && var4.group(1).length() > 0) {
                var1.put(var5, var4.group(1));
            }
        }

        if (var3 < par0.length()) {
            Matcher var6 = keyValueListPattern.matcher(var3 == -1 ? par0 : par0.substring(var3));

            while (var6.find()) {
                var1.put(var6.group(1), var6.group(2));
            }
        }

        return var1;
    }
}
