package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockRailPowered extends BlockRailBase {
   public static final PropertyEnum<BlockRailBase.EnumRailDirection> SHAPE = PropertyEnum.create(
      "shape",
      BlockRailBase.EnumRailDirection.class,
      new Predicate<BlockRailBase.EnumRailDirection>() {
         public boolean apply(BlockRailBase.EnumRailDirection var1) {
            return var1 != BlockRailBase.EnumRailDirection.NORTH_EAST
               && var1 != BlockRailBase.EnumRailDirection.NORTH_WEST
               && var1 != BlockRailBase.EnumRailDirection.SOUTH_EAST
               && var1 != BlockRailBase.EnumRailDirection.SOUTH_WEST;
         }
      }
   );
   public static final PropertyBool POWERED = PropertyBool.create("powered");

   protected BlockRailPowered() {
      super(true);
      this.setDefaultState(this.blockState.getBaseState().withProperty(SHAPE, BlockRailBase.EnumRailDirection.NORTH_SOUTH).withProperty(POWERED, false));
   }

   protected boolean func_176566_a(World var1, BlockPos var2, IBlockState var3, boolean var4, int var5) {
      if (var5 >= 8) {
         return false;
      } else {
         int var6 = var2.getX();
         int var7 = var2.getY();
         int var8 = var2.getZ();
         boolean var9 = true;
         BlockRailBase.EnumRailDirection var10 = var3.getValue(SHAPE);
         switch (var10) {
            case NORTH_SOUTH:
               if (var4) {
                  var8++;
               } else {
                  var8--;
               }
               break;
            case EAST_WEST:
               if (var4) {
                  var6--;
               } else {
                  var6++;
               }
               break;
            case ASCENDING_EAST:
               if (var4) {
                  var6--;
               } else {
                  var6++;
                  var7++;
                  var9 = false;
               }

               var10 = BlockRailBase.EnumRailDirection.EAST_WEST;
               break;
            case ASCENDING_WEST:
               if (var4) {
                  var6--;
                  var7++;
                  var9 = false;
               } else {
                  var6++;
               }

               var10 = BlockRailBase.EnumRailDirection.EAST_WEST;
               break;
            case ASCENDING_NORTH:
               if (var4) {
                  var8++;
               } else {
                  var8--;
                  var7++;
                  var9 = false;
               }

               var10 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
               break;
            case ASCENDING_SOUTH:
               if (var4) {
                  var8++;
                  var7++;
                  var9 = false;
               } else {
                  var8--;
               }

               var10 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
         }

         return this.func_176567_a(var1, new BlockPos(var6, var7, var8), var4, var5, var10)
            ? true
            : var9 && this.func_176567_a(var1, new BlockPos(var6, var7 - 1, var8), var4, var5, var10);
      }
   }

   protected boolean func_176567_a(World var1, BlockPos var2, boolean var3, int var4, BlockRailBase.EnumRailDirection var5) {
      IBlockState var6 = var1.getBlockState(var2);
      if (var6.getBlock() != this) {
         return false;
      } else {
         BlockRailBase.EnumRailDirection var7 = var6.getValue(SHAPE);
         return var5 != BlockRailBase.EnumRailDirection.EAST_WEST
               || var7 != BlockRailBase.EnumRailDirection.NORTH_SOUTH
                  && var7 != BlockRailBase.EnumRailDirection.ASCENDING_NORTH
                  && var7 != BlockRailBase.EnumRailDirection.ASCENDING_SOUTH
            ? (
               var5 != BlockRailBase.EnumRailDirection.NORTH_SOUTH
                     || var7 != BlockRailBase.EnumRailDirection.EAST_WEST
                        && var7 != BlockRailBase.EnumRailDirection.ASCENDING_EAST
                        && var7 != BlockRailBase.EnumRailDirection.ASCENDING_WEST
                  ? (var6.getValue(POWERED) ? (var1.isBlockPowered(var2) ? true : this.func_176566_a(var1, var2, var6, var3, var4 + 1)) : false)
                  : false
            )
            : false;
      }
   }

   @Override
   protected void onNeighborChangedInternal(World var1, BlockPos var2, IBlockState var3, Block var4) {
      boolean var5 = var3.getValue(POWERED);
      boolean var6 = var1.isBlockPowered(var2) || this.func_176566_a(var1, var2, var3, true, 0) || this.func_176566_a(var1, var2, var3, false, 0);
      if (var6 != var5) {
         var1.setBlockState(var2, var3.withProperty(POWERED, var6), 3);
         var1.notifyNeighborsOfStateChange(var2.down(), this);
         if (var3.getValue(SHAPE).isAscending()) {
            var1.notifyNeighborsOfStateChange(var2.up(), this);
         }
      }
   }

   @Override
   public IProperty<BlockRailBase.EnumRailDirection> getShapeProperty() {
      return SHAPE;
   }

   @Override
   public IBlockState getStateFromMeta(int var1) {
      return this.getDefaultState().withProperty(SHAPE, BlockRailBase.EnumRailDirection.byMetadata(var1 & 7)).withProperty(POWERED, (var1 & 8) > 0);
   }

   @Override
   public int getMetaFromState(IBlockState var1) {
      int var2 = 0 | var1.getValue(SHAPE).getMetadata();
      if (var1.getValue(POWERED)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState createBlockState() {
      return new BlockState(this, SHAPE, POWERED);
   }
}
