package net.ccbluex.liquidbounce.utils.player;

import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;

public class HorizontalMotionUtils extends MinecraftInstance {
    public static GuiIngame the;
    public static IEnumFacing be;

    public static void the(double d) {
        Minecraft.func_71410_x().field_71439_g.field_70159_w = -Math.sin(MovementUtils.have()) * d;
        Minecraft.func_71410_x().field_71439_g.field_70179_y = Math.cos(MovementUtils.have()) * d;
    }
}
