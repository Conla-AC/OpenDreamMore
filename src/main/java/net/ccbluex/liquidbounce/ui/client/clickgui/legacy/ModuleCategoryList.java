package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.util.ArrayList;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2RotationComparator;
import net.ccbluex.liquidbounce.internal.throwable.LegacyThrowableSlotQuestion;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.ModuleCategoryPanel;

public class ModuleCategoryList extends ArrayList {
    final ClickGuiScreen the;

    ModuleCategoryList(ClickGuiScreen nation2) {
        this.the = nation2;
        for (ModuleCategory moduleCategory : ModuleCategory.values()) {
            this.add(new ModuleCategoryPanel(moduleCategory));
        }
    }

    public static Throwable f(Throwable throwable) {
        if (KillAura2RotationComparator.s != null) {
            Throwable throwable2;
            LegacyThrowableSlotQuestion.F = throwable2 = throwable;
        }
        return throwable;
    }
}
