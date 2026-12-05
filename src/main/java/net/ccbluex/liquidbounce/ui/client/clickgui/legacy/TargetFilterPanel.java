package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

class TargetFilterPanel extends ClickGuiPanelBase {
    final LegacyClickGuiScreen the;

    TargetFilterPanel(
            LegacyClickGuiScreen party2,
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            boolean flag) {
        super(text, intValue, intValue2, intValue3, intValue4, flag, true);
        this.the = party2;
        this.initializeWithin();
    }

    @Override
    public void the() {
        ((ClickGuiPanelBase) this).I().add(new PlayerTargetToggle(this, "Players"));

        ((ClickGuiPanelBase) this).I().add(new MobTargetToggle(this, "Mobs"));

        ((ClickGuiPanelBase) this).I().add(new AnimalTargetToggle(this, "Animals"));

        ((ClickGuiPanelBase) this).I().add(new InvisibleTargetToggle(this, "Invisible"));

        ((ClickGuiPanelBase) this).I().add(new DeadTargetToggle(this, "Dead"));
    }
}
