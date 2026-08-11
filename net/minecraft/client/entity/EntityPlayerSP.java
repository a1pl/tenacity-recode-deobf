package net.minecraft.client.entity;

import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.event.impl.player.SprintEvent;
import dev.tenacity.utils.client.addons.mobends.util.SmoothVector3f;
import dev.tenacity.event.impl.player.JumpEvent;
import dev.tenacity.utils.player.FakeRotationUtil;
import dev.tenacity.event.impl.player.PlayerSendMessageEvent;
import dev.tenacity.utils.client.addons.rise.RotationUtils;
import dev.tenacity.Client;
import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.utils.client.addons.mobends.util.SmoothVector3f;
import dev.tenacity.event.impl.player.MoveInputEvent;
import dev.tenacity.commands.impl.LoadCommand;
import dev.tenacity.event.impl.player.SyncCurrentItemEvent;
import dev.tenacity.event.impl.player.SlowDownEvent;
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
    private Location currentMotionEvent = null;

    public EntityPlayerSP(Minecraft par0, World par1, NetHandlerPlayClient par2, StatFileWriter par3) {
        super(par1, par2.getGameProfile());
        this.sendQueue = par2;
        this.statWriter = par3;
        this.mc = par0;
        this.dimension = 0;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        return false;
    }

    @Override
    public void heal(float par0) {
    }

    @Override
    public void mountEntity(Entity par0) {
        super.mountEntity(par0);
        if (par0 instanceof EntityMinecart) {
            this.mc.getSoundHandler().playSound(new MovingSoundMinecartRiding(this, (EntityMinecart)par0));
        }
    }

    public float getRealYaw() {
        return Float.isNaN(this.pendingRestoreYaw) ? this.rotationYaw : this.pendingRestoreYaw;
    }

    @Override
    public void onUpdate() {
        float var1 = this.rotationPitch;
        Client.INSTANCE.getEventProtocol().handleEvent(new UpdateEvent());
        if (this.worldObj.isBlockLoaded(new BlockPos(this.posX, 0.0, this.posZ))) {
            if (this.isCurrentViewEntity()) {
                float var2 = this.rotationYaw;
                RotationUtils.beginTick(var2, var1);
                if (this.onGround) {
                    this.onGroundTicks++;
                    this.offGroundTicks = 0;
                } else {
                    this.offGroundTicks++;
                    this.onGroundTicks = 0;
                }

                this.currentMotionEvent = new Location(
                    this.posX,
                    this.getEntityBoundingBox().minY,
                    this.posZ,
                    this.lastReportedYaw,
                    this.lastReportedPitch,
                    this.onGround
                );
                Client.INSTANCE.getEventProtocol().handleEvent(this.currentMotionEvent);
                RotationUtils.Result var3 = RotationUtils.resolve();
                FakeRotationUtil.applyState(
                    var3 != null && !this.isRiding(),
                    var3 == null ? var2 : var3.getRotation().getYaw(),
                    var3 == null ? var1 : var3.getRotation().getPitch(),
                    var3 == null ? var2 : var3.getMovementYaw(),
                    var3 == null ? -1 : var3.getPriority()
                );
                if (var3 != null) {
                    boolean var4 = var3.getApplyMode() == RotationUtils.ApplyMode.SILENT;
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
                this.sendQueue
                    .addToSendQueue(
                        new C03PacketPlayer.C05PacketPlayerLook(this.rotationYaw, this.rotationPitch, this.onGround)
                    );
                this.sendQueue
                    .addToSendQueue(
                        new C0CPacketInput(
                            this.moveStrafing, this.moveForward, this.movementInput.jump, this.movementInput.sneak
                        )
                    );
            } else {
                this.onUpdateWalkingPlayer();
            }

            if (!Float.isNaN(this.pendingRestoreYaw) && !Float.isNaN(this.pendingRestorePitch)) {
                this.lastReportedYaw = this.rotationYaw;
                this.lastReportedPitch = this.rotationPitch;
                this.rotationYaw = this.rotationYaw
                    + MathHelper.wrapAngleTo180_float(this.pendingRestoreYaw - this.rotationYaw);
                this.rotationPitch = this.rotationPitch
                    + MathHelper.wrapAngleTo180_float(this.pendingRestorePitch - this.rotationPitch);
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
                Client.INSTANCE.getEventProtocol().handleEvent(this.currentMotionEvent);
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
                this.sendQueue
                    .addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SPRINTING));
            } else {
                this.sendQueue
                    .addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SPRINTING));
            }

            this.serverSprintState = var1;
        }

        boolean var2 = this.isSneaking();
        if (var2 != this.serverSneakState) {
            if (var2) {
                this.sendQueue
                    .addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SNEAKING));
            } else {
                this.sendQueue
                    .addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SNEAKING));
            }

            this.serverSneakState = var2;
        }

        if (this.isCurrentViewEntity()) {
            SmoothVector3f var3 = new SmoothVector3f(this.posX, this.getEntityBoundingBox().minY, this.posZ, this.onGround);
            Client.INSTANCE.getEventProtocol().handleEvent(var3);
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
                boolean var23 = var13 * var13 + var15 * var15 + var17 * var17 > 9.0E-4
                    || this.positionUpdateTicks >= 20;
                boolean var24 = var19 != 0.0 || var21 != 0.0;
                if (this.ridingEntity == null) {
                    if (var23 && var24) {
                        this.sendQueue
                            .addToSendQueue(
                                new C03PacketPlayer.C06PacketPlayerPosLook(var4, var6, var8, var11, var12, var10)
                            );
                    } else if (var23) {
                        this.sendQueue
                            .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(var4, var6, var8, var10));
                    } else if (var24) {
                        this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(var11, var12, var10));
                    } else {
                        this.sendQueue.addToSendQueue(new C03PacketPlayer(var10));
                    }
                } else {
                    this.sendQueue
                        .addToSendQueue(
                            new C03PacketPlayer.C06PacketPlayerPosLook(
                                this.motionX, -999.0, this.motionZ, var11, var12, var10
                            )
                        );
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
            Client.INSTANCE.getEventProtocol().handleEvent(var3);
        }
    }

    @Override
    public EntityItem dropOneItem(boolean par0) {
        C07PacketPlayerDigging.Action var2 = par0
            ? C07PacketPlayerDigging.Action.DROP_ALL_ITEMS
            : C07PacketPlayerDigging.Action.DROP_ITEM;
        this.sendQueue.addToSendQueue(new C07PacketPlayerDigging(var2, BlockPos.ORIGIN, EnumFacing.DOWN));
        return null;
    }

    @Override
    protected void joinEntityItemWithWorld(EntityItem par0) {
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

    public void sendChatMessage(String par0) {
        if (!Client.INSTANCE.getCommandHandler().execute(par0) && !par0.startsWith(LoadCommand.CHAT_PREFIX)) {
            PlayerSendMessageEvent var2 = new PlayerSendMessageEvent(par0);
            Client.INSTANCE.getEventProtocol().handleEvent(var2);
            if (!var2.isCancelled()) {
                this.sendQueue.addToSendQueue(new C01PacketChatMessage(par0));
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
    protected void damageEntity(DamageSource par0, float par1) {
        if (!this.isEntityInvulnerable(par0)) {
            this.setHealth(this.getHealth() - par1);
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

    public void setPlayerSPHealth(float par0) {
        if (this.hasValidHealth) {
            float var2 = this.getHealth() - par0;
            if (var2 <= 0.0F) {
                this.setHealth(par0);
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
            this.setHealth(par0);
            this.hasValidHealth = true;
        }
    }

    @Override
    public void addStat(StatBase par0, int par1) {
        if (par0 != null && par0.isIndependent) {
            super.addStat(par0, par1);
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
        this.sendQueue
            .addToSendQueue(
                new C0BPacketEntityAction(
                    this, C0BPacketEntityAction.Action.RIDING_JUMP, (int)(this.getHorseJumpPower() * 100.0F)
                )
            );
    }

    public void sendHorseInventory() {
        this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.OPEN_INVENTORY));
    }

    public void setClientBrand(String par0) {
        this.clientBrand = par0;
    }

    public String getClientBrand() {
        return this.clientBrand;
    }

    public StatFileWriter getStatFileWriter() {
        return this.statWriter;
    }

    @Override
    public void addChatComponentMessage(IChatComponent par0) {
        this.mc.ingameGUI.getChatGUI().printChatMessage(par0);
    }

    @Override
    protected boolean pushOutOfBlocks(double par0, double par1, double par2) {
        JumpEvent var7 = new JumpEvent();
        Client.INSTANCE.getEventProtocol().handleEvent(var7);
        if (!this.noClip || !var7.isCancelled()) {
            BlockPos var8 = new BlockPos(par0, par2, par2);
            double var9 = par0 - var8.getX();
            double var11 = par2 - var8.getZ();
            if (!this.isOpenBlockSpace(var8)) {
                byte var13 = -1;
                double var14 = 9999.0;
                if (this.isOpenBlockSpace(var8.west()) && var9 < var14) {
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

                float var16 = 0.1F;
                if (var13 == 0) {
                    this.motionX = -var16;
                }

                if (var13 == 1) {
                    this.motionX = var16;
                }

                if (var13 == 4) {
                    this.motionZ = -var16;
                }

                if (var13 == 5) {
                    this.motionZ = var16;
                }
            }
        }

        return false;
    }

    private boolean isOpenBlockSpace(BlockPos par0) {
        return !this.worldObj.getBlockState(par0).getBlock().isNormalCube()
            && !this.worldObj.getBlockState(par0.up()).getBlock().isNormalCube();
    }

    @Override
    public void setSprinting(boolean par0) {
        super.setSprinting(par0);
        this.sprintingTicksLeft = par0 ? 600 : 0;
    }

    public void setXPStats(float par0, int par1, int par2) {
        this.experience = par0;
        this.experienceTotal = par1;
        this.experienceLevel = par2;
    }

    @Override
    public void addChatMessage(IChatComponent par0) {
        this.mc.ingameGUI.getChatGUI().printChatMessage(par0);
    }

    @Override
    public boolean canCommandSenderUseCommand(int par0, String par1) {
        return par0 <= 0;
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5);
    }

    @Override
    public void playSound(String par0, float par1, float par2) {
        this.worldObj.playSound(this.posX, this.posY, this.posZ, par0, par1, par2, false);
    }

    @Override
    public boolean isServerWorld() {
        return true;
    }

    public boolean isRidingHorse() {
        return this.ridingEntity != null
            && this.ridingEntity instanceof EntityHorse
            && ((EntityHorse)this.ridingEntity).isHorseSaddled();
    }

    public float getHorseJumpPower() {
        return this.horseJumpPower;
    }

    @Override
    public void openEditSign(TileEntitySign par0) {
        this.mc.displayGuiScreen(new GuiEditSign(par0));
    }

    @Override
    public void openEditCommandBlock(CommandBlockLogic par0) {
        this.mc.displayGuiScreen(new GuiCommandBlock(par0));
    }

    @Override
    public void displayGUIBook(ItemStack par0) {
        Item var2 = par0.getItem();
        if (var2 == Items.writable_book) {
            this.mc.displayGuiScreen(new GuiScreenBook(this, par0, true));
        }
    }

    @Override
    public void displayGUIChest(IInventory par0) {
        String var2 = par0 instanceof IInteractionObject
            ? ((IInteractionObject)par0).getGuiID()
            : "minecraft:container";
        if ("minecraft:chest".equals(var2)) {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, par0));
        } else if ("minecraft:hopper".equals(var2)) {
            this.mc.displayGuiScreen(new GuiHopper(this.inventory, par0));
        } else if ("minecraft:furnace".equals(var2)) {
            this.mc.displayGuiScreen(new GuiFurnace(this.inventory, par0));
        } else if ("minecraft:brewing_stand".equals(var2)) {
            this.mc.displayGuiScreen(new GuiBrewingStand(this.inventory, par0));
        } else if ("minecraft:beacon".equals(var2)) {
            this.mc.displayGuiScreen(new GuiBeacon(this.inventory, par0));
        } else if (!"minecraft:dispenser".equals(var2) && !"minecraft:dropper".equals(var2)) {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, par0));
        } else {
            this.mc.displayGuiScreen(new GuiDispenser(this.inventory, par0));
        }
    }

    @Override
    public void displayGUIHorse(EntityHorse par0, IInventory par1) {
        this.mc.displayGuiScreen(new GuiScreenHorseInventory(this.inventory, par1, par0));
    }

    @Override
    public void displayGui(IInteractionObject par0) {
        String var2 = par0.getGuiID();
        if ("minecraft:crafting_table".equals(var2)) {
            this.mc.displayGuiScreen(new GuiCrafting(this.inventory, this.worldObj));
        } else if ("minecraft:enchanting_table".equals(var2)) {
            this.mc.displayGuiScreen(new GuiEnchantment(this.inventory, this.worldObj, par0));
        } else if ("minecraft:anvil".equals(var2)) {
            this.mc.displayGuiScreen(new GuiRepair(this.inventory, this.worldObj));
        }
    }

    @Override
    public void displayVillagerTradeGui(IMerchant par0) {
        this.mc.displayGuiScreen(new GuiMerchant(this.inventory, par0, this.worldObj));
    }

    @Override
    public void onCriticalHit(Entity par0) {
        this.mc.effectRenderer.emitParticleAtEntity(par0, EnumParticleTypes.CRIT);
    }

    @Override
    public void onEnchantmentCritical(Entity par0) {
        this.mc.effectRenderer.emitParticleAtEntity(par0, EnumParticleTypes.CRIT_MAGIC);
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
                this.mc
                    .getSoundHandler()
                    .playSound(
                        PositionedSoundRecord.create(
                            new ResourceLocation("portal.trigger"), this.rand.nextFloat() * 0.4F + 0.8F
                        )
                    );
            }

            this.timeInPortal += 0.0125F;
            if (this.timeInPortal >= 1.0F) {
                this.timeInPortal = 1.0F;
            }

            this.inPortal = false;
        } else if (this.isPotionActive(Potion.confusion)
            && this.getActivePotionEffect(Potion.confusion).getDuration() > 60) {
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
        float var3 = 0.8F;
        boolean var4 = this.movementInput.moveForward >= var3;
        this.movementInput.updatePlayerMoveState();
        Client.INSTANCE.getEventProtocol().handleEvent(new MoveInputEvent());
        if (this.isUsingItem() && !this.isRiding()) {
            SlowDownEvent var5 = new SlowDownEvent();
            Client.INSTANCE.getEventProtocol().handleEvent(var5);
            if (!var5.isCancelled()) {
                this.movementInput.moveStrafe *= 0.2F;
                this.movementInput.moveForward *= 0.2F;
                this.sprintToggleTimer = 0;
            }
        }

        this.pushOutOfBlocks(
            this.posX - this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + this.width * 0.35
        );
        this.pushOutOfBlocks(
            this.posX - this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - this.width * 0.35
        );
        this.pushOutOfBlocks(
            this.posX + this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - this.width * 0.35
        );
        this.pushOutOfBlocks(
            this.posX + this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + this.width * 0.35
        );
        boolean var7 = this.getFoodStats().getFoodLevel() > 6.0F || this.capabilities.allowFlying;
        if (this.onGround
            && !var2
            && !var4
            && this.movementInput.moveForward >= var3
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
            && this.movementInput.moveForward >= var3
            && var7
            && !this.isUsingItem()
            && !this.isPotionActive(Potion.blindness)
            && this.mc.gameSettings.keyBindSprint.isKeyDown()) {
            this.setSprinting(true);
        }

        if (this.isSprinting() && (this.movementInput.moveForward < var3 || this.isCollidedHorizontally || !var7)) {
            this.setSprinting(false);
        }

        SprintEvent var6 = new SprintEvent();
        Client.INSTANCE.getEventProtocol().handleEvent(var6);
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
    public void moveEntity(double par0, double par1, double par2) {
        SmoothVector3f var7 = new SmoothVector3f(par0, par2, par2);
        Client.INSTANCE.getEventProtocol().handleEvent(var7);
        if (!var7.isCancelled()) {
            par0 = var7.getX();
            par2 = var7.getY();
            par2 = var7.getZ();
            super.moveEntity(par0, par2, par2);
        }
    }

    @Override
    public void jump() {
        SyncCurrentItemEvent var1 = new SyncCurrentItemEvent();
        Client.INSTANCE.getEventProtocol().handleEvent(var1);
        if (!var1.isCancelled()) {
            super.jump();
        }
    }

    public void silentJump() {
        super.jump();
    }
}
