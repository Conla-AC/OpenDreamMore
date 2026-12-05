package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.EnumHand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EntityLivingBaseImpl<T extends EntityLivingBase> extends EntityImpl<T>
        implements IEntityLivingBase {
    @Override
    public float getMaxHealth() {
        return ((EntityLivingBase) this.getWrapped()).func_110138_aP();
    }

    @Override
    public float getPrevRotationYawHead() {
        return ((EntityLivingBase) this.getWrapped()).field_70758_at;
    }

    @Override
    public void setPrevRotationYawHead(float value2) {
        ((EntityLivingBase) this.getWrapped()).field_70758_at = value2;
    }

    @Override
    public float getRenderYawOffset() {
        return ((EntityLivingBase) this.getWrapped()).field_70761_aq;
    }

    @Override
    public void setRenderYawOffset(float value2) {
        ((EntityLivingBase) this.getWrapped()).field_70761_aq = value2;
    }

    @Override
    @NotNull
    public Collection<IPotionEffect> getActivePotionEffects() {
        Collection<PotionEffect> collection = ((EntityLivingBase) this.getWrapped()).func_70651_bq();
        Intrinsics.checkExpressionValueIsNotNull(collection, "");
        return new WrappedCollection(collection, EntityLivingBaseImpl$activePotionEffects$1.INSTANCE, EntityLivingBaseImpl$activePotionEffects$2.INSTANCE);
    }

    @Override
    public boolean isSwingInProgress() {
        return ((EntityLivingBase) this.getWrapped()).field_82175_bq;
    }

    @Override
    public float getCameraPitch() {
        return ((EntityLivingBase) this.getWrapped()).field_70726_aT;
    }

    @Override
    public void setCameraPitch(float value2) {
        ((EntityLivingBase) this.getWrapped()).field_70726_aT = value2;
    }

    @Override
    @Nullable
    public ITeam getTeam() {
        ITeam iTeam;
        Team team = ((EntityLivingBase) this.getWrapped()).func_96124_cp();
        if (team != null) {
            iTeam = new TeamImpl(team);
        } else {
            iTeam = null;
        }
        return iTeam;
    }

    @Override
    @NotNull
    public IEnumCreatureAttribute getCreatureAttribute() {
        EnumCreatureAttribute enumCreatureAttribute = ((EntityLivingBase) this.getWrapped()).func_70668_bt();
        Intrinsics.checkExpressionValueIsNotNull((Object) enumCreatureAttribute, "");

        return new EnumCreatureAttributeImpl(enumCreatureAttribute);
    }

    @Override
    public int getHurtTime() {
        return ((EntityLivingBase) this.getWrapped()).field_70737_aN;
    }

    @Override
    public boolean isOnLadder() {
        return ((EntityLivingBase) this.getWrapped()).func_70617_f_();
    }

    @Override
    public float getJumpMovementFactor() {
        return ((EntityLivingBase) this.getWrapped()).field_70747_aH;
    }

    @Override
    public void setJumpMovementFactor(float value2) {
        ((EntityLivingBase) this.getWrapped()).field_70747_aH = value2;
    }

    @Override
    public float getMoveStrafing() {
        return ((EntityLivingBase) this.getWrapped()).field_70702_br;
    }

    @Override
    public float getMoveForward() {
        return ((EntityLivingBase) this.getWrapped()).field_191988_bg;
    }

    @Override
    public float getHealth() {
        return ((EntityLivingBase) this.getWrapped()).func_110143_aJ();
    }

    @Override
    public void setHealth(float value2) {
        ((EntityLivingBase) this.getWrapped()).func_70606_j(value2);
    }

    @Override
    public float getRotationYawHead() {
        return ((EntityLivingBase) this.getWrapped()).field_70759_as;
    }

    @Override
    public void setRotationYawHead(float value2) {
        ((EntityLivingBase) this.getWrapped()).field_70759_as = value2;
    }

    @Override
    public boolean canEntityBeSeen(@NotNull IEntity it) {
        Intrinsics.checkParameterIsNotNull(it, "");
        EntityLivingBase entity = this.getWrapped();

        return entity.func_70685_l(((EntityImpl) it).getWrapped());
    }

    @Override
    public boolean isPotionActive(@NotNull IPotion potion) {
        Intrinsics.checkParameterIsNotNull(potion, "");
        EntityLivingBase entity = this.getWrapped();

        return entity.func_70644_a(((PotionImpl) potion).getWrapped());
    }

    @Override
    public void swingItem() {
        ((EntityLivingBase) this.getWrapped()).func_184609_a(EnumHand.MAIN_HAND);
    }

    @Nullable
    @Override
    public IPotionEffect getActivePotionEffect(@NotNull IPotion potion) {
        Intrinsics.checkParameterIsNotNull(potion, "");
        EntityLivingBase entity = this.getWrapped();

        PotionEffect potionEffect = entity.func_70660_b(((PotionImpl) potion).getWrapped());
        IPotionEffect potionEffect2;
        if (potionEffect != null) {
            potionEffect2 = new PotionEffectImpl(potionEffect);
        } else {
            potionEffect2 = null;
        }

        return potionEffect2;
    }

    @Override
    public void removePotionEffectClient(int id) {
        ((EntityLivingBase) this.getWrapped()).func_184596_c(Potion.func_188412_a(id));
    }

    @Override
    public void addPotionEffect(@NotNull IPotionEffect effect) {
        Intrinsics.checkParameterIsNotNull(effect, "");
        EntityLivingBase entity = this.getWrapped();

        entity.func_70690_d(((PotionEffectImpl) effect).getWrapped());
    }

    @Nullable
    @Override
    public IItemStack getEquipmentInSlot(int index) {
        EntityLivingBase entity = this.getWrapped();

        EntityEquipmentSlot entityEquipmentSlot;
        switch (index) {
            case 0:
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                break;
            case 1:
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                break;
            case 2:
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                break;
            case 3:
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                break;
            case 4:
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                break;
            case 5:
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                break;
            default:
                throw new IllegalArgumentException("Invalid armorType " + index);
        }

        ItemStack itemStack = entity.func_184582_a(entityEquipmentSlot);
        Intrinsics.checkExpressionValueIsNotNull(itemStack, "");

        return new ItemStackImpl(itemStack);
    }

    public EntityLivingBaseImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
