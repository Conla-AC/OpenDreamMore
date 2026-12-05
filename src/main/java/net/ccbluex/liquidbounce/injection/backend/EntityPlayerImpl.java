package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IPlayerCapabilities;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.ccbluex.liquidbounce.api.minecraft.util.IFoodStats;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.EnumHand;
import net.minecraft.util.FoodStats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EntityPlayerImpl<T extends EntityPlayer> extends EntityLivingBaseImpl<T>
        implements IEntityPlayer {
    @Override
    @NotNull
    public GameProfile getGameProfile() {
        GameProfile gameProfile = ((EntityPlayer) this.getWrapped()).func_146103_bH();
        Intrinsics.checkExpressionValueIsNotNull(gameProfile, "");
        return gameProfile;
    }

    @Override
    @Nullable
    public IEntity getFishEntity() {
        IEntity iEntity;
        EntityFishHook entityFishHook = ((EntityPlayer) this.getWrapped()).field_71104_cf;
        if (entityFishHook != null) {
            Entity $this$wrap$iv = entityFishHook;

            iEntity = new EntityImpl<Entity>($this$wrap$iv);
        } else {
            iEntity = null;
        }
        return iEntity;
    }

    @Override
    @NotNull
    public IFoodStats getFoodStats() {
        FoodStats foodStats = ((EntityPlayer) this.getWrapped()).func_71024_bL();
        Intrinsics.checkExpressionValueIsNotNull(foodStats, "");

        return new FoodStatsImpl(foodStats);
    }

    @Override
    public double getPrevChasingPosY() {
        return ((EntityPlayer) this.getWrapped()).field_71096_bN;
    }

    @Override
    public int getSleepTimer() {
        return ((EntityPlayer) this.getWrapped()).field_71076_b;
    }

    @Override
    public void setSleepTimer(int value2) {
        ((EntityPlayer) this.getWrapped()).field_71076_b = value2;
    }

    @Override
    public boolean getSleeping() {
        return ((EntityPlayer) this.getWrapped()).field_71083_bS;
    }

    @Override
    public void setSleeping(boolean value2) {
        ((EntityPlayer) this.getWrapped()).field_71083_bS = value2;
    }

    @Override
    public boolean isPlayerSleeping() {
        return ((EntityPlayer) this.getWrapped()).func_70608_bn();
    }

    @Override
    public float getSpeedInAir() {
        return ((EntityPlayer) this.getWrapped()).field_71102_ce;
    }

    @Override
    public void setSpeedInAir(float value2) {
        ((EntityPlayer) this.getWrapped()).field_71102_ce = value2;
    }

    @Override
    public float getCameraYaw() {
        return ((EntityPlayer) this.getWrapped()).field_71109_bG;
    }

    @Override
    public void setCameraYaw(float value2) {
        ((EntityPlayer) this.getWrapped()).field_71109_bG = value2;
    }

    @Override
    public boolean isBlocking() {
        if (LiquidBounce.INSTANCE.getModuleManager().requireModule(KillAura.class).getState()) {
            Module killAuraModule = LiquidBounce.INSTANCE.getModuleManager().requireModule(KillAura.class);
            if (killAuraModule == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }
            if (!((KillAura) killAuraModule).getAutoBlockValue().equals("Off", true)) {
                Module killAuraModule2 = LiquidBounce.INSTANCE.getModuleManager().requireModule(KillAura.class);
                if (killAuraModule2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
                }
                if (((KillAura) killAuraModule2).getTarget() != null) return true;
            }
        }
        if (LiquidBounce.INSTANCE.getModuleManager().requireModule(KillAura2.class).getState()) {
            Module killAura2Module = LiquidBounce.INSTANCE.getModuleManager().requireModule(KillAura2.class);
            if (killAura2Module == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2");
            }
            if (!((KillAura2) killAura2Module).getAutoBlockValue().equals("Off", true)) {
                Module killAura2Module2 = LiquidBounce.INSTANCE.getModuleManager().requireModule(KillAura2.class);
                if (killAura2Module2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2");
                }
                if (((KillAura2) killAura2Module2).getTarget() != null) return true;
            }
        }
        ItemStack itemStack = ((EntityPlayer) this.getWrapped()).func_184586_b(EnumHand.MAIN_HAND);
        Intrinsics.checkExpressionValueIsNotNull(itemStack, "");
        if (!(itemStack.func_77973_b() instanceof ItemSword)) return false;
        KeyBinding keyBinding = Minecraft.func_71410_x().field_71474_y.field_74313_G;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");
        return keyBinding.func_151468_f();
    }

    @Override
    public int getItemInUseCount() {
        return ((EntityPlayer) this.getWrapped()).func_184605_cv();
    }

    @Override
    public void setItemInUseCount(int value2) {
        ((EntityPlayer) this.getWrapped()).field_184628_bn = value2;
    }

    @Override
    @Nullable
    public IItemStack getItemInUse() {
        IItemStack iItemStack;
        ItemStack itemStack = ((EntityPlayer) this.getWrapped()).func_184607_cu();
        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    @Override
    @NotNull
    public IPlayerCapabilities getCapabilities() {
        PlayerCapabilities playerCapabilities = ((EntityPlayer) this.getWrapped()).field_71075_bZ;
        Intrinsics.checkExpressionValueIsNotNull(playerCapabilities, "");

        return new PlayerCapabilitiesImpl(playerCapabilities);
    }

    @Override
    @Nullable
    public IItemStack getHeldItem() {
        IItemStack iItemStack;
        ItemStack itemStack = ((EntityPlayer) this.getWrapped()).func_184614_ca();
        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    @Override
    public boolean isUsingItem() {
        return ((EntityPlayer) this.getWrapped()).func_184587_cr();
    }

    @Override
    @NotNull
    public IContainer getInventoryContainer() {
        Container container = ((EntityPlayer) this.getWrapped()).field_71069_bz;
        Intrinsics.checkExpressionValueIsNotNull(container, "");

        return new ContainerImpl(container);
    }

    @Override
    @NotNull
    public IInventoryPlayer getInventory() {
        InventoryPlayer inventoryPlayer = ((EntityPlayer) this.getWrapped()).field_71071_by;
        Intrinsics.checkExpressionValueIsNotNull(inventoryPlayer, "");

        return new InventoryPlayerImpl(inventoryPlayer);
    }

    @Override
    @Nullable
    public IContainer getOpenContainer() {
        IContainer iContainer;
        Container container = ((EntityPlayer) this.getWrapped()).field_71070_bA;
        if (container != null) {
            iContainer = new ContainerImpl(container);
        } else {
            iContainer = null;
        }
        return iContainer;
    }

    @Override
    public int getItemInUseDuration() {
        return ((EntityPlayer) this.getWrapped()).func_184612_cw();
    }

    @Override
    @NotNull
    public String getDisplayNameString() {
        String displayNameString = ((EntityPlayer) this.getWrapped()).getDisplayNameString();
        Intrinsics.checkExpressionValueIsNotNull(displayNameString, "");
        return displayNameString;
    }

    public boolean getSpectator() {
        return ((EntityPlayer) this.getWrapped()).func_175149_v();
    }

    @Override
    public boolean isSpectator() {
        return this.getSpectator();
    }

    @Override
    public void stopUsingItem() {
        ((EntityPlayer) this.getWrapped()).func_184597_cx();
    }

    @Override
    public void onCriticalHit(@NotNull IEntity entity) {
        Intrinsics.checkParameterIsNotNull(entity, "");
        EntityPlayer player = this.getWrapped();

        player.func_71009_b(((EntityImpl) entity).getWrapped());
    }

    @Override
    public void onEnchantmentCritical(@NotNull IEntityLivingBase entity) {
        Intrinsics.checkParameterIsNotNull(entity, "");
        EntityPlayer player = this.getWrapped();

        player.func_71047_c((EntityLivingBase) ((EntityLivingBaseImpl) entity).getWrapped());
    }

    @Override
    public void attackTargetEntityWithCurrentItem(@NotNull IEntity entity) {
        Intrinsics.checkParameterIsNotNull(entity, "");
        EntityPlayer player = this.getWrapped();

        player.func_71059_n(((EntityImpl) entity).getWrapped());
    }

    @Override
    public void fall(float distance, float damageMultiplier) {
        ((EntityPlayer) this.getWrapped()).func_180430_e(distance, damageMultiplier);
    }

    @Override
    public void triggerAchievement(@NotNull IStatBase stat) {
        Intrinsics.checkParameterIsNotNull(stat, "");
        EntityPlayer player = this.getWrapped();

        player.func_71029_a(((StatBaseImpl) stat).getWrapped());
    }

    @Override
    public void jump() {
        ((EntityPlayer) this.getWrapped()).func_70664_aZ();
    }

    @Override
    public float getCooledAttackStrength(float adjustTicks) {
        return ((EntityPlayer) this.getWrapped()).func_184825_o(adjustTicks);
    }

    @Override
    public void resetCooldown() {
        ((EntityPlayer) this.getWrapped()).func_184821_cY();
    }

    public EntityPlayerImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
