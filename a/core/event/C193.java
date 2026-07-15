package a.core.event;

import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class C193 extends C121 {
   private final Block f1097;
   private final BlockPos f1098;
   private AxisAlignedBB f1099;

   public C193(Block var1, BlockPos var2, AxisAlignedBB var3) {
      this.f1097 = var1;
      this.f1098 = var2;
      this.f1099 = var3;
   }

   public final Block getBlock() {
      return this.f1097;
   }

   public final BlockPos getBlockPos() {
      return this.f1098;
   }

   public final AxisAlignedBB getBoundingBox() {
      return this.f1099;
   }

   public final void setBoundingBox(AxisAlignedBB var1) {
      this.f1099 = var1;
   }
}
