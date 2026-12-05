package net.ccbluex.liquidbounce.api.minecraft.client.entity;

import java.util.Collection;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IEntityLivingBase extends IEntity {
    public float getMaxHealth();

    public float getPrevRotationYawHead();

    public void setPrevRotationYawHead(float floatValue);

    public float getRenderYawOffset();

    public void setRenderYawOffset(float floatValue);

    @NotNull
    public Collection<IPotionEffect> getActivePotionEffects();

    public boolean isSwingInProgress();

    public float getCameraPitch();

    public void setCameraPitch(float floatValue);

    @Nullable
    public ITeam getTeam();

    @NotNull
    public IEnumCreatureAttribute getCreatureAttribute();

    public int getHurtTime();

    public boolean isOnLadder();

    public float getJumpMovementFactor();

    public void setJumpMovementFactor(float floatValue);

    public float getMoveStrafing();

    public float getMoveForward();

    public float getHealth();

    public void setHealth(float floatValue);

    public float getRotationYawHead();

    public void setRotationYawHead(float floatValue);

    public boolean canEntityBeSeen(@NotNull IEntity entity);

    public boolean isPotionActive(@NotNull IPotion potion);

    public void swingItem();

    @Nullable
    public IPotionEffect getActivePotionEffect(@NotNull IPotion potion);

    public void removePotionEffectClient(int intValue);

    public void addPotionEffect(@NotNull IPotionEffect potionEffect);

    @Nullable
    public IItemStack getEquipmentInSlot(int intValue);
}
