package dev.tenacity.config;

import lombok.Getter;
import net.minecraft.client.Minecraft;

import java.io.File;

@Getter
public class LocalConfig {

    private final String name;
    private final File file;

    public LocalConfig(String name) {
        this.name = name;
        this.file = new File(Minecraft.getMinecraft().mcDataDir + "/Tenacity/Configs/" + name + ".json");
    }

    // Explicit accessors added because Lombok's class-level @Getter/@Setter proved
    // unreliable in this project's full compilation (see Client.java for the first case).
    public String getName() { return name; }
    public File getFile() { return file; }
}
