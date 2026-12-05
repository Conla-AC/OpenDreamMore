package net.ccbluex.liquidbounce.utils.misc;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;

public class WorldChangeAutoDisableTask extends Thread {
    final AutoDisableManager the;

    public WorldChangeAutoDisableTask(AutoDisableManager autoDisableManager, String text) {
        super(text);
        this.the = autoDisableManager;
    }

    @Override
    public void run() {
        LiquidBounce.moduleManager.getModules().forEach(
                        module -> {
                            Module module2;
                            Module module3 = module;
                            if (module3.getAutoDisableMode() != Module$AutoDisableMode.WORLDCHANGE
                                    || !(module2 = module).getState()) {
                                return;
                            }
                            Module module4 = module;
                            module4.toggle();
                        });
    }
}
