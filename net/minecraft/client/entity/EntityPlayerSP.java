package net.minecraft.client.entity;

import a.core.event.C108;
import a.core.event.C11;
import a.core.event.C194;
import a.core.event.C247;
import a.modules.impl.render.C31;
import a.core.event.C349;
import a.modules.impl.render.C359;
import a.core.enum.C36;
import a.core.event.C403;
import a.core.event.C413;
import a.core.event.C464;
import a.core.command.C470;
import a.core.event.C472;
import a.core.event.C51;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiCommandBlock;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;

public class EntityPlayerSP extends AbstractClientPlayer {
   public final NetHandlerPlayClient sendQueue;
   private final StatFileWriter statWriter;
   public float prevTimeInPortal;
   public int offGroundTicks;
   public int onGroundTicks;
   private double lastReportedPosX;
   private double lastReportedPosY;
   private double lastReportedPosZ;
   private float lastReportedYaw;
   private float lastReportedPitch;
   public boolean serverSneakState;
   public boolean serverSprintState;
   private int positionUpdateTicks;
   private boolean hasValidHealth;
   private String clientBrand;
   public MovementInput movementInput;
   protected Minecraft mc;
   protected int sprintToggleTimer;
   public int sprintingTicksLeft;
   public float renderArmYaw;
   public float renderArmPitch;
   public float prevRenderArmYaw;
   public float prevRenderArmPitch;
   private int horseJumpPowerCounter;
   private float horseJumpPower;
   public float timeInPortal;
   private float silentOverrideYaw = Float.NaN;
   private float silentOverridePitch = Float.NaN;
   private float pendingRestoreYaw = Float.NaN;
   private float pendingRestorePitch = Float.NaN;
   private float lastRestoredPitch = Float.NaN;
   private C108 currentMotionEvent = null;

   public EntityPlayerSP(Minecraft var1, World var2, NetHandlerPlayClient var3, StatFileWriter var4) {
      super(var2, var3.getGameProfile());
      this.sendQueue = var3;
      this.statWriter = var4;
      this.mc = var1;
      this.dimension = 0;
   }

   @Override
   public boolean attackEntityFrom(DamageSource var1, float var2) {
      return false;
   }

   @Override
   public void heal(float var1) {
   }

   @Override
   public void mountEntity(Entity var1) {
      super.mountEntity(var1);
      if (var1 instanceof EntityMinecart) {
         this.mc.getSoundHandler().playSound(new MovingSoundMinecartRiding(this, (EntityMinecart)var1));
      }
   }

   public float getRealYaw() {
      return Float.isNaN(this.pendingRestoreYaw) ? this.rotationYaw : this.pendingRestoreYaw;
   }

