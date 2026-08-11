package net.minecraft.util;

import com.google.gson.JsonElement;

public interface IJsonSerializable {
    void fromJson(JsonElement par0);

    JsonElement getSerializableElement();
}
