package net.ccbluex.liquidbounce.injection.forge.mixins.entity;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.ClickWindowEvent;
import net.ccbluex.liquidbounce.features.module.modules.exploit.AbortBreaking;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoSlow;
import net.ccbluex.liquidbounce.features.module.modules.render.Animations;
import net.ccbluex.liquidbounce.injection.backend.EntityImplKt;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt;
import net.ccbluex.liquidbounce.utils.render.FirstPersonArmTransform;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCommandBlock;
import net.minecraft.block.BlockStructure;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {PlayerControllerMP.class})
public abstract class MixinPlayerControllerMP {
    @Shadow protected Minecraft field_78776_a;
    @Shadow private GameType field_78779_k = GameType.SURVIVAL;
    @Shadow private NetHandlerPlayClient field_78774_b;

    @Shadow
    public abstract void func_78750_j();

    @Shadow
    public abstract float func_78757_d();

    @Inject(
            method = {"attackEntity"},
            at = {
                @At(
                        value = "INVOKE",
                        target =
                                "Lnet/minecraft/client/multiplayer/PlayerControllerMP;syncCurrentPlayItem()V")
            })
    private void attackEntity(
            EntityPlayer entityPlayer, Entity targetEntity, CallbackInfo callbackInfo) {
        LiquidBounce.eventManager.callEvent(new AttackEvent(EntityImplKt.wrap(targetEntity)));
    }

