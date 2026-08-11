package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;

public class CommandEffect extends CommandBase {
    @Override
    public String getCommandName() {
        return "effect";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.effect.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.effect.usage");
        }

        EntityLivingBase var3 = getEntity(par0, par1[0], EntityLivingBase.class);
        if (par1[1].equals("clear")) {
            if (var3.getActivePotionEffects().isEmpty()) {
                throw new CommandException("commands.effect.failure.notActive.all", var3.getName());
            }

            var3.clearActivePotions();
            notifyOperators(par0, this, "commands.effect.success.removed.all", var3.getName());
        } else {
            int var4;
            try {
                var4 = parseInt(par1[1], 1);
            } catch (NumberInvalidException var11) {
                Potion var6 = Potion.getPotionFromResourceLocation(par1[1]);
                if (var6 == null) {
                    throw var11;
                }

                var4 = var6.id;
            }

            int var5 = 600;
            int var12 = 30;
            int var7 = 0;
            if (var4 < 0 || var4 >= Potion.potionTypes.length || Potion.potionTypes[var4] == null) {
                throw new NumberInvalidException("commands.effect.notFound", var4);
            }

            Potion var8 = Potion.potionTypes[var4];
            if (par1.length >= 3) {
                var12 = parseInt(par1[2], 0, 1000000);
                if (var8.isInstant()) {
                    var5 = var12;
                } else {
                    var5 = var12 * 20;
                }
            } else if (var8.isInstant()) {
                var5 = 1;
            }

            if (par1.length >= 4) {
                var7 = parseInt(par1[3], 0, 255);
            }

            boolean var9 = true;
            if (par1.length >= 5 && "true".equalsIgnoreCase(par1[4])) {
                var9 = false;
            }

            if (var12 > 0) {
                PotionEffect var10 = new PotionEffect(var4, var5, var7, false, var9);
                var3.addPotionEffect(var10);
                notifyOperators(
                    par0,
                    this,
                    "commands.effect.success",
                    new ChatComponentTranslation(var10.getEffectName()),
                    var4,
                    var7,
                    var3.getName(),
                    var12
                );
            } else {
                if (!var3.isPotionActive(var4)) {
                    throw new CommandException(
                        "commands.effect.failure.notActive",
                        new ChatComponentTranslation(var8.getName()),
                        var3.getName()
                    );
                }

                var3.removePotionEffect(var4);
                notifyOperators(
                    par0,
                    this,
                    "commands.effect.success.removed",
                    new ChatComponentTranslation(var8.getName()),
                    var3.getName()
                );
            }
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, this.getAllUsernames())
            : (
                par1.length == 2
                    ? getListOfStringsMatchingLastWord(par1, Potion.getPotionLocations())
                    : (par1.length == 5 ? getListOfStringsMatchingLastWord(par1, "true", "false") : null)
            );
    }

    protected String[] getAllUsernames() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
