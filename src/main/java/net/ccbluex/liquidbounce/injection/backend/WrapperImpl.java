package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.Wrapper;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.util.IWrappedUser;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

public final class WrapperImpl implements Wrapper {
    @NotNull private static final IClassProvider classProvider;
    @NotNull private static final IExtractedFunctions functions;
    public static final WrapperImpl INSTANCE;

    @Override
    @NotNull
    public IClassProvider getClassProvider() {
        return classProvider;
    }

    @Override
    @NotNull
    public IMinecraft getMinecraft() {
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        return new MinecraftImpl(minecraft);
    }

    @Override
    @NotNull
    public IWrappedUser getMicrosoftUser() {
        IWrappedUser iWrappedUser = IWrappedUser.INSTANCE;
        Intrinsics.checkExpressionValueIsNotNull(iWrappedUser, "");
        return iWrappedUser;
    }

    @Override
    @NotNull
    public IExtractedFunctions getFunctions() {
        return functions;
    }

    private WrapperImpl() {}

    static {
        WrapperImpl wrapperImpl;
        INSTANCE = wrapperImpl = new WrapperImpl();
        classProvider = ClassProviderImpl.INSTANCE;
        functions = ExtractedFunctionsImpl.INSTANCE;
    }
}
