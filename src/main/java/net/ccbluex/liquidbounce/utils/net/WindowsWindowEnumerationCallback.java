package net.ccbluex.liquidbounce.utils.net;

import com.sun.jna.Pointer;
import com.sun.jna.win32.StdCallLibrary;

public interface WindowsWindowEnumerationCallback extends StdCallLibrary.StdCallCallback {
    public boolean the(Pointer pointer, Pointer pointer2);
}
