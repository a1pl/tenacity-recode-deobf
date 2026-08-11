package net.minecraft.entity.ai.attributes;

import io.netty.util.internal.ThreadLocalRandom;
import java.util.UUID;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.Validate;

public class AttributeModifier {
    private final double amount;
    private final int operation;
    private final String name;
    private final UUID id;
    private boolean isSaved = true;

    public AttributeModifier(String par0, double par1, int par2) {
        this(MathHelper.getRandomUuid(ThreadLocalRandom.current()), par0, par1, par2);
    }

    public AttributeModifier(UUID par0, String par1, double par2, int par3) {
        this.id = par0;
        this.name = par1;
        this.amount = par2;
        this.operation = par3;
        Validate.notEmpty(par1, "Modifier name cannot be empty", new Object[0]);
        Validate.inclusiveBetween(0L, 2L, par3, "Invalid operation");
    }

    public UUID getID() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getOperation() {
        return this.operation;
    }

    public double getAmount() {
        return this.amount;
    }

    public boolean isSaved() {
        return this.isSaved;
    }

    public AttributeModifier setSaved(boolean par0) {
        this.isSaved = par0;
        return this;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (par0 != null && this.getClass() == par0.getClass()) {
            AttributeModifier var2 = (AttributeModifier)par0;
            if (this.id != null) {
                if (!this.id.equals(var2.id)) {
                    return false;
                }
            } else if (var2.id != null) {
                return false;
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return this.id != null ? this.id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "AttributeModifier{amount="
            + this.amount
            + ", operation="
            + this.operation
            + ", name='"
            + this.name
            + '\''
            + ", id="
            + this.id
            + ", serialize="
            + this.isSaved
            + '}';
    }
}
