package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreObjective;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomHUD;
import net.ccbluex.liquidbounce.render.PrimitiveRenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.utils.render.UiBlurRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Scoreboard")
public final class Scoreboard extends AbstractHudElement {
    private final IntegerValue textRValue;
    private final IntegerValue textGValue;
    private final IntegerValue textBValue;
    private final IntegerValue backgroundRValue;
    private final IntegerValue backgroundGValue;
    private final IntegerValue backgroundBValue;
    private final IntegerValue backgroundAlphaValue;
    private final BoolValue shadowValue;
    private final FloatValue shadowStrengthValue;
    private final ListValue shadowColorValue;
    private final IntegerValue shadowRedValue;
    private final IntegerValue shadowGreenValue;
    private final IntegerValue shadowBlueValue;
    private final BoolValue blurValue;
    private final BoolValue rectValue;
    private final ListValue rectColorValue;
    private final IntegerValue rectRValue;
    private final IntegerValue rectGValue;
    private final IntegerValue rectBValue;
    private final IntegerValue rectAlphaValue;
    private final ListValue serverIpValue;
    private final BoolValue noPointsValue;
    private final FontValue fontValue;
    private final String[] his;

    @Nullable
    @Override
    public Border you() {
        final IFontRenderer fontRenderer = (IFontRenderer) this.fontValue.get();
        final int rgb = this.at().getRGB();
        this.they().getRGB();
        final String $this$equals = (String) this.rectColorValue.get();
        final int rgb2 =
                new Color(
                                ((Number) this.rectRValue.get()).intValue(),
                                ((Number) this.rectGValue.get()).intValue(),
                                ((Number) this.rectBValue.get()).intValue(),
                                ((Number) this.rectAlphaValue.get()).intValue()).getRGB();
        final IWorldClient theWorld = MinecraftInstance.mc.getTheWorld();
        if (theWorld == null) {
            Intrinsics.throwNpe();
        }
        final IScoreboard scoreboard = theWorld.getScoreboard();
        IScoreObjective objectiveInDisplaySlot = null;

        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }
        final ITeam playersTeam = scoreboard.getPlayersTeam(thePlayer.getName());
        if (playersTeam != null) {
            final int colorIndex = playersTeam.getChatFormat().getColorIndex();
            if (colorIndex >= 0) {
                objectiveInDisplaySlot = scoreboard.getObjectiveInDisplaySlot(3 + colorIndex);
            }
        }
        IScoreObjective scoreObjective;
        IScoreObjective objectiveInDisplaySlot2;
        if ((objectiveInDisplaySlot2 = scoreObjective = objectiveInDisplaySlot) == null) {
            scoreObjective = objectiveInDisplaySlot2 = scoreboard.getObjectiveInDisplaySlot(1);
        }
        if (objectiveInDisplaySlot2 != null) {
            final IScoreObjective scoreObjective2 = scoreObjective;
            final IScoreboard scoreboard3 = scoreObjective2.getScoreboard();
            final Collection<IScore> sortedScores = scoreboard3.getSortedScores(scoreObjective2);
            final ArrayList<Object> arrayList = Lists.newArrayList((Iterable<?>) Iterables.filter((Iterable<? extends Object>) sortedScores, ScoreboardEntryFilter.the));
            Collection collection;
            if (arrayList.size() > 15) {
                final ArrayList<Object> arrayList2 = Lists.newArrayList((Iterable<?>) Iterables.skip((Iterable<? extends Object>) arrayList, sortedScores.size() - 15));
                Intrinsics.checkExpressionValueIsNotNull(arrayList2, "");
                collection = arrayList2;
            } else {
                final ArrayList value = arrayList;
                Intrinsics.checkExpressionValueIsNotNull(value, "");
                collection = value;
            }
            final List<IScore> list = (List<IScore>) (ArrayList<?>) collection;
            int $this$coerceAtLeast = fontRenderer.getStringWidth(scoreObjective2.getDisplayName());
            for (final IScore score : list) {
                $this$coerceAtLeast =
                        RangesKt___RangesKt.coerceAtLeast(
                                $this$coerceAtLeast,
                                fontRenderer.getStringWidth(
                                        recoveredMethod_416f8c42a10a().scoreboardFormatPlayerName(scoreboard3.getPlayersTeam(score.getPlayerName()), score.getPlayerName())
                                                + ": "
                                                + WEnumChatFormatting.RED
                                                + score.getScorePoints()));
            }
            final int intValue = list.size() * fontRenderer.getFontHeight();
            final int intValue2 = -$this$coerceAtLeast - 3 - (this.rectValue.get() ? 3 : 0);

            if ((boolean) this.shadowValue.get()) {
                GL11.glTranslated(-this.of(), -this.a(), 0.0);
                GL11.glScalef(1.0f, 1.0f, 1.0f);
                GL11.glPushMatrix();
                UiBlurRenderer.the.the(
                        ((Number) this.shadowStrengthValue.get()).floatValue(),
                        new ScoreboardTextRenderCallback(this, intValue2, intValue, fontRenderer),
                        new ScoreboardBackgroundRenderCallback(this, intValue2, intValue, fontRenderer));
                GL11.glPopMatrix();
                GL11.glScalef(this.be(), this.be(), this.be());
                GL11.glTranslated(this.of(), this.a(), 0.0);
            }
            ShapeRenderer.the(
                    intValue2 - 7.0F,
                    -5.0F,
                    -intValue2 + 16.0F,
                    intValue + fontRenderer.getFontHeight() + 10.0F,
                    ((Number) CustomColor.it.get()).floatValue(),
                    ColorBlendUtils.the(
                            new Color(
                                    ((Number) CustomColor.of.get()).intValue(),
                                    ((Number) CustomColor.a.get()).intValue(),
                                    ((Number) CustomColor.in.get()).intValue(),
                                    ((Number) CustomColor.have.get()).intValue()),
                            0.85F),
                    new Color(
                            ((Number) CustomColor.the.get()).intValue(),
                            ((Number) CustomColor.be.get()).intValue(),
                            ((Number) CustomColor.and.get()).intValue(),
                            ((Number) CustomColor.to.get()).intValue()),
                    new Color(
                            ((Number) CustomColor.of.get()).intValue(),
                            ((Number) CustomColor.a.get()).intValue(),
                            ((Number) CustomColor.in.get()).intValue(),
                            ((Number) CustomColor.have.get()).intValue()),
                    new Color(
                            ((Number) CustomColor.the.get()).intValue(),
                            ((Number) CustomColor.be.get()).intValue(),
                            ((Number) CustomColor.and.get()).intValue(),
                            ((Number) CustomColor.to.get()).intValue()));
            if (this.blurValue.get()) {
                GL11.glTranslated(-this.of(), -this.a(), 0.0);
                PrimitiveRenderUtils.the((float) this.of() + intValue2 - 7.0F, (float) this.a() - 5.0F, -intValue2 + 16.0F, intValue + fontRenderer.getFontHeight() + 10.0F, 3);
                GL11.glTranslated(this.of(), this.a(), 0.0);
            }
            final Iterable iterable = list;
            int intValue3 = 0;
            for (final Object next : iterable) {
                final int intValue4 = intValue3;
                intValue3++;

                if (intValue4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }

                final IScore score2 = (IScore) next;

                String scoreboardFormatPlayerName =
                        recoveredMethod_416f8c42a10a().scoreboardFormatPlayerName(scoreboard3.getPlayersTeam(score2.getPlayerName()), score2.getPlayerName());
                final String text = "" + WEnumChatFormatting.RED + score2.getScorePoints();
                final int intValue5 = 5 - (this.rectValue.get() ? 4 : 0);
                final int intValue6 = intValue - intValue4 * fontRenderer.getFontHeight();
                GlStateManager.func_179117_G();
                int rgb3 = rgb;
                final String s = (String) CustomHUD.be.get();
                if (!ListValue.the(this.serverIpValue, "none", false, 2, null)) {
                    final String[] his = this.his;
                    final int length = his.length;
                    int i = 0;
                    while (i < length) {
                        if (!StringsKt__StringsKt.contains(scoreboardFormatPlayerName, his[i], true)) {
                            i++;
                        } else {
                            final String s2 = (String) this.serverIpValue.get();
                            if (s2 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                            final String lowerCase = s2.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");

                            String value2;

                            switch (lowerCase) {
                                case "clientname":
                                    {
                                        value2 = String.valueOf(s);
                                        break;
                                    }
                                default:
                                    {
                                        value2 = "LiYing";

                                        break;
                                    }
                            }

                            scoreboardFormatPlayerName = value2;
                            rgb3 = ColorUtils.rainbow().getRGB();
                            break;
                        }
                    }
                }
                if (!(boolean) CustomHUD.and.get()) {
                    UiFontCatalog.and.be(scoreboardFormatPlayerName, intValue2, (double) intValue6, rgb3);
                } else {
                    UiFontCatalog.and.be(scoreboardFormatPlayerName, intValue2, (double) intValue6, rgb3);
                }

                if (!(boolean) this.noPointsValue.get()) {
                    UiFontCatalog.be.and(text, (float)(intValue5 - fontRenderer.getStringWidth(text)), (float) intValue6, rgb);
                }
                if (intValue4 == list.size() - 1) {
                    final String displayName = scoreObjective2.getDisplayName();
                    GlStateManager.func_179117_G();
                    if (!(boolean) CustomHUD.and.get()) {
                        UiFontCatalog.and.and(
                                displayName,
                                (float)
                                        (intValue2
                                                + $this$coerceAtLeast / 2
                                                - fontRenderer.getStringWidth(displayName) / 2),
                                (float) (intValue6 - fontRenderer.getFontHeight()),
                                rgb);
                    } else {
                        UiFontCatalog.and.and(
                                displayName,
                                (float)
                                        (intValue2
                                                + $this$coerceAtLeast / 2
                                                - fontRenderer.getStringWidth(displayName) / 2),
                                (float) (intValue6 - fontRenderer.getFontHeight()),
                                rgb);
                    }
                }

                if ((boolean) this.rectValue.get()) {
                    RenderUtilities.of(
                            2.0f,
                            (intValue4 == list.size() - 1) ? (-2.0F) : ((float) intValue6),
                            (intValue4 == 0)
                                    ? ((float) fontRenderer.getFontHeight())
                                    : (intValue6 + fontRenderer.getFontHeight() * 2.0f),
                            5.0F,
                            StringsKt__StringsJVMKt.equals($this$equals, "Rainbow", true)
                                    ? ColorUtils.rainbow(intValue4).getRGB()
                                    : rgb2);
                }
            }
            final float floatValue = -(float) $this$coerceAtLeast - 10.0F;
            final boolean booleanValue4 = (boolean) this.rectValue.get();
            return new Border(floatValue - (booleanValue4 ? 3 : 0), (-5.0F), 9.0F, intValue + (float) fontRenderer.getFontHeight() + 5);
        }
        return null;
    }

