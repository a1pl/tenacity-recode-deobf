package a.core.event;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public abstract class C425 implements C280 {
   private final Map<Class<? extends C121>, Consumer<C121>> f2612 = new HashMap<>();

   public void onGameCloseEvent(C170 var1) {
   }

   public void onKeyPressEvent(C319 var1) {
   }

   public void onRenderTickEvent(C90 var1) {
   }

   public void onTickEvent(C320 var1) {
   }

   public void onWorldEvent(C102 var1) {
   }

   public void onPacketReceiveEvent(C39 var1) {
   }

   public void onPacketSendEvent(C56 var1) {
   }

   public void onAttackAttemptEvent(C232 var1) {
   }

   public void onAttackEvent(C286 var1) {
   }

   public void onBlockEvent(C14 var1) {
   }

   public void onBlockPlaceable(C362 var1) {
   }

   public void onBoundingBoxEvent(C193 var1) {
   }

   public void onChatReceivedEvent(C236 var1) {
   }

   public void onClickEvent(C309 var1) {
   }

   public void onClickEventRight(C353 var1) {
   }

   public void onJumpEvent(C472 var1) {
   }

   public void onJumpFixEvent(C332 var1) {
   }

   public void onKeepSprintEvent(C422 var1) {
   }

   public void onLivingDeathEvent(C38 var1) {
   }

   public void onMotionEvent(C108 var1) {
   }

   public void onGroundEvent(C413 var1) {
   }

   public void onMoveEvent(C194 var1) {
   }

   public void onPlayerMoveUpdateEvent(C303 var1) {
   }

   public void onPlayerSendMessageEvent(C349 var1) {
   }

   public void onPushOutOfBlockEvent(C247 var1) {
   }

   public void onSafeWalkEvent(C241 var1) {
   }

   public void onSlowDownEvent(C51 var1) {
   }

   public void onSprintEvent(C11 var1) {
   }

   public void onStepConfirmEvent(C347 var1) {
   }

   public void onUpdateEvent(C403 var1) {
   }

   public void onHurtCamEvent(C372 var1) {
   }

   public void onNametagRenderEvent(C101 var1) {
   }

   public void onPreRenderEvent(C322 var1) {
   }

   public void onRender2DEvent(C435 var1) {
   }

   public void onRender3DEvent(C363 var1) {
   }

   public void onRenderChestEvent(C33 var1) {
   }

   public void onRendererLivingEntityEvent(C374 var1) {
   }

   public void onRenderModelEvent(C162 var1) {
   }

   public void onCustomBlockRender(C409 var1) {
   }

   public void onShaderEvent(C212 var1) {
   }

   public void onMoveInputEvent(C464 var1) {
   }

   public void onCancelUseEvent(C153 var1) {
   }

   public void onStrafeEvent(C354 var1) {
   }

   protected C425() {
      this.m2679();
   }

   @Override
   public void onEvent(C121 var1) {
      Consumer var2 = this.f2612.get(var1.getClass());
      if (var2 != null) {
         var2.accept(var1);
      }
   }

   private <T> void m2678(Class<T> var1, Consumer<T> var2) {
      this.f2612.put(var1, var2);
   }

   private void m2679() {
      this.m2678(C170.class, this::onGameCloseEvent);
      this.m2678(C319.class, this::onKeyPressEvent);
      this.m2678(C90.class, this::onRenderTickEvent);
      this.m2678(C320.class, this::onTickEvent);
      this.m2678(C102.Load.class, this::onWorldEvent);
      this.m2678(C102.Unload.class, this::onWorldEvent);
      this.m2678(C102.class, this::onWorldEvent);
      this.m2678(C39.class, this::onPacketReceiveEvent);
      this.m2678(C56.class, this::onPacketSendEvent);
      this.m2678(C232.class, this::onAttackAttemptEvent);
      this.m2678(C286.class, this::onAttackEvent);
      this.m2678(C14.class, this::onBlockEvent);
      this.m2678(C362.class, this::onBlockPlaceable);
      this.m2678(C193.class, this::onBoundingBoxEvent);
      this.m2678(C236.class, this::onChatReceivedEvent);
      this.m2678(C309.class, this::onClickEvent);
      this.m2678(C353.class, this::onClickEventRight);
      this.m2678(C472.class, this::onJumpEvent);
      this.m2678(C332.class, this::onJumpFixEvent);
      this.m2678(C422.class, this::onKeepSprintEvent);
      this.m2678(C38.class, this::onLivingDeathEvent);
      this.m2678(C108.class, this::onMotionEvent);
      this.m2678(C194.class, this::onMoveEvent);
      this.m2678(C303.class, this::onPlayerMoveUpdateEvent);
      this.m2678(C349.class, this::onPlayerSendMessageEvent);
      this.m2678(C247.class, this::onPushOutOfBlockEvent);
      this.m2678(C241.class, this::onSafeWalkEvent);
      this.m2678(C413.class, this::onGroundEvent);
      this.m2678(C51.class, this::onSlowDownEvent);
      this.m2678(C11.class, this::onSprintEvent);
      this.m2678(C347.class, this::onStepConfirmEvent);
      this.m2678(C403.class, this::onUpdateEvent);
      this.m2678(C372.class, this::onHurtCamEvent);
      this.m2678(C101.class, this::onNametagRenderEvent);
      this.m2678(C322.class, this::onPreRenderEvent);
      this.m2678(C435.class, this::onRender2DEvent);
      this.m2678(C363.class, this::onRender3DEvent);
      this.m2678(C33.class, this::onRenderChestEvent);
      this.m2678(C374.class, this::onRendererLivingEntityEvent);
      this.m2678(C162.class, this::onRenderModelEvent);
      this.m2678(C409.class, this::onCustomBlockRender);
      this.m2678(C212.class, this::onShaderEvent);
      this.m2678(C464.class, this::onMoveInputEvent);
      this.m2678(C153.class, this::onCancelUseEvent);
      this.m2678(C354.class, this::onStrafeEvent);
   }
}
