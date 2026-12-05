package net.ccbluex.liquidbounce.utils.item;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.features.module.modules.combat.ArmorStackCandidate;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

public class ArmorComparator extends MinecraftInstance implements Comparator {
    private static final IEnchantment[] the;
    private static final float[] be;
    private static final float[] and;
    private static final IEnchantment[] of;
    private static final float[] a;

    public static double the(double d, int intValue) {
        if (intValue >= 0) {
            BigDecimal bigDecimal = BigDecimal.valueOf(d);

            return ((Number)(bigDecimal = bigDecimal.setScale(intValue, RoundingMode.HALF_UP))).doubleValue();
        }
        throw new IllegalArgumentException();
    }

    public int the(ArmorStackCandidate matter2, ArmorStackCandidate matter3) {
        int intValue = Double.compare(ArmorComparator.the(this.the(matter3.and()), 3), ArmorComparator.the(this.the(matter2.and()), 3));
        if (intValue != 0) {
            return intValue;
        }

        int intValue2 = Double.compare(ArmorComparator.the(this.and(matter2.and()), 3), ArmorComparator.the(this.and(matter3.and()), 3));
        if (intValue2 != 0) {
            return intValue2;
        }

        int intValue3 = Integer.compare(ItemStackUtils.the(matter2.and()), ItemStackUtils.the(matter3.and()));
        if (intValue3 != 0) return intValue3;

        IItemArmor iItemArmor = matter2.and().getItem().asItemArmor();

        IItemArmor iItemArmor2 = matter3.and().getItem().asItemArmor();
        int intValue4 =
                Integer.compare(iItemArmor.getArmorMaterial().getDurability(iItemArmor.getArmorType()), iItemArmor2.getArmorMaterial().getDurability(iItemArmor2.getArmorType()));
        if (intValue4 == 0)
            return Integer.compare(iItemArmor.getArmorMaterial().getEnchantability(), iItemArmor2.getArmorMaterial().getEnchantability());
        return intValue4;
    }

    private float the(IItemStack iItemStack) {
        IItemArmor iItemArmor = iItemStack.getItem().asItemArmor();
        return this.the(iItemArmor.getArmorMaterial().getDamageReductionAmount(iItemArmor.getArmorType()), 0) * (1.0f - this.be(iItemStack));
    }

    private float the(int intValue, int intValue2) {
        return 1.0f - Math.min(20.0F, Math.max((float) intValue / 5.0F, (float) intValue - 1.0f / (2.0f + (float) intValue2 / 4.0F))) / 25.0F;
    }

    private float be(IItemStack iItemStack) {
        float f = 0.0f;
        int index = 0;
        for (; (index < the.length); ++index) {
            f += (float) ItemStackUtils.the(iItemStack, the[index]) * be[index] * and[index];
        }
        return f;
    }

    private float and(IItemStack iItemStack) {
        float f = 0.0f;
        int index = 0;
        for (; (index < of.length); ++index) {
            f += (float) ItemStackUtils.the(iItemStack, of[index]) * a[index];
        }
        return f;
    }

    public int compare(Object value, Object value2) {
        ArmorStackCandidate matter2 = (ArmorStackCandidate) value2;

        return this.the((ArmorStackCandidate) value, matter2);
    }

    static {
        IEnchantment[] iEnchantmentArray =
                new IEnchantment[] {
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.PROTECTION),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.PROJECTILE_PROTECTION),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.FIRE_PROTECTION),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.BLAST_PROTECTION)
                };

        the = iEnchantmentArray;
        float[] fArray = new float[] {1.5F, 0.4F, 0.39F, 0.38F};

        be = fArray;
        float[] fArray2 = new float[] {0.04F, 0.08F, 0.15F, 0.08F};

        and = fArray2;
        IEnchantment[] iEnchantmentArray2 =
                new IEnchantment[] {
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.FEATHER_FALLING),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.THORNS),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.RESPIRATION),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.AQUA_AFFINITY),
                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.UNBREAKING)
                };

        of = iEnchantmentArray2;
        float[] fArray3 = new float[] {3.0F, 1.0f, 0.1F, 0.05F, 0.01F};

        a = fArray3;
    }
}