   @Override
   public void onUpdate() {
      float var1 = this.rotationPitch;
      C359.INSTANCE.getEventProtocol().handleEvent(new C403());
      if (this.worldObj.isBlockLoaded(new BlockPos(this.posX, 0.0, this.posZ))) {
         if (this.isCurrentViewEntity()) {
            float var2 = this.rotationYaw;
            C36.beginTick(var2, var1);
            if (this.onGround) {
               this.onGroundTicks++;
               this.offGroundTicks = 0;
            } else {
               this.offGroundTicks++;
               this.onGroundTicks = 0;
            }

            this.currentMotionEvent = new C108(
               this.posX, this.getEntityBoundingBox().minY, this.posZ, this.lastReportedYaw, this.lastReportedPitch, this.onGround
            );
            C359.INSTANCE.getEventProtocol().handleEvent(this.currentMotionEvent);
            C36.Result var3 = C36.resolve();
            C31.applyState(
               var3 != null && !this.isRiding(),
               var3 == null ? var2 : var3.getRotation().getYaw(),
               var3 == null ? var1 : var3.getRotation().getPitch(),
               var3 == null ? var2 : var3.getMovementYaw(),
               var3 == null ? -1 : var3.getPriority()
            );
            if (var3 != null) {
               boolean var4 = var3.getApplyMode() == C36.ApplyMode.SILENT;
               this.pendingRestoreYaw = var4 ? this.rotationYaw : Float.NaN;
               this.pendingRestorePitch = var4 ? this.rotationPitch : Float.NaN;
               this.silentOverrideYaw = var3.getRotation().getYaw();
               this.silentOverridePitch = var3.getRotation().getPitch();
               if (!var4) {
                  this.rotationYaw = this.silentOverrideYaw;
                  this.rotationPitch = this.silentOverridePitch;
               }
            } else {
               this.pendingRestoreYaw = Float.NaN;
               this.pendingRestorePitch = Float.NaN;
               this.silentOverrideYaw = Float.NaN;
               this.silentOverridePitch = Float.NaN;
            }
         }

         super.onUpdate();
         if (!Float.isNaN(this.silentOverrideYaw) && !Float.isNaN(this.silentOverridePitch)) {
            this.rotationYaw = this.silentOverrideYaw;
            this.rotationPitch = this.silentOverridePitch;
         }

         if (this.isRiding()) {
            this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(this.rotationYaw, this.rotationPitch, this.onGround));
            this.sendQueue.addToSendQueue(new C0CPacketInput(this.moveStrafing, this.moveForward, this.movementInput.jump, this.movementInput.sneak));
         } else {
            this.onUpdateWalkingPlayer();
         }

         if (!Float.isNaN(this.pendingRestoreYaw) && !Float.isNaN(this.pendingRestorePitch)) {
            this.lastReportedYaw = this.rotationYaw;
            this.lastReportedPitch = this.rotationPitch;
            this.rotationYaw = this.rotationYaw + MathHelper.wrapAngleTo180_float(this.pendingRestoreYaw - this.rotationYaw);
            this.rotationPitch = this.rotationPitch + MathHelper.wrapAngleTo180_float(this.pendingRestorePitch - this.rotationPitch);
            this.prevRotationYaw = this.rotationYaw;
            this.prevRotationPitch = this.rotationPitch;
            this.prevRenderArmYaw = this.rotationYaw - (this.renderArmYaw - this.prevRenderArmYaw) * 2.0F;
            this.renderArmYaw = this.rotationYaw;
            this.lastRestoredPitch = this.rotationPitch;
         } else {
            this.lastRestoredPitch = Float.NaN;
         }

         if (this.currentMotionEvent != null) {
            this.currentMotionEvent.setPost();
            C359.INSTANCE.getEventProtocol().handleEvent(this.currentMotionEvent);
            this.currentMotionEvent = null;
         }

         this.silentOverrideYaw = Float.NaN;
         this.silentOverridePitch = Float.NaN;
         this.pendingRestoreYaw = Float.NaN;
         this.pendingRestorePitch = Float.NaN;
      }
   }

   public void onUpdateWalkingPlayer() {
      boolean var1 = this.isSprinting();
      if (var1 != this.serverSprintState) {
         if (var1) {
            this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SPRINTING));
         } else {
            this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SPRINTING));
         }

         this.serverSprintState = var1;
      }

      boolean var2 = this.isSneaking();
      if (var2 != this.serverSneakState) {
         if (var2) {
            this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SNEAKING));
         } else {
            this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SNEAKING));
         }

         this.serverSneakState = var2;
      }

      if (this.isCurrentViewEntity()) {
         C413 var3 = new C413(this.posX, this.getEntityBoundingBox().minY, this.posZ, this.onGround);
         C359.INSTANCE.getEventProtocol().handleEvent(var3);
         if (!var3.isCancelled()) {
            double var4 = var3.getX();
            double var6 = var3.getY();
            double var8 = var3.getZ();
            boolean var10 = var3.isOnGround();
            float var11 = this.rotationYaw;
            float var12 = this.rotationPitch;
            double var13 = var4 - this.lastReportedPosX;
            double var15 = var6 - this.lastReportedPosY;
            double var17 = var8 - this.lastReportedPosZ;
            double var19 = var11 - this.lastReportedYaw;
            double var21 = var12 - this.lastReportedPitch;
            boolean var23 = var13 * var13 + var15 * var15 + var17 * var17 > 9.0E-4 || this.positionUpdateTicks >= 20;
            boolean var24 = var19 != 0.0 || var21 != 0.0;
            if (this.ridingEntity == null) {
               if (var23 && var24) {
                  this.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(var4, var6, var8, var11, var12, var10));
               } else if (var23) {
                  this.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(var4, var6, var8, var10));
               } else if (var24) {
                  this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(var11, var12, var10));
               } else {
                  this.sendQueue.addToSendQueue(new C03PacketPlayer(var10));
               }
            } else {
               this.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(this.motionX, -999.0, this.motionZ, var11, var12, var10));
               var23 = false;
            }

            this.positionUpdateTicks++;
            if (var23) {
               this.lastReportedPosX = var4;
               this.lastReportedPosY = var6;
               this.lastReportedPosZ = var8;
               this.positionUpdateTicks = 0;
            }

            if (var24) {
               this.lastReportedYaw = var11;
               this.lastReportedPitch = var12;
            }
         }

         var3.setPost();
         C359.INSTANCE.getEventProtocol().handleEvent(var3);
      }
   }

   @Override
   public EntityItem dropOneItem(boolean var1) {
      C07PacketPlayerDigging.Action var2 = var1 ? C07PacketPlayerDigging.Action.DROP_ALL_ITEMS : C07PacketPlayerDigging.Action.DROP_ITEM;
      this.sendQueue.addToSendQueue(new C07PacketPlayerDigging(var2, BlockPos.ORIGIN, EnumFacing.DOWN));
      return null;
   }

   @Override
   protected void joinEntityItemWithWorld(EntityItem var1) {
   }

   public float getDirection() {
      float var1 = this.rotationYaw;
      if (this.moveForward < 0.0F) {
         var1 += 180.0F;
      }

      float var2 = 1.0F;
      if (this.moveForward < 0.0F) {
         var2 = -0.5F;
      } else if (this.moveForward > 0.0F) {
         var2 = 0.5F;
      }

      if (this.moveStrafing > 0.0F) {
         var1 -= 90.0F * var2;
      }

      if (this.moveStrafing < 0.0F) {
         var1 += 90.0F * var2;
      }

      return (float)(var1 * 0.017453292);
   }

   public void sendChatMessage(String var1) {
      if (!C359.INSTANCE.getCommandHandler().execute(var1) && !var1.startsWith(C470.CHAT_PREFIX)) {
         C349 var2 = new C349(var1);
         C359.INSTANCE.getEventProtocol().handleEvent(var2);
         if (!var2.isCancelled()) {
            this.sendQueue.addToSendQueue(new C01PacketChatMessage(var1));
         }
      }
   }

   @Override
   public void swingItem() {
      super.swingItem();
      this.sendQueue.addToSendQueue(new C0APacketAnimation());
   }

   @Override
   public void respawnPlayer() {
      this.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.PERFORM_RESPAWN));
   }

   @Override
   protected void damageEntity(DamageSource var1, float var2) {
      if (!this.isEntityInvulnerable(var1)) {
         this.setHealth(this.getHealth() - var2);
      }
   }

   @Override
   public void closeScreen() {
      this.sendQueue.addToSendQueue(new C0DPacketCloseWindow(this.openContainer.windowId));
      this.closeScreenAndDropStack();
   }

   public void closeScreenAndDropStack() {
      this.inventory.setItemStack(null);
      super.closeScreen();
      this.mc.displayGuiScreen(null);
   }

   public void setPlayerSPHealth(float var1) {
      if (this.hasValidHealth) {
         float var2 = this.getHealth() - var1;
         if (var2 <= 0.0F) {
            this.setHealth(var1);
            if (var2 < 0.0F) {
               this.hurtResistantTime = this.maxHurtResistantTime / 2;
            }
         } else {
            this.lastDamage = var2;
            this.setHealth(this.getHealth());
            this.hurtResistantTime = this.maxHurtResistantTime;
            this.damageEntity(DamageSource.generic, var2);
            this.hurtTime = this.maxHurtTime = 10;
         }
      } else {
         this.setHealth(var1);
         this.hasValidHealth = true;
      }
   }

   @Override
   public void addStat(StatBase var1, int var2) {
      if (var1 != null && var1.isIndependent) {
         super.addStat(var1, var2);
      }
   }

   @Override
   public void sendPlayerAbilities() {
      this.sendQueue.addToSendQueue(new C13PacketPlayerAbilities(this.capabilities));
   }

   @Override
   public boolean isUser() {
      return true;
   }

   protected void sendHorseJump() {
      this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.RIDING_JUMP, (int)(this.getHorseJumpPower() * 100.0F)));
   }

   public void sendHorseInventory() {
      this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.OPEN_INVENTORY));
   }

   public void setClientBrand(String var1) {
      this.clientBrand = var1;
   }

   public String getClientBrand() {
      return this.clientBrand;
   }

   public StatFileWriter getStatFileWriter() {
      return this.statWriter;
   }

   @Override
   public void addChatComponentMessage(IChatComponent var1) {
      this.mc.ingameGUI.getChatGUI().printChatMessage(var1);
   }

   @Override
   protected boolean pushOutOfBlocks(double var1, double var3, double var5) {
      C247 var7 = new C247();
      C359.INSTANCE.getEventProtocol().handleEvent(var7);
      if (!this.noClip || !var7.isCancelled()) {
         BlockPos var8 = new BlockPos(var1, var3, var5);
         double var9 = var1 - var8.getX();
         double var11 = var5 - var8.getZ();
         if (!this.isOpenBlockSpace(var8)) {
            byte var13 = -1;
            double var14 = 9999.0;
            if (this.isOpenBlockSpace(var8.west()) && var9 < 9999.0) {
               var14 = var9;
               var13 = 0;
            }

            if (this.isOpenBlockSpace(var8.east()) && 1.0 - var9 < var14) {
               var14 = 1.0 - var9;
               var13 = 1;
            }

            if (this.isOpenBlockSpace(var8.north()) && var11 < var14) {
               var14 = var11;
               var13 = 4;
            }

            if (this.isOpenBlockSpace(var8.south()) && 1.0 - var11 < var14) {
               var13 = 5;
            }

            if (var13 == 0) {
               this.motionX = -0.1F;
            }

            if (var13 == 1) {
               this.motionX = 0.1F;
            }

            if (var13 == 4) {
               this.motionZ = -0.1F;
            }

            if (var13 == 5) {
               this.motionZ = 0.1F;
            }
         }
      }

      return false;
   }

   private boolean isOpenBlockSpace(BlockPos var1) {
      return !this.worldObj.getBlockState(var1).getBlock().isNormalCube() && !this.worldObj.getBlockState(var1.up()).getBlock().isNormalCube();
   }

   @Override
   public void setSprinting(boolean var1) {
      super.setSprinting(var1);
      this.sprintingTicksLeft = var1 ? 600 : 0;
   }

   public void setXPStats(float var1, int var2, int var3) {
      this.experience = var1;
      this.experienceTotal = var2;
      this.experienceLevel = var3;
   }

   @Override
   public void addChatMessage(IChatComponent var1) {
      this.mc.ingameGUI.getChatGUI().printChatMessage(var1);
   }

   @Override
   public boolean canCommandSenderUseCommand(int var1, String var2) {
      return var1 <= 0;
   }

   @Override
   public BlockPos getPosition() {
      return new BlockPos(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5);
   }

   @Override
   public void playSound(String var1, float var2, float var3) {
      this.worldObj.playSound(this.posX, this.posY, this.posZ, var1, var2, var3, false);
   }

   @Override
   public boolean isServerWorld() {
      return true;
   }

   public boolean isRidingHorse() {
      return this.ridingEntity != null && this.ridingEntity instanceof EntityHorse && ((EntityHorse)this.ridingEntity).isHorseSaddled();
   }

   public float getHorseJumpPower() {
      return this.horseJumpPower;
   }

   @Override
   public void openEditSign(TileEntitySign var1) {
      this.mc.displayGuiScreen(new GuiEditSign(var1));
   }

   @Override
   public void openEditCommandBlock(CommandBlockLogic var1) {
      this.mc.displayGuiScreen(new GuiCommandBlock(var1));
   }

   @Override
   public void displayGUIBook(ItemStack var1) {
      Item var2 = var1.getItem();
      if (var2 == Items.writable_book) {
         this.mc.displayGuiScreen(new GuiScreenBook(this, var1, true));
      }
   }

   @Override
   public void displayGUIChest(IInventory var1) {
      String var2 = var1 instanceof IInteractionObject ? ((IInteractionObject)var1).getGuiID() : "minecraft:container";
      if ("minecraft:chest".equals(var2)) {
         this.mc.displayGuiScreen(new GuiChest(this.inventory, var1));
      } else if ("minecraft:hopper".equals(var2)) {
         this.mc.displayGuiScreen(new GuiHopper(this.inventory, var1));
      } else if ("minecraft:furnace".equals(var2)) {
         this.mc.displayGuiScreen(new GuiFurnace(this.inventory, var1));
      } else if ("minecraft:brewing_stand".equals(var2)) {
         this.mc.displayGuiScreen(new GuiBrewingStand(this.inventory, var1));
      } else if ("minecraft:beacon".equals(var2)) {
         this.mc.displayGuiScreen(new GuiBeacon(this.inventory, var1));
      } else if (!"minecraft:dispenser".equals(var2) && !"minecraft:dropper".equals(var2)) {
         this.mc.displayGuiScreen(new GuiChest(this.inventory, var1));
      } else {
         this.mc.displayGuiScreen(new GuiDispenser(this.inventory, var1));
      }
   }

   @Override
   public void displayGUIHorse(EntityHorse var1, IInventory var2) {
      this.mc.displayGuiScreen(new GuiScreenHorseInventory(this.inventory, var2, var1));
   }

   @Override
   public void displayGui(IInteractionObject var1) {
      String var2 = var1.getGuiID();
      if ("minecraft:crafting_table".equals(var2)) {
         this.mc.displayGuiScreen(new GuiCrafting(this.inventory, this.worldObj));
      } else if ("minecraft:enchanting_table".equals(var2)) {
         this.mc.displayGuiScreen(new GuiEnchantment(this.inventory, this.worldObj, var1));
      } else if ("minecraft:anvil".equals(var2)) {
         this.mc.displayGuiScreen(new GuiRepair(this.inventory, this.worldObj));
      }
   }

   @Override
   public void displayVillagerTradeGui(IMerchant var1) {
      this.mc.displayGuiScreen(new GuiMerchant(this.inventory, var1, this.worldObj));
   }

   @Override
   public void onCriticalHit(Entity var1) {
      this.mc.effectRenderer.emitParticleAtEntity(var1, EnumParticleTypes.CRIT);
   }

   @Override
   public void onEnchantmentCritical(Entity var1) {
      this.mc.effectRenderer.emitParticleAtEntity(var1, EnumParticleTypes.CRIT_MAGIC);
   }

   @Override
   public boolean isSneaking() {
      boolean var1 = this.movementInput != null && this.movementInput.sneak;
      return var1 && !this.sleeping;
   }

   @Override
   public void updateEntityActionState() {
      super.updateEntityActionState();
      if (this.isCurrentViewEntity()) {
         this.moveStrafing = this.movementInput.moveStrafe;
         this.moveForward = this.movementInput.moveForward;
         this.isJumping = this.movementInput.jump;
         this.prevRenderArmYaw = this.renderArmYaw;
         this.prevRenderArmPitch = this.renderArmPitch;
         this.renderArmPitch = (float)(this.renderArmPitch + (this.rotationPitch - this.renderArmPitch) * 0.5);
         this.renderArmYaw = (float)(this.renderArmYaw + (this.rotationYaw - this.renderArmYaw) * 0.5);
      }
   }

   protected boolean isCurrentViewEntity() {
      return this.mc.getRenderViewEntity() == this;
   }

   @Override
   public void onLivingUpdate() {
      if (this.sprintingTicksLeft > 0) {
         this.sprintingTicksLeft--;
         if (this.sprintingTicksLeft == 0) {
            this.setSprinting(false);
         }
      }

      if (this.sprintToggleTimer > 0) {
         this.sprintToggleTimer--;
      }

      this.prevTimeInPortal = this.timeInPortal;
      if (this.inPortal) {
         if (this.mc.currentScreen != null && !this.mc.currentScreen.doesGuiPauseGame()) {
            this.mc.displayGuiScreen(null);
         }

         if (this.timeInPortal == 0.0F) {
            this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("portal.trigger"), this.rand.nextFloat() * 0.4F + 0.8F));
         }

         this.timeInPortal += 0.0125F;
         if (this.timeInPortal >= 1.0F) {
            this.timeInPortal = 1.0F;
         }

         this.inPortal = false;
      } else if (this.isPotionActive(Potion.confusion) && this.getActivePotionEffect(Potion.confusion).getDuration() > 60) {
         this.timeInPortal += 0.006666667F;
         if (this.timeInPortal > 1.0F) {
            this.timeInPortal = 1.0F;
         }
      } else {
         if (this.timeInPortal > 0.0F) {
            this.timeInPortal -= 0.05F;
         }

         if (this.timeInPortal < 0.0F) {
            this.timeInPortal = 0.0F;
         }
      }

      if (this.timeUntilPortal > 0) {
         this.timeUntilPortal--;
      }

      boolean var1 = this.movementInput.jump;
      boolean var2 = this.movementInput.sneak;
      boolean var4 = this.movementInput.moveForward >= 0.8F;
      this.movementInput.updatePlayerMoveState();
      C359.INSTANCE.getEventProtocol().handleEvent(new C464());
      if (this.isUsingItem() && !this.isRiding()) {
         C51 var5 = new C51();
         C359.INSTANCE.getEventProtocol().handleEvent(var5);
         if (!var5.isCancelled()) {
            this.movementInput.moveStrafe *= 0.2F;
            this.movementInput.moveForward *= 0.2F;
            this.sprintToggleTimer = 0;
         }
      }

      this.pushOutOfBlocks(this.posX - this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + this.width * 0.35);
      this.pushOutOfBlocks(this.posX - this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - this.width * 0.35);
      this.pushOutOfBlocks(this.posX + this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - this.width * 0.35);
      this.pushOutOfBlocks(this.posX + this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + this.width * 0.35);
      boolean var7 = this.getFoodStats().getFoodLevel() > 6.0F || this.capabilities.allowFlying;
      if (this.onGround
         && !var2
         && !var4
         && this.movementInput.moveForward >= 0.8F
         && !this.isSprinting()
         && var7
         && !this.isUsingItem()
         && !this.isPotionActive(Potion.blindness)) {
         if (this.sprintToggleTimer <= 0 && !this.mc.gameSettings.keyBindSprint.isKeyDown()) {
            this.sprintToggleTimer = 7;
         } else {
            this.setSprinting(true);
         }
      }

      if (!this.isSprinting()
         && this.movementInput.moveForward >= 0.8F
         && var7
         && !this.isUsingItem()
         && !this.isPotionActive(Potion.blindness)
         && this.mc.gameSettings.keyBindSprint.isKeyDown()) {
         this.setSprinting(true);
      }

      if (this.isSprinting() && (this.movementInput.moveForward < 0.8F || this.isCollidedHorizontally || !var7)) {
         this.setSprinting(false);
      }

      C11 var6 = new C11();
      C359.INSTANCE.getEventProtocol().handleEvent(var6);
      if (this.capabilities.allowFlying) {
         if (this.mc.playerController.isSpectatorMode()) {
            if (!this.capabilities.isFlying) {
               this.capabilities.isFlying = true;
               this.sendPlayerAbilities();
            }
         } else if (!var1 && this.movementInput.jump) {
            if (this.flyToggleTimer == 0) {
               this.flyToggleTimer = 7;
            } else {
               this.capabilities.isFlying = !this.capabilities.isFlying;
               this.sendPlayerAbilities();
               this.flyToggleTimer = 0;
            }
         }
      }

      if (this.capabilities.isFlying && this.isCurrentViewEntity()) {
         if (this.movementInput.sneak) {
            this.motionY = this.motionY - this.capabilities.getFlySpeed() * 3.0F;
         }

         if (this.movementInput.jump) {
            this.motionY = this.motionY + this.capabilities.getFlySpeed() * 3.0F;
         }
      }

      if (this.isRidingHorse()) {
         if (this.horseJumpPowerCounter < 0) {
            this.horseJumpPowerCounter++;
            if (this.horseJumpPowerCounter == 0) {
               this.horseJumpPower = 0.0F;
            }
         }

         if (var1 && !this.movementInput.jump) {
            this.horseJumpPowerCounter = -10;
            this.sendHorseJump();
         } else if (!var1 && this.movementInput.jump) {
            this.horseJumpPowerCounter = 0;
            this.horseJumpPower = 0.0F;
         } else if (var1) {
            this.horseJumpPowerCounter++;
            if (this.horseJumpPowerCounter < 10) {
               this.horseJumpPower = this.horseJumpPowerCounter * 0.1F;
            } else {
               this.horseJumpPower = 0.8F + 2.0F / (this.horseJumpPowerCounter - 9) * 0.1F;
            }
         }
      } else {
         this.horseJumpPower = 0.0F;
      }

      super.onLivingUpdate();
      if (this.onGround && this.capabilities.isFlying && !this.mc.playerController.isSpectatorMode()) {
         this.capabilities.isFlying = false;
         this.sendPlayerAbilities();
      }
   }

   @Override
   public void moveEntity(double var1, double var3, double var5) {
      C194 var7 = new C194(var1, var3, var5);
      C359.INSTANCE.getEventProtocol().handleEvent(var7);
      if (!var7.isCancelled()) {
         var1 = var7.getX();
         var3 = var7.getY();
         var5 = var7.getZ();
         super.moveEntity(var1, var3, var5);
      }
   }

   @Override
   public void jump() {
      C472 var1 = new C472();
      C359.INSTANCE.getEventProtocol().handleEvent(var1);
      if (!var1.isCancelled()) {
         super.jump();
      }
   }

   public void silentJump() {
      super.jump();
   }
}