    @Inject(
            method = {"getIsHittingBlock"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void getIsHittingBlock(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (LiquidBounce.moduleManager.requireModule(AbortBreaking.class).getState()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    @Inject(
            method = {"windowClick"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void windowClick(
            int windowId,
            int slotId,
            int mouseButton,
            ClickType type2,
            EntityPlayer player2,
            CallbackInfoReturnable<ItemStack> callbackInfo) {
        ClickWindowEvent event2 = new ClickWindowEvent(windowId, slotId, mouseButton, BackendExtentionsKt.toInt(type2));
        LiquidBounce.eventManager.callEvent(event2);
        if (event2.isCancelled()) {
            callbackInfo.cancel();
        }
    }

    @Overwrite
    public EnumActionResult func_187099_a(
            EntityPlayerSP player2,
            WorldClient worldIn,
            BlockPos pos,
            EnumFacing direction,
            Vec3d vec,
            EnumHand hand2) {
        Block block;
        this.func_78750_j();
        ItemStack itemstack = player2.func_184586_b(hand2);
        float f = (float) (vec.field_72450_a - (double) pos.func_177958_n());
        float floatValue = (float) (vec.field_72448_b - (double) pos.func_177956_o());
        float floatValue2 = (float) (vec.field_72449_c - (double) pos.func_177952_p());
        boolean flag = false;
        if (!this.field_78776_a.field_71441_e.func_175723_af().func_177746_a(pos)) {
            return EnumActionResult.FAIL;
        }
        PlayerInteractEvent.RightClickBlock event2 =
                ForgeHooks.onRightClickBlock(player2, hand2, pos, direction, ForgeHooks.rayTraceEyeHitVec(player2, this.func_78757_d() + 1.0f));
        if (event2.isCanceled()) {
            this.field_78774_b.func_147297_a(new CPacketPlayerTryUseItemOnBlock(pos, direction, hand2, f, floatValue, floatValue2));
            return event2.getCancellationResult();
        }
        EnumActionResult result2 = EnumActionResult.PASS;
        if (this.field_78779_k != GameType.SPECTATOR) {
            ItemBlock itemblock;
            boolean bypass;
            EnumActionResult ret = itemstack.onItemUseFirst(player2, worldIn, pos, hand2, direction, f, floatValue, floatValue2);
            if (ret != EnumActionResult.PASS) {
                this.field_78774_b.func_147297_a(new CPacketPlayerTryUseItemOnBlock(pos, direction, hand2, f, floatValue, floatValue2));
                return ret;
            }
            IBlockState iblockstate = worldIn.func_180495_p(pos);
            boolean flag2 = bypass = player2.func_184614_ca().doesSneakBypassUse(worldIn, pos, player2) && player2.func_184592_cb().doesSneakBypassUse(worldIn, pos, player2);
            if (!player2.func_70093_af() || bypass || event2.getUseBlock() == Event.Result.ALLOW) {
                if (event2.getUseBlock() != Event.Result.DENY) {
                    flag = iblockstate.func_177230_c().func_180639_a(worldIn, pos, iblockstate, player2, hand2, direction, f, floatValue, floatValue2);
                }
                if (flag) {
                    result2 = EnumActionResult.SUCCESS;
                }
            }
            if (!flag
                    && itemstack.func_77973_b() instanceof ItemBlock
                    && !(itemblock = (ItemBlock) itemstack.func_77973_b()).func_179222_a(worldIn, pos, direction, player2, itemstack)) {
                return EnumActionResult.FAIL;
            }
        }
        this.field_78774_b.func_147297_a(new CPacketPlayerTryUseItemOnBlock(pos, direction, hand2, f, floatValue, floatValue2));
        if ((flag || this.field_78779_k == GameType.SPECTATOR)
                && event2.getUseItem() != Event.Result.ALLOW) {
            return EnumActionResult.SUCCESS;
        }
        if (itemstack.func_190926_b()) {
            return EnumActionResult.PASS;
        }
        if (player2.func_184811_cZ().func_185141_a(itemstack.func_77973_b())) {
            return EnumActionResult.PASS;
        }
        if (itemstack.func_77973_b() instanceof ItemBlock
                && !player2.func_189808_dh()
                && ((block = ((ItemBlock) itemstack.func_77973_b()).func_179223_d())
                                instanceof BlockCommandBlock
                        || block instanceof BlockStructure)) {
            return EnumActionResult.FAIL;
        }
        if (this.field_78779_k.func_77145_d()) {
            int i = itemstack.func_77960_j();
            int j = itemstack.func_190916_E();
            if (event2.getUseItem() != Event.Result.DENY) {
                EnumActionResult enumactionresult = itemstack.func_179546_a(player2, worldIn, pos, hand2, direction, f, floatValue, floatValue2);
                itemstack.func_77964_b(i);
                itemstack.func_190920_e(j);
                return enumactionresult;
            }
            return result2;
        }
        ItemStack copyForUse = itemstack.func_77946_l();
        if (event2.getUseItem() != Event.Result.DENY) {
            result2 = itemstack.func_179546_a(player2, worldIn, pos, hand2, direction, f, floatValue, floatValue2);
        }
        if (itemstack.func_190926_b()) {
            ForgeEventFactory.onPlayerDestroyItem(player2, copyForUse, hand2);
        }
        return result2;
    }

    @Overwrite
    public EnumActionResult func_187101_a(EntityPlayer player2, World worldIn, EnumHand hand2) {
        Animations ot = (Animations) LiquidBounce.moduleManager.requireModule(Animations.class);
        ItemStack itemstack = player2.func_184586_b(hand2);
        new ItemStack(Items.field_185159_cQ);
        if (this.field_78779_k == GameType.SPECTATOR) {
            return EnumActionResult.PASS;
        }
        this.func_78750_j();
        if (ot.getState()
                && this.field_78776_a.field_71439_g.func_184614_ca().func_77973_b()
                        instanceof ItemSword) {
            this.field_78774_b.func_147297_a(new CPacketPlayerTryUseItem(EnumHand.OFF_HAND));
        } else {
            this.field_78774_b.func_147297_a(new CPacketPlayerTryUseItem(hand2));
        }
        FirstPersonArmTransform.the = true;
        if (player2.func_184811_cZ().func_185141_a(itemstack.func_77973_b())) {
            return EnumActionResult.PASS;
        }
        EnumActionResult cancelResult = ForgeHooks.onItemRightClick(player2, hand2);
        if (cancelResult != null) {
            return cancelResult;
        }
        int i = itemstack.func_190916_E();
        ActionResult<ItemStack> actionresult = itemstack.func_77957_a(worldIn, player2, hand2);
        ItemStack itemstack1 = actionresult.func_188398_b();
        if (itemstack1 != itemstack || itemstack1.func_190916_E() != i) {
            player2.func_184611_a(hand2, itemstack1);
            if (itemstack1.func_190926_b()) {
                ForgeEventFactory.onPlayerDestroyItem(player2, itemstack, hand2);
            }
        }
        return actionresult.func_188397_a();
    }

    @Overwrite
    public void func_78766_c(EntityPlayer playerIn) {
        NoSlow noSlow = (NoSlow) LiquidBounce.moduleManager.requireModule(NoSlow.class);
        FirstPersonArmTransform.the = false;
        this.func_78750_j();
        this.field_78774_b.func_147297_a(new CPacketPlayerDigging(CPacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.field_177992_a, EnumFacing.DOWN));
        playerIn.func_184597_cx();
    }
}
