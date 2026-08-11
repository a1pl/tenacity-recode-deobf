package net.minecraft.command;

import com.google.common.base.Functions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;

public abstract class CommandBase implements ICommand {
    private static IAdminCommand theAdmin;

    public int getRequiredPermissionLevel() {
        return 4;
    }

    @Override
    public List<String> getCommandAliases() {
        return Collections.emptyList();
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender par0) {
        return par0.canCommandSenderUseCommand(this.getRequiredPermissionLevel(), this.getCommandName());
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return null;
    }

    public static int parseInt(String par0) throws NumberInvalidException {
        try {
            return Integer.parseInt(par0);
        } catch (NumberFormatException var2) {
            throw new NumberInvalidException("commands.generic.num.invalid", par0);
        }
    }

    public static int parseInt(String par0, int par1) throws NumberInvalidException {
        return parseInt(par0, par1, Integer.MAX_VALUE);
    }

    public static int parseInt(String par0, int par1, int par2) throws NumberInvalidException {
        int var3 = parseInt(par0);
        if (var3 < par1) {
            throw new NumberInvalidException("commands.generic.num.tooSmall", var3, par1);
        } else if (var3 > par2) {
            throw new NumberInvalidException("commands.generic.num.tooBig", var3, par2);
        } else {
            return var3;
        }
    }

    public static long parseLong(String par0) throws NumberInvalidException {
        try {
            return Long.parseLong(par0);
        } catch (NumberFormatException var2) {
            throw new NumberInvalidException("commands.generic.num.invalid", par0);
        }
    }

    public static long parseLong(String par0, long par1, long par2) throws NumberInvalidException {
        long var5 = parseLong(par0);
        if (var5 < par1) {
            throw new NumberInvalidException("commands.generic.num.tooSmall", var5, par1);
        } else if (var5 > par2) {
            throw new NumberInvalidException("commands.generic.num.tooBig", var5, par2);
        } else {
            return var5;
        }
    }

    public static BlockPos parseBlockPos(ICommandSender par0, String[] par1, int par2, boolean par3) throws NumberInvalidException {
        BlockPos var4 = par0.getPosition();
        return new BlockPos(
            parseDouble(var4.getX(), par1[par2], -30000000, 30000000, par3),
            parseDouble(var4.getY(), par1[par2 + 1], 0, 256, false),
            parseDouble(var4.getZ(), par1[par2 + 2], -30000000, 30000000, par3)
        );
    }

    public static double parseDouble(String par0) throws NumberInvalidException {
        try {
            double var1 = Double.parseDouble(par0);
            if (!Doubles.isFinite(var1)) {
                throw new NumberInvalidException("commands.generic.num.invalid", par0);
            } else {
                return var1;
            }
        } catch (NumberFormatException var3) {
            throw new NumberInvalidException("commands.generic.num.invalid", par0);
        }
    }

    public static double parseDouble(String par0, double par1) throws NumberInvalidException {
        return parseDouble(par0, par1, Double.MAX_VALUE);
    }

    public static double parseDouble(String par0, double par1, double par2) throws NumberInvalidException {
        double var5 = parseDouble(par0);
        if (var5 < par1) {
            throw new NumberInvalidException("commands.generic.double.tooSmall", var5, par1);
        } else if (var5 > par2) {
            throw new NumberInvalidException("commands.generic.double.tooBig", var5, par2);
        } else {
            return var5;
        }
    }

    public static boolean parseBoolean(String par0) throws CommandException {
        if (par0.equals("true") || par0.equals("1")) {
            return true;
        } else if (!par0.equals("false") && !par0.equals("0")) {
            throw new CommandException("commands.generic.boolean.invalid", par0);
        } else {
            return false;
        }
    }

    public static EntityPlayerMP getCommandSenderAsPlayer(ICommandSender par0) throws PlayerNotFoundException {
        if (par0 instanceof EntityPlayerMP) {
            return (EntityPlayerMP)par0;
        } else {
            throw new PlayerNotFoundException("You must specify which player you wish to perform this action on.");
        }
    }

