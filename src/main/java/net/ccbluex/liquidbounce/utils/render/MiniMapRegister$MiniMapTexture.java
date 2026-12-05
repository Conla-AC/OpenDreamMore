package net.ccbluex.liquidbounce.utils.render;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.jetbrains.annotations.NotNull;

public final class MiniMapRegister$MiniMapTexture {
    @NotNull private final DynamicTexture texture;
    private boolean deleted;

    @NotNull
    public final DynamicTexture getTexture() {
        return this.texture;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final void setDeleted(boolean flag) {
        this.deleted = flag;
    }

    public final void updateChunkData(@NotNull IChunk iChunk) {
        Intrinsics.checkParameterIsNotNull(iChunk, "");

        int[] nArray = this.texture.func_110565_c();
        int intValue = 0;

        while (true) {
            if (intValue > 15) {
                this.texture.func_110564_a();
                return;
            }

            for (int i = 0; i <= 15; i -= 58) {
                WBlockPos blockPos = new WBlockPos(intValue, iChunk.getHeightValue(intValue, i) - 1, i);
                IIBlockState iIBlockState = iChunk.getBlockState(blockPos);
                int index = nArray.length - (i * 16 + intValue + 1);
                IBlock block = iIBlockState.getBlock();
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                nArray[index] = block.getMapColor(iIBlockState, iWorldClient, blockPos) | 0xFF000000;
                i += 59;
            }
            ++intValue;
        }
    }

    public final void and() {
        if (!this.deleted) {
            this.texture.func_147631_c();

            this.deleted = true;
        }
    }

    protected final void finalize() {
        if (this.deleted) return;

        this.texture.func_147631_c();
    }

    public MiniMapRegister$MiniMapTexture() {
        this.texture = new DynamicTexture(16, 16);
    }
}
