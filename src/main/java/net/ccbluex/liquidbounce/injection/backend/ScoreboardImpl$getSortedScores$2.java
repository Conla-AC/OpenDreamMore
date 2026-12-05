package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.minecraft.scoreboard.Score;
import org.jetbrains.annotations.NotNull;

final class ScoreboardImpl$getSortedScores$2 extends FunctionReference implements Function1 {
    public static final ScoreboardImpl$getSortedScores$2 INSTANCE = new ScoreboardImpl$getSortedScores$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((Score) value);
    }

    @NotNull
    public final IScore invoke(@NotNull Score score) {
        Intrinsics.checkParameterIsNotNull(score, "");

        return new ScoreImpl(score);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ScoreImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/scoreboard/Score;)Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/IScore;";
    }

    ScoreboardImpl$getSortedScores$2() {
        super(1);
    }
}
