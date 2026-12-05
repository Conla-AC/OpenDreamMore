package net.ccbluex.liquidbounce.file.configs;

import java.io.File;
import java.io.IOException;
import net.ccbluex.liquidbounce.utils.Throwables;

public abstract class FileConfigBase {
    private final File file;

    public FileConfigBase(File file) {
        this.file = file;
    }

    protected abstract void the();

    protected abstract void be();

    public void ensureConfigFileExists() {
        File file = this.file;
        try {
            file.createNewFile();
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
    }

    public boolean configFileExists() {
        return this.file.exists();
    }

    public File getConfigFile() {
        return this.file;
    }
}
