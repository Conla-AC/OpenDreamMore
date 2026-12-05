package net.ccbluex.liquidbounce.api.util;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.win32.StdCallLibrary;

public interface IWrappedUser extends StdCallLibrary {
    public static final IWrappedUser INSTANCE = Native.loadLibrary("user32", IWrappedUser.class);

    public boolean EnumWindows(WNDENUMPROC wndenumproc, Pointer pointer);

    public int GetWindowTextA(Pointer pointer, byte[] byteValueArray, int intValue);

    public static interface WNDENUMPROC extends StdCallLibrary.StdCallCallback {
        public boolean callback(Pointer pointer, Pointer pointer2);
    }
}
