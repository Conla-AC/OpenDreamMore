package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.minecraft.scoreboard.Score;
import org.jetbrains.annotations.NotNull;

final class ScoreboardImpl$getSortedScores$1 extends FunctionReference implements Function1 {
    public static final ScoreboardImpl$getSortedScores$1 INSTANCE = new ScoreboardImpl$getSortedScores$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IScore) value);
    }

    @NotNull
    public final Score invoke(@NotNull IScore iScore) {
        Intrinsics.checkParameterIsNotNull(iScore, "");

        return ((ScoreImpl) iScore).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ScoreImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/IScore;)Lnet/minecraft/scoreboard/Score;";
    }

    ScoreboardImpl$getSortedScores$1() {
        super(1);
    }
}