    private final Color they() {
        Color color;

        Number number = (Number) ((Value) this.backgroundRValue).get();

        Number number2 = (Number) ((Value) this.backgroundGValue).get();

        Number number3 = (Number) ((Value) this.backgroundBValue).get();

        Number number4 = (Number) ((Value) this.backgroundAlphaValue).get();
        color = new Color(number.intValue(), number2.intValue(), number3.intValue(), number4.intValue());
        return color;
    }

    private final Color at() {
        Number number = (Number) ((Value) this.textRValue).get();

        Number number2 = (Number) ((Value) this.textGValue).get();

        Number number3 = (Number) ((Value) this.textBValue).get();
        return new Color(number.intValue(), number2.intValue(), number3.intValue());
    }

    private static HudAnchor checkedEverything(HudAnchor value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        return value;
    }

    public Scoreboard(double d, double doubleValue, float f, @NotNull HudAnchor everything2) {
        super(d, doubleValue, f, checkedEverything(everything2));

        this.textRValue = new IntegerValue("Text-R", 255, 0, 255);
        this.textGValue = new IntegerValue("Text-G", 255, 0, 255);
        this.textBValue = new IntegerValue("Text-B", 255, 0, 255);
        this.backgroundRValue = new IntegerValue("Background-R", 0, 0, 255);
        this.backgroundGValue = new IntegerValue("Background-G", 0, 0, 255);
        this.backgroundBValue = new IntegerValue("Background-B", 0, 0, 255);
        this.backgroundAlphaValue = new IntegerValue("Background-Alpha", 95, 0, 255);
        this.shadowValue = new BoolValue("Shadow", false);
        this.shadowStrengthValue = new FloatValue("Shadow-Strength", 0.0f, 0.0f, 30.0F);
        this.shadowColorValue = new ListValue("Shadow-Color", new String[] {"Background", "Custom"}, "Background");
        this.shadowRedValue = new IntegerValue("Shadow-Red", 0, 0, 255);
        this.shadowGreenValue = new IntegerValue("Shadow-Green", 111, 0, 255);
        this.shadowBlueValue = new IntegerValue("Shadow-Blue", 255, 0, 255);
        this.blurValue = new BoolValue("Blur", true);
        this.rectValue = new BoolValue("Rect", false);
        this.rectColorValue = new ListValue("Rect-Color", new String[] {"Custom", "Rainbow"}, "Custom");
        this.rectRValue = new IntegerValue("Rect-R", 0, 0, 255);
        this.rectGValue = new IntegerValue("Rect-G", 111, 0, 255);
        this.rectBValue = new IntegerValue("Rect-B", 255, 0, 255);
        this.rectAlphaValue = new IntegerValue("Rect-Alpha", 255, 0, 255);
        this.serverIpValue = new ListValue("ServerIp", new String[] {"None", "ClientName"}, "ClientName");
        this.noPointsValue = new BoolValue("NoPoints", false);
        IFontRenderer iFontRenderer = FontCatalog.the;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
        this.fontValue = new FontValue("Font", iFontRenderer);

        this.his =
                new String[] {
                    ".ac",
                    ".academy",
                    ".accountant",
                    ".accountants",
                    ".actor",
                    ".adult",
                    ".ag",
                    ".agency",
                    ".ai",
                    ".airforce",
                    ".am",
                    ".amsterdam",
                    ".apartments",
                    ".app",
                    ".archi",
                    ".army",
                    ".art",
                    ".asia",
                    ".associates",
                    ".at",
                    ".attorney",
                    ".au",
                    ".auction",
                    ".auto",
                    ".autos",
                    ".baby",
                    ".band",
                    ".bar",
                    ".barcelona",
                    ".bargains",
                    ".bayern",
                    ".be",
                    ".beauty",
                    ".beer",
                    ".berlin",
                    ".best",
                    ".bet",
                    ".bid",
                    ".bike",
                    ".bingo",
                    ".bio",
                    ".biz",
                    ".biz.pl",
                    ".black",
                    ".blog",
                    ".blue",
                    ".boats",
                    ".boston",
                    ".boutique",
                    ".build",
                    ".builders",
                    ".business",
                    ".buzz",
                    ".bz",
                    ".ca",
                    ".cab",
                    ".cafe",
                    ".camera",
                    ".camp",
                    ".capital",
                    ".car",
                    ".cards",
                    ".care",
                    ".careers",
                    ".cars",
                    ".casa",
                    ".cash",
                    ".casino",
                    ".catering",
                    ".cc",
                    ".center",
                    ".ceo",
                    ".ch",
                    ".charity",
                    ".chat",
                    ".cheap",
                    ".church",
                    ".city",
                    ".cl",
                    ".claims",
                    ".cleaning",
                    ".clinic",
                    ".clothing",
                    ".cloud",
                    ".club",
                    ".cn",
                    ".co",
                    ".co.in",
                    ".co.jp",
                    ".co.kr",
                    ".co.nz",
                    ".co.uk",
                    ".co.za",
                    ".coach",
                    ".codes",
                    ".coffee",
                    ".college",
                    ".com",
                    ".com.ag",
                    ".com.au",
                    ".com.br",
                    ".com.bz",
                    ".com.cn",
                    ".com.co",
                    ".com.es",
                    ".com.mx",
                    ".com.pe",
                    ".com.ph",
                    ".com.pl",
                    ".com.ru",
                    ".com.tw",
                    ".community",
                    ".company",
                    ".computer",
                    ".condos",
                    ".construction",
                    ".consulting",
                    ".contact",
                    ".contractors",
                    ".cooking",
                    ".cool",
                    ".country",
                    ".coupons",
                    ".courses",
                    ".credit",
                    ".creditcard",
                    ".cricket",
                    ".cruises",
                    ".cymru",
                    ".cz",
                    ".dance",
                    ".date",
                    ".dating",
                    ".de",
                    ".deals",
                    ".degree",
                    ".delivery",
                    ".democrat",
                    ".dental",
                    ".dentist",
                    ".design",
                    ".dev",
                    ".diamonds",
                    ".digital",
                    ".direct",
                    ".directory",
                    ".discount",
                    ".dk",
                    ".doctor",
                    ".dog",
                    ".domains",
                    ".download",
                    ".earth",
                    ".education",
                    ".email",
                    ".energy",
                    ".engineer",
                    ".engineering",
                    ".enterprises",
                    ".equipment",
                    ".es",
                    ".estate",
                    ".eu",
                    ".events",
                    ".exchange",
                    ".expert",
                    ".exposed",
                    ".express",
                    ".fail",
                    ".faith",
                    ".family",
                    ".fan",
                    ".fans",
                    ".farm",
                    ".fashion",
                    ".film",
                    ".finance",
                    ".financial",
                    ".firm.in",
                    ".fish",
                    ".fishing",
                    ".fit",
                    ".fitness",
                    ".flights",
                    ".florist",
                    ".fm",
                    ".football",
                    ".forsale",
                    ".foundation",
                    ".fr",
                    ".fun",
                    ".fund",
                    ".furniture",
                    ".futbol",
                    ".fyi",
                    ".gallery",
                    ".games",
                    ".garden",
                    ".gay",
                    ".gen.in",
                    ".gg",
                    ".gifts",
                    ".gives",
                    ".glass",
                    ".global",
                    ".gmbh",
                    ".gold",
                    ".golf",
                    ".graphics",
                    ".gratis",
                    ".green",
                    ".gripe",
                    ".group",
                    ".gs",
                    ".guide",
                    ".guru",
                    ".hair",
                    ".haus",
                    ".health",
                    ".healthcare",
                    ".hockey",
                    ".holdings",
                    ".holiday",
                    ".homes",
                    ".horse",
                    ".hospital",
                    ".host",
                    ".house",
                    ".idv.tw",
                    ".immo",
                    ".immobilien",
                    ".in",
                    ".inc",
                    ".ind.in",
                    ".industries",
                    ".info",
                    ".info.pl",
                    ".ink",
                    ".institute",
                    ".insure",
                    ".international",
                    ".investments",
                    ".io",
                    ".irish",
                    ".ist",
                    ".istanbul",
                    ".it",
                    ".jetzt",
                    ".jewelry",
                    ".jobs",
                    ".jp",
                    ".kaufen",
                    ".kim",
                    ".kitchen",
                    ".kiwi",
                    ".kr",
                    ".la",
                    ".land",
                    ".law",
                    ".lawyer",
                    ".lease",
                    ".legal",
                    ".lgbt",
                    ".life",
                    ".lighting",
                    ".limited",
                    ".limo",
                    ".live",
                    ".llc",
                    ".loan",
                    ".loans",
                    ".london",
                    ".love",
                    ".ltd",
                    ".ltda",
                    ".luxury",
                    ".maison",
                    ".makeup",
                    ".management",
                    ".market",
                    ".marketing",
                    ".mba",
                    ".me",
                    ".me.uk",
                    ".media",
                    ".melbourne",
                    ".memorial",
                    ".men",
                    ".menu",
                    ".miami",
                    ".mobi",
                    ".moda",
                    ".moe",
                    ".money",
                    ".monster",
                    ".mortgage",
                    ".motorcycles",
                    ".movie",
                    ".ms",
                    ".mx",
                    ".nagoya",
                    ".name",
                    ".navy",
                    ".ne.kr",
                    ".net",
                    ".net.ag",
                    ".net.au",
                    ".net.br",
                    ".net.bz",
                    ".net.cn",
                    ".net.co",
                    ".net.in",
                    ".net.nz",
                    ".net.pe",
                    ".net.ph",
                    ".net.pl",
                    ".net.ru",
                    ".network",
                    ".news",
                    ".ninja",
                    ".nl",
                    ".no",
                    ".nom.co",
                    ".nom.es",
                    ".nom.pe",
                    ".nrw",
                    ".nyc",
                    ".okinawa",
                    ".one",
                    ".onl",
                    ".online",
                    ".org",
                    ".org.ag",
                    ".org.au",
                    ".org.cn",
                    ".org.es",
                    ".org.in",
                    ".org.nz",
                    ".org.pe",
                    ".org.ph",
                    ".org.pl",
                    ".org.ru",
                    ".org.uk",
                    ".page",
                    ".paris",
                    ".partners",
                    ".parts",
                    ".party",
                    ".pe",
                    ".pet",
                    ".ph",
                    ".photography",
                    ".photos",
                    ".pictures",
                    ".pink",
                    ".pizza",
                    ".pl",
                    ".place",
                    ".plumbing",
                    ".plus",
                    ".poker",
                    ".porn",
                    ".press",
                    ".pro",
                    ".productions",
                    ".promo",
                    ".properties",
                    ".protection",
                    ".pub",
                    ".pw",
                    ".quebec",
                    ".quest",
                    ".racing",
                    ".re.kr",
                    ".realestate",
                    ".recipes",
                    ".red",
                    ".rehab",
                    ".reise",
                    ".reisen",
                    ".rent",
                    ".rentals",
                    ".repair",
                    ".report",
                    ".republican",
                    ".rest",
                    ".restaurant",
                    ".review",
                    ".reviews",
                    ".rich",
                    ".rip",
                    ".rocks",
                    ".rodeo",
                    ".ru",
                    ".run",
                    ".ryukyu",
                    ".sale",
                    ".salon",
                    ".sarl",
                    ".school",
                    ".schule",
                    ".science",
                    ".se",
                    ".security",
                    ".services",
                    ".sex",
                    ".sg",
                    ".sh",
                    ".shiksha",
                    ".shoes",
                    ".shop",
                    ".shopping",
                    ".show",
                    ".singles",
                    ".site",
                    ".ski",
                    ".skin",
                    ".soccer",
                    ".social",
                    ".software",
                    ".solar",
                    ".solutions",
                    ".space",
                    ".storage",
                    ".store",
                    ".stream",
                    ".studio",
                    ".study",
                    ".style",
                    ".supplies",
                    ".supply",
                    ".support",
                    ".surf",
                    ".surgery",
                    ".sydney",
                    ".systems",
                    ".tax",
                    ".taxi",
                    ".team",
                    ".tech",
                    ".technology",
                    ".tel",
                    ".tennis",
                    ".theater",
                    ".theatre",
                    ".tienda",
                    ".tips",
                    ".tires",
                    ".today",
                    ".tokyo",
                    ".tools",
                    ".tours",
                    ".town",
                    ".toys",
                    ".top",
                    ".trade",
                    ".training",
                    ".travel",
                    ".tube",
                    ".tv",
                    ".tw",
                    ".uk",
                    ".university",
                    ".uno",
                    ".us",
                    ".vacations",
                    ".vegas",
                    ".ventures",
                    ".vet",
                    ".viajes",
                    ".video",
                    ".villas",
                    ".vin",
                    ".vip",
                    ".vision",
                    ".vodka",
                    ".vote",
                    ".voto",
                    ".voyage",
                    ".wales",
                    ".watch",
                    ".webcam",
                    ".website",
                    ".wedding",
                    ".wiki",
                    ".win",
                    ".wine",
                    ".work",
                    ".works",
                    ".world",
                    ".ws",
                    ".wtf",
                    ".xxx",
                    ".xyz",
                    ".yachts",
                    ".yoga",
                    ".yokohama",
                    ".zone",
                    "花雨庭",
                    "855712180"
                };
    }

