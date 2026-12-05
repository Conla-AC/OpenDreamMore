package net.ccbluex.liquidbounce.features.module;

import net.ccbluex.liquidbounce.ui.client.clickgui.components.CategoryScrollController;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiBounds;

public enum ModuleCategory {
    COMBAT("Combat"),
    PLAYER("Player"),
    MOVEMENT("Movement"),
    RENDER("Render"),
    WORLD("World"),
    MISC("Misc"),
    EXPLOIT("Exploit"),
    HYT("Hyt");

    public final String it;
    public final int I;
    public final boolean that;
    private final CategoryScrollController you = new CategoryScrollController();
    private final ClickGuiBounds he;
    public int recoveredField_72c39f46df04;
    private static final ModuleCategory[] with;

    public CategoryScrollController the() {
        return this.you;
    }

    public ClickGuiBounds be() {
        return this.he;
    }

    public String and() {
        return this.it;
    }

    private ModuleCategory(String text) {
        this.recoveredField_72c39f46df04 = 20;
        this.it = text;

        this.I = 40 + ModuleCategoryFilter.the * 120;
        this.he = new ClickGuiBounds(this.I, this.recoveredField_72c39f46df04);
        this.that = true;
        ModuleCategoryFilter.the++;
    }

    static {
        int intValue = Integer.MIN_VALUE;

        ModuleCategory[] moduleCategoryArray = new ModuleCategory[] {COMBAT, PLAYER, MOVEMENT, null, null, null, null, null};

        moduleCategoryArray[3] = RENDER;
        moduleCategoryArray[4] = WORLD;

        moduleCategoryArray[5] = MISC;
        moduleCategoryArray[6] = EXPLOIT;

        moduleCategoryArray[7] = HYT;
        with = moduleCategoryArray;
    }
}
