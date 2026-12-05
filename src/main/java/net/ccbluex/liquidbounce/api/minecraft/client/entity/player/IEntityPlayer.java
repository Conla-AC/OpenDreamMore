package net.ccbluex.liquidbounce.api.minecraft.client.entity.player;

import com.mojang.authlib.GameProfile;
import kotlin.jvm.JvmName;
import net.ccbluex.liquidbounce.api.MinecraftVersion;
import net.ccbluex.liquidbounce.api.SupportsMinecraftVersions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IPlayerCapabilities;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.ccbluex.liquidbounce.api.minecraft.util.IFoodStats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IEntityPlayer extends IEntityLivingBase {
    @NotNull
    public GameProfile getGameProfile();

    @Nullable
    public IEntity getFishEntity();

    @NotNull
    public IFoodStats getFoodStats();

    public double getPrevChasingPosY();

    public int getSleepTimer();

    public void setSleepTimer(int intValue);

    public boolean getSleeping();

    public void setSleeping(boolean flag);

    public boolean isPlayerSleeping();

    public float getSpeedInAir();

    public void setSpeedInAir(float floatValue);

    public float getCameraYaw();

    public void setCameraYaw(float floatValue);

    @JvmName(name = "isBlocking")
    public boolean isBlocking();

    public int getItemInUseCount();

    public void setItemInUseCount(int intValue);

    @Nullable
    public IItemStack getItemInUse();

    @NotNull
    public IPlayerCapabilities getCapabilities();

    @Nullable
    public IItemStack getHeldItem();

    public boolean isUsingItem();

    @NotNull
    public IContainer getInventoryContainer();

    @NotNull
    public IInventoryPlayer getInventory();

    @Nullable
    public IContainer getOpenContainer();

    public int getItemInUseDuration();

    @NotNull
    public String getDisplayNameString();

    @JvmName(name = "isSpectator")
    public boolean isSpectator();

    public void stopUsingItem();

    public void onCriticalHit(@NotNull IEntity entity);

    public void onEnchantmentCritical(@NotNull IEntityLivingBase entityLivingBase);

    public void attackTargetEntityWithCurrentItem(@NotNull IEntity entity);

    public void fall(float floatValue, float floatValue2);

    public void triggerAchievement(@NotNull IStatBase statBase);

    public void jump();

    @SupportsMinecraftVersions(value = {MinecraftVersion.MC_1_12})
    public float getCooledAttackStrength(float floatValue);

    public void resetCooldown();
}
