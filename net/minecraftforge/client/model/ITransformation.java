package net.minecraftforge.client.model;

import net.minecraft.util.EnumFacing;
import org.lwjglx.util.vector.Matrix4f;

public interface ITransformation {
    Matrix4f getMatrix();

    EnumFacing rotate(EnumFacing par0);

    int rotate(EnumFacing par0, int par1);
}