    public static EntityPlayerMP getPlayer(ICommandSender par0, String par1) throws PlayerNotFoundException {
        EntityPlayerMP var2 = PlayerSelector.matchOnePlayer(par0, par1);
        if (var2 == null) {
            try {
                var2 = MinecraftServer.getServer().getConfigurationManager().getPlayerByUUID(UUID.fromString(par1));
            } catch (IllegalArgumentException var4) {
            }
        }

        if (var2 == null) {
            var2 = MinecraftServer.getServer().getConfigurationManager().getPlayerByUsername(par1);
        }

        if (var2 == null) {
            throw new PlayerNotFoundException();
        } else {
            return var2;
        }
    }

    public static Entity getEntity(ICommandSender par0, String par1) throws EntityNotFoundException {
        return getEntity(par0, par1, Entity.class);
    }

    public static <T extends Entity> T getEntity(ICommandSender par0, String par1, Class<? extends T> par2) throws EntityNotFoundException {
        Entity var3 = PlayerSelector.matchOneEntity(par0, par1, par2);
        MinecraftServer var4 = MinecraftServer.getServer();
        if (var3 == null) {
            var3 = var4.getConfigurationManager().getPlayerByUsername(par1);
        }

        if (var3 == null) {
            try {
                UUID var5 = UUID.fromString(par1);
                var3 = var4.getEntityFromUuid(var5);
                if (var3 == null) {
                    var3 = var4.getConfigurationManager().getPlayerByUUID(var5);
                }
            } catch (IllegalArgumentException var6) {
                throw new EntityNotFoundException("commands.generic.entity.invalidUuid");
            }
        }

        if (var3 != null && par2.isAssignableFrom(var3.getClass())) {
            return (T)var3;
        } else {
            throw new EntityNotFoundException();
        }
    }

    public static List<Entity> func_175763_c(ICommandSender par0, String par1) throws EntityNotFoundException {
        return PlayerSelector.hasArguments(par1)
            ? PlayerSelector.matchEntities(par0, par1, Entity.class)
            : Lists.newArrayList(new Entity[]{getEntity(par0, par1)});
    }

    public static String getPlayerName(ICommandSender par0, String par1) throws PlayerNotFoundException {
        try {
            return getPlayer(par0, par1).getName();
        } catch (PlayerNotFoundException var3) {
            if (PlayerSelector.hasArguments(par1)) {
                throw var3;
            } else {
                return par1;
            }
        }
    }

    public static String getEntityName(ICommandSender par0, String par1) throws EntityNotFoundException {
        try {
            return getPlayer(par0, par1).getName();
        } catch (PlayerNotFoundException var5) {
            try {
                return getEntity(par0, par1).getUniqueID().toString();
            } catch (EntityNotFoundException var4) {
                if (PlayerSelector.hasArguments(par1)) {
                    throw var4;
                } else {
                    return par1;
                }
            }
        }
    }

    public static IChatComponent getChatComponentFromNthArg(ICommandSender par0, String[] par1, int par2) throws CommandException, PlayerNotFoundException {
        return getChatComponentFromNthArg(par0, par1, par2, false);
    }

    public static IChatComponent getChatComponentFromNthArg(ICommandSender par0, String[] par1, int par2, boolean par3) throws PlayerNotFoundException {
        ChatComponentText var4 = new ChatComponentText("");

        for (int var5 = par2; var5 < par1.length; var5++) {
            if (var5 > par2) {
                var4.appendText(" ");
            }

            IChatComponent var6 = new ChatComponentText(par1[var5]);
            if (par3) {
                IChatComponent var7 = PlayerSelector.matchEntitiesToChatComponent(par0, par1[var5]);
                if (var7 == null) {
                    if (PlayerSelector.hasArguments(par1[var5])) {
                        throw new PlayerNotFoundException();
                    }
                } else {
                    var6 = var7;
                }
            }

            var4.appendSibling(var6);
        }

        return var4;
    }

