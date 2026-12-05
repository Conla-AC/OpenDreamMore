package net.ccbluex.liquidbounce.utils;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Rotation extends MinecraftInstance {
    private float the;
    private float be;

    public final void toPlayer(@NotNull IEntityPlayer iEntityPlayer) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "");

        float f = this.the;

        if (Float.isNaN(f)) {
            return;
        }

        f = this.be;

        if (Float.isNaN(f)) return;

        this.the(MinecraftInstance.mc.getGameSettings().getMouseSensitivity());

        iEntityPlayer.setRotationYaw(this.the);

        iEntityPlayer.setRotationPitch(this.be);
    }

    public final void the(float f) {
        float floatValue = f * 0.6F + 0.2F;
        float floatValue2 = floatValue * floatValue * floatValue * 1.2F;
        Rotation rotation2 = RotationUtils.be;

        float floatValue3 = this.the - rotation2.the;
        floatValue3 -= floatValue3 % floatValue2;

        this.the = rotation2.the + floatValue3;

        float floatValue4 = this.be - rotation2.be;
        floatValue4 -= floatValue4 % floatValue2;

        this.be = rotation2.be + floatValue4;
    }

    public final void applyStrafeToPlayer(@NotNull StrafeEvent strafeEvent) {
        float f;
        float floatValue;
        float floatValue2;
        float floatValue3;
        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(strafeEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        player = player2;
        int intValue = (int)((WMathHelper.wrapAngleTo180_float(player.getRotationYaw() - this.the - 23.5F - 135.0F) + 180.0F) / 45.0F);
        floatValue3 = this.the;
        float floatValue4 = strafeEvent.and();
        float floatValue5 = strafeEvent.of();
        floatValue2 = strafeEvent.a();
        floatValue = 0.0f;
        f = 0.0f;
        switch (intValue) {
            case 0:
                {
                    floatValue = floatValue5;
                    f = floatValue4;
                    break;
                }
            case 1:
                {
                    floatValue += floatValue5;
                    f -= floatValue5;
                    floatValue += floatValue4;
                    f += floatValue4;
                    break;
                }
            case 2:
                {
                    floatValue = floatValue4;
                    f = -floatValue5;
                    break;
                }
            case 3:
                {
                    floatValue -= floatValue5;
                    f -= floatValue5;
                    floatValue += floatValue4;
                    f -= floatValue4;
                    break;
                }
            case 4:
                {
                    floatValue = -floatValue5;
                    f = -floatValue4;
                    break;
                }
            case 5:
                {
                    floatValue -= floatValue5;
                    f += floatValue5;
                    floatValue -= floatValue4;
                    f -= floatValue4;
                    break;
                }
            case 6:
                {
                    floatValue = -floatValue4;
                    f = floatValue5;
                    break;
                }
            case 7:
                {
                    floatValue += floatValue5;
                    f += floatValue5;
                    floatValue -= floatValue4;
                    f += floatValue4;
                    break;
                }
        }
        if (!(!(floatValue > 1.0f)
                && !(floatValue < 0.9F && floatValue > 0.3F)
                && !(floatValue < -1.0F)
                && (!(floatValue > -0.9F) || !(floatValue < -0.3F)))) {

            floatValue *= 0.5F;
        }
        if (!(!(f > 1.0f || f < 0.9F && f > 0.3F || f < -1.0F) && (!(f > -0.9F) || !(f < -0.3F)))) {
            f *= 0.5F;
        }
        float floatValue6 = f * f + floatValue * floatValue;
        if (floatValue6 >= 1.0E-4F) {
            if ((floatValue6 = (float) Math.sqrt(floatValue6)) < 1.0f) {
                floatValue6 = 1.0f;
            }
            floatValue6 = floatValue2 / floatValue6;
            f *= floatValue6;
            floatValue *= floatValue6;
            float floatValue7 = (float) ((double) floatValue3 * 3.141592653589793D / 180.0D);

            float floatValue8 = (float) Math.sin(floatValue7);

            floatValue7 = (float) Math.cos((float)((double) floatValue3 * 3.141592653589793D / 180.0D));
            IEntityPlayerSP player3 = player;
            player3.setMotionX(player3.getMotionX() + ((double)(f * floatValue7) - (double) floatValue * (double) floatValue8));
            IEntityPlayerSP player4 = player;
            player4.setMotionZ(player4.getMotionZ() + ((double)(floatValue * floatValue7) + (double) f * (double) floatValue8));
        }
    }

    public final float the() {
        return this.the;
    }

    public final void be(float f) {
        this.the = f;
    }

    public final float be() {
        return this.be;
    }

    public final void and(float f) {
        this.be = f;
    }

    public Rotation(float f, float floatValue) {
        this.the = f;
        this.be = floatValue;
    }

    public final float and() {
        return this.the;
    }

    public final float of() {
        return this.be;
    }

    @NotNull
    public final Rotation copy(float f, float floatValue) {
        return new Rotation(f, floatValue);
    }

    public static Rotation the(
            Rotation rotation, float f, float floatValue, int intValue, Object value) {
        if ((intValue & 1) != 0) {
            f = rotation.the;
        }
        if ((intValue & 2) != 0) {
            floatValue = rotation.be;
        }

        return rotation.copy(f, floatValue);
    }

    @NotNull
    public String toString() {
        return "Rotation(yaw=" + this.the + ", pitch=" + this.be + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.the) * 31 + Float.hashCode(this.be);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof Rotation)) return false;
            Rotation rotation = (Rotation) value;

            if (Float.compare(this.the, rotation.the) != 0) return false;

            if (Float.compare(this.be, rotation.be) != 0) return false;
        }

        return true;
    }
}
