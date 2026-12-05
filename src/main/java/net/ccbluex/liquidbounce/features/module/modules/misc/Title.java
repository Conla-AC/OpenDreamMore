package net.ccbluex.liquidbounce.features.module.modules.misc;

import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.TextValue;
import org.lwjgl.opengl.Display;

@ModuleInfo(name = "Title", description = "Custom title.", category = ModuleCategory.MISC)
public class Title extends Module {
    private static final BoolValue timeDisplayValue;
    private static final TextValue titleValue;
    private int and;
    private int of;
    private int a;
    private int in;
    private String to;

    public Title() {
        this.to = "";
    }

    @EventTarget
    public void update(UpdateEvent updateEvent) {
        this.and = this.and + 1;

        if (this.and == 20) {
            this.of = this.of + 1;
            byte byteValue = 0;
            this.and = byteValue;
        }

        if (this.of == 60) {
            this.a = this.a + 1;
            byte byteValue2 = 0;
            this.of = byteValue2;
        }

        if (this.a == 60) {
            this.in = this.in + 1;
            byte byteValue3 = 0;
            this.a = byteValue3;
        }

        StringBuilder textBuilder;
        String text;

        this.to = "" + this.in + " 时 " + this.a + " 分 " + this.of + " 秒 ";
        textBuilder = new StringBuilder();
        textBuilder = textBuilder.append((String) Title.titleValue.get());
        if ((byte) (((Boolean) Title.timeDisplayValue.get()).booleanValue() ? 1 : 0) == 0) {
            text = "";
        } else {
            text = " " + this.to;
        }

        Display.setTitle(textBuilder.append(text).toString());
    }

    @Override
    public void onDisable() {
        try {
            Display.setTitle("More v2.4r");
            return;
        } catch (Exception exception) {
        }
        Display.setTitle("More v2.4r");
    }

    static {
        timeDisplayValue = new BoolValue("TimeDisplay", false);
        titleValue = new TextValue("Title", "Example title");
    }
}
