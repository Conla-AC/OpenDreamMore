package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AntiAFK",
        description = "Prevents you from getting kicked for being AFK.",
        category = ModuleCategory.PLAYER)
public final class AntiAFK extends Module {
    private final Stopwatch the;
    private final Stopwatch be;
    private final ListValue modeValue;
    private final IntegerValue swingDelayValue;
    private final IntegerValue rotationDelayValue;
    private final FloatValue rotationAngleValue;
    private final BoolValue jumpValue;
    private final BoolValue moveValue;
    private final BoolValue rotateValue;
    private final BoolValue swingValue;
    private boolean shouldMove;
    private long randomTimerDelay;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            String mode = (String) this.modeValue.get();

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;
            int intValue = mode.hashCode();

            switch (intValue) {
                case -1349088399:
                    boolean flag = mode.equals("custom");
                    byte byteValue = 0;
                    if (flag) {

                        if ((Boolean) this.moveValue.get()) {
                            MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(true);
                        }

                        boolean jump = (Boolean) this.jumpValue.get();

                        if (jump && player.getOnGround()) {
                            player.jump();
                        }

                        if ((Boolean) this.rotateValue.get()) {
                            Stopwatch stopwatch = this.be;

                            long longValue = ((Number) this.rotationDelayValue.get()).intValue();

                            if (stopwatch.the(longValue)) {

                                player.setRotationYaw(player.getRotationYaw() + ((Number) this.rotationAngleValue.get()).floatValue());
                                float rotationPitch;
                                if (((rotationPitch = player.getRotationPitch() - -90) == 0.0F
                                                ? 0
                                                : (rotationPitch < 0.0F ? -1 : 1))
                                        > 0) {
                                    float rotationPitch2 = player.getRotationPitch();
                                    float floatValue;
                                    if (((floatValue = rotationPitch2 - 90) == 0.0F
                                                    ? 0
                                                    : (floatValue < 0.0F ? -1 : 1))
                                            >= 0) {
                                        player.setRotationPitch(0.0F);
                                    }
                                } else {
                                    player.setRotationPitch(0.0F);
                                }

                                player.setRotationPitch(player.getRotationPitch() + (RandomUtils.the.nextFloat(0.0F, 1.0F) * 2 - 1));

                                this.be.the();
                            }
                        }

                        if ((Boolean) this.swingValue.get() && !player.isSwingInProgress()) {
                            Stopwatch stopwatch2 = this.the;

                            long longValue2 = ((Number) this.swingDelayValue.get()).intValue();

                            if (stopwatch2.the(longValue2)) {
                                player.swingItem();

                                this.the.the();
                            }
                        }
                    }
                    break;
                case -938285885:
                    boolean flag2 = mode.equals("random");
                    byte byteValue2 = 0;
                    if (!flag2) {
                        break;
                    }

                    byteValue2 = 1;
                    IKeyBinding randomMoveKeyBind = this.getRandomMoveKeyBind();
                    if (randomMoveKeyBind == null) {
                        Intrinsics.throwNpe();
                    }

                    randomMoveKeyBind.setPressed(this.shouldMove);
                    long randomTimerDelay = this.randomTimerDelay;
                    Stopwatch stopwatch3 = this.be;
                    boolean flag3 = stopwatch3.the(randomTimerDelay);
                    byte byteValue3 = 1;
                    ;;;
                    byteValue2 = 4;
                    if (!flag3) {
                        return;
                    }

                    boolean flag4 = false;
                    this.shouldMove = flag4;
                    long longValue3 = 500L;
                    this.randomTimerDelay = longValue3;
                    ;
                    int intValue2 = -1073741824;
                    String text2 = "d5p";
                    byte byteValue4 = 31;
                    int intValue3 = 1610612736;
                    String text3 = "91";
                    int intValue4 = RandomUtils.nextInt(0, 6);
                    int intValue5 = -1086226722;
                    String text4 = "75";
                    int intValue6 = 1604370287;
                    ;;
                    switch (intValue4) {
                        case 3:
                            IInventoryPlayer inventory = player.getInventory();
                            String text5 = "52";
                            byte byteValue5 = 9;
                            ;;
                            byteValue5 = 9;
                            ;
                            inventory.setCurrentItem(RandomUtils.nextInt(0, 9));
                            MinecraftInstance.mc.getPlayerController().updateController();
                            Stopwatch stopwatch4 = this.be;
                            stopwatch4.the();
                            boolean flag5 = false;
                            return;
                        case 2:;
                            int intValue7 = -1493388597;
                            String text6 = "29";
                            long longValue4 = RandomUtils.nextInt(0, 1000);
                            this.randomTimerDelay = longValue4;
                            boolean flag6 = true;
                            this.shouldMove = flag6;
                            Stopwatch stopwatch5 = this.be;
                            stopwatch5.the();
                            boolean flag7 = false;
                            return;
                        case 1:
                            boolean swingInProgress = player.isSwingInProgress();
                            short shortValue = 768;
                            String text7 = "1cuj839";
                            byte byteValue6 = 31;
                            byteValue2 = 6;
                            if (!swingInProgress) {
                                player.swingItem();
                            }

                            Stopwatch stopwatch6 = this.be;
                            stopwatch6.the();
                            boolean flag8 = false;
                            return;
                        case 0:
                            boolean onGround = player.getOnGround();
                            ;
                            byte byteValue7 = 32;
                            byteValue2 = 5;
                            if (onGround) {
                                player.jump();
                            }

                            Stopwatch stopwatch7 = this.be;
                            stopwatch7.the();
                            boolean flag9 = false;
                            return;
                        case 5:
                            {
                                float rotationPitch3;
                                if (((rotationPitch3 = player.getRotationPitch() - -90) == 0.0F
                                                ? 0
                                                : (rotationPitch3 < 0.0F ? -1 : 1))
                                        > 0) {
                                    float rotationPitch4 = player.getRotationPitch();
                                    float floatValue2;
                                    int intValue8 = (floatValue2 = rotationPitch4 - 90) == 0.0F ? 0 : (floatValue2 < 0.0F ? -1 : 1);
                                    if (intValue8 >= 0) {
                                        player.setRotationPitch(0.0F);
                                    }
                                } else {
                                    player.setRotationPitch(0.0F);
                                }
                            }

                            float rotationPitch5 = player.getRotationPitch();
                            RandomUtils randomUtils = RandomUtils.the;
                            float floatValue3 = -10.0F;
                            ;
                            int intValue9 = 1409669880;
                            String text8 = "88";
                            ;
                            intValue9 = -1187777271;
                            text8 = "19";
                            float floatValue4 = 10.0F;
                            float floatValue5 = floatValue3;
                            RandomUtils randomUtils2 = randomUtils;
                            player.setRotationPitch(rotationPitch5 + randomUtils2.nextFloat(floatValue5, floatValue4));
                            Stopwatch stopwatch8 = this.be;
                            stopwatch8.the();
                        default:
                            boolean flag10 = false;
                            return;
                        case 4:
                            float rotationYaw = player.getRotationYaw();
                            RandomUtils randomUtils3 = RandomUtils.the;
                            short shortValue2 = 24986;
                            String text9 = "32";
                            int intValue10 = 3198208;
                            String text10 = "3i9";
                            int intValue11 = 32;
                            float floatValue6 = -180.0F;
                            ;
                            intValue11 = 95496999;
                            String text11 = "41";
                            ;
                            intValue11 = -1522991166;
                            int intValue12 = 1939086731;
                            String text12 = "-1asbbke";
                            byte byteValue8 = 30;
                            float floatValue7 = 180.0F;
                            float floatValue8 = floatValue6;
                            RandomUtils randomUtils4 = randomUtils3;
                            player.setRotationYaw(rotationYaw + randomUtils4.nextFloat(floatValue8, floatValue7));
                            Stopwatch stopwatch9 = this.be;
                            stopwatch9.the();
                            boolean flag11 = false;
                            return;
                    }
                case 110119:
                    boolean flag12 = mode.equals("old");
                    byte byteValue9 = 0;
                    if (flag12) {

                        MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(true);
                        Stopwatch stopwatch10 = this.be;
                        long longValue5 = 673132741;

                        long longValue6 = longValue5 << 15808;
                        long longValue7 = 414241669;

                        if (stopwatch10.the(longValue6 - (longValue7 << 11714) - -983834435L)) {
                            player.setRotationYaw(player.getRotationYaw() + 180.0F);

                            this.be.the();
                        }
                    }
            }
        }
    }

    private final IKeyBinding getRandomMoveKeyBind() {
        switch (RandomUtils.nextInt(0, 4)) {
            case 2:
                {
                    return MinecraftInstance.mc.getGameSettings().getKeyBindBack();
                }
            case 3:
                {
                    return MinecraftInstance.mc.getGameSettings().getKeyBindForward();
                }
            default:
                {
                    return null;
                }
            case 0:
                {
                    return MinecraftInstance.mc.getGameSettings().getKeyBindRight();
                }
            case 1:
        }
        return MinecraftInstance.mc.getGameSettings().getKeyBindLeft();
    }

    @Override
    public void onDisable() {
        if (MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindForward())) return;
        MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(false);
    }

    public AntiAFK() {
        this.the = new Stopwatch();
        this.be = new Stopwatch();
        this.modeValue = new ListValue("Mode", new String[] {"Old", "Random", "Custom"}, "Random");
        this.swingDelayValue = new IntegerValue("SwingDelay", 100, 0, 1000);
        this.rotationDelayValue = new IntegerValue("RotationDelay", 100, 0, 1000);
        this.rotationAngleValue = new FloatValue("RotationAngle", 1.0f, (-180.0F), 180.0F);
        this.jumpValue = new BoolValue("Jump", true);
        this.moveValue = new BoolValue("Move", true);
        this.rotateValue = new BoolValue("Rotate", true);
        this.swingValue = new BoolValue("Swing", true);
        this.randomTimerDelay = 500L;
    }
}
