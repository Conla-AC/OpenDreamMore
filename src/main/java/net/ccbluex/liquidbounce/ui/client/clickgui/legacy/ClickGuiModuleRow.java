package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

@SideOnly(value = Side.CLIENT)
public class ClickGuiModuleRow extends ClickGuiElementBase {
    private final Module in;
    private boolean to;
    private float have;
    private boolean it;
    public int the;
    public int a;

    public ClickGuiModuleRow(Module module) {
        super(null);
        this.have = 0.0f;

        this.be = module.getSpacedName();
        this.in = module;
    }

    @Override
    public void the(int intValue, int intValue2, float f) {
        LiquidBounce.with.panelRenderer.the(intValue, intValue2, this);
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        if (!this.to() || !this.the(intValue, intValue2)) return;
        if (intValue3 == 0) {
            this.in.toggle();
            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
        } else if (intValue3 == 1 && !this.in.getValues().isEmpty()) {
            this.to = !this.to;
            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
        }
    }

    public Module have() {
        return this.in;
    }

    public boolean it() {
        return this.to;
    }

    public void be(boolean flag) {
        this.to = flag;
    }

    public boolean I() {
        return !this.it;
    }

    public void that() {
        this.it = Mouse.isButtonDown(0);
    }

    public float recoveredMethod_0be22566a78e() {
        return this.have;
    }

    public void the(float f) {
        this.have = f;
    }
}
