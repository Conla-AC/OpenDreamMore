package net.ccbluex.liquidbounce.ui.client.hud.editor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.ccbluex.liquidbounce.utils.render.PrimitiveRenderer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public class ParticleField {
    private final List<MouseParticle> the;
    private final int be;
    private int and;
    private int of;

    public ParticleField(int intValue) {
        this.the = new ArrayList<MouseParticle>();
        this.be = intValue;
    }

    public void the(int intValue, int intValue2) {
        if (this.the.isEmpty()
                || this.and != Minecraft.func_71410_x().field_71443_c
                || this.of != Minecraft.func_71410_x().field_71440_d) {
            this.the.clear();
            this.the();
        }

        this.and = Minecraft.func_71410_x().field_71443_c;

        this.of = Minecraft.func_71410_x().field_71440_d;

        for (MouseParticle personal2 : this.the) {
            personal2.in();
            personal2.a();

            byte byteValue = 50;

            if (intValue >= personal2.the - byteValue
                    && intValue2 >= personal2.be - byteValue
                    && intValue <= personal2.the + byteValue
                    && intValue2 <= personal2.be + byteValue) {
                this.the.stream().filter(candidate -> ParticleField.the(personal2, byteValue, candidate)).forEach(candidate -> ParticleField.the(personal2, candidate));
            }

            PrimitiveRenderer.the(personal2.and(), personal2.of(), personal2.and, -1);
        }
    }

    private void the() {
        Random random = new Random();
        int intValue = 0;
        while (true) {
            if (intValue >= this.be) {
                return;
            }

            int field_71443_c = Minecraft.func_71410_x().field_71443_c;

            int field_71440_d = Minecraft.func_71410_x().field_71440_d;

            this.the.add(new MouseParticle(random.nextInt(field_71443_c), random.nextInt(field_71440_d)));
            ++intValue;
        }
    }

    private static void the(MouseParticle personal2, MouseParticle personal3) {
        float f = personal3.of();

        personal2.the(personal3.and(), f);
    }

    private static boolean the(MouseParticle personal2, int intValue, MouseParticle personal3) {
        if (!(personal3.and() > personal2.and())) return false;

        if (!(personal3.and() - personal2.and() < (float) intValue)) return false;

        if (!(personal2.and() - personal3.and() < (float) intValue)) return false;

        if (personal3.of() > personal2.of() && personal3.of() - personal2.of() < (float) intValue)
            return true;

        if (!(personal2.of() > personal3.of())) return false;

        return personal2.of() - personal3.of() < (float) intValue;
    }
}
