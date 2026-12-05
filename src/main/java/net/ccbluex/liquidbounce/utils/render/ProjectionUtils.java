package net.ccbluex.liquidbounce.utils.render;

import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class ProjectionUtils {
    public static Matrix4f the(int intValue) {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer(16);
        GL11.glGetFloat(intValue, floatBuffer);
        return (Matrix4f) new Matrix4f().load(floatBuffer);
    }

    public static Vector2f the(
            Vector3f vector3f, Matrix4f matrix4f, Matrix4f matrix4f2, int intValue, int intValue2) {
        Vector4f vector4f = the(the(new Vector4f(vector3f.x, vector3f.y, vector3f.z, 1.0F), matrix4f), matrix4f2);
        Vector3f vector3f2 = new Vector3f(vector4f.x / vector4f.w, vector4f.y / vector4f.w, vector4f.z / vector4f.w);
        float floatValue = (vector3f2.x + 1.0F) / 2.0F * intValue;
        float floatValue2 = (1.0F - vector3f2.y) / 2.0F * intValue2;
        return !(vector3f2.z < -1.0D) && !(vector3f2.z > 1.0) ? new Vector2f(floatValue, floatValue2) : null;
    }

    public static Vector4f the(Vector4f vector4f, Matrix4f matrix4f) {
        return new Vector4f(
                vector4f.x * matrix4f.m00
                        + vector4f.y * matrix4f.m10
                        + vector4f.z * matrix4f.m20
                        + vector4f.w * matrix4f.m30,
                vector4f.x * matrix4f.m01
                        + vector4f.y * matrix4f.m11
                        + vector4f.z * matrix4f.m21
                        + vector4f.w * matrix4f.m31,
                vector4f.x * matrix4f.m02
                        + vector4f.y * matrix4f.m12
                        + vector4f.z * matrix4f.m22
                        + vector4f.w * matrix4f.m32,
                vector4f.x * matrix4f.m03
                        + vector4f.y * matrix4f.m13
                        + vector4f.z * matrix4f.m23
                        + vector4f.w * matrix4f.m33);
    }
}