    public static String buildString(String[] par0, int par1) {
        StringBuilder var2 = new StringBuilder();

        for (int var3 = par1; var3 < par0.length; var3++) {
            if (var3 > par1) {
                var2.append(" ");
            }

            String var4 = par0[var3];
            var2.append(var4);
        }

        return var2.toString();
    }

    public static CommandBase.CoordinateArg parseCoordinate(double par0, String par1, boolean par2) throws NumberInvalidException {
        return parseCoordinate(par0, par2, -30000000, 30000000, par2);
    }

    public static CommandBase.CoordinateArg parseCoordinate(double par0, String par1, int par2, int par3, boolean par4) throws NumberInvalidException {
        boolean var6 = par2.startsWith("~");
        if (var6 && Double.isNaN(par0)) {
            throw new NumberInvalidException("commands.generic.num.invalid", par0);
        }

        double var7 = 0.0;
        if (!var6 || par2.length() > 1) {
            boolean var9 = par2.contains(".");
            if (var6) {
                par2 = (int)par2.substring(1);
            }

            var7 += parseDouble(par2);
            if (!var9 && !var6 && par4) {
                var7 += 0.5;
            }
        }

        if (par3 != 0 || par4 != 0) {
            if (var7 < par3) {
                throw new NumberInvalidException("commands.generic.double.tooSmall", var7, par3);
            }

            if (var7 > par4) {
                throw new NumberInvalidException("commands.generic.double.tooBig", var7, Integer.valueOf(par4));
            }
        }

        return new CommandBase.CoordinateArg(var7 + (var6 ? par0 : 0.0), var7, var6);
    }

    public static double parseDouble(double par0, String par1, boolean par2) throws NumberInvalidException {
        return parseDouble(par0, par2, -30000000, 30000000, par2);
    }

    public static double parseDouble(double par0, String par1, int par2, int par3, boolean par4) throws NumberInvalidException {
        boolean var6 = par2.startsWith("~");
        if (var6 && Double.isNaN(par0)) {
            throw new NumberInvalidException("commands.generic.num.invalid", par0);
        }

        double var7 = var6 ? par0 : 0.0;
        if (!var6 || par2.length() > 1) {
            boolean var9 = par2.contains(".");
            if (var6) {
                par2 = (int)par2.substring(1);
            }

            var7 += parseDouble(par2);
            if (!var9 && !var6 && par4) {
                var7 += 0.5;
            }
        }

        if (par3 != 0 || par4 != 0) {
            if (var7 < par3) {
                throw new NumberInvalidException("commands.generic.double.tooSmall", var7, par3);
            }

            if (var7 > par4) {
                throw new NumberInvalidException("commands.generic.double.tooBig", var7, Integer.valueOf(par4));
            }
        }

        return var7;
    }

    public static Item getItemByText(ICommandSender par0, String par1) throws NumberInvalidException {
        ResourceLocation var2 = new ResourceLocation(par1);
        Item var3 = Item.itemRegistry.getObject(var2);
        if (var3 == null) {
            throw new NumberInvalidException("commands.give.item.notFound", var2);
        } else {
            return var3;
        }
    }

    public static Block getBlockByText(ICommandSender par0, String par1) throws NumberInvalidException {
        ResourceLocation var2 = new ResourceLocation(par1);
        if (!Block.blockRegistry.containsKey(var2)) {
            throw new NumberInvalidException("commands.give.block.notFound", var2);
        } else {
            Block var3 = Block.blockRegistry.getObject(var2);
            if (var3 == null) {
                throw new NumberInvalidException("commands.give.block.notFound", var2);
            } else {
                return var3;
            }
        }
    }

    public static String joinNiceString(Object[] par0) {
        StringBuilder var1 = new StringBuilder();

        for (int var2 = 0; var2 < par0.length; var2++) {
            String var3 = par0[var2].toString();
            if (var2 > 0) {
                if (var2 == par0.length - 1) {
                    var1.append(" and ");
                } else {
                    var1.append(", ");
                }
            }

            var1.append(var3);
        }

        return var1.toString();
    }

