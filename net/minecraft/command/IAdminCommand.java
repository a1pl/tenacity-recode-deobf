package net.minecraft.command;

public interface IAdminCommand {
    void notifyOperators(ICommandSender par0, ICommand par1, int par2, String par3, Object... par4);
}
