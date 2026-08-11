package net.minecraft.command;

public class NumberInvalidException extends CommandException {
    public NumberInvalidException() {
        this("commands.generic.num.invalid");
    }

    public NumberInvalidException(String par0, Object... par1) {
        super(par0, par1);
    }
}
