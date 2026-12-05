package net.ccbluex.liquidbounce.api;

import com.mojang.authlib.GameProfile;
import java.util.Collection;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IExtractedFunctions {
    @Nullable
    public IBlock getBlockById(int intValue);

    public int getIdFromBlock(@NotNull IBlock block);

    public float getModifierForCreature(
            @Nullable IItemStack itemStack, @NotNull IEnumCreatureAttribute enumCreatureAttribute);

    @Nullable
    public IItem getObjectFromItemRegistry(@NotNull IResourceLocation resourceLocation);

    public void renderTileEntity(@NotNull ITileEntity tileEntity, float floatValue, int intValue);

    @Nullable
    public IBlock getBlockFromName(@NotNull String text);

    @Nullable
    public IItem getItemByName(@NotNull String text);

    @Nullable
    public IEnchantment getEnchantmentByLocation(@NotNull String text);

    @Nullable
    public IEnchantment getEnchantmentById(int intValue);

    @NotNull
    public Collection<IResourceLocation> getEnchantments();

    @NotNull
    public Collection<IResourceLocation> getItemRegistryKeys();

    @NotNull
    public Collection<IResourceLocation> getBlockRegistryKeys();

    public void disableStandardItemLighting();

    @NotNull
    public String formatI18n(@NotNull String text, String... strings);

    public void sessionServiceJoinServer(
            @NotNull GameProfile gameProfile, @NotNull String text, @NotNull String text2);

    @NotNull
    public IPotion getPotionById(int intValue);

    public void enableStandardItemLighting();

    @NotNull
    public String scoreboardFormatPlayerName(@Nullable ITeam team, @NotNull String text);

    public void disableFastRender();

    @NotNull
    public IIChatComponent jsonToComponent(@NotNull String text);

    public void setActiveTextureLightMapTexUnit();

    public void setActiveTextureDefaultTexUnit();

    @Nullable
    public IItem getItemById(int intValue);

    public int getIdFromItem(@NotNull IItem item);

    public boolean canAddItemToSlot(
            @NotNull ISlot slot, @NotNull IItemStack itemStack, boolean flag);
}
