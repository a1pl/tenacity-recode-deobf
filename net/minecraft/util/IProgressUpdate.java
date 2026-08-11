package net.minecraft.util;

public interface IProgressUpdate {
    void displaySavingString(String par0);

    void resetProgressAndMessage(String par0);

    void displayLoadingString(String par0);

    void setLoadingProgress(int par0);

    void setDoneWorking();
}
