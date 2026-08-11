package net.minecraft.command;

public class SyntaxErrorException extends CommandException {
    public SyntaxErrorException() {
        this("commands.generic.snytax");
    }

    public SyntaxErrorException(String par0, Object... par1) {
        super(par0, par1);
    }
}
