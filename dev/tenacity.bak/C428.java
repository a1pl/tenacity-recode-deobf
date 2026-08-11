package dev.tenacity;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public abstract class C428 implements C282 {
    private final Map<Class<? extends C121>, Consumer<C121>> f2661 = new HashMap<>();

    public void onGameCloseEvent(C170 par0) {
    }

    public void onKeyPressEvent(C321 par0) {
    }

    public void onRenderTickEvent(C91 par0) {
    }

    public void onTickEvent(C322 par0) {
    }

    public void onWorldEvent(C102 par0) {
    }

    public void onPacketReceiveEvent(C39 par0) {
    }

    public void onPacketSendEvent(C57 par0) {
    }

    public void onAttackAttemptEvent(C234 par0) {
    }

    public void onAttackEvent(C288 par0) {
    }

    public void onBlockEvent(C14 par0) {
    }

    public void onBlockPlaceable(C364 par0) {
    }

    public void onBoundingBoxEvent(C194 par0) {
    }

    public void onChatReceivedEvent(C239 par0) {
    }

    public void onClickEvent(C311 par0) {
    }

    public void onClickEventRight(C355 par0) {
    }

    public void onJumpEvent(C475 par0) {
    }

    public void onJumpFixEvent(C334 par0) {
    }

    public void onKeepSprintEvent(C425 par0) {
    }

    public void onLivingDeathEvent(C38 par0) {
    }

    public void onMotionEvent(C108 par0) {
    }

    public void onGroundEvent(C416 par0) {
    }

    public void onMoveEvent(C195 par0) {
    }

    public void onPlayerMoveUpdateEvent(C305 par0) {
    }

    public void onPlayerSendMessageEvent(C351 par0) {
    }

    public void onPushOutOfBlockEvent(C250 par0) {
    }

    public void onSafeWalkEvent(C244 par0) {
    }

    public void onSlowDownEvent(C52 par0) {
    }

    public void onSprintEvent(C11 par0) {
    }

    public void onStepConfirmEvent(C349 par0) {
    }

    public void onUpdateEvent(C406 par0) {
    }

    public void onHurtCamEvent(C374 par0) {
    }

    public void onNametagRenderEvent(C101 par0) {
    }

    public void onPreRenderEvent(C324 par0) {
    }

    public void onRender2DEvent(C438 par0) {
    }

    public void onRender3DEvent(C365 par0) {
    }

    public void onRenderChestEvent(C33 par0) {
    }

    public void onRendererLivingEntityEvent(C376 par0) {
    }

    public void onRenderModelEvent(C162 par0) {
    }

    public void onCustomBlockRender(C412 par0) {
    }

    public void onShaderEvent(C214 par0) {
    }

    public void onMoveInputEvent(C467 par0) {
    }

    public void onCancelUseEvent(C153 par0) {
    }

    public void onStrafeEvent(C356 par0) {
    }

    protected C428() {
        this.m2735();
    }

    @Override
    public void onEvent(C121 par0) {
        Consumer var2 = this.f2661.get(par0.getClass());
        if (var2 != null) {
            var2.accept(par0);
        }
    }

    private <T> void m2734(Class<T> par0, Consumer<T> par1) {
        this.f2661.put(par0, par1);
    }

    private void m2735() {
        this.m2734(C170.class, this::onGameCloseEvent);
        this.m2734(C321.class, this::onKeyPressEvent);
        this.m2734(C91.class, this::onRenderTickEvent);
        this.m2734(C322.class, this::onTickEvent);
        this.m2734(C102.Load.class, this::onWorldEvent);
        this.m2734(C102.Unload.class, this::onWorldEvent);
        this.m2734(C102.class, this::onWorldEvent);
        this.m2734(C39.class, this::onPacketReceiveEvent);
        this.m2734(C57.class, this::onPacketSendEvent);
        this.m2734(C234.class, this::onAttackAttemptEvent);
        this.m2734(C288.class, this::onAttackEvent);
        this.m2734(C14.class, this::onBlockEvent);
        this.m2734(C364.class, this::onBlockPlaceable);
        this.m2734(C194.class, this::onBoundingBoxEvent);
        this.m2734(C239.class, this::onChatReceivedEvent);
        this.m2734(C311.class, this::onClickEvent);
        this.m2734(C355.class, this::onClickEventRight);
        this.m2734(C475.class, this::onJumpEvent);
        this.m2734(C334.class, this::onJumpFixEvent);
        this.m2734(C425.class, this::onKeepSprintEvent);
        this.m2734(C38.class, this::onLivingDeathEvent);
        this.m2734(C108.class, this::onMotionEvent);
        this.m2734(C195.class, this::onMoveEvent);
        this.m2734(C305.class, this::onPlayerMoveUpdateEvent);
        this.m2734(C351.class, this::onPlayerSendMessageEvent);
        this.m2734(C250.class, this::onPushOutOfBlockEvent);
        this.m2734(C244.class, this::onSafeWalkEvent);
        this.m2734(C416.class, this::onGroundEvent);
        this.m2734(C52.class, this::onSlowDownEvent);
        this.m2734(C11.class, this::onSprintEvent);
        this.m2734(C349.class, this::onStepConfirmEvent);
        this.m2734(C406.class, this::onUpdateEvent);
        this.m2734(C374.class, this::onHurtCamEvent);
        this.m2734(C101.class, this::onNametagRenderEvent);
        this.m2734(C324.class, this::onPreRenderEvent);
        this.m2734(C438.class, this::onRender2DEvent);
        this.m2734(C365.class, this::onRender3DEvent);
        this.m2734(C33.class, this::onRenderChestEvent);
        this.m2734(C376.class, this::onRendererLivingEntityEvent);
        this.m2734(C162.class, this::onRenderModelEvent);
        this.m2734(C412.class, this::onCustomBlockRender);
        this.m2734(C214.class, this::onShaderEvent);
        this.m2734(C467.class, this::onMoveInputEvent);
        this.m2734(C153.class, this::onCancelUseEvent);
        this.m2734(C356.class, this::onStrafeEvent);
    }
}
