package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "BufferSpeed",
        description = "Allows you to walk faster on slabs and stairs.",
        category = ModuleCategory.MOVEMENT)
public final class BufferSpeed extends Module {
    private final BoolValue speedLimitValue;
    private final FloatValue maxSpeedValue;
    private final BoolValue bufferValue;
    private final BoolValue stairsValue;
    private final FloatValue stairsBoostValue;
    private final ListValue stairsModeValue;
    private final BoolValue slabsValue;
    private final FloatValue slabsBoostValue;
    private final ListValue slabsModeValue;
    private final BoolValue iceValue;
    private final FloatValue iceBoostValue;
    private final BoolValue snowValue;
    private final FloatValue snowBoostValue;
    private final BoolValue snowPortValue;
    private final BoolValue wallValue;
    private final FloatValue wallBoostValue;
    private final ListValue wallModeValue;
    private final BoolValue headBlockValue;
    private final FloatValue headBlockBoostValue;
    private final BoolValue slimeValue;
    private final BoolValue airStrafeValue;
    private final BoolValue noHurtValue;
    private double speed;
    private boolean his;
    private boolean from;
    private boolean not;
    private boolean n;
    private boolean t;

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        int intValue;
        byte byteValue = 2;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if ((player != null)) {
            Module speedModule = LiquidBounce.INSTANCE.getModuleManager().requireModule(Speed.class);
            if (speedModule == null) {
                Intrinsics.throwNpe();
            }
            if ((!(speedModule.getState()))
                    && ((!((Boolean) this.noHurtValue.get())) || (player.getHurtTime() <= 0))) {
                WBlockPos blockPos;
                blockPos = new WBlockPos(player.getPosX(), player.getEntityBoundingBox().getMinY(), player.getPosZ());
                if (!(!this.from && (!this.his || player.getMotionY() != 0.0))) {
                    player.setMotionY(-1.0D);

                    this.his = false;

                    this.from = false;
                }
                if (this.not || this.not) {
                    player.setSpeedInAir(0.0211F);

                    this.n = true;
                } else if (this.n) {
                    player.setSpeedInAir(0.02F);

                    this.n = false;
                }
                if ((((MovementUtils.of()) && (!(player.isSneaking()))) && (!(player.isInWater())))
                        && (!(MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()))) {
                    if (!(player.getOnGround())) {

                        this.speed = 0.0;

                        if ((Boolean) this.airStrafeValue.get()) {
                            MovementUtils.the(0.0F, 1, null);
                        }

                        return;
                    } else {
                        this.not = false;
                        if (!(((Boolean) this.slimeValue.get())
                                && ((MinecraftInstance.classProvider.isBlockSlime(BlockUtils.getBlock(blockPos.down())))
                                        || (MinecraftInstance.classProvider.isBlockSlime(BlockUtils.getBlock(blockPos)))))) {
                            if ((Boolean) this.slabsValue.get()
                                    && MinecraftInstance.classProvider.isBlockSlab(BlockUtils.getBlock(blockPos))) {
                                String slabsMode = (String) this.slabsModeValue.get();

                                if (slabsMode == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                }

                                String text = slabsMode.toLowerCase();
                                Intrinsics.checkExpressionValueIsNotNull(text, "");
                                slabsMode = text;
                                slabsMode.hashCode();

                                switch (slabsMode) {
                                    case "old":
                                        {
                                            float floatValue = ((Number) this.slabsBoostValue.get()).floatValue();

                                            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                                            if (player2 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            player2.setMotionX(player2.getMotionX() * floatValue);
                                            player2.setMotionZ(player2.getMotionX() * floatValue);
                                            MovementUtils movementUtils = MovementUtils.the;
                                            the(this, movementUtils.getSpeed());

                                            if (((Boolean) be(this).get()).booleanValue()
                                                    && !(the(this)
                                                                    - ((Number) and(this).get()).doubleValue()
                                                            <= 0)) {
                                                Number number = (Number) and(this).get();
                                                the(this, number.floatValue());
                                            }

                                            return;
                                        }

                                    case "new":
                                        {
                                            this.not = true;
                                            if (!this.t) {
                                                player.setOnGround(false);

                                                MovementUtils.strafe(0.375F);
                                                player.jump();

                                                player.setMotionY(Double.longBitsToDouble(4601057523306793533L << 640));
                                                return;
                                            }

                                            player.jump();
                                            player.setOnGround(false);

                                            this.t = false;
                                            return;
                                        }
                                }
                            }
                            if ((Boolean) this.stairsValue.get()
                                    && (MinecraftInstance.classProvider.isBlockStairs(BlockUtils.getBlock(blockPos.down()))
                                            || MinecraftInstance.classProvider.isBlockStairs(BlockUtils.getBlock(blockPos)))) {
                                String stairsMode = (String) this.stairsModeValue.get();

                                if (stairsMode == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                }

                                String text2 = stairsMode.toLowerCase();
                                Intrinsics.checkExpressionValueIsNotNull(text2, "");
                                stairsMode = text2;
                                stairsMode.hashCode();

                                switch (stairsMode) {
                                    case "old":
                                        {
                                            float floatValue2 = ((Number) this.stairsBoostValue.get()).floatValue();

                                            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                                            if (player3 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            player3.setMotionX(player3.getMotionX() * floatValue2);
                                            player3.setMotionZ(player3.getMotionX() * floatValue2);
                                            MovementUtils movementUtils2 = MovementUtils.the;
                                            the(this, movementUtils2.getSpeed());

                                            if (((Boolean) be(this).get()).booleanValue()
                                                    && !(the(this)
                                                                    - ((Number) and(this).get()).doubleValue()
                                                            <= 0)) {
                                                Number number2 = (Number) and(this).get();
                                                the(this, number2.floatValue());
                                            }

                                            return;
                                        }

                                    case "new":
                                        {
                                            this.not = true;
                                            if (!this.t) {
                                                player.setOnGround(false);
                                                MovementUtils.strafe(0.375F);
                                                player.jump();
                                                player.setMotionY(0.41D);
                                                return;
                                            }

                                            player.jump();
                                            player.setOnGround(false);

                                            this.t = false;
                                            return;
                                        }
                                }
                            }
                            this.t = true;
                            if ((Boolean) this.headBlockValue.get()
                                    && Intrinsics.areEqual(BlockUtils.getBlock(blockPos.up(byteValue)), MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR))) {
                                float floatValue3 = ((Number) this.headBlockBoostValue.get()).floatValue();

                                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                                if (player4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                player4.setMotionX(player4.getMotionX() * floatValue3);
                                player4.setMotionZ(player4.getMotionX() * floatValue3);
                                MovementUtils movementUtils3 = MovementUtils.the;
                                the(this, movementUtils3.getSpeed());

                                if ((Boolean) be(this).get()
                                        && the(this) > ((Number) and(this).get()).doubleValue()) {
                                    Number number3 = (Number) and(this).get();
                                    the(this, number3.floatValue());
                                }

                                return;
                            }
                            if (!(((Boolean) this.iceValue.get())
                                    && ((Intrinsics.areEqual(BlockUtils.getBlock(blockPos.down()), MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE)))
                                            || (Intrinsics.areEqual(BlockUtils.getBlock(blockPos.down()), MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED)))))) {
                                if (((Boolean) this.snowValue.get())
                                        && (Intrinsics.areEqual(BlockUtils.getBlock(blockPos), MinecraftInstance.classProvider.getBlockEnum(BlockType.SNOW_LAYER)))) {
                                    if (((Boolean) this.snowPortValue.get())) {
                                        if (!(player.getPosY() - (int) player.getPosY()
                                                >= 0.125D)) {
                                            player.jump();

                                            this.from = true;
                                        } else {
                                            float floatValue5 = ((Number) this.snowBoostValue.get()).floatValue();

                                            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                                            if (player6 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            player6.setMotionX(player6.getMotionX() * floatValue5);
                                            player6.setMotionZ(player6.getMotionX() * floatValue5);
                                            MovementUtils movementUtils5 = MovementUtils.the;
                                            the(this, movementUtils5.getSpeed());

                                            if ((Boolean) be(this).get()
                                                    && the(this)
                                                            > ((Number) and(this).get()).doubleValue()) {
                                                Number number5 = (Number) and(this).get();
                                                the(this, number5.floatValue());
                                            }
                                        }
                                        return;
                                    } else {
                                        double doubleValue;
                                        intValue = (doubleValue = player.getPosY() - (int) player.getPosY() - 0.125D) == 0.0 ? 0 : (doubleValue < 0.0 ? -1 : 1);
                                        if ((intValue >= 0)) {
                                            if (!(player.getPosY() - (int) player.getPosY()
                                                    >= 0.125D)) {
                                                player.jump();

                                                this.from = true;
                                            } else {
                                                float floatValue5 = ((Number) this.snowBoostValue.get()).floatValue();

                                                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                                                if (player6 == null) {
                                                    Intrinsics.throwNpe();
                                                }

                                                player6.setMotionX(player6.getMotionX() * floatValue5);
                                                player6.setMotionZ(player6.getMotionX() * floatValue5);
                                                MovementUtils movementUtils5 = MovementUtils.the;
                                                the(this, movementUtils5.getSpeed());

                                                if ((Boolean) be(this).get()
                                                        && the(this)
                                                                > ((Number) and(this).get()).doubleValue()) {
                                                    Number number5 = (Number) and(this).get();
                                                    the(this, number5.floatValue());
                                                }
                                            }
                                            return;
                                        } else {
                                            {
                                                int intValue2 = ((Boolean) this.wallValue.get()).booleanValue() ? 1 : 0;
                                                if (intValue2 != 0) {
                                                    String wallMode = (String) this.wallModeValue.get();

                                                    if (wallMode == null) {
                                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                                    }

                                                    String text3 = wallMode.toLowerCase();
                                                    Intrinsics.checkExpressionValueIsNotNull(text3, "");
                                                    wallMode = text3;
                                                    intValue2 = wallMode.hashCode();

                                                    switch (intValue2) {
                                                        case 110119:
                                                            if (!wallMode.equals("old")) {
                                                                break;
                                                            } else {
                                                                if ((!player.isCollidedVertically()
                                                                                || !this.be())
                                                                        && MinecraftInstance.classProvider.isBlockAir(
                                                                                        BlockUtils.getBlock(
                                                                                                        new WBlockPos(player.getPosX(), player.getPosY() + 2.0D, player.getPosZ())))) {
                                                                    break;
                                                                }

                                                                float floatValue4 = ((Number) this.wallBoostValue.get()).floatValue();

                                                                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                                                                if (player5 == null) {
                                                                    Intrinsics.throwNpe();
                                                                }

                                                                player5.setMotionX(player5.getMotionX() * floatValue4);
                                                                player5.setMotionZ(player5.getMotionX() * floatValue4);
                                                                MovementUtils movementUtils4 = MovementUtils.the;
                                                                the(this, movementUtils4.getSpeed());

                                                                if ((Boolean) be(this).get()
                                                                        && the(this)
                                                                                > ((Number) and(this).get()).doubleValue()) {
                                                                    Number number4 = (Number) and(this).get();
                                                                    the(this, number4.floatValue());
                                                                }

                                                                return;
                                                            }
                                                        case 108960:
                                                            if (wallMode.equals("new")
                                                                    && this.be()
                                                                    && !player.getMovementInput().getJump()) {
                                                                player.jump();

                                                                player.setMotionY(Double.longBitsToDouble(1086117423L + (-85027965309224656L >>> 66)));

                                                                player.setMotionX(player.getMotionX() * Double.longBitsToDouble(2303546173403734999L << 4545));

                                                                player.setMotionZ(player.getMotionX() * Double.longBitsToDouble(2303546173403734999L << 18689));

                                                                this.his = true;
                                                                return;
                                                            }
                                                    }
                                                }

                                                float speed = MovementUtils.the.getSpeed();
                                                if (this.speed < speed) {
                                                    double doubleValue2 = speed;
                                                    this.speed = doubleValue2;
                                                }

                                                if ((Boolean) this.bufferValue.get()
                                                        && this.speed > 0.2F) {
                                                    this.speed = this.speed / 1.0199999809265137D;
                                                    MovementUtils.strafe((float) this.speed);
                                                    return;
                                                }

                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    {
                                        int intValue2 = ((Boolean) this.wallValue.get()).booleanValue() ? 1 : 0;
                                        if (intValue2 != 0) {
                                            String wallMode = (String) this.wallModeValue.get();

                                            if (wallMode == null) {
                                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                            }

                                            String text3 = wallMode.toLowerCase();
                                            Intrinsics.checkExpressionValueIsNotNull(text3, "");
                                            wallMode = text3;
                                            intValue2 = wallMode.hashCode();

                                            switch (intValue2) {
                                                case 110119:
                                                    if (!wallMode.equals("old")) {
                                                        break;
                                                    } else {
                                                        if ((!player.isCollidedVertically()
                                                                        || !this.be())
                                                                && MinecraftInstance.classProvider.isBlockAir(
                                                                                BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 2.0D, player.getPosZ())))) {
                                                            break;
                                                        }

                                                        float floatValue4 = ((Number) this.wallBoostValue.get()).floatValue();

                                                        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                                                        if (player5 == null) {
                                                            Intrinsics.throwNpe();
                                                        }

                                                        player5.setMotionX(player5.getMotionX() * floatValue4);
                                                        player5.setMotionZ(player5.getMotionX() * floatValue4);
                                                        MovementUtils movementUtils4 = MovementUtils.the;
                                                        the(this, movementUtils4.getSpeed());

                                                        if ((Boolean) be(this).get()
                                                                && the(this)
                                                                        > ((Number) and(this).get()).doubleValue()) {
                                                            Number number4 = (Number) and(this).get();
                                                            the(this, number4.floatValue());
                                                        }

                                                        return;
                                                    }
                                                case 108960:
                                                    if (wallMode.equals("new")
                                                            && this.be()
                                                            && !player.getMovementInput().getJump()) {
                                                        player.jump();

                                                        player.setMotionY(Double.longBitsToDouble(1086117423L + (-85027965309224656L >>> 66)));

                                                        player.setMotionX(player.getMotionX() * Double.longBitsToDouble(2303546173403734999L << 4545));

                                                        player.setMotionZ(player.getMotionX() * Double.longBitsToDouble(2303546173403734999L << 18689));

                                                        this.his = true;
                                                        return;
                                                    }
                                            }
                                        }

                                        float speed = MovementUtils.the.getSpeed();
                                        if (this.speed < speed) {
                                            double doubleValue2 = speed;
                                            this.speed = doubleValue2;
                                        }

                                        if ((Boolean) this.bufferValue.get() && this.speed > 0.2F) {
                                            this.speed = this.speed / 1.0199999809265137D;
                                            MovementUtils.strafe((float) this.speed);
                                            return;
                                        }

                                        return;
                                    }
                                }
                            } else {
                                float floatValue6 = ((Number) this.iceBoostValue.get()).floatValue();
                                IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                                if (player7 == null) {
                                    Intrinsics.throwNpe();
                                }
                                player7.setMotionX(player7.getMotionX() * floatValue6);
                                player7.setMotionZ(player7.getMotionX() * floatValue6);
                                MovementUtils movementUtils6 = MovementUtils.the;
                                the(this, movementUtils6.getSpeed());
                                if ((Boolean) be(this).get()
                                        && the(this) > ((Number) and(this).get()).doubleValue()) {
                                    Number number6 = (Number) and(this).get();
                                    the(this, number6.floatValue());
                                }
                                return;
                            }
                        } else {
                            player.jump();
                            player.setMotionX(player.getMotionY() * 1.132D);
                            player.setMotionY(0.08D);
                            player.setMotionZ(player.getMotionY() * Double.longBitsToDouble(-15636497906230364L >>> 32321 >>> 8257));
                            this.his = true;
                            return;
                        }
                    }
                } else {
                    this.the();
                    return;
                }
            } else {
                this.the();
                return;
            }
        } else {
            return;
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isSPacketPlayerPosLook(iPacket)) {
            return;
        }

        this.speed = 0.0;
    }

    @Override
    public void onEnable() {
        this.the();
    }

    @Override
    public void onDisable() {
        this.the();
    }

    private final void the() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        this.t = true;

        this.speed = 0.0;

        if (!this.n) {
            return;
        }
        player.setSpeedInAir(0.02F);

        this.n = false;
    }

