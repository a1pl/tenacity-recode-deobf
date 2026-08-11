package net.minecraft.command;

public class WrongUsageException extends SyntaxErrorException {
    public WrongUsageException(String par0, Object... par1) {
        super(par0, par1);
    }
}
