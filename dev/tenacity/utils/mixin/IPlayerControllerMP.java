package dev.tenacity.utils.mixin;

public interface IPlayerControllerMP {
    float getCurBlockDamageMP();

    void setCurBlockDamageMP(float par0);

    int getBlockHitDelay();

    void setBlockHitDelay(int par0);

    boolean getIsHittingBlock();

    int getCurrentPlayerItem();

    void setCurrentPlayerItem(int par0);

    void callSyncCurrentPlayItem();
}
