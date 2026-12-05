package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.util.Iterator;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;

class ModuleCategoryPanel extends ClickGuiPanelBase {
    final ModuleCategory the;
    final LegacyClickGuiScreen be;

    ModuleCategoryPanel(
            LegacyClickGuiScreen party2,
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            boolean flag,
            ModuleCategory moduleCategory) {
        super(text, intValue, intValue2, intValue3, intValue4, flag, true);
        this.be = party2;
        this.the = moduleCategory;
        this.initializeWithin();
    }

    @Override
    public void the() {
        Iterator iterator2 = LiquidBounce.moduleManager.getModules().iterator();
        while (iterator2.hasNext()) {
            Module module2 = (Module) iterator2.next();

            if (module2.getCategory() != this.the) continue;

            ((ClickGuiPanelBase) this).I().add(new ClickGuiModuleRow(module2));
        }
        return;
    }
}
