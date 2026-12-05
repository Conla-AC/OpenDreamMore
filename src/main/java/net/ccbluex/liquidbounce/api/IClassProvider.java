package net.ccbluex.liquidbounce.api;

import com.mojang.authlib.GameProfile;
import io.netty.buffer.ByteBuf;
import java.awt.image.BufferedImage;
import java.io.File;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.enums.StatType;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityOtherPlayerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IThreadDownloadImageData;
import net.ccbluex.liquidbounce.api.minecraft.client.render.WIImageBuffer;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.IDynamicTexture;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IGlStateManager;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.vertex.IVertexBuffer;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IGameSettings;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.nbt.IJsonToNBT;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagDouble;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagString;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketAnimation;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketClientStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCloseWindow;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketHeldItemChange;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketKeepAlive;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerBlockPlacement;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerPosLook;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerTryToUseItem;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketResourcePackStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.ISession;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.ccbluex.liquidbounce.api.util.WrappedCreativeTabs;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IClassProvider {
    @NotNull
    public ITessellator getTessellatorInstance();

    @NotNull
    public IJsonToNBT getJsonToNBTInstance();

    @NotNull
    public IResourceLocation createResourceLocation(@NotNull String text);

    @NotNull
    public IThreadDownloadImageData createThreadDownloadImageData(
            @Nullable File file,
            @NotNull String text,
            @Nullable IResourceLocation resourceLocation,
            @NotNull WIImageBuffer wiImageBuffer);

    @NotNull
    public IPacketBuffer createPacketBuffer(@NotNull ByteBuf byteBuf);

    @NotNull
    public IIChatComponent createChatComponentText(@NotNull String text);

    @NotNull
    public IClickEvent createClickEvent(@NotNull IClickEvent.WAction wAction, @NotNull String text);

    @NotNull
    public IGuiTextField createGuiTextField(
            int intValue,
            @NotNull IFontRenderer fontRenderer,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5);

    @NotNull
    public IGuiTextField createGuiPasswordField(
            int intValue,
            @NotNull IFontRenderer fontRenderer,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5);

    @NotNull
    public IGuiButton createGuiButton(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            @NotNull String text);

    @NotNull
    public IGuiButton createGuiButton(
            int intValue, int intValue2, int intValue3, @NotNull String text);

    @NotNull
    public ISession createSession(
            @NotNull String text,
            @NotNull String text2,
            @NotNull String text3,
            @NotNull String text4);

    @NotNull
    public IDynamicTexture createDynamicTexture(@NotNull BufferedImage bufferedImage);

    @NotNull
    public IEntity createEntityLightningBolt(
            @NotNull IWorld world,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            boolean flag);

    @NotNull
    public IItem createItem();

    @NotNull
    public IItemStack createItemStack(@NotNull IItem item, int intValue, int intValue2);

    @NotNull
    public IItemStack createItemStack(@NotNull IItem item);

    @NotNull
    public IItemStack createItemStack(@NotNull IBlock block);

    @NotNull
    public IAxisAlignedBB createAxisAlignedBB(
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            double doubleValue5,
            double doubleValue6);

    @NotNull
    public IScaledResolution createScaledResolution(@NotNull IMinecraft minecraft);

    @NotNull
    public INBTTagCompound createNBTTagCompound();

    @NotNull
    public INBTTagList createNBTTagList();

    @NotNull
    public INBTTagString createNBTTagString(@NotNull String text);

    @NotNull
    public INBTTagDouble createNBTTagDouble(double doubleValue);

    @NotNull
    public IEntityOtherPlayerMP createEntityOtherPlayerMP(
            @NotNull IWorldClient worldClient, @NotNull GameProfile gameProfile);

    @NotNull
    public IPotionEffect createPotionEffect(int intValue, int intValue2, int intValue3);

    @NotNull
    public IGuiScreen createGuiOptions(
            @NotNull IGuiScreen guiScreen, @NotNull IGameSettings gameSettings);

    @NotNull
    public IGuiScreen createGuiSelectWorld(@NotNull IGuiScreen guiScreen);

    @NotNull
    public IGuiScreen createGuiMultiplayer(@NotNull IGuiScreen guiScreen);

    @NotNull
    public IGuiScreen createGuiModList(@NotNull IGuiScreen guiScreen);

    @NotNull
    public IGuiScreen createGuiConnecting(
            @NotNull IGuiScreen guiScreen,
            @NotNull IMinecraft minecraft,
            @NotNull IServerData serverData);

    @NotNull
    public ICPacketPlayerBlockPlacement createCPacketPlayerBlockPlacement(
            @NotNull WBlockPos wBlockPos,
            int intValue,
            @Nullable IItemStack itemStack,
            float floatValue,
            float floatValue2,
            float floatValue3);

    @NotNull
    public ICPacketHeldItemChange createCPacketHeldItemChange(int intValue);

    @SupportsMinecraftVersions(value = {MinecraftVersion.MC_1_12})
    @NotNull
    public ICPacketPlayerTryToUseItem createCPacketPlayerBlockPlacement(
            @NotNull WEnumHand wEnumHand);

    @NotNull
    public ICPacketPlayerPosLook createCPacketPlayerPosLook(
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            float floatValue,
            float floatValue2,
            boolean flag);

    @NotNull
    public ICPacketClientStatus createCPacketClientStatus(
            @NotNull ICPacketClientStatus.WEnumState wEnumState);

    @NotNull
    public IPacket createCPacketPlayerDigging(
            @NotNull ICPacketPlayerDigging.WAction wAction,
            @NotNull WBlockPos wBlockPos,
            @NotNull IEnumFacing enumFacing);

    @NotNull
    public ICPacketPlayer createCPacketPlayerPosition(
            double doubleValue, double doubleValue2, double doubleValue3, boolean flag);

    @NotNull
    public IPacket createICPacketResourcePackStatus(
            @NotNull String text, @NotNull ICPacketResourcePackStatus.WAction wAction);

    @NotNull
    public ICPacketPlayer createCPacketPlayerLook(
            float floatValue, float floatValue2, boolean flag);

    @NotNull
    public ICPacketUseEntity createCPacketUseEntity(
            @NotNull IEntity entity, @NotNull ICPacketUseEntity.WAction wAction);

    @NotNull
    public ICPacketUseEntity createCPacketUseEntity(@NotNull IEntity entity, @NotNull WVec3 wVec3);

    @NotNull
    public IPacket createCPacketCreativeInventoryAction(
            int intValue, @NotNull IItemStack itemStack);

    @NotNull
    public ICPacketEntityAction createCPacketEntityAction(
            @NotNull IEntity entity, @NotNull ICPacketEntityAction.WAction wAction);

    @NotNull
    public ICPacketCustomPayload createCPacketCustomPayload(
            @NotNull String text, @NotNull IPacketBuffer packetBuffer);

    @NotNull
    public ICPacketCloseWindow createCPacketCloseWindow(int intValue);

    @NotNull
    public ICPacketCloseWindow createCPacketCloseWindow();

    @NotNull
    public ICPacketPlayer createCPacketPlayer(boolean flag);

    @NotNull
    public IPacket createCPacketTabComplete(@NotNull String text);

    @NotNull
    public ICPacketAnimation createCPacketAnimation();

    @NotNull
    public ICPacketKeepAlive createCPacketKeepAlive();

    public boolean isEntityAnimal(@Nullable Object value);

    public boolean isEntitySquid(@Nullable Object value);

    public boolean isEntityBat(@Nullable Object value);

    public boolean isEntityGolem(@Nullable Object value);

    public boolean isEntityMob(@Nullable Object value);

    public boolean isEntityVillager(@Nullable Object value);

    public boolean isEntitySlime(@Nullable Object value);

    public boolean isEntityGhast(@Nullable Object value);

    public boolean isEntityDragon(@Nullable Object value);

    public boolean isEntityLivingBase(@Nullable Object value);

    public boolean isEntityPlayer(@Nullable Object value);

    public boolean isEntityArmorStand(@Nullable Object value);

    public boolean isEntityTNTPrimed(@Nullable Object value);

    public boolean isEntityBoat(@Nullable Object value);

    public boolean isEntityMinecart(@Nullable Object value);

    public boolean isEntityItem(@Nullable Object value);

    public boolean isEntityArrow(@Nullable Object value);

    public boolean isEntityFallingBlock(@Nullable Object value);

    public boolean isEntityMinecartChest(@Nullable Object value);

    public boolean isEntityShulker(@Nullable Object value);

    public boolean isTileEntityChest(@Nullable Object value);

    public boolean isTileEntityEnderChest(@Nullable Object value);

    public boolean isTileEntityFurnace(@Nullable Object value);

    public boolean isTileEntityDispenser(@Nullable Object value);

    public boolean isTileEntityHopper(@Nullable Object value);

    public boolean isSPacketChat(@Nullable Object value);

    public boolean isSPacketEntity(@Nullable Object value);

    public boolean isSPacketResourcePackSend(@Nullable Object value);

    public boolean isSPacketPlayerPosLook(@Nullable Object value);

    public boolean isSPacketAnimation(@Nullable Object value);

    public boolean isSPacketEntityVelocity(@Nullable Object value);

    public boolean isC0F(@Nullable Object value);

    public boolean isSPacketExplosion(@Nullable Object value);

    public boolean isSPacketCloseWindow(@Nullable Object value);

    public boolean isSPacketTabComplete(@Nullable Object value);

    public boolean isCPacketPlayer(@Nullable Object value);

    public boolean isCPacketPlayerBlockPlacement(@Nullable Object value);

    public boolean isCPacketUseEntity(@Nullable Object value);

    public boolean isCPacketCloseWindow(@Nullable Object value);

    public boolean isCPacketChatMessage(@Nullable Object value);

    public boolean isCPacketKeepAlive(@Nullable Object value);

    public boolean isCPacketPlayerPosition(@Nullable Object value);

    public boolean isCPacketPlayerPosLook(@Nullable Object value);

    public boolean isCPacketClientStatus(@Nullable Object value);

    public boolean isCPacketAnimation(@Nullable Object value);

    public boolean isCPacketEntityAction(@Nullable Object value);

    public boolean isSPacketWindowItems(@Nullable Object value);

    public boolean isCPacketHeldItemChange(@Nullable Object value);

    public boolean isCPacketPlayerLook(@Nullable Object value);

    public boolean isCPacketCustomPayload(@Nullable Object value);

    public boolean isCPacketHandshake(@Nullable Object value);

    public boolean isCPacketPlayerDigging(@Nullable Object value);

    public boolean isCPacketTryUseItem(@Nullable Object value);

    public boolean isItemSword(@Nullable Object value);

    public boolean isItemTool(@Nullable Object value);

    public boolean isItemArmor(@Nullable Object value);

    public boolean isItemPotion(@Nullable Object value);

    public boolean isItemBlock(@Nullable Object value);

    public boolean isItemBow(@Nullable Object value);

    public boolean isItemBucket(@Nullable Object value);

    public boolean isItemFood(@Nullable Object value);

    public boolean isItemBucketMilk(@Nullable Object value);

    public boolean isItemPickaxe(@Nullable Object value);

    public boolean isItemAxe(@Nullable Object value);

    public boolean isItemBed(@Nullable Object value);

    public boolean isItemEnderPearl(@Nullable Object value);

    public boolean isItemEnchantedBook(@Nullable Object value);

    public boolean isItemBoat(@Nullable Object value);

    public boolean isItemMinecart(@Nullable Object value);

    public boolean isItemAppleGold(@Nullable Object value);

    public boolean isItemSnowball(@Nullable Object value);

    public boolean isItemEgg(@Nullable Object value);

    public boolean isItemFishingRod(@Nullable Object value);

    public boolean isItemAir(@Nullable Object value);

    public boolean isBlockAir(@Nullable Object value);

    public boolean isBlockFence(@Nullable Object value);

    public boolean isBlockSnow(@Nullable Object value);

    public boolean isBlockLadder(@Nullable Object value);

    public boolean isBlockVine(@Nullable Object value);

    public boolean isBlockSlime(@Nullable Object value);

    public boolean isBlockSlab(@Nullable Object value);

    public boolean isBlockStairs(@Nullable Object value);

    public boolean isBlockCarpet(@Nullable Object value);

    public boolean isBlockPane(@Nullable Object value);

    public boolean isBlockLiquid(@Nullable Object value);

    public boolean isBlockCactus(@Nullable Object value);

    public boolean isBlockBedrock(@Nullable Object value);

    public boolean isBlockBush(@Nullable Object value);

    public boolean isGuiInventory(@Nullable Object value);

    public boolean isGuiContainer(@Nullable Object value);

    public boolean isGuiGameOver(@Nullable Object value);

    public boolean isGuiChat(@Nullable Object value);

    public boolean isGuiIngameMenu(@Nullable Object value);

    public boolean isGuiChest(@Nullable Object value);

    public boolean isGuiHudDesigner(@Nullable Object value);

    public boolean isClickGui(@Nullable Object value);

    @NotNull
    public IPotion getPotionEnum(@NotNull PotionType potionType);

    @NotNull
    public IEnumFacing getEnumFacing(@NotNull EnumFacingType enumFacingType);

    @NotNull
    public IBlock getBlockEnum(@NotNull BlockType blockType);

    @NotNull
    public IMaterial getMaterialEnum(@NotNull MaterialType materialType);

    @NotNull
    public IStatBase getStatEnum(@NotNull StatType statType);

    @NotNull
    public IItem getItemEnum(@NotNull ItemType itemType);

    @NotNull
    public IEnchantment getEnchantmentEnum(@NotNull EnchantmentType enchantmentType);

    @NotNull
    public IVertexFormat getVertexFormatEnum(@NotNull WDefaultVertexFormats wDefaultVertexFormats);

    @NotNull
    public IFontRenderer wrapFontRenderer(@NotNull IWrappedFontRenderer wrappedFontRenderer);

    @NotNull
    public IGuiScreen wrapGuiScreen(@NotNull WrappedGuiScreen wrappedGuiScreen);

    @NotNull
    public IVertexBuffer createSafeVertexBuffer(@NotNull IVertexFormat vertexFormat);

    public void wrapCreativeTab(
            @NotNull String text, @NotNull WrappedCreativeTabs wrappedCreativeTabs);

    public void wrapGuiSlot(
            @NotNull WrappedGuiSlot wrappedGuiSlot,
            @NotNull IMinecraft minecraft,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5);

    @NotNull
    public IGlStateManager getGlStateManager();

    @NotNull
    public IPacket createCPacketEncryptionResponse(
            @NotNull SecretKey secretKey,
            @NotNull PublicKey publicKey,
            @NotNull byte[] byteValueArray);

    @SupportsMinecraftVersions(value = {MinecraftVersion.MC_1_12})
    @NotNull
    public PacketImpl<?> createCPacketTryUseItem(@NotNull WEnumHand wEnumHand);

    public boolean isTileEntityShulkerBox(@Nullable Object value);
}
