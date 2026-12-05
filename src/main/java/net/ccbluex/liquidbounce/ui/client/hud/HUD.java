package net.ccbluex.liquidbounce.ui.client.hud;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Armor;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Arraylist;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Effects;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Image;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Inventory;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.KeyBinds;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Model;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NewEffects;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NewRadar;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notifications;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Scoreboard;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.TabGUI;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Target;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Text;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

public class HUD extends MinecraftInstance {
    @NotNull private final List<AbstractHudElement> be;
    @NotNull private final List<Notification> and;
    @NotNull private static final Class<? extends AbstractHudElement>[] of;
    public static final HudFactory the;

    @NotNull
    public final List the() {
        return this.be;
    }

    @NotNull
    public final List be() {
        return this.and;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void render(boolean flag) {
        Iterable iterable = this.be;
        Comparator comparator = new HudElementPriorityComparator();
        Iterable sortedElements = CollectionsKt___CollectionsKt.sortedWith(iterable, comparator);
        Iterator iterator = sortedElements.iterator();
        while (iterator.hasNext()) {
            AbstractHudElement currentElement = (AbstractHudElement) iterator.next();
            GL11.glPushMatrix();
            if (!currentElement.the().of()) {
                GL11.glScalef(currentElement.be(), currentElement.be(), currentElement.be());
            }
            GL11.glTranslated(currentElement.of(), currentElement.a(), 0.0);
            try {
                currentElement.the(currentElement.you());
                if (flag) {
                    Border border2 = currentElement.in();
                    if (border2 != null) {
                        border2.draw();
                    }
                }
            } catch (Exception exception) {
                ClientUtils.getLogger().error("Something went wrong while drawing " + currentElement.and() + " element in HUD.", (Throwable) exception);
            }
            GL11.glPopMatrix();
        }
    }

    public final void and() {
        Iterator iterator2 = this.be.iterator();
        while (iterator2.hasNext()) {
            ((AbstractHudElement) iterator2.next()).with();
        }
        return;
    }

    public final void handleMouseClick(int intValue, int intValue2, int intValue3) {
        for (AbstractHudElement abstractHudElement : this.be) {
            abstractHudElement.the(intValue / abstractHudElement.be() - abstractHudElement.of(), intValue2 / abstractHudElement.be() - abstractHudElement.a(), intValue3);
        }

        if (intValue3 == 0) {
            for (AbstractHudElement abstractHudElement2 :
                    CollectionsKt___CollectionsKt.reversed(this.be)) {
                if (abstractHudElement2.the(intValue / abstractHudElement2.be() - abstractHudElement2.of(), intValue2 / abstractHudElement2.be() - abstractHudElement2.a())) {
                    abstractHudElement2.the(true);
                    this.be.remove(abstractHudElement2);
                    this.be.add(abstractHudElement2);
                    break;
                }
            }
        }
    }

    public final void of() {
        Iterator iterator2 = this.be.iterator();
        while (iterator2.hasNext()) {
            ((AbstractHudElement) iterator2.next()).the(false);
        }
        return;
    }

    public final void handleMouseMove(int intValue, int intValue2) {
        if (!MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) return;
        IMinecraft iMinecraft = MinecraftInstance.mc;
        Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");
        IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(iMinecraft);

        Iterator iterator2 = this.be.iterator();
        while (true) {
            float f;
            float floatValue;
            float floatValue2;
            float floatValue3;
            AbstractHudElement able2;

            float floatValue4;

            float floatValue5;
            float floatValue6;

            Border border;
            AbstractHudElement able3;

            int intValue3;
            if ((intValue3 = iterator2.hasNext() ? 1 : 0) == 0 && intValue3 == 0) return;
            AbstractHudElement able4 = able2 = (AbstractHudElement) iterator2.next();
            float floatValue7 = (float) intValue / able4.be();
            AbstractHudElement able5 = able2;
            float floatValue8 = (float) intValue2 / able5.be();
            float floatValue9 = able2.have();
            float floatValue10 = able2.it();
            able2.be(floatValue7);
            able2.and(floatValue8);
            if (!able2.to()) continue;
            floatValue4 = floatValue7 - floatValue9;
            floatValue3 = floatValue8 - floatValue10;
            float floatValue11 = floatValue4 - 0.0f;
            int intValue4 = floatValue11 == 0.0f ? 0 : (floatValue11 < 0.0f ? -1 : 1);
            if (intValue4 == 0 && floatValue3 == 0.0f) continue;
            if ((border = (able3 = able2).in()) == null) continue;

            floatValue2 = border.be();

            floatValue6 = border.of();

            float floatValue12 = Math.min(floatValue2, floatValue6) + 1.0f;

            floatValue6 = border.and();

            floatValue = border.a();

            floatValue2 = Math.min(floatValue6, floatValue) + 1.0f;

            floatValue = border.be();

            floatValue5 = border.of();

            floatValue6 = Math.max(floatValue, floatValue5) - 1.0f;

            floatValue5 = border.and();

            f = border.a();

            floatValue = Math.max(floatValue5, f) - 1.0f;
            AbstractHudElement able11 = able2;
            floatValue5 = (float) iScaledResolution.getScaledWidth() / able11.be();
            AbstractHudElement able12 = able2;
            f = (float) iScaledResolution.getScaledHeight() / able12.be();

            if (!(!(able2.of() + (double) floatValue12 + (double) floatValue4 >= 0.0)
                            && !(floatValue4 > 0.0f)
                    || !(able2.of() + (double) floatValue6 + (double) floatValue4
                                    <= (double) floatValue5)
                            && !(floatValue4 < 0.0f))) {
                double d = floatValue4;

                able2.the(d);
            }

            if (!(able2.a() + (double) floatValue2 + (double) floatValue3 >= 0.0)
                    && !(floatValue3 > 0.0f)) continue;

            if (!(able2.a() + (double) floatValue + (double) floatValue3 <= (double) f)
                    && !(floatValue3 < 0.0f)) continue;
            double d = floatValue3;

            able2.be(d);
        }
    }

    public final void handleKey(char c, int intValue) {
        Iterator iterator2 = this.be.iterator();
        while (iterator2.hasNext()) {
            ((AbstractHudElement) iterator2.next()).the(c, intValue);
        }
        return;
    }

    @NotNull
    public final HUD the(@NotNull AbstractHudElement able2) {
        Intrinsics.checkParameterIsNotNull(able2, "");

        this.be.add(able2);

        able2.with();
        return this;
    }

    @NotNull
    public final HUD be(@NotNull AbstractHudElement able2) {
        Intrinsics.checkParameterIsNotNull(able2, "");

        able2.recoveredMethod_ca378a2b6897();

        this.be.remove(able2);
        return this;
    }

    public final void a() {
        Iterator iterator2 = this.be.iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                this.be.clear();
                return;
            }

            ((AbstractHudElement) iterator2.next()).recoveredMethod_ca378a2b6897();
        }
    }

    public final boolean the(@NotNull Notification notification) {
        AbstractHudElement able2;
        Iterable iterable;

        Intrinsics.checkParameterIsNotNull(notification, "");

        iterable = this.be;

        if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator iterator2 = iterable.iterator();
        do {
            if (!iterator2.hasNext()) {
                return false;
            }

            able2 = (AbstractHudElement) iterator2.next();
        } while (!(able2 instanceof Notifications));

        return this.and.add(notification);
    }

    public final boolean be(@NotNull Notification notification) {
        Intrinsics.checkParameterIsNotNull(notification, "");

        return this.and.remove(notification);
    }

    public HUD() {
        List list;
        HUD hUD = this;

        this.be = list = (List) new ArrayList();
        hUD = this;

        this.and = list = (List) new ArrayList();
    }

    static {
        the = new HudFactory(null);
        Class[] classArray =
                new Class[] {
                    Armor.class,
                    Arraylist.class,
                    Effects.class,
                    Inventory.class,
                    Image.class,
                    Model.class,
                    NewEffects.class,
                    Notifications.class,
                    KeyBinds.class,
                    TabGUI.class,
                    Text.class,
                    Scoreboard.class,
                    Target.class,
                    NewRadar.class
                };

        of = classArray;
    }

    public static final Class[] in() {
        return of;
    }

    @JvmStatic
    @NotNull
    public static final HUD to() {
        return the.be();
    }
}
