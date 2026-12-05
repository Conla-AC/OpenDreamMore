package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.Random;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;

@ModuleInfo(
        name = "Spammer",
        description = "Spams the chat with a given message.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public class Spammer extends Module {
    private final IntegerValue the;
    private final IntegerValue be;
    private final TextValue messageValue;
    private final BoolValue customValue;
    private final Stopwatch a;
    private long in;

    public Spammer() {
        this.the = new Spammer$MaxDelayValue(this, "MaxDelay", 1000, 0, 5000);
        this.be = new Spammer$MinDelayValue(this, "MinDelay", 500, 0, 5000);
        this.messageValue = new TextValue("Message", "More Client | liquidbounce(.net) | CCBlueX on yt");
        this.customValue = new BoolValue("Custom", false);
        this.a = new Stopwatch();

        Integer intValue = (Integer) ((Value) this.be).get();

        Integer intValue2 = (Integer) ((Value) this.the).get();
        this.in = DualClockTimer.the(((Number) intValue).intValue(), ((Number) intValue2).intValue());
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        if (this.a.the(this.in)) {
            String text;
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();

            if (!((Boolean) ((Value) this.customValue).get()).booleanValue()) {
                text = "" + (String)((Value) this.messageValue).get() + " >" + RandomUtils.be(5 + new Random().nextInt(5)) + "<";
            } else {
                text = this.the((String) ((Value) this.messageValue).get());
            }
            player.sendChatMessage(text);

            this.a.the();

            Integer intValue = (Integer) ((Value) this.be).get();

            Integer intValue2 = (Integer) ((Value) this.the).get();

            this.in = DualClockTimer.the(((Number) intValue).intValue(), ((Number) intValue2).intValue());
        }
    }

    private String the(String text) {
        Random random = new Random();
        while (text.contains("%f")) {
            text = "" + text.substring(0, text.indexOf("%f")) + random.nextFloat() + text.substring(text.indexOf("%f") + "%f".length());
        }
        while (text.contains("%i")) {
            text = "" + text.substring(0, text.indexOf("%i")) + random.nextInt(10000) + text.substring(text.indexOf("%i") + "%i".length());
        }
        while (text.contains("%s")) {
            text = "" + text.substring(0, text.indexOf("%s")) + RandomUtils.be(random.nextInt(8) + 1) + text.substring(text.indexOf("%s") + "%s".length());
        }
        while (text.contains("%ss")) {
            text = "" + text.substring(0, text.indexOf("%ss")) + RandomUtils.be(random.nextInt(4) + 1) + text.substring(text.indexOf("%ss") + "%ss".length());
        }
        while (true) {
            if (!text.contains("%ls")) {
                return text;
            }

            text = "" + text.substring(0, text.indexOf("%ls")) + RandomUtils.be(random.nextInt(15) + 1) + text.substring(text.indexOf("%ls") + "%ls".length());
        }
    }

    public static IntegerValue the(Spammer spammer) {
        return spammer.be;
    }

    public static long the(Spammer spammer, long l) {
        spammer.in = l;
        return l;
    }

    public static IntegerValue be(Spammer spammer) {
        return spammer.the;
    }
}
