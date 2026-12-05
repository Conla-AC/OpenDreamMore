package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "EnchantEffect",
        description = "Change Sword Color",
        category = ModuleCategory.RENDER)
public final class EnchantEffect extends Module {
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final IntegerValue alphaValue;
    private final BoolValue rainBowValue;

    @Nullable
    public final IntegerValue getRValue() {
        return this.rValue;
    }

    @Nullable
    public final BoolValue getRainBowValue() {
        return this.rainBowValue;
    }

    @Nullable
    public final IntegerValue getGValue() {
        return this.gValue;
    }

    @Nullable
    public final IntegerValue getBValue() {
        return this.bValue;
    }

    @Nullable
    public final IntegerValue getAlphaValue() {
        return this.alphaValue;
    }

    public EnchantEffect() {
        this.rValue = new IntegerValue("R", 0, 0, 255);
        this.gValue = new IntegerValue("G", 160, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
        this.alphaValue = new IntegerValue("Alpha", 255, 0, 255);
        this.rainBowValue = new BoolValue("RainBow", false);
    }
}
