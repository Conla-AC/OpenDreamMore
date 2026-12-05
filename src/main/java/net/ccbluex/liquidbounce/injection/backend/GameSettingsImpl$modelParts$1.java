package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.entity.player.EnumPlayerModelParts;
import org.jetbrains.annotations.NotNull;

final class GameSettingsImpl$modelParts$1 extends FunctionReference implements Function1 {
    public static final GameSettingsImpl$modelParts$1 INSTANCE = new GameSettingsImpl$modelParts$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((WEnumPlayerModelParts) ((Object) value));
    }

    @NotNull
    public final EnumPlayerModelParts invoke(@NotNull WEnumPlayerModelParts wEnumPlayerModelParts) {
        EnumPlayerModelParts enumPlayerModelParts;
        Intrinsics.checkParameterIsNotNull((Object) wEnumPlayerModelParts, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$1[
                wEnumPlayerModelParts.ordinal()]) {
            case 1:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.CAPE;
                    break;
                }
            case 2:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.JACKET;
                    break;
                }
            case 3:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.LEFT_SLEEVE;
                    break;
                }
            case 4:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.RIGHT_SLEEVE;
                    break;
                }
            case 5:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.LEFT_PANTS_LEG;
                    break;
                }
            case 6:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.RIGHT_PANTS_LEG;
                    break;
                }
            case 7:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.HAT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return enumPlayerModelParts;
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(BackendExtentionsKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;)Lnet/minecraft/entity/player/EnumPlayerModelParts;";
    }

    GameSettingsImpl$modelParts$1() {
        super(1);
    }
}
