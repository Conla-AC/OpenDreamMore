package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoClicker",
        description = "Constantly clicks when holding down a mouse button.",
        category = ModuleCategory.COMBAT)
public final class AutoClicker extends Module {
    private final IntegerValue the;
    private final IntegerValue be;
    private final BoolValue rightValue;
    private final BoolValue leftValue;
    private final BoolValue jitterValue;
    private long in;
    private long to;
    private long have;
    private long it;

    @EventTarget
    public final void onRender(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");

        if (MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown()
                && ((Boolean) ((Value) this.leftValue).get()).booleanValue()
                && System.currentTimeMillis() - this.it >= this.have
                && MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.0f) {
            MinecraftInstance.mc.getGameSettings().getKeyBindAttack().onTick(MinecraftInstance.mc.getGameSettings().getKeyBindAttack().getKeyCode());

            this.it = System.currentTimeMillis();

            Number number = (Number) ((Value) this.be).get();

            Number number2 = (Number) ((Value) this.the).get();

            this.have = DualClockTimer.be(number.intValue(), number2.intValue());
        }

        if (!MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().isKeyDown()) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isUsingItem()) {
            return;
        }

        if (!(Boolean) ((Value) this.rightValue).get()) return;

        if (System.currentTimeMillis() - this.to < this.in) {
            return;
        }
        MinecraftInstance.mc.getGameSettings().getKeyBindAttack().onTick(MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().getKeyCode());

        this.to = System.currentTimeMillis();

        Number number = (Number) ((Value) this.be).get();

        Number number3 = (Number) ((Value) this.the).get();

        this.in = DualClockTimer.be(number.intValue(), number3.intValue());
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        float f;

        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;
        if (!((Boolean) ((Value) this.jitterValue).get()).booleanValue()) {
            return;
        }
        if (!(!(!((Boolean) ((Value) this.leftValue).get()).booleanValue()
                        || !MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown())
                && MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.0f)) {

            if (!(Boolean) ((Value) this.rightValue).get()) {
                return;
            }
            if (!MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().isKeyDown()) {
                return;
            }
            if (player.isUsingItem()) {
                return;
            }
        }

        if (((Random) Random.Default).nextBoolean()) {
            float floatValue;
            IEntityPlayerSP player3 = player;
            float rotationYaw = player3.getRotationYaw();

            if (!((Random) Random.Default).nextBoolean()) {
                floatValue = RandomUtils.the.nextFloat(0.0f, 1.0f);
            } else {
                floatValue = -RandomUtils.the.nextFloat(0.0f, 1.0f);
            }
            player3.setRotationYaw(rotationYaw + floatValue);
        }

        if (!((Random) Random.Default).nextBoolean()) {
            return;
        }
        IEntityPlayerSP player4 = player;
        float rotationPitch = player4.getRotationPitch();

        if (!((Random) Random.Default).nextBoolean()) {
            f = RandomUtils.the.nextFloat(0.0f, 1.0f);
        } else {
            f = -RandomUtils.the.nextFloat(0.0f, 1.0f);
        }
        player4.setRotationPitch(rotationPitch + f);

        if (player.getRotationPitch() > 90.0F) {
            player.setRotationPitch(90.0F);
            return;
        }

        if (player.getRotationPitch() < -90.0F) {
            player.setRotationPitch(-90.0F);
            return;
        }
    }

    public AutoClicker() {
        this.the = new AutoClicker$MaxCPSValue(this, "MaxCPS", 8, 1, 20);
        this.be = new AutoClicker$MinCPSValue(this, "MinCPS", 5, 1, 20);
        this.rightValue = new BoolValue("Right", true);
        this.leftValue = new BoolValue("Left", true);
        this.jitterValue = new BoolValue("Jitter", false);

        Number number = (Number) ((Value) this.be).get();

        Number number2 = (Number) ((Value) this.the).get();
        this.in = DualClockTimer.be(number.intValue(), number2.intValue());

        Number number3 = (Number) ((Value) this.be).get();

        Number number4 = (Number) ((Value) this.the).get();
        this.have = DualClockTimer.be(number3.intValue(), number4.intValue());
    }

    public static final IntegerValue the(AutoClicker autoClicker) {
        return autoClicker.be;
    }

    public static final IntegerValue be(AutoClicker autoClicker) {
        return autoClicker.the;
    }
}
