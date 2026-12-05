package net.ccbluex.liquidbounce.ui.client.accounts;

import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;

public final class TextFieldFocusCycler {
    public static Throwable w;

    public static void focusNextTextField(IGuiTextField... iGuiTextFieldArray) {
        IGuiTextField iGuiTextField;
        int index;
        index = 0;
        while (index < iGuiTextFieldArray.length) {
            iGuiTextField = iGuiTextFieldArray[index];
            if (!(iGuiTextField.isFocused())) {
                index++;
                continue;
            } else {
                iGuiTextField.setFocused(false);
                index += 20;
                if ((index -= 19) >= iGuiTextFieldArray.length) {
                    index = 0;
                }
                iGuiTextFieldArray[index].setFocused(true);
                return;
            }
        }

        return;
    }
}
