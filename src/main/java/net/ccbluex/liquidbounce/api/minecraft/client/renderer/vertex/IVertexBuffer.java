package net.ccbluex.liquidbounce.api.minecraft.client.renderer.vertex;

import java.nio.ByteBuffer;
import org.jetbrains.annotations.NotNull;

public interface IVertexBuffer {
    public void deleteGlBuffers();

    public void bindBuffer();

    public void drawArrays(int intValue);

    public void unbindBuffer();

    public void bufferData(@NotNull ByteBuffer byteBuffer);
}
