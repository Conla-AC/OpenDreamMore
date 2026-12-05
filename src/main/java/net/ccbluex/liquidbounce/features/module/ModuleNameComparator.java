package net.ccbluex.liquidbounce.features.module;

import java.util.Comparator;

public final class ModuleNameComparator implements Comparator {
    public static final ModuleNameComparator the;

    public int compare(Object value, Object value2) {
        Module module2 = (Module) value2;

        return this.the((Module) value, module2);
    }

    public final int the(Module module, Module module2) {
        String name = module2.getName();

        return module.getName().compareTo(name);
    }

    ModuleNameComparator() {}

    static {
        the = new ModuleNameComparator();
    }
}
