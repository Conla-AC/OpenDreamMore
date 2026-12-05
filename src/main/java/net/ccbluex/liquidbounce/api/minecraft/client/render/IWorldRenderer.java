package net.ccbluex.liquidbounce.api.minecraft.client.render;

import java.nio.ByteBuffer;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import org.jetbrains.annotations.NotNull;

public interface IWorldRenderer {
    @NotNull
    public ByteBuffer getByteBuffer();

    @NotNull
    public IVertexFormat getVertexFormat();

    public void begin(int intValue, @NotNull IVertexFormat vertexFormat);

    @NotNull
    public IWorldRenderer pos(double doubleValue, double doubleValue2, double doubleValue3);

    public void endVertex();

    @NotNull
    public IWorldRenderer tex(double doubleValue, double doubleValue2);

    @NotNull
    public IWorldRenderer color(
            float floatValue, float floatValue2, float floatValue3, float floatValue4);

    public void finishDrawing();

    public void reset();
}
