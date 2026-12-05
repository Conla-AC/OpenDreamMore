package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import io.netty.buffer.ByteBuf;
import java.awt.image.BufferedImage;
import java.io.File;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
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
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.ccbluex.liquidbounce.api.util.WrappedCreativeTabs;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.ccbluex.liquidbounce.injection.backend.utils.CreativeTabsWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.FontRendererWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiPasswordField;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiScreenWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiSlotWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.SafeVertexBuffer;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.LegacyClickGuiScreen;
import net.ccbluex.liquidbounce.ui.client.hud.designer.HudEditorScreen;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStaticLiquid;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiWorldSelection;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAir;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBed;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBoat;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemMinecart;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.CPacketEncryptionResponse;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketCloseWindow;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketCreativeInventoryAction;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketKeepAlive;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketResourcePackStatus;
import net.minecraft.network.play.client.CPacketTabComplete;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.server.SPacketAnimation;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.network.play.server.SPacketCloseWindow;
import net.minecraft.network.play.server.SPacketEntity;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraft.network.play.server.SPacketResourcePackSend;
import net.minecraft.network.play.server.SPacketTabComplete;
import net.minecraft.network.play.server.SPacketWindowItems;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.world.World;
import net.minecraftforge.fml.client.GuiModList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClassProviderImpl implements IClassProvider {
    public static final ClassProviderImpl INSTANCE;

    @Override
    @NotNull
    public ITessellator getTessellatorInstance() {
        Tessellator tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator, "");
        return new TessellatorImpl(tessellator);
    }

    @Override
    @NotNull
    public IJsonToNBT getJsonToNBTInstance() {
        return JsonToNBTImpl.INSTANCE;
    }

    @Override
    @NotNull
    public IResourceLocation createResourceLocation(@NotNull String resourceName) {
        Intrinsics.checkParameterIsNotNull(resourceName, "");
        return new ResourceLocationImpl(new ResourceLocation(resourceName));
    }

    @Override
    @NotNull
    public IThreadDownloadImageData createThreadDownloadImageData(
            @Nullable File file,
            @NotNull String text,
            @Nullable IResourceLocation iResourceLocation,
            @NotNull WIImageBuffer wIImageBuffer) {
        ResourceLocation resourceLocation;
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(wIImageBuffer, "");
        File file2 = file;
        String text2 = text;

        if (iResourceLocation != null) {
            String text3 = text2;
            File file3 = file2;

            if (iResourceLocation == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ResourceLocationImpl");
            }
            ResourceLocation resourceLocation2 = ((ResourceLocationImpl) iResourceLocation).getWrapped();
            file2 = file3;
            text2 = text3;
            resourceLocation = resourceLocation2;
        } else {
            resourceLocation = null;
        }
        IImageBuffer iImageBuffer = new ClassProviderImpl$createThreadDownloadImageData$1(wIImageBuffer);
        ResourceLocation resourceLocation3 = resourceLocation;
        String text4 = text2;
        File file4 = file2;
        ThreadDownloadImageData threadDownloadImageData = new ThreadDownloadImageData(file4, text4, resourceLocation3, iImageBuffer);
        return new ThreadDownloadImageDataImpl<ThreadDownloadImageData>(threadDownloadImageData);
    }

    @Override
    @NotNull
    public IPacketBuffer createPacketBuffer(@NotNull ByteBuf buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "");
        return new PacketBufferImpl(new PacketBuffer(buffer));
    }

    @Override
    @NotNull
    public IIChatComponent createChatComponentText(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return new IChatComponentImpl(new TextComponentString(text));
    }

    @Override
    @NotNull
    public IClickEvent createClickEvent(
            @NotNull IClickEvent.WAction action2, @NotNull String value2) {
        Intrinsics.checkParameterIsNotNull((Object) action2, "");
        Intrinsics.checkParameterIsNotNull(value2, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$11[action2.ordinal()]) {
            case 1:
                {
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }

        ClickEvent.Action action4 = ClickEvent.Action.OPEN_URL;
        ClickEvent clickEvent = new ClickEvent(action4, value2);
        return new ClickEventImpl(clickEvent);
    }

    @NotNull
    @Override
    public IGuiTextField createGuiTextField(
            int id, @NotNull IFontRenderer iFontRenderer, int x, int y, int width, int height) {
        Intrinsics.checkParameterIsNotNull(iFontRenderer, "");

        FontRenderer wrapped = ((FontRendererImpl) iFontRenderer).getWrapped();
        GuiTextField guiTextField = new GuiTextField(id, wrapped, x, y, width, height);
        return new GuiTextFieldImpl(guiTextField);
    }

    @NotNull
    @Override
    public IGuiTextField createGuiPasswordField(
            int id, @NotNull IFontRenderer iFontRenderer, int x, int y, int width, int height) {
        Intrinsics.checkParameterIsNotNull(iFontRenderer, "");

        FontRenderer wrapped = ((FontRendererImpl) iFontRenderer).getWrapped();
        GuiTextField guiTextField = new GuiPasswordField(id, wrapped, x, y, width, height);
        return new GuiTextFieldImpl(guiTextField);
    }

    @Override
    @NotNull
    public IGuiButton createGuiButton(
            int id, int x, int y, int width, int height, @NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return new GuiButtonImpl(new GuiButton(id, x, y, width, height, text));
    }

    @Override
    @NotNull
    public IGuiButton createGuiButton(int id, int x, int y, @NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return new GuiButtonImpl(new GuiButton(id, x, y, text));
    }

    @Override
    @NotNull
    public ISession createSession(
            @NotNull String name,
            @NotNull String uuid,
            @NotNull String accessToken,
            @NotNull String accountType) {
        Intrinsics.checkParameterIsNotNull(name, "");
        Intrinsics.checkParameterIsNotNull(uuid, "");
        Intrinsics.checkParameterIsNotNull(accessToken, "");
        Intrinsics.checkParameterIsNotNull(accountType, "");
        return new SessionImpl(new Session(name, uuid, accessToken, accountType));
    }

    @Override
    @NotNull
    public IDynamicTexture createDynamicTexture(@NotNull BufferedImage image2) {
        Intrinsics.checkParameterIsNotNull(image2, "");
        return new DynamicTextureImpl<DynamicTexture>(new DynamicTexture(image2));
    }

    @Override
    @NotNull
    public IItem createItem() {
        return new ItemImpl<Item>(new Item());
    }

    @Override
    @NotNull
    public IItemStack createItemStack(@NotNull IItem item, int amount, int meta) {
        Intrinsics.checkParameterIsNotNull(item, "");

        Object t = ((ItemImpl) item).getWrapped();

        ItemStack itemStack = new ItemStack((Item) t, amount, meta);
        return new ItemStackImpl(itemStack);
    }

    @Override
    @NotNull
    public IEntity createEntityLightningBolt(
            @NotNull IWorld world, double posX, double posY, double posZ, boolean effectOnly) {
        Intrinsics.checkParameterIsNotNull(world, "");

        Object t = ((WorldImpl) world).getWrapped();

        Entity $this$wrap$iv = new EntityLightningBolt((World) t, posX, posY, posZ, effectOnly);

        return new EntityImpl<Entity>($this$wrap$iv);
    }

    @Override
    @NotNull
    public IItemStack createItemStack(@NotNull IItem item) {
        Object t;
        Intrinsics.checkParameterIsNotNull(item, "");

        Object t2 = t = ((ItemImpl) item).getWrapped();
        ItemStack itemStack = new ItemStack((Item) t2);
        return new ItemStackImpl(itemStack);
    }

    @Override
    @NotNull
    public IItemStack createItemStack(@NotNull IBlock blockEnum) {
        Block block;
        Intrinsics.checkParameterIsNotNull(blockEnum, "");

        Block block2 = block = ((BlockImpl) blockEnum).getWrapped();
        ItemStack itemStack = new ItemStack(block2);
        return new ItemStackImpl(itemStack);
    }

    @Override
    @NotNull
    public IAxisAlignedBB createAxisAlignedBB(
            double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return new AxisAlignedBBImpl(new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ));
    }

    @Override
    @NotNull
    public IScaledResolution createScaledResolution(@NotNull IMinecraft mc) {
        Minecraft minecraft;
        Intrinsics.checkParameterIsNotNull(mc, "");

        Minecraft minecraft2 = minecraft = ((MinecraftImpl) mc).getWrapped();
        ScaledResolution scaledResolution = new ScaledResolution(minecraft2);
        return new ScaledResolutionImpl(scaledResolution);
    }

    @Override
    @NotNull
    public INBTTagCompound createNBTTagCompound() {
        return new NBTTagCompoundImpl(new NBTTagCompound());
    }

    @Override
    @NotNull
    public INBTTagList createNBTTagList() {
        return new NBTTagListImpl(new NBTTagList());
    }

    @Override
    @NotNull
    public INBTTagString createNBTTagString(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return new NBTTagStringImpl<NBTTagString>(new NBTTagString(text));
    }

    @Override
    @NotNull
    public INBTTagDouble createNBTTagDouble(double value2) {
        return new NBTTagDoubleImpl<NBTTagDouble>(new NBTTagDouble(value2));
    }

    @Override
    @NotNull
    public IEntityOtherPlayerMP createEntityOtherPlayerMP(
            @NotNull IWorldClient world, @NotNull GameProfile gameProfile) {
        Intrinsics.checkParameterIsNotNull(world, "");
        Intrinsics.checkParameterIsNotNull(gameProfile, "");

        World world2 = (WorldClient) ((WorldClientImpl) world).getWrapped();
        EntityOtherPlayerMP entityOtherPlayerMP = new EntityOtherPlayerMP(world2, gameProfile);
        return new EntityOtherPlayerMPImpl<EntityOtherPlayerMP>(entityOtherPlayerMP);
    }

    @Override
    @NotNull
    public IPotionEffect createPotionEffect(int id, int time, int strength) {
        return new PotionEffectImpl(new PotionEffect(Potion.func_188412_a(id), time, strength));
    }

    @Override
    @NotNull
    public IGuiScreen createGuiOptions(
            @NotNull IGuiScreen parentScreen, @NotNull IGameSettings gameSettings) {
        GameSettings gameSettings2;
        Intrinsics.checkParameterIsNotNull(parentScreen, "");
        Intrinsics.checkParameterIsNotNull(gameSettings, "");
        Object $this$unwrap$iv = parentScreen;

        GuiScreen guiScreen = (GuiScreen) ((GuiScreenImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = gameSettings;

        GameSettings gameSettings3 = gameSettings2 = ((GameSettingsImpl) $this$unwrap$iv).getWrapped();

        GuiScreen guiScreen3 = new GuiOptions(guiScreen, gameSettings3);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiSelectWorld(@NotNull IGuiScreen parentScreen) {
        GuiScreen guiScreen;
        Intrinsics.checkParameterIsNotNull(parentScreen, "");

        GuiScreen guiScreen2 = guiScreen = (GuiScreen) ((GuiScreenImpl) parentScreen).getWrapped();
        GuiScreen guiScreen3 = new GuiWorldSelection(guiScreen2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiMultiplayer(@NotNull IGuiScreen parentScreen) {
        GuiScreen guiScreen;
        Intrinsics.checkParameterIsNotNull(parentScreen, "");

        GuiScreen guiScreen2 = guiScreen = (GuiScreen) ((GuiScreenImpl) parentScreen).getWrapped();
        GuiScreen guiScreen3 = new GuiMultiplayer(guiScreen2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiModList(@NotNull IGuiScreen parentScreen) {
        GuiScreen guiScreen;
        Intrinsics.checkParameterIsNotNull(parentScreen, "");

        GuiScreen guiScreen2 = guiScreen = (GuiScreen) ((GuiScreenImpl) parentScreen).getWrapped();
        GuiScreen guiScreen3 = new GuiModList(guiScreen2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiConnecting(
            @NotNull IGuiScreen parent2, @NotNull IMinecraft mc, @NotNull IServerData serverData) {
        ServerData serverData2;
        Intrinsics.checkParameterIsNotNull(parent2, "");
        Intrinsics.checkParameterIsNotNull(mc, "");
        Intrinsics.checkParameterIsNotNull(serverData, "");
        Object $this$unwrap$iv = parent2;

        GuiScreen guiScreen = (GuiScreen) ((GuiScreenImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = mc;

        Minecraft minecraft = ((MinecraftImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = serverData;

        ServerData serverData3 = serverData2 = ((ServerDataImpl) $this$unwrap$iv).getWrapped();

        GuiScreen guiScreen3 = new GuiConnecting(guiScreen, minecraft, serverData3);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public ICPacketHeldItemChange createCPacketHeldItemChange(int slot) {
        return new CPacketHeldItemChangeImpl<CPacketHeldItemChange>(new CPacketHeldItemChange(slot));
    }

    @Override
    @NotNull
    public ICPacketPlayerTryToUseItem createCPacketPlayerBlockPlacement(@NotNull WEnumHand hand2) {
        Intrinsics.checkParameterIsNotNull((Object) hand2, "");
        return new CPacketPlayerTryUseItemImpl<CPacketPlayerTryUseItem>(new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
    }

    @Override
    @NotNull
    public ICPacketPlayerBlockPlacement createCPacketPlayerBlockPlacement(
            @NotNull WBlockPos positionIn,
            int placedBlockDirectionIn,
            @Nullable IItemStack stackIn,
            float facingXIn,
            float facingYIn,
            float facingZIn) {
        Intrinsics.checkParameterIsNotNull(positionIn, "");

        BlockPos blockPos = new BlockPos(positionIn.getX(), positionIn.getY(), positionIn.getZ());

        EnumHand enumHand = EnumHand.MAIN_HAND;
        EnumFacing enumFacing = EnumFacing.values()[placedBlockDirectionIn];

        CPacketPlayerTryUseItemOnBlock cPacketPlayerTryUseItemOnBlock = new CPacketPlayerTryUseItemOnBlock(blockPos, enumFacing, enumHand, facingXIn, facingYIn, facingZIn);
        return new CPacketPlayerBlockPlacementImpl<CPacketPlayerTryUseItemOnBlock>(cPacketPlayerTryUseItemOnBlock);
    }

    @Override
    @NotNull
    public ICPacketPlayerPosLook createCPacketPlayerPosLook(
            double x, double y, double z, float yaw, float pitch, boolean onGround) {
        return new CPacketPlayerPosLookImpl<CPacketPlayer.PositionRotation>(new CPacketPlayer.PositionRotation(x, y, z, yaw, pitch, onGround));
    }

    @Override
    @NotNull
    public ICPacketClientStatus createCPacketClientStatus(
            @NotNull ICPacketClientStatus.WEnumState state) {
        CPacketClientStatus.State state2;
        CPacketClientStatus.State state3;
        Intrinsics.checkParameterIsNotNull((Object) state, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$12[state.ordinal()]) {
            case 1:
                {
                    state3 = CPacketClientStatus.State.PERFORM_RESPAWN;
                    break;
                }
            case 2:
                {
                    state3 = CPacketClientStatus.State.REQUEST_STATS;
                    break;
                }
            case 3:
                {
                    Backend backend = Backend.INSTANCE;

                    throw new NotImplementedError("1.12.2 doesn't support this feature'");
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        CPacketClientStatus.State state4 = state2 = state3;
        CPacketClientStatus cPacketClientStatus = new CPacketClientStatus(state4);
        return new CPacketClientStatusImpl<CPacketClientStatus>(cPacketClientStatus);
    }

    @Override
    @NotNull
    public IPacket createCPacketPlayerDigging(
            @NotNull ICPacketPlayerDigging.WAction wAction,
            @NotNull WBlockPos pos,
            @NotNull IEnumFacing facing) {
        EnumFacing enumFacing;
        CPacketPlayerDigging.Action action2;
        Intrinsics.checkParameterIsNotNull((Object) wAction, "");
        Intrinsics.checkParameterIsNotNull(pos, "");
        Intrinsics.checkParameterIsNotNull(facing, "");
        Object $this$unwrap$iv = wAction;

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$10[
                ((Enum) $this$unwrap$iv).ordinal()]) {
            case 1:
                {
                    action2 = CPacketPlayerDigging.Action.START_DESTROY_BLOCK;
                    break;
                }
            case 2:
                {
                    action2 = CPacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                    break;
                }
            case 3:
                {
                    action2 = CPacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                    break;
                }
            case 4:
                {
                    action2 = CPacketPlayerDigging.Action.DROP_ALL_ITEMS;
                    break;
                }
            case 5:
                {
                    action2 = CPacketPlayerDigging.Action.DROP_ITEM;
                    break;
                }
            case 6:
                {
                    action2 = CPacketPlayerDigging.Action.RELEASE_USE_ITEM;
                    break;
                }
            case 7:
                {
                    action2 = CPacketPlayerDigging.Action.SWAP_HELD_ITEMS;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        CPacketPlayerDigging.Action action3 = action2;
        $this$unwrap$iv = pos;

        BlockPos blockPos = new BlockPos(((WVec3i) $this$unwrap$iv).getX(), ((WVec3i) $this$unwrap$iv).getY(), ((WVec3i) $this$unwrap$iv).getZ());
        $this$unwrap$iv = facing;

        EnumFacing enumFacing2 = enumFacing = ((EnumFacingImpl) $this$unwrap$iv).getWrapped();

        Packet packet = new CPacketPlayerDigging(action3, blockPos, enumFacing2);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public PacketImpl<?> createCPacketTryUseItem(@NotNull WEnumHand hand2) {
        EnumHand enumHand;
        EnumHand enumHand2;
        Intrinsics.checkParameterIsNotNull((Object) hand2, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$16[hand2.ordinal()]) {
            case 1:
                {
                    enumHand2 = EnumHand.MAIN_HAND;
                    break;
                }
            case 2:
                {
                    enumHand2 = EnumHand.OFF_HAND;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        EnumHand enumHand3 = enumHand = enumHand2;
        Packet packet = new CPacketPlayerTryUseItem(enumHand3);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public ICPacketPlayer createCPacketPlayerPosition(
            double x, double y, double z, boolean onGround) {
        return new CPacketPlayerImpl<CPacketPlayer>(new CPacketPlayer.Position(x, y, z, onGround));
    }

    @Override
    @NotNull
    public IPacket createICPacketResourcePackStatus(
            @NotNull String hash, @NotNull ICPacketResourcePackStatus.WAction status) {
        CPacketResourcePackStatus.Action action2;
        CPacketResourcePackStatus.Action action3;
        Intrinsics.checkParameterIsNotNull(hash, "");
        Intrinsics.checkParameterIsNotNull((Object) status, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$13[status.ordinal()]) {
            case 1:
                {
                    action3 = CPacketResourcePackStatus.Action.SUCCESSFULLY_LOADED;
                    break;
                }
            case 2:
                {
                    action3 = CPacketResourcePackStatus.Action.DECLINED;
                    break;
                }
            case 3:
                {
                    action3 = CPacketResourcePackStatus.Action.FAILED_DOWNLOAD;
                    break;
                }
            case 4:
                {
                    action3 = CPacketResourcePackStatus.Action.ACCEPTED;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        CPacketResourcePackStatus.Action action4 = action2 = action3;
        Packet packet = new CPacketResourcePackStatus(action4);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public ICPacketPlayer createCPacketPlayerLook(float yaw, float pitch, boolean onGround) {
        return new CPacketPlayerImpl<CPacketPlayer>(new CPacketPlayer.Rotation(yaw, pitch, onGround));
    }

    @Override
    @NotNull
    public ICPacketUseEntity createCPacketUseEntity(
            @NotNull IEntity player2, @NotNull ICPacketUseEntity.WAction wAction) {
        ICPacketUseEntity iCPacketUseEntity;
        Intrinsics.checkParameterIsNotNull(player2, "");
        Intrinsics.checkParameterIsNotNull((Object) wAction, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$0[wAction.ordinal()]) {
            case 1:
                {
                    Object t = ((EntityImpl) player2).getWrapped();
                    EnumHand enumHand = EnumHand.MAIN_HAND;

                    CPacketUseEntity cPacketUseEntity = new CPacketUseEntity((Entity) t, enumHand);
                    iCPacketUseEntity = new CPacketUseEntityImpl<CPacketUseEntity>(cPacketUseEntity);
                    break;
                }
            case 2:
                {
                    Object t;

                    Object t3 = t = ((EntityImpl) player2).getWrapped();
                    CPacketUseEntity cPacketUseEntity = new CPacketUseEntity((Entity) t3);
                    iCPacketUseEntity = new CPacketUseEntityImpl<CPacketUseEntity>(cPacketUseEntity);
                    break;
                }
            case 3:
                {
                    Backend this_$iv = Backend.INSTANCE;

                    throw new NotImplementedError("1.12.2 doesn't support this feature'");
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return iCPacketUseEntity;
    }

    @Override
    @NotNull
    public ICPacketUseEntity createCPacketUseEntity(
            @NotNull IEntity entity, @NotNull WVec3 positionVector) {
        Vec3d vec3d;
        Intrinsics.checkParameterIsNotNull(entity, "");
        Intrinsics.checkParameterIsNotNull(positionVector, "");
        Object $this$unwrap$iv = entity;

        Object t = ((EntityImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = positionVector;
        EnumHand enumHand = EnumHand.MAIN_HAND;

        Vec3d vec3d2 = vec3d = new Vec3d(((WVec3) $this$unwrap$iv).getXCoord(), ((WVec3) $this$unwrap$iv).getYCoord(), ((WVec3) $this$unwrap$iv).getZCoord());

        CPacketUseEntity cPacketUseEntity = new CPacketUseEntity((Entity) t, enumHand, vec3d2);
        return new CPacketUseEntityImpl<CPacketUseEntity>(cPacketUseEntity);
    }

    @NotNull
    @Override
    public IPacket createCPacketCreativeInventoryAction(int slot, @NotNull IItemStack itemStack) {
        Intrinsics.checkParameterIsNotNull(itemStack, "");

        ItemStack itemStack2 = ((ItemStackImpl) itemStack).getWrapped();
        Packet packet = new CPacketCreativeInventoryAction(slot, itemStack2);
        return new PacketImpl(packet);
    }

    @Override
    @NotNull
    public ICPacketEntityAction createCPacketEntityAction(
            @NotNull IEntity player2, @NotNull ICPacketEntityAction.WAction wAction) {
        CPacketEntityAction.Action action2;
        CPacketEntityAction.Action action3;
        Intrinsics.checkParameterIsNotNull(player2, "");
        Intrinsics.checkParameterIsNotNull((Object) wAction, "");
        Object $this$unwrap$iv = player2;

        Object t = ((EntityImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = wAction;

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$14[
                ((Enum) $this$unwrap$iv).ordinal()]) {
            case 1:
                {
                    action3 = CPacketEntityAction.Action.START_SNEAKING;
                    break;
                }
            case 2:
                {
                    action3 = CPacketEntityAction.Action.STOP_SNEAKING;
                    break;
                }
            case 3:
                {
                    action3 = CPacketEntityAction.Action.STOP_SLEEPING;
                    break;
                }
            case 4:
                {
                    action3 = CPacketEntityAction.Action.START_SPRINTING;
                    break;
                }
            case 5:
                {
                    action3 = CPacketEntityAction.Action.STOP_SPRINTING;
                    break;
                }
            case 6:
                {
                    action3 = CPacketEntityAction.Action.OPEN_INVENTORY;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        CPacketEntityAction.Action action4 = action2 = action3;

        CPacketEntityAction cPacketEntityAction = new CPacketEntityAction((Entity) t, action4);
        return new CPacketEntityActionImpl<CPacketEntityAction>(cPacketEntityAction);
    }

    @NotNull
    @Override
    public ICPacketCustomPayload createCPacketCustomPayload(
            @NotNull String channel, @NotNull IPacketBuffer payload) {
        Intrinsics.checkParameterIsNotNull(channel, "");
        Intrinsics.checkParameterIsNotNull(payload, "");

        PacketBuffer wrapped = ((PacketBufferImpl) payload).getWrapped();
        CPacketCustomPayload cPacketCustomPayload = new CPacketCustomPayload(channel, wrapped);
        return new CPacketCustomPayloadImpl<>(cPacketCustomPayload);
    }

    @Override
    @NotNull
    public ICPacketCloseWindow createCPacketCloseWindow(int windowId) {
        return new CPacketCloseWindowImpl<CPacketCloseWindow>(new CPacketCloseWindow(windowId));
    }

    @Override
    @NotNull
    public ICPacketCloseWindow createCPacketCloseWindow() {
        return new CPacketCloseWindowImpl<CPacketCloseWindow>(new CPacketCloseWindow());
    }

    @Override
    @NotNull
    public ICPacketPlayer createCPacketPlayer(boolean onGround) {
        return new CPacketPlayerImpl<CPacketPlayer>(new CPacketPlayer(onGround));
    }

    @Override
    @NotNull
    public IPacket createCPacketTabComplete(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return new PacketImpl<Packet<?>>(new CPacketTabComplete(text, null, false));
    }

    @Override
    @NotNull
    public ICPacketAnimation createCPacketAnimation() {
        return new CPacketAnimationImpl<CPacketAnimation>(new CPacketAnimation(EnumHand.MAIN_HAND));
    }

    @Override
    @NotNull
    public ICPacketKeepAlive createCPacketKeepAlive() {
        return new CPacketKeepAliveImpl<CPacketKeepAlive>(new CPacketKeepAlive());
    }

    @Override
    public boolean isEntityAnimal(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityAnimal;
    }

    @Override
    public boolean isEntitySquid(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntitySquid;
    }

    @Override
    public boolean isEntityBat(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityBat;
    }

    @Override
    public boolean isEntityGolem(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityGolem;
    }

    @Override
    public boolean isEntityMob(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityMob;
    }

    @Override
    public boolean isEntityVillager(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityVillager;
    }

    @Override
    public boolean isEntitySlime(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntitySlime;
    }

    @Override
    public boolean isEntityGhast(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityGhast;
    }

    @Override
    public boolean isEntityDragon(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityDragon;
    }

    @Override
    public boolean isEntityLivingBase(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityLivingBase;
    }

    @Override
    public boolean isEntityPlayer(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityPlayer;
    }

    @Override
    public boolean isEntityArmorStand(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityArmorStand;
    }

    @Override
    public boolean isEntityTNTPrimed(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityTNTPrimed;
    }

    @Override
    public boolean isEntityBoat(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityBoat;
    }

    @Override
    public boolean isEntityMinecart(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityMinecart;
    }

    @Override
    public boolean isEntityItem(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityItem;
    }

    @Override
    public boolean isEntityArrow(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityArrow;
    }

    @Override
    public boolean isEntityFallingBlock(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityFallingBlock;
    }

    @Override
    public boolean isEntityMinecartChest(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityMinecartChest;
    }

    @Override
    public boolean isEntityShulker(@Nullable Object obj) {
        return obj instanceof EntityImpl && ((EntityImpl) obj).getWrapped() instanceof EntityShulker;
    }

    @Override
    public boolean isTileEntityChest(@Nullable Object obj) {
        return obj instanceof TileEntityImpl && ((TileEntityImpl) obj).getWrapped() instanceof TileEntityChest;
    }

    @Override
    public boolean isTileEntityEnderChest(@Nullable Object obj) {
        return obj instanceof TileEntityImpl && ((TileEntityImpl) obj).getWrapped() instanceof TileEntityEnderChest;
    }

    @Override
    public boolean isTileEntityFurnace(@Nullable Object obj) {
        return obj instanceof TileEntityImpl && ((TileEntityImpl) obj).getWrapped() instanceof TileEntityFurnace;
    }

    @Override
    public boolean isTileEntityDispenser(@Nullable Object obj) {
        return obj instanceof TileEntityImpl && ((TileEntityImpl) obj).getWrapped() instanceof TileEntityDispenser;
    }

    @Override
    public boolean isTileEntityHopper(@Nullable Object obj) {
        return obj instanceof TileEntityImpl && ((TileEntityImpl) obj).getWrapped() instanceof TileEntityHopper;
    }

    @Override
    public boolean isTileEntityShulkerBox(@Nullable Object obj) {
        return obj instanceof TileEntityImpl && ((TileEntityImpl) obj).getWrapped() instanceof TileEntityShulkerBox;
    }

    @Override
    public boolean isSPacketChat(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketChat;
    }

    @Override
    public boolean isSPacketEntity(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketEntity;
    }

    @Override
    public boolean isSPacketResourcePackSend(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketResourcePackSend;
    }

    @Override
    public boolean isSPacketPlayerPosLook(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketPlayerPosLook;
    }

    @Override
    public boolean isSPacketAnimation(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketAnimation;
    }

    @Override
    public boolean isSPacketEntityVelocity(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketEntityVelocity;
    }

    @Override
    public boolean isC0F(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketConfirmTransaction;
    }

    @Override
    public boolean isSPacketExplosion(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketEntityVelocity;
    }

    @Override
    public boolean isSPacketCloseWindow(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketCloseWindow;
    }

    @Override
    public boolean isSPacketTabComplete(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketTabComplete;
    }

    @Override
    public boolean isCPacketPlayer(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayer;
    }

    @Override
    public boolean isCPacketPlayerBlockPlacement(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayerTryUseItemOnBlock;
    }

    @Override
    public boolean isCPacketUseEntity(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketUseEntity;
    }

    @Override
    public boolean isCPacketCloseWindow(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketCloseWindow;
    }

    @Override
    public boolean isCPacketChatMessage(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketChatMessage;
    }

    @Override
    public boolean isCPacketKeepAlive(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketKeepAlive;
    }

    @Override
    public boolean isCPacketPlayerPosition(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayer.Position;
    }

    @Override
    public boolean isCPacketPlayerPosLook(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayer.PositionRotation;
    }

    @Override
    public boolean isCPacketClientStatus(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketClientStatus;
    }

    @Override
    public boolean isCPacketAnimation(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketAnimation;
    }

    @Override
    public boolean isCPacketEntityAction(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketEntityAction;
    }

    @Override
    public boolean isSPacketWindowItems(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof SPacketWindowItems;
    }

    @Override
    public boolean isCPacketHeldItemChange(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketHeldItemChange;
    }

    @Override
    public boolean isCPacketPlayerLook(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayer.Rotation;
    }

    @Override
    public boolean isCPacketCustomPayload(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketCustomPayload;
    }

    @Override
    public boolean isCPacketHandshake(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof C00Handshake;
    }

    @Override
    public boolean isCPacketPlayerDigging(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayerDigging;
    }

    @Override
    public boolean isCPacketTryUseItem(@Nullable Object obj) {
        return obj instanceof PacketImpl && ((PacketImpl) obj).getWrapped() instanceof CPacketPlayerTryUseItem;
    }

    @Override
    public boolean isItemSword(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemSword;
    }

    @Override
    public boolean isItemTool(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemTool;
    }

    @Override
    public boolean isItemArmor(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemArmor;
    }

    @Override
    public boolean isItemPotion(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemPotion;
    }

    @Override
    public boolean isItemBlock(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemBlock;
    }

    @Override
    public boolean isItemBow(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemBow;
    }

    @Override
    public boolean isItemBucket(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemBucket;
    }

    @Override
    public boolean isItemFood(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemFood;
    }

    @Override
    public boolean isItemBucketMilk(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemBucketMilk;
    }

    @Override
    public boolean isItemPickaxe(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemPickaxe;
    }

    @Override
    public boolean isItemAxe(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemAxe;
    }

    @Override
    public boolean isItemBed(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemBed;
    }

    @Override
    public boolean isItemEnderPearl(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemEnderPearl;
    }

    @Override
    public boolean isItemEnchantedBook(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemEnchantedBook;
    }

    @Override
    public boolean isItemBoat(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemBoat;
    }

    @Override
    public boolean isItemMinecart(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemMinecart;
    }

    @Override
    public boolean isItemAppleGold(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemAppleGold;
    }

    @Override
    public boolean isItemSnowball(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemSnowball;
    }

    @Override
    public boolean isItemEgg(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemEgg;
    }

    @Override
    public boolean isItemFishingRod(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemFishingRod;
    }

    @Override
    public boolean isItemAir(@Nullable Object obj) {
        return obj instanceof ItemImpl && ((ItemImpl) obj).getWrapped() instanceof ItemAir;
    }

    @Override
    public boolean isBlockAir(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockAir;
    }

    @Override
    public boolean isBlockFence(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockFence;
    }

    @Override
    public boolean isBlockSnow(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockSnow;
    }

    @Override
    public boolean isBlockLadder(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockLadder;
    }

    @Override
    public boolean isBlockVine(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockVine;
    }

    @Override
    public boolean isBlockSlime(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockSlime;
    }

    @Override
    public boolean isBlockSlab(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockSlab;
    }

    @Override
    public boolean isBlockStairs(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockStairs;
    }

    @Override
    public boolean isBlockCarpet(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockCarpet;
    }

    @Override
    public boolean isBlockPane(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockPane;
    }

    @Override
    public boolean isBlockLiquid(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockLiquid;
    }

    @Override
    public boolean isBlockCactus(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockCactus;
    }

    @Override
    public boolean isBlockBedrock(@Nullable Object obj) {
        return obj instanceof BlockImpl && Intrinsics.areEqual(((BlockImpl) obj).getWrapped(), Blocks.field_150357_h);
    }

    @Override
    public boolean isBlockBush(@Nullable Object obj) {
        return obj instanceof BlockImpl && ((BlockImpl) obj).getWrapped() instanceof BlockBush;
    }

    @Override
    public boolean isGuiInventory(@Nullable Object obj) {
        return obj instanceof GuiImpl && ((GuiImpl) obj).getWrapped() instanceof GuiInventory;
    }

    @Override
    public boolean isGuiContainer(@Nullable Object obj) {
        return obj instanceof GuiImpl && ((GuiImpl) obj).getWrapped() instanceof GuiContainer;
    }

    @Override
    public boolean isGuiGameOver(@Nullable Object obj) {
        return obj instanceof GuiImpl && ((GuiImpl) obj).getWrapped() instanceof GuiGameOver;
    }

    @Override
    public boolean isGuiChat(@Nullable Object obj) {
        return obj instanceof GuiImpl && ((GuiImpl) obj).getWrapped() instanceof GuiChat;
    }

    @Override
    public boolean isGuiIngameMenu(@Nullable Object obj) {
        return obj instanceof GuiImpl && ((GuiImpl) obj).getWrapped() instanceof GuiIngameMenu;
    }

    @Override
    public boolean isGuiChest(@Nullable Object obj) {
        return obj instanceof GuiImpl && ((GuiImpl) obj).getWrapped() instanceof GuiChest;
    }

    @Override
    public boolean isGuiHudDesigner(@Nullable Object obj) {
        return obj instanceof GuiScreenImpl
                && ((GuiScreenImpl) obj).getWrapped() instanceof GuiScreenWrapper
                && ((GuiScreenWrapper) ((GuiScreenImpl) obj).getWrapped()).getWrapped()
                        instanceof HudEditorScreen;
    }

    @Override
    public boolean isClickGui(@Nullable Object obj) {
        return obj instanceof GuiScreenImpl
                && ((GuiScreenImpl) obj).getWrapped() instanceof GuiScreenWrapper
                && ((GuiScreenWrapper) ((GuiScreenImpl) obj).getWrapped()).getWrapped()
                        instanceof LegacyClickGuiScreen;
    }

    @Override
    @NotNull
    public IPotion getPotionEnum(@NotNull PotionType type2) {
        Potion potion;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$1[type2.ordinal()]) {
            case 1:
                {
                    potion = MobEffects.field_76432_h;
                    break;
                }
            case 2:
                {
                    potion = MobEffects.field_76428_l;
                    break;
                }
            case 3:
                {
                    potion = MobEffects.field_76440_q;
                    break;
                }
            case 4:
                {
                    potion = MobEffects.field_76424_c;
                    break;
                }
            case 5:
                {
                    potion = MobEffects.field_76438_s;
                    break;
                }
            case 6:
                {
                    potion = MobEffects.field_76419_f;
                    break;
                }
            case 7:
                {
                    potion = MobEffects.field_76431_k;
                    break;
                }
            case 8:
                {
                    potion = MobEffects.field_76437_t;
                    break;
                }
            case 9:
                {
                    potion = MobEffects.field_76421_d;
                    break;
                }
            case 10:
                {
                    potion = MobEffects.field_76433_i;
                    break;
                }
            case 11:
                {
                    potion = MobEffects.field_82731_v;
                    break;
                }
            case 12:
                {
                    potion = MobEffects.field_76436_u;
                    break;
                }
            case 13:
                {
                    potion = MobEffects.field_76439_r;
                    break;
                }
            case 14:
                {
                    potion = MobEffects.field_76430_j;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        Intrinsics.checkExpressionValueIsNotNull(potion, "");
        return new PotionImpl(potion);
    }

    @Override
    @NotNull
    public IEnumFacing getEnumFacing(@NotNull EnumFacingType type2) {
        EnumFacing enumFacing;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$2[type2.ordinal()]) {
            case 1:
                {
                    enumFacing = EnumFacing.DOWN;
                    break;
                }
            case 2:
                {
                    enumFacing = EnumFacing.UP;
                    break;
                }
            case 3:
                {
                    enumFacing = EnumFacing.NORTH;
                    break;
                }
            case 4:
                {
                    enumFacing = EnumFacing.SOUTH;
                    break;
                }
            case 5:
                {
                    enumFacing = EnumFacing.WEST;
                    break;
                }
            case 6:
                {
                    enumFacing = EnumFacing.EAST;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return new EnumFacingImpl(enumFacing);
    }

    @Override
    @NotNull
    public IBlock getBlockEnum(@NotNull BlockType type2) {
        IBlock block2;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$3[type2.ordinal()]) {
            case 1:
                {
                    Block block = Blocks.field_150381_bn;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 2:
                {
                    BlockChest blockChest = Blocks.field_150486_ae;
                    Intrinsics.checkExpressionValueIsNotNull(blockChest, "");
                    Block $this$wrap$iv = blockChest;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 3:
                {
                    Block block = Blocks.field_150477_bB;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 4:
                {
                    Block block = Blocks.field_150447_bR;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 5:
                {
                    Block block = Blocks.field_150467_bQ;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 6:
                {
                    BlockSand blockSand = Blocks.field_150354_m;
                    Intrinsics.checkExpressionValueIsNotNull(blockSand, "");
                    Block $this$wrap$iv = blockSand;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 7:
                {
                    Block block = Blocks.field_150321_G;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 8:
                {
                    Block block = Blocks.field_150478_aa;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 9:
                {
                    Block block = Blocks.field_150462_ai;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 10:
                {
                    Block block = Blocks.field_150460_al;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 11:
                {
                    Block block = Blocks.field_150392_bi;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 12:
                {
                    Block block = Blocks.field_150367_z;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 13:
                {
                    Block block = Blocks.field_150456_au;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 14:
                {
                    Block block = Blocks.field_150452_aw;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 15:
                {
                    Block block = Blocks.field_150335_W;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 16:
                {
                    Block block = Blocks.field_180393_cK;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 17:
                {
                    Block block = Blocks.field_180394_cL;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 18:
                {
                    Block block = Blocks.field_150429_aA;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 19:
                {
                    Block block = Blocks.field_150323_B;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 20:
                {
                    Block block = Blocks.field_150409_cd;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 21:
                {
                    Block block = Blocks.field_150431_aC;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 22:
                {
                    Block block = Blocks.field_150350_a;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 23:
                {
                    Block block = Blocks.field_150403_cj;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 24:
                {
                    Block block = Blocks.field_150432_aD;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 25:
                {
                    BlockStaticLiquid blockStaticLiquid = Blocks.field_150355_j;
                    Intrinsics.checkExpressionValueIsNotNull(blockStaticLiquid, "");
                    Block $this$wrap$iv = blockStaticLiquid;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 26:
                {
                    Block block = Blocks.field_180401_cv;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 27:
                {
                    BlockDynamicLiquid blockDynamicLiquid = Blocks.field_150358_i;
                    Intrinsics.checkExpressionValueIsNotNull(blockDynamicLiquid, "");
                    Block $this$wrap$iv = blockDynamicLiquid;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 28:
                {
                    Block block = Blocks.field_150365_q;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 29:
                {
                    Block block = Blocks.field_150366_p;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 30:
                {
                    Block block = Blocks.field_150352_o;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 31:
                {
                    Block block = Blocks.field_150450_ax;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 32:
                {
                    Block block = Blocks.field_150369_x;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 33:
                {
                    Block block = Blocks.field_150482_ag;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 34:
                {
                    Block block = Blocks.field_150412_bA;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 35:
                {
                    Block block = Blocks.field_150449_bY;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 36:
                {
                    Block block = Blocks.field_150435_aG;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 37:
                {
                    Block block = Blocks.field_150426_aN;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 38:
                {
                    Block block = Blocks.field_150468_ap;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 39:
                {
                    Block block = Blocks.field_150402_ci;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 40:
                {
                    Block block = Blocks.field_150339_S;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 41:
                {
                    Block block = Blocks.field_150340_R;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 42:
                {
                    Block block = Blocks.field_150484_ah;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 43:
                {
                    Block block = Blocks.field_150475_bE;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 44:
                {
                    Block block = Blocks.field_150451_bX;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 45:
                {
                    Block block = Blocks.field_150368_y;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 46:
                {
                    BlockFire blockFire = Blocks.field_150480_ab;
                    Intrinsics.checkExpressionValueIsNotNull(blockFire, "");
                    Block $this$wrap$iv = blockFire;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 47:
                {
                    Block block = Blocks.field_150341_Y;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 48:
                {
                    Block block = Blocks.field_150474_ac;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 49:
                {
                    Block block = Blocks.field_150378_br;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 50:
                {
                    Block block = Blocks.field_150342_X;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 51:
                {
                    Block block = Blocks.field_150483_bI;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 52:
                {
                    BlockStaticLiquid blockStaticLiquid = Blocks.field_150353_l;
                    Intrinsics.checkExpressionValueIsNotNull(blockStaticLiquid, "");
                    Block $this$wrap$iv = blockStaticLiquid;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 53:
                {
                    BlockDynamicLiquid blockDynamicLiquid = Blocks.field_150356_k;
                    Intrinsics.checkExpressionValueIsNotNull(blockDynamicLiquid, "");
                    Block $this$wrap$iv = blockDynamicLiquid;

                    block2 = new BlockImpl($this$wrap$iv);
                    break;
                }
            case 54:
                {
                    Block block = Blocks.field_150470_am;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 55:
                {
                    Block block = Blocks.field_150380_bt;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 56:
                {
                    Block block = Blocks.field_150420_aW;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 57:
                {
                    Block block = Blocks.field_150419_aX;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            case 58:
                {
                    Block block = Blocks.field_150458_ak;
                    Intrinsics.checkExpressionValueIsNotNull(block, "");

                    block2 = new BlockImpl(block);
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return block2;
    }

    @Override
    @NotNull
    public IMaterial getMaterialEnum(@NotNull MaterialType type2) {
        Material material;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$4[type2.ordinal()]) {
            case 1:
                {
                    material = Material.field_151579_a;
                    break;
                }
            case 2:
                {
                    material = Material.field_151586_h;
                    break;
                }
            case 3:
                {
                    material = Material.field_151587_i;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        Intrinsics.checkExpressionValueIsNotNull(material, "");
        return new MaterialImpl(material);
    }

    @Override
    @NotNull
    public IStatBase getStatEnum(@NotNull StatType type2) {
        StatBase statBase;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$5[type2.ordinal()]) {
            case 1:
                {
                    statBase = StatList.field_75953_u;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        Intrinsics.checkExpressionValueIsNotNull(statBase, "");
        return new StatBaseImpl(statBase);
    }

    @Override
    @NotNull
    public IItem getItemEnum(@NotNull ItemType type2) {
        Item item;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$6[type2.ordinal()]) {
            case 1:
                {
                    item = Items.field_151009_A;
                    break;
                }
            case 2:
                {
                    item = Items.field_151054_z;
                    break;
                }
            case 3:
                {
                    item = Items.field_151033_d;
                    break;
                }
            case 4:
                {
                    item = Items.field_151129_at;
                    break;
                }
            case 5:
                {
                    item = Items.field_151099_bA;
                    break;
                }
            case 6:
                {
                    item = Items.field_151131_as;
                    break;
                }
            case 7:
                {
                    item = Items.field_151095_cc;
                    break;
                }
            case 8:
                {
                    item = Items.field_151068_bn;
                    break;
                }
            case 9:
                {
                    item = Items.field_151144_bL;
                    break;
                }
            case 10:
                {
                    item = Items.field_179565_cj;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return new ItemImpl<Item>(item);
    }

    @Override
    @NotNull
    public IEnchantment getEnchantmentEnum(@NotNull EnchantmentType type2) {
        Enchantment enchantment;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$7[type2.ordinal()]) {
            case 1:
                {
                    enchantment = Enchantments.field_185302_k;
                    break;
                }
            case 2:
                {
                    enchantment = Enchantments.field_185309_u;
                    break;
                }
            case 3:
                {
                    enchantment = Enchantments.field_180310_c;
                    break;
                }
            case 4:
                {
                    enchantment = Enchantments.field_180309_e;
                    break;
                }
            case 5:
                {
                    enchantment = Enchantments.field_180308_g;
                    break;
                }
            case 6:
                {
                    enchantment = Enchantments.field_92091_k;
                    break;
                }
            case 7:
                {
                    enchantment = Enchantments.field_77329_d;
                    break;
                }
            case 8:
                {
                    enchantment = Enchantments.field_185298_f;
                    break;
                }
            case 9:
                {
                    enchantment = Enchantments.field_185299_g;
                    break;
                }
            case 10:
                {
                    enchantment = Enchantments.field_185297_d;
                    break;
                }
            case 11:
                {
                    enchantment = Enchantments.field_185307_s;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        Intrinsics.checkExpressionValueIsNotNull(enchantment, "");
        return new EnchantmentImpl(enchantment);
    }

    @Override
    @NotNull
    public IVertexFormat getVertexFormatEnum(@NotNull WDefaultVertexFormats type2) {
        VertexFormat vertexFormat;
        Intrinsics.checkParameterIsNotNull((Object) type2, "");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$8[type2.ordinal()]) {
            case 1:
                {
                    vertexFormat = DefaultVertexFormats.field_181705_e;
                    break;
                }
            case 2:
                {
                    vertexFormat = DefaultVertexFormats.field_181707_g;
                    break;
                }
            case 3:
                {
                    vertexFormat = DefaultVertexFormats.field_181706_f;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        Intrinsics.checkExpressionValueIsNotNull(vertexFormat, "");
        return new VertexFormatImpl(vertexFormat);
    }

    @Override
    @NotNull
    public IFontRenderer wrapFontRenderer(@NotNull IWrappedFontRenderer fontRenderer) {
        Intrinsics.checkParameterIsNotNull(fontRenderer, "");
        return new FontRendererImpl(new FontRendererWrapper(fontRenderer));
    }

    @Override
    @NotNull
    public IGuiScreen wrapGuiScreen(@NotNull WrappedGuiScreen clickGui) {
        Intrinsics.checkParameterIsNotNull(clickGui, "");
        GuiScreenImpl<GuiScreen> instance = new GuiScreenImpl<GuiScreen>(new GuiScreenWrapper(clickGui));
        clickGui.setRepresentedScreen(instance);
        return instance;
    }

    @Override
    @NotNull
    public IVertexBuffer createSafeVertexBuffer(@NotNull IVertexFormat vertexFormat) {
        VertexFormat vertexFormat2;
        Intrinsics.checkParameterIsNotNull(vertexFormat, "");

        VertexFormat vertexFormat3 = vertexFormat2 = ((VertexFormatImpl) vertexFormat).getWrapped();
        VertexBuffer $this$wrap$iv = new SafeVertexBuffer(vertexFormat3);

        return new VertexBufferImpl($this$wrap$iv);
    }

    @Override
    public void wrapCreativeTab(
            @NotNull String name, @NotNull WrappedCreativeTabs wrappedCreativeTabs) {
        Intrinsics.checkParameterIsNotNull(name, "");
        Intrinsics.checkParameterIsNotNull(wrappedCreativeTabs, "");
        wrappedCreativeTabs.setRepresentedType(new CreativeTabsImpl(new CreativeTabsWrapper(wrappedCreativeTabs, name)));
    }

    @Override
    public void wrapGuiSlot(
            @NotNull WrappedGuiSlot wrappedGuiSlot,
            @NotNull IMinecraft mc,
            int width,
            int height,
            int top,
            int bottom,
            int slotHeight) {
        Intrinsics.checkParameterIsNotNull(wrappedGuiSlot, "");
        Intrinsics.checkParameterIsNotNull(mc, "");
        new GuiSlotWrapper(wrappedGuiSlot, mc, width, height, top, bottom, slotHeight);
    }

    @Override
    @NotNull
    public IGlStateManager getGlStateManager() {
        return GlStateManagerImpl.INSTANCE;
    }

    @Override
    @NotNull
    public IPacket createCPacketEncryptionResponse(
            @NotNull SecretKey secretKey,
            @NotNull PublicKey publicKey,
            @NotNull byte[] verifyToken) {
        Intrinsics.checkParameterIsNotNull(secretKey, "");
        Intrinsics.checkParameterIsNotNull(publicKey, "");
        Intrinsics.checkParameterIsNotNull(verifyToken, "");
        return new PacketImpl<Packet<?>>(new CPacketEncryptionResponse(secretKey, publicKey, verifyToken));
    }

    private ClassProviderImpl() {}

    static {
        ClassProviderImpl classProviderImpl;
        INSTANCE = classProviderImpl = new ClassProviderImpl();
    }
}
