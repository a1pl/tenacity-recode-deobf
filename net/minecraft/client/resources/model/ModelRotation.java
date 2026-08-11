package net.minecraft.client.resources.model;

import com.google.common.base.Optional;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraftforge.client.model.IModelPart;
import net.minecraftforge.client.model.IModelState;
import net.minecraftforge.client.model.ITransformation;
import net.optifine.reflect.Reflector;
import org.lwjglx.util.vector.Matrix4f;
import org.lwjglx.util.vector.Vector3f;

public enum ModelRotation implements IModelState, ITransformation {
    X0_Y0(0, 0),
    X0_Y90(0, 90),
    X0_Y180(0, 180),
    X0_Y270(0, 270),
    X90_Y0(90, 0),
    X90_Y90(90, 90),
    X90_Y180(90, 180),
    X90_Y270(90, 270),
    X180_Y0(180, 0),
    X180_Y90(180, 90),
    X180_Y180(180, 180),
    X180_Y270(180, 270),
    X270_Y0(270, 0),
    X270_Y90(270, 90),
    X270_Y180(270, 180),
    X270_Y270(270, 270);

    private static final Map<Integer, ModelRotation> mapRotations = Maps.newHashMap();
    private final int combinedXY;
    private final Matrix4f matrix4d;
    private final int quartersX;
    private final int quartersY;

    private static int combineXY(int par0, int par1) {
        return par0 * 360 + par1;
    }

    ModelRotation(int par2, int par3) {
        this.combinedXY = combineXY(par2, par3);
        this.matrix4d = new Matrix4f();
        Matrix4f var5 = new Matrix4f();
        var5.setIdentity();
        Matrix4f.rotate(-par2 * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), var5, var5);
        this.quartersX = MathHelper.abs_int(par2 / 90);
        Matrix4f var6 = new Matrix4f();
        var6.setIdentity();
        Matrix4f.rotate(-par3 * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), var6, var6);
        this.quartersY = MathHelper.abs_int(par3 / 90);
        Matrix4f.mul(var6, var5, this.matrix4d);
    }

    public Matrix4f getMatrix4d() {
        return this.matrix4d;
    }

    public EnumFacing rotateFace(EnumFacing par0) {
        EnumFacing var2 = par0;

        for (int var3 = 0; var3 < this.quartersX; var3++) {
            var2 = var2.rotateAround(EnumFacing.Axis.X);
        }

        if (var2.getAxis() != EnumFacing.Axis.Y) {
            for (int var4 = 0; var4 < this.quartersY; var4++) {
                var2 = var2.rotateAround(EnumFacing.Axis.Y);
            }
        }

        return var2;
    }

    public int rotateVertex(EnumFacing par0, int par1) {
        int var3 = par1;
        if (par0.getAxis() == EnumFacing.Axis.X) {
            var3 = (par1 + this.quartersX) % 4;
        }

        EnumFacing var4 = par0;

        for (int var5 = 0; var5 < this.quartersX; var5++) {
            var4 = var4.rotateAround(EnumFacing.Axis.X);
        }

        if (var4.getAxis() == EnumFacing.Axis.Y) {
            var3 = (var3 + this.quartersY) % 4;
        }

        return var3;
    }

    public static ModelRotation getModelRotation(int par0, int par1) {
        return mapRotations.get(combineXY(MathHelper.normalizeAngle(par0, 360), MathHelper.normalizeAngle(par1, 360)));
    }

    @Override
    public Optional apply(Optional<? extends IModelPart> par0) {
        return (Optional)Reflector.call(Reflector.ForgeHooksClient_applyTransform, this.getMatrix(), par0);
    }

    @Override
    public Matrix4f getMatrix() {
        return new Matrix4f();
    }

    @Override
    public EnumFacing rotate(EnumFacing par0) {
        return this.rotateFace(par0);
    }

    @Override
    public int rotate(EnumFacing par0, int par1) {
        return this.rotateVertex(par0, par1);
    }

    static {
        for (ModelRotation var3 : values()) {
            mapRotations.put(var3.combinedXY, var3);
        }
    }
}
