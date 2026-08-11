package net.minecraft.command;

public class CommandException extends Exception {
    private final Object[] errorObjects;

    public CommandException(String par0, Object... par1) {
        super(par0);
        this.errorObjects = par1;
    }

    public Object[] getErrorObjects() {
        return this.errorObjects;
    }
}
