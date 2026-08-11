package net.minecraft.command;

public class CommandNotFoundException extends CommandException {
    public CommandNotFoundException() {
        this("commands.generic.notFound");
    }

    public CommandNotFoundException(String par0, Object... par1) {
        super(par0, par1);
    }
}
