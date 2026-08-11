package net.minecraft.command;

public class EntityNotFoundException extends CommandException {
    public EntityNotFoundException() {
        this("commands.generic.entity.notFound");
    }

    public EntityNotFoundException(String par0, Object... par1) {
        super(par0, par1);
    }
}