    private final void boost(float f) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        player.setMotionX(player.getMotionX() * (double) f);
        player.setMotionZ(player.getMotionX() * (double) f);
        MovementUtils movementUtils = MovementUtils.the;
        BufferSpeed.the(this, movementUtils.getSpeed());

        if (!((Boolean) ((Value) BufferSpeed.be(this)).get()).booleanValue()) {
            return;
        }

        Number number = (Number) ((Value) BufferSpeed.and(this)).get();
        if (!(BufferSpeed.the(this) > number.doubleValue())) {
            return;
        }

        Number number2 = (Number) ((Value) BufferSpeed.and(this)).get();
        BufferSpeed.the(this, number2.floatValue());
    }

    private final boolean be() {
        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        final IWorldClient theWorld = MinecraftInstance.mc.getTheWorld();
        final List list2;
        final List list = list2 = new ArrayList();

        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }
        list2.add(new WBlockPos(thePlayer.getPosX(), thePlayer.getPosY() + 1, thePlayer.getPosZ() - 0.7D));
        list.add(new WBlockPos(thePlayer.getPosX() + 0.7D, thePlayer.getPosY() + 1, thePlayer.getPosZ()));
        list.add(new WBlockPos(thePlayer.getPosX(), thePlayer.getPosY() + 1, thePlayer.getPosZ() + 0.7D));
        list.add(new WBlockPos(thePlayer.getPosX() - 0.7D, thePlayer.getPosY() + 1, thePlayer.getPosZ()));
        for (final WBlockPos blockPos : (List<WBlockPos>) (List<?>) list) {
            if (theWorld == null) {
                Intrinsics.throwNpe();
            }
            final IIBlockState blockState = theWorld.getBlockState(blockPos);
            final IAxisAlignedBB collisionBoundingBox = blockState.getBlock().getCollisionBoundingBox(theWorld, blockPos, blockState);
            if ((collisionBoundingBox == null
                            || collisionBoundingBox.getMaxX() == collisionBoundingBox.getMinY() + 1)
                    && !blockState.getBlock().isTranslucent(blockState)
                    && Intrinsics.areEqual(blockState.getBlock(), MinecraftInstance.classProvider.getBlockEnum(BlockType.WATER))
                    && !MinecraftInstance.classProvider.isBlockSlab(blockState.getBlock())) {
                return true;
            }
            if (!Intrinsics.areEqual(blockState.getBlock(), MinecraftInstance.classProvider.getBlockEnum(BlockType.BARRIER))) {
                continue;
            }
            return true;
        }
        return false;
    }

    public BufferSpeed() {
        this.speedLimitValue = new BoolValue("SpeedLimit", true);
        this.maxSpeedValue = new FloatValue("MaxSpeed", 2.0f, 1.0f, 5.0F);
        this.bufferValue = new BoolValue("Buffer", true);
        this.stairsValue = new BoolValue("Stairs", true);
        this.stairsBoostValue = new FloatValue("StairsBoost", 1.87F, 1.0f, 2.0f);
        this.stairsModeValue = new ListValue("StairsMode", new String[] {"Old", "New"}, "New");
        this.slabsValue = new BoolValue("Slabs", true);
        this.slabsBoostValue = new FloatValue("SlabsBoost", 1.87F, 1.0f, 2.0f);
        this.slabsModeValue = new ListValue("SlabsMode", new String[] {"Old", "New"}, "New");
        this.iceValue = new BoolValue("Ice", false);
        this.iceBoostValue = new FloatValue("IceBoost", 1.342F, 1.0f, 2.0f);
        this.snowValue = new BoolValue("Snow", true);
        this.snowBoostValue = new FloatValue("SnowBoost", 1.87F, 1.0f, 2.0f);
        this.snowPortValue = new BoolValue("SnowPort", true);
        this.wallValue = new BoolValue("Wall", true);
        this.wallBoostValue = new FloatValue("WallBoost", 1.87F, 1.0f, 2.0f);
        this.wallModeValue = new ListValue("WallMode", new String[] {"Old", "New"}, "New");
        this.headBlockValue = new BoolValue("HeadBlock", true);
        this.headBlockBoostValue = new FloatValue("HeadBlockBoost", 1.87F, 1.0f, 2.0f);
        this.slimeValue = new BoolValue("Slime", true);
        this.airStrafeValue = new BoolValue("AirStrafe", false);
        this.noHurtValue = new BoolValue("NoHurt", true);
    }

    public static final double the(BufferSpeed bufferSpeed) {
        return bufferSpeed.speed;
    }

    public static final void the(BufferSpeed bufferSpeed, double d) {
        bufferSpeed.speed = d;
    }

    public static final BoolValue be(BufferSpeed bufferSpeed) {
        return bufferSpeed.speedLimitValue;
    }

    public static final FloatValue and(BufferSpeed bufferSpeed) {
        return bufferSpeed.maxSpeedValue;
    }
}
