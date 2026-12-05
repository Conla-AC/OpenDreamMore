package net.ccbluex.liquidbounce.features.account;

import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.UserAuthentication;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import java.net.Proxy;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.SessionEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.net.MojangProfileResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MojangAuthenticator extends MinecraftInstance {
    public static final MojangAuthenticator the;

    @JvmStatic
    @NotNull
    public static final MojangAuthenticationResult the(
            @Nullable String username, @Nullable String password) {
        UserAuthentication userAuthentication = new YggdrasilAuthenticationService(Proxy.NO_PROXY, "").createUserAuthentication(Agent.MINECRAFT);
        if (userAuthentication == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication");
        }
        YggdrasilUserAuthentication yggdrasilUserAuthentication = (YggdrasilUserAuthentication) userAuthentication;
        yggdrasilUserAuthentication.setUsername(username);
        yggdrasilUserAuthentication.setPassword(password);
        try {
            yggdrasilUserAuthentication.logIn();
            GameProfile gameProfile = yggdrasilUserAuthentication.getSelectedProfile();
            Intrinsics.checkExpressionValueIsNotNull(gameProfile, "");

            String name = gameProfile.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "");
            GameProfile gameProfile3 = yggdrasilUserAuthentication.getSelectedProfile();
            Intrinsics.checkExpressionValueIsNotNull(gameProfile3, "");

            String text = ((Object) gameProfile3.getId()).toString();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            String authenticatedToken = yggdrasilUserAuthentication.getAuthenticatedToken();
            Intrinsics.checkExpressionValueIsNotNull(authenticatedToken, "");
            MinecraftInstance.mc.setSession(MinecraftInstance.classProvider.createSession(name, text, authenticatedToken, "mojang"));
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Event event2 = new SessionEvent();

            he2.getEventManager().callEvent(event2);
            return MojangAuthenticationResult.LOGGED;
        } catch (AuthenticationUnavailableException authenticationUnavailableException) {
            AuthenticationUnavailableException authenticationUnavailableException2 = authenticationUnavailableException;
            return MojangAuthenticationResult.NO_CONTACT;
        } catch (AuthenticationException authenticationException) {
            MojangAuthenticationResult center$the;

            AuthenticationException authenticationException2;
            String message = ((Throwable)(authenticationException2 = authenticationException)).getMessage();
            if (message == null) {
                Intrinsics.throwNpe();
            }
            if (!StringsKt__StringsKt.contains((CharSequence) message, "invalid username or password.", true)) {
                if (StringsKt__StringsKt.contains((CharSequence) message, "account migrated", true)) {
                    center$the = MojangAuthenticationResult.MIGRATED;
                    return center$the;
                }
            } else {

                center$the = MojangAuthenticationResult.INVALID_ACCOUNT_DATA;
                return center$the;
            }

            center$the = MojangAuthenticationResult.NO_CONTACT;
            return center$the;
        } catch (NullPointerException nullPointerException) {
            NullPointerException nullPointerException2 = nullPointerException;
            return MojangAuthenticationResult.WRONG_PASSWORD;
        }
    }

    @JvmStatic
    public static final void the(@Nullable String text) {
        if (text == null) {
            Intrinsics.throwNpe();
        }

        MojangProfileResolver site2 = MojangProfileResolver.the;
        MinecraftInstance.mc.setSession(MinecraftInstance.classProvider.createSession(text, site2.be(text), "-", "legacy"));
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Event event2 = new SessionEvent();

        he2.getEventManager().callEvent(event2);
    }

    private MojangAuthenticator() {}

    static {
        MojangAuthenticator center2;
        the = center2 = new MojangAuthenticator();
    }
}
