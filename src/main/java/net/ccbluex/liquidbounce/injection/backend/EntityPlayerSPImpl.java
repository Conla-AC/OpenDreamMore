package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovementInput;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;

public class EntityPlayerSPImpl<T extends EntityPlayerSP> extends AbstractClientPlayerImpl<T>
        implements IEntityPlayerSP {
    @Override
    public int getHorseJumpPowerCounter() {
        return ((EntityPlayerSP) this.getWrapped()).field_110320_a;
    }

    @Override
    public void setHorseJumpPowerCounter(int value2) {
        ((EntityPlayerSP) this.getWrapped()).field_110320_a = value2;
    }

    @Override
    public float getHorseJumpPower() {
        return ((EntityPlayerSP) this.getWrapped()).field_110321_bQ;
    }

    @Override
    public void setHorseJumpPower(float value2) {
        ((EntityPlayerSP) this.getWrapped()).field_110321_bQ = value2;
    }

    @Override
    public boolean isHandActive() {
        return ((EntityPlayerSP) this.getWrapped()).func_184587_cr();
    }

    @Override
    @NotNull
    public IINetHandlerPlayClient getSendQueue() {
        NetHandlerPlayClient netHandlerPlayClient = ((EntityPlayerSP) this.getWrapped()).field_71174_a;
        Intrinsics.checkExpressionValueIsNotNull(netHandlerPlayClient, "");

        return new INetHandlerPlayClientImpl(netHandlerPlayClient);
    }

    @Override
    @NotNull
    public IMovementInput getMovementInput() {
        MovementInput movementInput = ((EntityPlayerSP) this.getWrapped()).field_71158_b;
        Intrinsics.checkExpressionValueIsNotNull(movementInput, "");

        return new MovementInputImpl(movementInput);
    }

    @Override
    public boolean getSneaking() {
        return ((EntityPlayerSP) this.getWrapped()).func_70093_af();
    }

    @Override
    public boolean isSneaking() {
        return this.getSneaking();
    }

    @Override
    public boolean getServerSprintState() {
        return ((EntityPlayerSP) this.getWrapped()).field_175171_bO;
    }

    @Override
    public void setServerSprintState(boolean value2) {
        ((EntityPlayerSP) this.getWrapped()).field_175171_bO = value2;
    }

    @Override
    public void sendChatMessage(@NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(msg, "");
        ((EntityPlayerSP) this.getWrapped()).func_71165_d(msg);
    }

    @Override
    public void respawnPlayer() {
        ((EntityPlayerSP) this.getWrapped()).func_71004_bE();
    }

    @Override
    public void addChatMessage(@NotNull IIChatComponent component) {
        Intrinsics.checkParameterIsNotNull(component, "");
        EntityPlayerSP player = this.getWrapped();

        player.func_145747_a(((IChatComponentImpl) component).getWrapped());
    }

    @Override
    public void closeScreen() {
        ((EntityPlayerSP) this.getWrapped()).func_71053_j();
    }

    public EntityPlayerSPImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
