package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "FastStairs",
        description = "Allows you to climb up stairs faster.",
        category = ModuleCategory.MOVEMENT)
public final class FastStairs extends Module {
    private final ListValue modeValue;
    private final BoolValue longJumpValue;
    private boolean and;
    private boolean of;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null && MovementUtils.of()) {
            Module speedModule = LiquidBounce.INSTANCE.getModuleManager().getModule(Speed.class);
            if (speedModule == null) {
                Intrinsics.throwNpe();
            }

            if (!speedModule.getState()) {
                if (player.getFallDistance() > 0 && !this.of) {
                    this.of = true;
                } else {
                    if (player.getPosY() > player.getPrevChasingPosY()) {
                        this.of = false;
                    }
                }

                String mode = (String) this.modeValue.get();
                if (!player.getOnGround()) {
                    return;
                }

                WBlockPos blockPos = new WBlockPos(player.getPosX(), player.getEntityBoundingBox().getMinY(), player.getPosZ());
                if (MinecraftInstance.classProvider.isBlockStairs(BlockUtils.getBlock(blockPos))
                        && !this.of) {
                    player.setPosition(player.getPosX(), player.getPosY() + 0.5D, player.getPosZ());
                    double doubleValue;
                    if (!StringsKt__StringsJVMKt.equals(mode, "NCP", true)) {
                        if (StringsKt__StringsJVMKt.equals(mode, "AAC3.1.0", true)) {
                            doubleValue = 1.5D;
                        } else {
                            if (!StringsKt__StringsJVMKt.equals(mode, "AAC3.3.13", true)) {
                                doubleValue = 1.0;
                            } else {
                                doubleValue = 1.2D;
                            }
                        }
                    } else {
                        doubleValue = 1.4D;
                    }

                    double doubleValue2 = doubleValue;
                    player.setMotionX(player.getMotionX() * doubleValue2);
                    player.setMotionZ(player.getMotionZ() * doubleValue2);
                }

                if (MinecraftInstance.classProvider.isBlockStairs(BlockUtils.getBlock(blockPos.down()))) {
                    if (this.of) {
                        if (!StringsKt__StringsJVMKt.equals(mode, "NCP", true)) {
                            if (StringsKt__StringsJVMKt.equals(mode, "AAC3.3.13", true)) {
                                player.setMotionY(player.getMotionY() - Double.longBitsToDouble(4579224072313301369L << 13248));
                            }

                            return;
                        }

                        player.setMotionY(-1.0D);

                        return;
                    }

                    double doubleValue3;
                    if (!StringsKt__StringsJVMKt.equals(mode, "NCP", true)) {
                        if (StringsKt__StringsJVMKt.equals(mode, "AAC3.1.0", true)) {
                            doubleValue3 = 1.3D;
                        } else {
                            if (!StringsKt__StringsJVMKt.equals(mode, "AAC3.3.6", true)) {
                                if (!StringsKt__StringsJVMKt.equals(mode, "AAC3.3.13", true)) {
                                    doubleValue3 = Double.longBitsToDouble((-587155106L ^ 12610079517018730L) >>> 5186);
                                } else {
                                    doubleValue3 = 1.52D;
                                }
                            } else {
                                doubleValue3 = 1.48D;
                            }
                        }
                    } else {
                        doubleValue3 = Double.longBitsToDouble(-12610078956637388L >>> 21186);
                    }

                    double doubleValue4 = doubleValue3;
                    player.setMotionX(player.getMotionX() * doubleValue4);
                    player.setMotionZ(player.getMotionZ() * doubleValue4);

                    this.and = true;
                } else {
                    if (StringsKt__StringsJVMKt.startsWith(mode, "AAC", true) && this.and) {
                        if ((Boolean) this.longJumpValue.get()) {
                            player.jump();

                            player.setMotionX(player.getMotionX() * Double.longBitsToDouble(2305843009109641143L << 5443 ^ -1659708346L ^ -4608758679925739167L ^ -781301499L));
                            player.setMotionZ(player.getMotionZ() * 1.35D);
                        }

                        this.and = false;
                    }
                }

                return;
            }
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public FastStairs() {
        String[] stringArray = new String[] {"Step", "NCP", "AAC3.1.0", "AAC3.3.6", "AAC3.3.13"};

        this.modeValue = new ListValue("Mode", stringArray, "NCP");
        this.longJumpValue = new BoolValue("LongJump", false);
    }
}
