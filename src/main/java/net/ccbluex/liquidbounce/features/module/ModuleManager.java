package net.ccbluex.liquidbounce.features.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.KeyEvent;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.modules.combat.Aimbot;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoArmor;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoBow;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoClicker;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoHead;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoPot;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoRunaway;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoSoup;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoWeapon;
import net.ccbluex.liquidbounce.features.module.modules.combat.BowAimbot;
import net.ccbluex.liquidbounce.features.module.modules.combat.Criticals;
import net.ccbluex.liquidbounce.features.module.modules.combat.FastBow;
import net.ccbluex.liquidbounce.features.module.modules.combat.HitBox;
import net.ccbluex.liquidbounce.features.module.modules.combat.Ignite;
import net.ccbluex.liquidbounce.features.module.modules.combat.KbHelper;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillFix;
import net.ccbluex.liquidbounce.features.module.modules.combat.NoFriends;
import net.ccbluex.liquidbounce.features.module.modules.combat.SuperKnockback;
import net.ccbluex.liquidbounce.features.module.modules.combat.TNTBlock;
import net.ccbluex.liquidbounce.features.module.modules.combat.TeleportHit;
import net.ccbluex.liquidbounce.features.module.modules.combat.Trigger;
import net.ccbluex.liquidbounce.features.module.modules.combat.Velocity;
import net.ccbluex.liquidbounce.features.module.modules.exploit.AbortBreaking;
import net.ccbluex.liquidbounce.features.module.modules.exploit.AntiHunger;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Clip;
import net.ccbluex.liquidbounce.features.module.modules.exploit.ConsoleSpammer;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Damage;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Disabler;
import net.ccbluex.liquidbounce.features.module.modules.exploit.ForceUnicodeChat;
import net.ccbluex.liquidbounce.features.module.modules.exploit.ItemTeleport;
import net.ccbluex.liquidbounce.features.module.modules.exploit.KeepContainer;
import net.ccbluex.liquidbounce.features.module.modules.exploit.NoPitchLimit;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Phase;
import net.ccbluex.liquidbounce.features.module.modules.exploit.PingSpoof;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Plugins;
import net.ccbluex.liquidbounce.features.module.modules.exploit.PortalMenu;
import net.ccbluex.liquidbounce.features.module.modules.exploit.ServerCrasher;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Teleport;
import net.ccbluex.liquidbounce.features.module.modules.exploit.VehicleOneHit;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytAntiVoid;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytBlink;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytDisabler;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytGapple;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytGetName;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytNoFucker;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytNoHurt;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytNoLagBack;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytSpeed;
import net.ccbluex.liquidbounce.features.module.modules.hyt.HytVelocity;
import net.ccbluex.liquidbounce.features.module.modules.hyt.Scaffold2;
import net.ccbluex.liquidbounce.features.module.modules.hyt.ScaffoldHelper;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.features.module.modules.misc.AtAllProvider;
import net.ccbluex.liquidbounce.features.module.modules.misc.ComponentOnHover;
import net.ccbluex.liquidbounce.features.module.modules.misc.HYTJoin4v4;
import net.ccbluex.liquidbounce.features.module.modules.misc.HYTParty;
import net.ccbluex.liquidbounce.features.module.modules.misc.MidClick;
import net.ccbluex.liquidbounce.features.module.modules.misc.MoreChecker;
import net.ccbluex.liquidbounce.features.module.modules.misc.NameProtect;
import net.ccbluex.liquidbounce.features.module.modules.misc.NoRotateSet;
import net.ccbluex.liquidbounce.features.module.modules.misc.ResourcePackSpoof;
import net.ccbluex.liquidbounce.features.module.modules.misc.Spammer;
import net.ccbluex.liquidbounce.features.module.modules.misc.Teams;
import net.ccbluex.liquidbounce.features.module.modules.misc.Test;
import net.ccbluex.liquidbounce.features.module.modules.misc.Title;
import net.ccbluex.liquidbounce.features.module.modules.movement.AirLadder;
import net.ccbluex.liquidbounce.features.module.modules.movement.BufferSpeed;
import net.ccbluex.liquidbounce.features.module.modules.movement.FastClimb;
import net.ccbluex.liquidbounce.features.module.modules.movement.FastStairs;
import net.ccbluex.liquidbounce.features.module.modules.movement.Fly;
import net.ccbluex.liquidbounce.features.module.modules.movement.Freeze;
import net.ccbluex.liquidbounce.features.module.modules.movement.HighJump;
import net.ccbluex.liquidbounce.features.module.modules.movement.IceSpeed;
import net.ccbluex.liquidbounce.features.module.modules.movement.InventoryMove;
import net.ccbluex.liquidbounce.features.module.modules.movement.LiquidWalk;
import net.ccbluex.liquidbounce.features.module.modules.movement.LongJump;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoC03s;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoClip;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoJumpDelay;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoSlow;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoWeb;
import net.ccbluex.liquidbounce.features.module.modules.movement.Parkour;
import net.ccbluex.liquidbounce.features.module.modules.movement.SafeWalk;
import net.ccbluex.liquidbounce.features.module.modules.movement.Sneak;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.features.module.modules.movement.Sprint;
import net.ccbluex.liquidbounce.features.module.modules.movement.Step;
import net.ccbluex.liquidbounce.features.module.modules.movement.Strafe;
import net.ccbluex.liquidbounce.features.module.modules.movement.WallClimb;
import net.ccbluex.liquidbounce.features.module.modules.player.AntiAFK;
import net.ccbluex.liquidbounce.features.module.modules.player.AntiCactus;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoFish;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoL;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoLeave;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoRespawn;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoSave;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoTool;
import net.ccbluex.liquidbounce.features.module.modules.player.Blink;
import net.ccbluex.liquidbounce.features.module.modules.player.Eagle;
import net.ccbluex.liquidbounce.features.module.modules.player.FastUse;
import net.ccbluex.liquidbounce.features.module.modules.player.InventoryCleaner;
import net.ccbluex.liquidbounce.features.module.modules.player.NoFall;
import net.ccbluex.liquidbounce.features.module.modules.player.PotionSaver;
import net.ccbluex.liquidbounce.features.module.modules.player.Reach;
import net.ccbluex.liquidbounce.features.module.modules.player.Regen;
import net.ccbluex.liquidbounce.features.module.modules.render.Animations;
import net.ccbluex.liquidbounce.features.module.modules.render.AntiBlind;
import net.ccbluex.liquidbounce.features.module.modules.render.AutoGG;
import net.ccbluex.liquidbounce.features.module.modules.render.BlockESP;
import net.ccbluex.liquidbounce.features.module.modules.render.BlockOverlay;
import net.ccbluex.liquidbounce.features.module.modules.render.BlurSettings;
import net.ccbluex.liquidbounce.features.module.modules.render.Breadcrumbs;
import net.ccbluex.liquidbounce.features.module.modules.render.CameraClip;
import net.ccbluex.liquidbounce.features.module.modules.render.Chams;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomBlur;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomFont;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomHUD;
import net.ccbluex.liquidbounce.features.module.modules.render.ESP;
import net.ccbluex.liquidbounce.features.module.modules.render.EnchantEffect;
import net.ccbluex.liquidbounce.features.module.modules.render.FreeCam;
import net.ccbluex.liquidbounce.features.module.modules.render.Fullbright;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.features.module.modules.render.ItemESP;
import net.ccbluex.liquidbounce.features.module.modules.render.NameTags;
import net.ccbluex.liquidbounce.features.module.modules.render.NoBob;
import net.ccbluex.liquidbounce.features.module.modules.render.NoFOV;
import net.ccbluex.liquidbounce.features.module.modules.render.NoHurtCam;
import net.ccbluex.liquidbounce.features.module.modules.render.NoScoreboard;
import net.ccbluex.liquidbounce.features.module.modules.render.NoSwing;
import net.ccbluex.liquidbounce.features.module.modules.render.Projectiles;
import net.ccbluex.liquidbounce.features.module.modules.render.ProphuntESP;
import net.ccbluex.liquidbounce.features.module.modules.render.Rotations;
import net.ccbluex.liquidbounce.features.module.modules.render.StorageESP;
import net.ccbluex.liquidbounce.features.module.modules.render.TNTESP;
import net.ccbluex.liquidbounce.features.module.modules.render.Tracers;
import net.ccbluex.liquidbounce.features.module.modules.render.TrueSight;
import net.ccbluex.liquidbounce.features.module.modules.render.XRay;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestAura;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestStealer;
import net.ccbluex.liquidbounce.features.module.modules.world.CivBreak;
import net.ccbluex.liquidbounce.features.module.modules.world.FastBreak;
import net.ccbluex.liquidbounce.features.module.modules.world.FastPlace;
import net.ccbluex.liquidbounce.features.module.modules.world.Fucker;
import net.ccbluex.liquidbounce.features.module.modules.world.Liquids;
import net.ccbluex.liquidbounce.features.module.modules.world.NoSlowBreak;
import net.ccbluex.liquidbounce.features.module.modules.world.Nuker;
import net.ccbluex.liquidbounce.features.module.modules.world.Scaffold;
import net.ccbluex.liquidbounce.features.module.modules.world.ScaffoldFix;
import net.ccbluex.liquidbounce.features.module.modules.world.SpeedMine;
import net.ccbluex.liquidbounce.features.module.modules.world.Timer;
import net.ccbluex.liquidbounce.features.module.modules.world.Tower;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ModuleManager implements Listenable {
    @NotNull private final TreeSet<Module> modules;
    private final HashMap<Class<?>, Module> moduleClassMap;

    @NotNull
    public final TreeSet<Module> getModules() {
        return this.modules;
    }

    public final void registerBuiltInModules() {
        this.registerModules(
                HytDisabler.class,
                HytNoLagBack.class,
                Scaffold2.class,
                CustomBlur.class,
                ScaffoldHelper.class,
                KillAura.class,
                KbHelper.class,
                AutoSave.class,
                CustomColor.class,
                AutoGG.class,
                AutoL.class,
                HytAntiVoid.class,
                AntiHunger.class,
                HytGapple.class,
                HytNoFucker.class,
                HytGetName.class,
                CustomFont.class,
                KillFix.class,
                ScaffoldFix.class,
                CustomHUD.class,
                Title.class,
                AutoArmor.class,
                AutoBow.class,
                AutoRunaway.class,
                AutoPot.class,
                AutoSoup.class,
                AutoWeapon.class,
                BowAimbot.class,
                Criticals.class,
                Trigger.class,
                Fly.class,
                ClickGUI.class,
                HighJump.class,
                InventoryMove.class,
                LiquidWalk.class,
                SafeWalk.class,
                WallClimb.class,
                Strafe.class,
                Sprint.class,
                Teams.class,
                NoRotateSet.class,
                ChestStealer.class,
                Scaffold.class,
                CivBreak.class,
                Tower.class,
                FastBreak.class,
                FastPlace.class,
                ESP.class,
                HytNoHurt.class,
                HytSpeed.class,
                NoSlow.class,
                Velocity.class,
                Speed.class,
                Tracers.class,
                NameTags.class,
                FastUse.class,
                Teleport.class,
                Fullbright.class,
                ItemESP.class,
                StorageESP.class,
                Projectiles.class,
                NoClip.class,
                Nuker.class,
                PingSpoof.class,
                FastClimb.class,
                Disabler.class,
                Step.class,
                AutoRespawn.class,
                AutoTool.class,
                NoWeb.class,
                Spammer.class,
                IceSpeed.class,
                Regen.class,
                NoFall.class,
                Blink.class,
                NameProtect.class,
                NoHurtCam.class,
                MidClick.class,
                XRay.class,
                Timer.class,
                Sneak.class,
                FreeCam.class,
                Aimbot.class,
                Eagle.class,
                HitBox.class,
                AntiCactus.class,
                Plugins.class,
                ConsoleSpammer.class,
                LongJump.class,
                Parkour.class,
                FastBow.class,
                AutoClicker.class,
                NoBob.class,
                BlockOverlay.class,
                NoFriends.class,
                BlockESP.class,
                Chams.class,
                Clip.class,
                Phase.class,
                ServerCrasher.class,
                NoFOV.class,
                FastStairs.class,
                TNTBlock.class,
                InventoryCleaner.class,
                TrueSight.class,
                AntiBlind.class,
                NoSwing.class,
                Breadcrumbs.class,
                AbortBreaking.class,
                PotionSaver.class,
                CameraClip.class,
                KillAura2.class,
                NoC03s.class,
                Ignite.class,
                NoPitchLimit.class,
                Liquids.class,
                AtAllProvider.class,
                AirLadder.class,
                TeleportHit.class,
                ForceUnicodeChat.class,
                ItemTeleport.class,
                BufferSpeed.class,
                SuperKnockback.class,
                ProphuntESP.class,
                AutoFish.class,
                Damage.class,
                Freeze.class,
                KeepContainer.class,
                VehicleOneHit.class,
                Reach.class,
                Rotations.class,
                NoJumpDelay.class,
                AntiAFK.class,
                HUD.class,
                MoreChecker.class,
                AutoLeave.class,
                TNTESP.class,
                ComponentOnHover.class,
                ResourcePackSpoof.class,
                NoSlowBreak.class,
                PortalMenu.class,
                EnchantEffect.class,
                SpeedMine.class,
                AutoHead.class,
                Animations.class,
                Test.class,
                BlurSettings.class,
                HytBlink.class,
                HytVelocity.class);
        Module module7 = NoScoreboard.the;

        this.registerModule(module7);
        Module module8 = Fucker.the;

        this.registerModule(module8);
        Module module9 = ChestAura.the;

        this.registerModule(module9);
        Module module10 = HYTParty.be;

        this.registerModule(module10);
        Module module11 = HYTJoin4v4.the;

        this.registerModule(module11);
        Module module12 = AntiBot.the;

        this.registerModule(module12);
    }

    public final void registerModule(@NotNull Module module) {
        Intrinsics.checkParameterIsNotNull(module, "");

        if (!module.isSupported()) {
            return;
        }

        Collection collection = this.modules;

        collection.add(module);

        ((Map) this.moduleClassMap).put(module.getClass(), module);

        this.registerModuleCommand(module);
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Listenable listenable = module;

        he2.getEventManager().registerListener(listenable);
    }

    private final void registerModule(Class type) {
        try {
            Object t = type.newInstance();
            Intrinsics.checkExpressionValueIsNotNull(t, "");

            this.registerModule((Module) t);
        } catch (Throwable throwable) {
            Throwable throwable2 = throwable;

            StringBuilder textBuilder = new StringBuilder();

            String name = type.getName();

            StringBuilder textBuilder2 = textBuilder.append("Failed to load module: ").append(name);
            Class<?> type2 = throwable2.getClass();
            String name2 = type2.getName();

            StringBuilder textBuilder3 = textBuilder2.append(" (").append(name2);

            String message = throwable2.getMessage();

            StringBuilder textBuilder4 = textBuilder3.append(": ").append(message);
            ClientUtils.getLogger().error(((Object) textBuilder4.append(')')).toString());
        }
    }

    @SafeVarargs
    public final void registerModules(@NotNull Class... classes) {
        Intrinsics.checkParameterIsNotNull(classes, "");

        int length = classes.length;
        int index = 0;
        for (; (index < length); index++) {
            this.registerModule(classes[index]);
        }
    }

    public final void clearModules() {
        this.modules.clear();

        this.moduleClassMap.clear();
    }

    public final void unregisterModule(@NotNull Module module) {
        Intrinsics.checkParameterIsNotNull(module, "");

        this.modules.remove(module);

        this.moduleClassMap.remove(module.getClass());
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Listenable listenable = module;

        he2.getEventManager().unregisterListener(listenable);
    }

    public final void registerModuleCommand(@NotNull Module module) {
        Intrinsics.checkParameterIsNotNull(module, "");

        List list = module.getValues();
        if (!list.isEmpty()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Command command = new ModuleCommand(module, list);

            he2.getCommandManager().the(command);
            return;
        }
    }

    @NotNull
    public final Module requireModule(@NotNull Class type) {
        Intrinsics.checkParameterIsNotNull(type, "");

        Object v = this.moduleClassMap.get(type);
        if (v == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(v, "");
        return (Module) v;
    }

    @NotNull
    public final Module getModule(@NotNull Class type) {
        Intrinsics.checkParameterIsNotNull(type, "");

        return this.requireModule(type);
    }

    @Nullable
    public final Module getModule(@Nullable String text) {
        for (Module module2 : this.modules) {
            if (StringsKt__StringsJVMKt.equals(module2.getName(), text, true)) {
                return module2;
            }
        }
        return null;
    }

    @EventTarget
    private final void onKey(KeyEvent keyEvent) {
        Iterable iterable = this.modules;

        ArrayList valueList = new ArrayList();

        for (Object value : iterable) {
            if (((Module) value).getKeyBind() == keyEvent.getKey()) {
                valueList.add(value);
            }
        }

        iterable = valueList;

        Iterator iterator = iterable.iterator();

        while (true) {
            if ((byte) (iterator.hasNext() ? 1 : 0) == 0) {
                return;
            }

            ((Module) iterator.next()).toggle();
        }
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    public ModuleManager() {
        this.modules = new TreeSet(ModuleNameComparator.the);

        this.moduleClassMap = new HashMap();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Listenable listenable = this;

        he2.getEventManager().registerListener(listenable);
    }
}
