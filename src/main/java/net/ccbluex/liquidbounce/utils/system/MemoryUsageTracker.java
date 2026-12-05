package net.ccbluex.liquidbounce.utils.system;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryUsage;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.auth.RemoteCredentialValidator;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.minecraft.client.Minecraft;

@ProtectionMarkerOf
public class MemoryUsageTracker implements Listenable {
    public static float the;
    public static float be;

    public static float the() {
        return the / be;
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    @EventTarget
    public void the(UpdateEvent updateEvent) {
        MemoryUsage memoryUsage = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();

        the = (float) memoryUsage.getMax() / 1048576.0F;

        be = (float) memoryUsage.getUsed() / 1048576.0F;
        if (!(Minecraft.func_71410_x().field_71439_g == null
                || LiquidBounce.getAccountCredentials() != null
                        && RemoteCredentialValidator.isAccountEntitled())) {
            Minecraft.func_71410_x().func_71400_g();
        }
    }

    static {
        the = 0.0f;
        be = 0.0f;
    }
}
