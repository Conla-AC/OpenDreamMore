package net.ccbluex.liquidbounce.script.api;

import java.util.List;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.util.WrappedCreativeTabs;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import org.jetbrains.annotations.NotNull;

public final class ScriptTab extends WrappedCreativeTabs {
    @NotNull private final IItemStack[] items;
    private final JSObject tabObject;

    @NotNull
    public final IItemStack[] getItems() {
        return this.items;
    }

    @Override
    @NotNull
    public IItem getTabIconItem() {
        Object member = this.tabObject.getMember("icon");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        IItem iItem = WrapperImpl.INSTANCE.getFunctions().getItemByName((String) member);
        if (iItem == null) {
            Intrinsics.throwNpe();
        }
        return iItem;
    }

    @Override
    @NotNull
    public String getTranslatedTabLabel() {
        Object member = this.tabObject.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        return (String) member;
    }

    @Override
    public void displayAllReleventItems(@NotNull List<IItemStack> items) {
        Intrinsics.checkParameterIsNotNull(items, "");
        Iterable $this$forEach$iv = items;

        for (Object element$iv : $this$forEach$iv) {
            items.add((IItemStack) element$iv);
        }
    }

    private static String scriptTabName(JSObject tabObject) {
        Intrinsics.checkParameterIsNotNull(tabObject, "");
        Object name = tabObject.getMember("name");
        if (name == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        return (String) name;
    }

    public ScriptTab(@NotNull JSObject tabObject) {
        super(scriptTabName(tabObject));
        this.tabObject = tabObject;
        Object value = ScriptUtils.convert((Object) this.tabObject.getMember("items"), IItemStack[].class);
        if (value == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<net.ccbluex.liquidbounce.api.minecraft.item.IItemStack>");
        }
        this.items = (IItemStack[]) value;
    }
}
