package net.ccbluex.liquidbounce.ui.client.hud.editor;

import java.util.Random;
import net.ccbluex.liquidbounce.utils.render.PrimitiveRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
class MouseParticle {
    public float the;
    public float be;
    public final float and;
    private final float of;
    private final float a;
    private int in;
    private int to;

    MouseParticle(int intValue, int intValue2) {
        this.of = new Random().nextInt(5);

        this.a = new Random().nextInt(5);
        this.the = intValue;
        this.be = intValue2;
        this.and = this.to();
    }

    private float the(float f) {
        return 1.02F * (1.0f - f) + 1.0f * f;
    }

    private float be(float f) {
        return 1.02F + f * -0.01999998F;
    }

    void the(float f, float floatValue) {
        PrimitiveRenderer.the(this.and(), this.of(), f, floatValue);
    }

    public int the() {
        return this.in;
    }

    public void the(int intValue) {
        this.in = intValue;
    }

    public int be() {
        return this.to;
    }

    public void be(int intValue) {
        this.to = intValue;
    }

    public float and() {
        return this.the;
    }

    public void and(int intValue) {
        float f = intValue;

        this.the = f;
    }

    public float of() {
        return this.be;
    }

    public void of(int intValue) {
        float f = intValue;

        this.be = f;
    }

    void a() {
        int intValue = 0;
        for (; (intValue <= 64); ++intValue) {
            float f = (float) intValue / 64.0F;

            if (this.the(f) != this.be(f)) {
                this.be = this.be - f;

                this.the = this.the - f;
            }
        }
        return;
    }

    void in() {
        Minecraft minecraft = Minecraft.func_71410_x();
        ScaledResolution scaledResolution = new ScaledResolution(minecraft);

        this.be = this.be + this.of;

        this.the = this.the + this.a;

        if (this.be > (float) minecraft.field_71440_d) {
            this.be = 1.0f;
        }

        if (this.the > (float) minecraft.field_71443_c) {
            this.the = 1.0f;
        }

        if (this.the < 1.0f) {
            float floatValue = scaledResolution.func_78326_a();

            this.the = floatValue;
        }

        if (this.be < 1.0f) {
            float floatValue2 = scaledResolution.func_78328_b();

            this.be = floatValue2;
        }
    }

    private float to() {
        return (float) (0.30000001192092896D + Math.random() * 1.2999999523162842D);
    }
}
