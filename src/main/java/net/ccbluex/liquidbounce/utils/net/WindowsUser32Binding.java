package net.ccbluex.liquidbounce.utils.net;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.win32.StdCallLibrary;

public interface WindowsUser32Binding extends StdCallLibrary {
    public static final WindowsUser32Binding the = Native.loadLibrary("user32", WindowsUser32Binding.class);

    public boolean the(
            WindowsWindowEnumerationCallback windowsWindowEnumerationCallback, Pointer pointer);

    public int the(Pointer pointer, byte[] byteValueArray, int intValue);
}