    public Scoreboard(
            double d,
            double doubleValue,
            float f,
            HudAnchor everything2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (intValue & 1) != 0 ? 5.0D : d,
                (intValue & 2) != 0 ? 0.0 : doubleValue,
                (intValue & 4) != 0 ? 1.0f : f,
                (intValue & 8) != 0
                        ? new HudAnchor(HudHorizontalAnchor.RIGHT, HudVerticalAnchor.MIDDLE)
                        : everything2);
    }

    public Scoreboard() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    public static final IExtractedFunctions recoveredMethod_416f8c42a10a() {
        return MinecraftInstance.functions;
    }

    public static final ListValue the(Scoreboard expect2) {
        return expect2.shadowColorValue;
    }

    public static final IntegerValue be(Scoreboard expect2) {
        return expect2.backgroundRValue;
    }

    public static final IntegerValue and(Scoreboard expect2) {
        return expect2.backgroundGValue;
    }

    public static final IntegerValue of(Scoreboard expect2) {
        return expect2.backgroundBValue;
    }

    public static final IntegerValue a(Scoreboard expect2) {
        return expect2.shadowRedValue;
    }

    public static final IntegerValue in(Scoreboard expect2) {
        return expect2.shadowGreenValue;
    }

    public static final IntegerValue to(Scoreboard expect2) {
        return expect2.shadowBlueValue;
    }
}
