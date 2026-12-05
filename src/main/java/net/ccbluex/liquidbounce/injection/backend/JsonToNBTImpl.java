package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.IJsonToNBT;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.NotNull;

public final class JsonToNBTImpl implements IJsonToNBT {
    public static final JsonToNBTImpl INSTANCE;

    @Override
    @NotNull
    public INBTTagCompound getTagFromJson(@NotNull String s) {
        Intrinsics.checkParameterIsNotNull(s, "");
        NBTTagCompound nBTTagCompound;
        try {
            nBTTagCompound = JsonToNBT.func_180713_a(s);
        } catch (NBTException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
        Intrinsics.checkExpressionValueIsNotNull(nBTTagCompound, "");
        NBTTagCompound $this$wrap$iv = nBTTagCompound;

        return new NBTTagCompoundImpl($this$wrap$iv);
    }

    private JsonToNBTImpl() {}

    static {
        JsonToNBTImpl jsonToNBTImpl;
        INSTANCE = jsonToNBTImpl = new JsonToNBTImpl();
    }
}
