package net.minecraft.util;

import a.modules.impl.movement.C197;
import a.modules.impl.render.C359;
import net.minecraft.client.settings.GameSettings;

public class MovementInputFromOptions extends MovementInput {
   private final GameSettings gameSettings;

   public MovementInputFromOptions(GameSettings var1) {
      this.gameSettings = var1;
   }

   @Override
   public void updatePlayerMoveState() {
      this.moveStrafe = 0.0F;
      this.moveForward = 0.0F;
      if (this.gameSettings.keyBindForward.isKeyDown()) {
         this.moveForward++;
      }

      if (this.gameSettings.keyBindBack.isKeyDown()) {
         this.moveForward--;
      }

      if (this.gameSettings.keyBindLeft.isKeyDown()) {
         this.moveStrafe++;
      }

      if (this.gameSettings.keyBindRight.isKeyDown()) {
         this.moveStrafe--;
      }

      this.jump = this.gameSettings.keyBindJump.isKeyDown() && !C359.INSTANCE.getModuleCollection().getModule(C197.class).shouldPreventJumping();
      this.sneak = this.gameSettings.keyBindSneak.isKeyDown();
      if (this.sneak) {
         this.moveStrafe = (float)(this.moveStrafe * 0.3);
         this.moveForward = (float)(this.moveForward * 0.3);
      }
   }
}
