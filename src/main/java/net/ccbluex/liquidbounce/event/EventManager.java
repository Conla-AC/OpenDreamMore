package net.ccbluex.liquidbounce.event;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class EventManager {
    private HashMap<Class<? extends Event>, List<EventHook>> eventHooks;

    public final void registerListener(@NotNull Listenable listenable) {
        Intrinsics.checkParameterIsNotNull(listenable, "");
        Method[] declaredMethods = listenable.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int index = 0;

        for (; (index < length); index++) {
            Method method = declaredMethods[index];
            if (method.isAnnotationPresent(EventTarget.class)) {
                Intrinsics.checkExpressionValueIsNotNull(method, "");
                if (method.getParameterTypes().length == 1) {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }

                    Class type = method.getParameterTypes()[0];
                    if (type == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<out net.ccbluex.liquidbounce.event.Event>");
                    }

                    EventTarget annotation = method.getAnnotation(EventTarget.class);
                    Object eventHookListObject = this.eventHooks.getOrDefault(type, new ArrayList<>());
                    Intrinsics.checkExpressionValueIsNotNull(eventHookListObject, "");
                    List eventHookListObject2 = (List) eventHookListObject;
                    Intrinsics.checkExpressionValueIsNotNull(annotation, "");
                    eventHookListObject2.add(new EventHook(listenable, method, annotation));
                    this.eventHooks.put(type, eventHookListObject2);
                }
            }
        }
    }

    public final void unregisterListener(@NotNull Listenable listenable) {
        Intrinsics.checkParameterIsNotNull(listenable, "");

        Iterator iterator2 = ((Map) this.eventHooks).entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry;
            Map.Entry entry2 = entry = (Map.Entry) iterator2.next();

            Class eventClass = (Class) entry2.getKey();
            entry2 = entry;

            List list = (List) entry2.getValue();
            list.removeIf(new EventManager$the(listenable));

            ((Map) this.eventHooks).put(eventClass, list);
        }
        return;
    }

    public final void callEvent(@NotNull Event event2) {
        Intrinsics.checkParameterIsNotNull(event2, "");

        List list = (List) this.eventHooks.get(event2.getClass());
        if (list == null) {
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(list, "");

        // A listener may register or unregister listeners while handling this event.
        // Dispatch the current snapshot so every eligible listener receives it once.
        Iterator iterator2 = new ArrayList<EventHook>(list).iterator();
        while (iterator2.hasNext()) {
            EventHook eventHook = (EventHook) iterator2.next();
            try {
                if (!eventHook.getEventClass().handleEvents() && !eventHook.isIgnoreCondition()) {
                    continue;
                }

                eventHook.getMethod().invoke((Object) eventHook.getEventClass(), event2);
            } catch (Throwable throwable) {
                throwable.printStackTrace();
                continue;
            }
        }
        return;
    }

    public EventManager() {
        this.eventHooks = new HashMap();
    }
}
