package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Iterator;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;

@ModuleInfo(
        name = "Ignite",
        description = "Automatically sets targets around you on fire.",
        category = ModuleCategory.COMBAT)
public class Ignite extends Module {
    private final BoolValue lighterValue;
    private final BoolValue lavaValue;
    private final Stopwatch and;

    public Ignite() {
        this.lighterValue = new BoolValue("Lighter", true);
        this.lavaValue = new BoolValue("Lava", true);
        this.and = new Stopwatch();
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        byte byteValue = -1;
        Stopwatch stopwatch = this.and;
        long longValue = 309251961L;
        long longValue2 = 1293925963;

        if (stopwatch.the((longValue ^ longValue2 << 20096) + -1601269566L)) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            IWorldClient world = MinecraftInstance.mc.getTheWorld();
            if (player != null && world != null) {
                int intValue;

                boolean lighter = (Boolean) this.lighterValue.get();
                if (!lighter) {
                    intValue = byteValue;
                } else {
                    intValue = InventoryUtils.the(36, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.FLINT_AND_STEEL));
                }

                int intValue2 = intValue;

                Boolean lava = (Boolean) this.lavaValue.get();
                int intValue3;
                if (!lava) {
                    intValue3 = byteValue;
                } else {
                    intValue3 = InventoryUtils.the(26, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.LAVA_BUCKET));
                }

                int intValue4 = intValue3;
                if (intValue2 == byteValue && intValue4 == byteValue) {
                    return;
                }

                int intValue5 = intValue2 != byteValue ? intValue2 : intValue4;
                Iterator iterator = world.getLoadedEntityList().iterator();

                while (iterator.hasNext()) {
                    IEntity entity = (IEntity) iterator.next();
                    if (EntityTargetingUtils.the(entity, true) && !entity.isBurning()) {
                        WBlockPos blockPos = entity.getPosition();
                        double distanceSq = MinecraftInstance.mc.getThePlayer().getDistanceSq(blockPos);
                        longValue = 4626970109662776525L;

                        if (!(distanceSq >= Double.longBitsToDouble(longValue << 31168))
                                && BlockUtils.and(blockPos)
                                && MinecraftInstance.classProvider.isBlockAir(BlockUtils.getBlock(blockPos))) {
                            RotationUtils.and = true;

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue5 - 36));
                            IItemStack itemStack = MinecraftInstance.mc.getThePlayer().getInventory().getStackInSlot(intValue5);
                            if (!MinecraftInstance.classProvider.isItemBucket(itemStack.getItem())) {
                                for (EnumFacingType enumFacingType : EnumFacingType.values()) {
                                    IEnumFacing enumFacing = MinecraftInstance.classProvider.getEnumFacing(enumFacingType);
                                    WBlockPos blockPos2 = blockPos.offset(enumFacing);
                                    if (BlockUtils.a(blockPos2)) {
                                        double doubleValue = blockPos2.getX() + 0.5D - player.getPosX();
                                        double doubleValue2 = blockPos2.getY() + 0.5D - (player.getEntityBoundingBox().getMinY() + player.getEyeHeight());
                                        double doubleValue3 = blockPos2.getZ() + 0.5D - player.getPosZ();
                                        double doubleValue4 = Math.sqrt(doubleValue * doubleValue + doubleValue3 * doubleValue3);

                                        float floatValue = (float)(Math.atan2(doubleValue3, doubleValue) * 180.0D / 3.141592653589793D) - 90.0F;
                                        double doubleValue5 = Math.atan2(doubleValue2, doubleValue4) * 180.0D;
                                        longValue = -9218230760605459920L;

                                        float floatValue2 = (float)(-(doubleValue5 / Double.longBitsToDouble(longValue >>> 9857)));
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerLook(
                                                                        player.getRotationYaw()
                                                                                + WMathHelper.wrapAngleTo180_float(floatValue - player.getRotationYaw()),
                                                                        player.getRotationPitch()
                                                                                + WMathHelper.wrapAngleTo180_float(floatValue2 - player.getRotationPitch()),
                                                                        player.getOnGround()));
                                        if (MinecraftInstance.mc.getPlayerController().onPlayerRightClick(
                                                        player,
                                                        world,
                                                        itemStack,
                                                        blockPos2,
                                                        enumFacing.getOpposite(),
                                                        new WVec3(enumFacing.getDirectionVec()))) {
                                            player.swingItem();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                double doubleValue6 = blockPos.getX() + 0.5D - MinecraftInstance.mc.getThePlayer().getPosX();
                                double doubleValue7 = blockPos.getY() + 0.5D - (player.getEntityBoundingBox().getMinY() + player.getEyeHeight());
                                double doubleValue8 = blockPos.getZ() + 0.5D - player.getPosZ();
                                double doubleValue9 = Math.sqrt(doubleValue6 * doubleValue6 + doubleValue8 * doubleValue8);

                                float floatValue3 = (float)(Math.atan2(doubleValue8, doubleValue6) * 180.0D / 3.141592653589793D) - 90.0F;
                                double doubleValue10 = Math.atan2(doubleValue7, doubleValue9) * 180.0D;
                                longValue = 2307128328276022924L;

                                float floatValue4 = (float)(-(doubleValue10 / Double.longBitsToDouble(longValue << 28033)));
                                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                MinecraftInstance.classProvider.createCPacketPlayerLook(
                                                                player.getRotationYaw()
                                                                        + WMathHelper.wrapAngleTo180_float(floatValue3 - player.getRotationYaw()),
                                                                player.getRotationPitch()
                                                                        + WMathHelper.wrapAngleTo180_float(floatValue4 - player.getRotationPitch()),
                                                                player.getOnGround()));
                                MinecraftInstance.mc.getPlayerController().sendUseItem(player, world, itemStack);
                            }

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player.getInventory().getCurrentItem()));
                            RotationUtils.and = false;
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                            MinecraftInstance.classProvider.createCPacketPlayerLook(player.getRotationYaw(), player.getRotationPitch(), player.getOnGround()));

                            this.and.the();
                            break;
                        }
                    }
                }

                return;
            }

            return;
        }
    }
}
