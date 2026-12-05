package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import java.lang.reflect.Field;
import java.util.Collection;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.RegistryNamespaced;
import net.minecraft.util.registry.RegistryNamespacedDefaultedByKey;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ExtractedFunctionsImpl implements IExtractedFunctions {
    private static Field fastRenderField;
    public static final ExtractedFunctionsImpl INSTANCE;

    @Override
    @Nullable
    public IBlock getBlockById(int id) {
        BlockImpl blockImpl;
        Block block = Block.func_149729_e(id);
        if (block != null) {
            blockImpl = new BlockImpl(block);
        } else {
            blockImpl = null;
        }
        return blockImpl;
    }

    @Override
    public int getIdFromBlock(@NotNull IBlock block) {
        Intrinsics.checkParameterIsNotNull(block, "");

        return Block.func_149682_b(((BlockImpl) block).getWrapped());
    }

    @Override
    public float getModifierForCreature(
            @Nullable IItemStack heldItem, @NotNull IEnumCreatureAttribute creatureAttribute) {
        ItemStack itemStack;

        Object $this$unwrap$iv;
        Intrinsics.checkParameterIsNotNull(creatureAttribute, "");

        if (heldItem != null) {
            $this$unwrap$iv = heldItem;

            IItemStack iItemStack2 = (IItemStack) $this$unwrap$iv;
            if (iItemStack2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ItemStackImpl");
            }
            itemStack = ((ItemStackImpl) iItemStack2).getWrapped();
        } else {
            itemStack = null;
        }
        $this$unwrap$iv = creatureAttribute;

        return EnchantmentHelper.func_152377_a(itemStack, ((EnumCreatureAttributeImpl) $this$unwrap$iv).getWrapped());
    }

    @Nullable
    @Override
    public IItem getObjectFromItemRegistry(@NotNull IResourceLocation res) {
        Intrinsics.checkParameterIsNotNull(res, "");
        RegistryNamespaced field_150901_e = Item.field_150901_e;

        Item item = (Item) field_150901_e.func_82594_a(((ResourceLocationImpl) res).getWrapped());
        IItem item2;
        if (item != null) {
            item2 = new ItemImpl<>(item);
        } else {
            item2 = null;
        }

        return item2;
    }

    @Override
    public void renderTileEntity(
            @NotNull ITileEntity tileEntity, float partialTicks, int destroyStage) {
        Intrinsics.checkParameterIsNotNull(tileEntity, "");

        TileEntityRendererDispatcher.field_147556_a.func_180546_a(((TileEntityImpl) tileEntity).getWrapped(), partialTicks, destroyStage);
    }

    @Override
    @Nullable
    public IBlock getBlockFromName(@NotNull String name) {
        IBlock block2;
        Intrinsics.checkParameterIsNotNull(name, "");
        Block block = Block.func_149684_b(name);
        if (block != null) {
            block2 = new BlockImpl(block);
        } else {
            block2 = null;
        }
        return block2;
    }

    @Override
    @Nullable
    public IItem getItemByName(@NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "");
        Object value;
        try {
            value = Items.class.getField(name).get(null);
        } catch (NoSuchFieldException | IllegalAccessException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
        if (value == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.Item");
        }
        Item $this$wrap$iv = (Item) value;

        return new ItemImpl<Item>($this$wrap$iv);
    }

    @Override
    @Nullable
    public IEnchantment getEnchantmentByLocation(@NotNull String location) {
        IEnchantment iEnchantment;
        Intrinsics.checkParameterIsNotNull(location, "");
        Enchantment enchantment = Enchantment.func_180305_b(location);
        if (enchantment != null) {
            iEnchantment = new EnchantmentImpl(enchantment);
        } else {
            iEnchantment = null;
        }
        return iEnchantment;
    }

    @Override
    @Nullable
    public IEnchantment getEnchantmentById(int enchantID) {
        IEnchantment iEnchantment;
        Enchantment enchantment = Enchantment.func_185262_c(enchantID);
        if (enchantment != null) {
            iEnchantment = new EnchantmentImpl(enchantment);
        } else {
            iEnchantment = null;
        }
        return iEnchantment;
    }

    @Override
    @NotNull
    public Collection<IResourceLocation> getEnchantments() {
        RegistryNamespaced<ResourceLocation, Enchantment> registryNamespaced = Enchantment.field_185264_b;
        Intrinsics.checkExpressionValueIsNotNull(registryNamespaced, "");
        return new WrappedCollection(registryNamespaced.func_148742_b(), ExtractedFunctionsImpl$getEnchantments$1.INSTANCE, ExtractedFunctionsImpl$getEnchantments$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<IResourceLocation> getItemRegistryKeys() {
        RegistryNamespaced<ResourceLocation, Item> registryNamespaced = Item.field_150901_e;
        Intrinsics.checkExpressionValueIsNotNull(registryNamespaced, "");
        return new WrappedCollection(
                registryNamespaced.func_148742_b(),
                ExtractedFunctionsImpl$getItemRegistryKeys$1.INSTANCE,
                ExtractedFunctionsImpl$getItemRegistryKeys$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<IResourceLocation> getBlockRegistryKeys() {
        RegistryNamespacedDefaultedByKey<ResourceLocation, Block> registryNamespacedDefaultedByKey = Block.field_149771_c;
        Intrinsics.checkExpressionValueIsNotNull(registryNamespacedDefaultedByKey, "");
        return new WrappedCollection(
                registryNamespacedDefaultedByKey.func_148742_b(),
                ExtractedFunctionsImpl$getBlockRegistryKeys$1.INSTANCE,
                ExtractedFunctionsImpl$getBlockRegistryKeys$2.INSTANCE);
    }

    @Override
    public void disableStandardItemLighting() {
        RenderHelper.func_74518_a();
    }

    @Override
    @NotNull
    public String formatI18n(@NotNull String key, String... values) {
        Intrinsics.checkParameterIsNotNull(key, "");
        Intrinsics.checkParameterIsNotNull(values, "");
        String text = I18n.func_135052_a(key, values);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public void sessionServiceJoinServer(
            @NotNull GameProfile profile, @NotNull String token, @NotNull String sessionHash) {
        Intrinsics.checkParameterIsNotNull(profile, "");
        Intrinsics.checkParameterIsNotNull(token, "");
        Intrinsics.checkParameterIsNotNull(sessionHash, "");
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        try {
            minecraft.func_152347_ac().joinServer(profile, token, sessionHash);
        } catch (AuthenticationException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    @Override
    @NotNull
    public IPotion getPotionById(int potionID) {
        Potion potion = Potion.func_188412_a(potionID);
        if (potion == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(potion, "");

        return new PotionImpl(potion);
    }

    @Override
    public void enableStandardItemLighting() {
        RenderHelper.func_74519_b();
    }

    @Override
    @NotNull
    public String scoreboardFormatPlayerName(
            @Nullable ITeam scorePlayerTeam, @NotNull String playerName) {
        Team team;
        Intrinsics.checkParameterIsNotNull(playerName, "");

        if (scorePlayerTeam != null) {
            if (scorePlayerTeam == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.TeamImpl");
            }
            team = ((TeamImpl) scorePlayerTeam).getWrapped();
        } else {
            team = null;
        }
        String text = ScorePlayerTeam.func_96667_a(team, playerName);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public void disableFastRender() {
        try {
            Field fastRenderer = fastRenderField;
            if (fastRenderer != null) {
                if (!fastRenderer.isAccessible()) {
                    fastRenderer.setAccessible(true);
                }
                fastRenderer.setBoolean(Minecraft.func_71410_x().field_71474_y, false);
            }
        } catch (IllegalAccessException illegalAccessException) {
            // empty catch block
        }
    }

    @Override
    @NotNull
    public IIChatComponent jsonToComponent(@NotNull String toString) {
        Intrinsics.checkParameterIsNotNull(toString, "");
        ITextComponent iTextComponent = ITextComponent.Serializer.func_150699_a(toString);
        if (iTextComponent == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");

        return new IChatComponentImpl(iTextComponent);
    }

    @Override
    public void setActiveTextureLightMapTexUnit() {
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
    }

    @Override
    public void setActiveTextureDefaultTexUnit() {
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }

    @Override
    @Nullable
    public IItem getItemById(int id) {
        Item item = Item.func_150899_d(id);
        Intrinsics.checkExpressionValueIsNotNull(item, "");

        return new ItemImpl<Item>(item);
    }

    @Override
    public int getIdFromItem(@NotNull IItem sb) {
        Intrinsics.checkParameterIsNotNull(sb, "");

        return Item.func_150891_b(((ItemImpl) sb).getWrapped());
    }

    @Override
    public boolean canAddItemToSlot(
            @NotNull ISlot slotIn, @NotNull IItemStack stack, boolean stackSizeMatters) {
        Intrinsics.checkParameterIsNotNull(slotIn, "");
        Intrinsics.checkParameterIsNotNull(stack, "");
        Object $this$unwrap$iv = slotIn;

        Slot slot = ((SlotImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = stack;

        return Container.func_94527_a(slot, ((ItemStackImpl) $this$unwrap$iv).getWrapped(), stackSizeMatters);
    }

    private ExtractedFunctionsImpl() {}

    static {
        ExtractedFunctionsImpl extractedFunctionsImpl;
        INSTANCE = extractedFunctionsImpl = new ExtractedFunctionsImpl();
        try {
            Field declaredField;
            fastRenderField = declaredField = GameSettings.class.getDeclaredField("ofFastRender");
            Field field2 = declaredField;
            Intrinsics.checkExpressionValueIsNotNull(field2, "");
            if (!field2.isAccessible()) {
                declaredField.setAccessible(true);
            }
        } catch (NoSuchFieldException noSuchFieldException) {
            // empty catch block
        }
    }
}
