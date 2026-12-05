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

final class GameSettingsImpl$modelParts$2 extends FunctionReference implements Function1 {
    public static final GameSettingsImpl$modelParts$2 INSTANCE = new GameSettingsImpl$modelParts$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((EnumPlayerModelParts) ((Object) value));
    }

    @NotNull
    public final WEnumPlayerModelParts invoke(@NotNull EnumPlayerModelParts enumPlayerModelParts) {
        WEnumPlayerModelParts wEnumPlayerModelParts;
        Intrinsics.checkParameterIsNotNull((Object) enumPlayerModelParts, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$2[
                enumPlayerModelParts.ordinal()]) {
            case 1:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.CAPE;
                    break;
                }
            case 2:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.JACKET;
                    break;
                }
            case 3:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_SLEEVE;
                    break;
                }
            case 4:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_SLEEVE;
                    break;
                }
            case 5:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_PANTS_LEG;
                    break;
                }
            case 6:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_PANTS_LEG;
                    break;
                }
            case 7:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.HAT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wEnumPlayerModelParts;
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(BackendExtentionsKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/entity/player/EnumPlayerModelParts;)Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;";
    }

    GameSettingsImpl$modelParts$2() {
        super(1);
    }
}