    public static IChatComponent join(List<IChatComponent> par0) {
        ChatComponentText var1 = new ChatComponentText("");

        for (int var2 = 0; var2 < par0.size(); var2++) {
            if (var2 > 0) {
                if (var2 == par0.size() - 1) {
                    var1.appendText(" and ");
                } else if (var2 > 0) {
                    var1.appendText(", ");
                }
            }

            var1.appendSibling((IChatComponent)par0.get(var2));
        }

        return var1;
    }

    public static String joinNiceStringFromCollection(Collection<String> par0) {
        return joinNiceString(par0.toArray(new String[par0.size()]));
    }

    public static List<String> func_175771_a(String[] par0, int par1, BlockPos par2) {
        if (par2 == null) {
            return null;
        }

        int var3 = par0.length - 1;
        String var4;
        if (var3 == par1) {
            var4 = Integer.toString(par2.getX());
        } else if (var3 == par1 + 1) {
            var4 = Integer.toString(par2.getY());
        } else {
            if (var3 != par1 + 2) {
                return null;
            }

            var4 = Integer.toString(par2.getZ());
        }

        return Lists.newArrayList(new String[]{var4});
    }

    public static List<String> func_181043_b(String[] par0, int par1, BlockPos par2) {
        if (par2 == null) {
            return null;
        }

        int var3 = par0.length - 1;
        String var4;
        if (var3 == par1) {
            var4 = Integer.toString(par2.getX());
        } else {
            if (var3 != par1 + 1) {
                return null;
            }

            var4 = Integer.toString(par2.getZ());
        }

        return Lists.newArrayList(new String[]{var4});
    }

    public static boolean doesStringStartWith(String par0, String par1) {
        return par1.regionMatches(true, 0, par0, 0, par0.length());
    }

    public static List<String> getListOfStringsMatchingLastWord(String[] par0, String... par1) {
        return getListOfStringsMatchingLastWord(par0, Arrays.asList(par1));
    }

    public static List<String> getListOfStringsMatchingLastWord(String[] par0, Collection<?> par1) {
        String var2 = par0[par0.length - 1];
        ArrayList var3 = Lists.newArrayList();
        if (!par1.isEmpty()) {
            for (String var5 : Iterables.transform(par1, Functions.toStringFunction())) {
                if (doesStringStartWith(var2, var5)) {
                    var3.add(var5);
                }
            }

            if (var3.isEmpty()) {
                for (Object var7 : par1) {
                    if (var7 instanceof ResourceLocation
                        && doesStringStartWith(var2, ((ResourceLocation)var7).getResourcePath())) {
                        var3.add(String.valueOf(var7));
                    }
                }
            }
        }

        return var3;
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return false;
    }

    public static void notifyOperators(ICommandSender par0, ICommand par1, String par2, Object... par3) {
        notifyOperators(par0, par1, 0, par2, par3);
    }

    public static void notifyOperators(ICommandSender par0, ICommand par1, int par2, String par3, Object... par4) {
        if (theAdmin != null) {
            theAdmin.notifyOperators(par0, par1, par2, par3, par4);
        }
    }

    public static void setAdminCommander(IAdminCommand par0) {
        theAdmin = par0;
    }

    public int compareTo(ICommand par0) {
        return this.getCommandName().compareTo(par0.getCommandName());
    }

    public static class CoordinateArg {
        private final double field_179633_a;
        private final double field_179631_b;
        private final boolean field_179632_c;

        protected CoordinateArg(double par0, double par1, boolean par2) {
            this.field_179633_a = par0;
            this.field_179631_b = (double)par2;
            this.field_179632_c = par2;
        }

        public double func_179628_a() {
            return this.field_179633_a;
        }

        public double func_179629_b() {
            return this.field_179631_b;
        }

        public boolean func_179630_c() {
            return this.field_179632_c;
        }
    }
}
