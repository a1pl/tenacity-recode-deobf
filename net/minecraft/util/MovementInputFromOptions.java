package net.minecraft.util;

import dev.tenacity.module.impl.movement.Speed;
import dev.tenacity.Client;
import net.minecraft.client.settings.GameSettings;

public class MovementInputFromOptions extends MovementInput {
    private final GameSettings gameSettings;

    public MovementInputFromOptions(GameSettings par0) {
        this.gameSettings = par0;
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

        this.jump = this.gameSettings.keyBindJump.isKeyDown()
            && !Client.INSTANCE.getModuleCollection().getModule(Speed.class).shouldPreventJumping();
        this.sneak = this.gameSettings.keyBindSneak.isKeyDown();
        if (this.sneak) {
            this.moveStrafe = (float)(this.moveStrafe * 0.3);
            this.moveForward = (float)(this.moveForward * 0.3);
        }
    }
}
