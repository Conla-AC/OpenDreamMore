package net.ccbluex.liquidbounce.injection.forge.mixins.item;

import net.minecraft.item.EnumAction;

class MixinItemRenderer$1 {
    static final int[] $SwitchMap$net$minecraft$item$EnumAction = new int[EnumAction.values().length];

    static {
        try {
            MixinItemRenderer$1.$SwitchMap$net$minecraft$item$EnumAction[EnumAction.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            MixinItemRenderer$1.$SwitchMap$net$minecraft$item$EnumAction[EnumAction.BLOCK.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            MixinItemRenderer$1.$SwitchMap$net$minecraft$item$EnumAction[EnumAction.EAT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            MixinItemRenderer$1.$SwitchMap$net$minecraft$item$EnumAction[EnumAction.DRINK.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            MixinItemRenderer$1.$SwitchMap$net$minecraft$item$EnumAction[EnumAction.BOW.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}
