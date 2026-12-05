package net.ccbluex.liquidbounce.utils.io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.apache.commons.io.IOUtils;

public class ResourceFileIO {
    /*
     * Recovered I/O behavior from original checked-exception table.
     */
    public static String the(File file) {
        StringBuilder textBuilder = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream) fileInputStream));
            String text;
            while ((text = bufferedReader.readLine()) != null) {
                textBuilder.append(text).append('\n');
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return textBuilder.toString();
    }

    public static String the(InputStream inputStream) {
        StringBuilder textBuilder = new StringBuilder();
        try {
            BufferedReader bufferedReader;
            String text;
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while ((text = (bufferedReader = bufferedReader2).readLine()) != null) {
                textBuilder.append(text).append('\n');
            }
            return ((Object) textBuilder).toString();
        } catch (Exception exception) {
            ((Throwable) exception).printStackTrace();
            return ((Object) textBuilder).toString();
        }
    }

    /*
     * Preserve the original direct I/O order with a same-throwable checked bridge.
     */
    public static void the(File file, String text) {
        final FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException exception) {
            throw Throwables.rethrow(exception);
        }
        final InputStream inputStream = ResourceFileIO.class.getClassLoader().getResourceAsStream(text);
        try {
            IOUtils.copy(inputStream, (OutputStream) fileOutputStream);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
        try {
            ((AutoCloseable) fileOutputStream).close();
        } catch (Exception exception) {
            throw Throwables.rethrow(exception);
        }
    }
}
