package net.ccbluex.liquidbounce.utils.misc;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;

public class LagAutoDisableTask extends Thread {
    final AutoDisableManager the;

    public LagAutoDisableTask(AutoDisableManager autoDisableManager, String text) {
        super(text);
        this.the = autoDisableManager;
    }

    @Override
    public void run() {
        LiquidBounce.moduleManager.getModules().forEach(
                        module -> {
                            Module module2 = module;
                            if (module2.getAutoDisableMode() != Module$AutoDisableMode.LAG) return;
                            Module module3 = module;
                            int intValue = module3.getState() ? 1 : 0;
                            if (intValue == 0) {
                                if (intValue == 0) return;
                                intValue = 2;
                            }
                            Module module4 = module;
                            module4.toggle();
                        });
    }
}
