package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;

public interface IImageBuffer {
    BufferedImage parseUserSkin(BufferedImage par0);

    void skinAvailable();
}
