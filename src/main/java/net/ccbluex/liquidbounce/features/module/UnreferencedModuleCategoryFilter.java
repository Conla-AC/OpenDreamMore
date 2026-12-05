package net.ccbluex.liquidbounce.features.module;

import java.util.List;
import java.util.stream.Collectors;

public class UnreferencedModuleCategoryFilter {
    public static int the;
    public static boolean be;
    public static float and;

    public static List the(ModuleCategory moduleCategory, ModuleManager moduleManager) {
        return moduleManager.getModules().stream().filter(
                        module -> {
                            Module module2 = module;
                            if (module2.getCategory() != moduleCategory) return false;
                            return true;
                        }).collect(Collectors.toList());
    }

    static {
        and = 300.0F;
    }
}
