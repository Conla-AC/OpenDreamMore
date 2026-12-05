package net.ccbluex.liquidbounce.utils.render.shader;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class ShaderGroupLoader {
    private final List<Shader> the;
    private final Map<String, Framebuffer> be;
    private final List<Framebuffer> and;
    private final Framebuffer of;
    private final IResourceManager a;
    private final String in;
    private Matrix4f to;
    private int have;
    private int it;
    private float I;
    private float that;

    public ShaderGroupLoader(
            TextureManager textureManager,
            IResourceManager iResourceManager,
            Framebuffer framebuffer,
            ResourceLocation resourceLocation) {
        this.the = Lists.newArrayList();
        this.be = Maps.newHashMap();
        this.and = Lists.newArrayList();
        this.a = iResourceManager;
        this.of = framebuffer;
        this.I = 0.0f;
        this.that = 0.0f;
        this.have = framebuffer.field_147621_c;
        this.it = framebuffer.field_147618_d;
        this.in = resourceLocation.toString();
        this.of();

        this.the(textureManager, resourceLocation);
    }

    public void the(TextureManager textureManager, ResourceLocation resourceLocation) {
        JsonParser parser = new JsonParser();
        InputStream input = null;
        try {
            input = this.a.func_110536_a(resourceLocation).func_110527_b();
            JsonObject document = parser.parse(IOUtils.toString(input, Charsets.UTF_8)).getAsJsonObject();
            if (JsonUtils.func_151202_d(document, "targets")) {
                int index = 0;
                for (JsonElement target : document.getAsJsonArray("targets")) {
                    try {
                        this.the(target);
                    } catch (Exception failure) {
                        JsonException error = JsonException.func_151379_a(failure);
                        error.func_151380_a("targets[" + index + "]");
                        throw error;
                    }
                    index++;
                }
            }
            if (JsonUtils.func_151202_d(document, "passes")) {
                int index = 0;
                for (JsonElement pass : document.getAsJsonArray("passes")) {
                    try {
                        this.the(textureManager, pass);
                    } catch (Exception failure) {
                        JsonException error = JsonException.func_151379_a(failure);
                        error.func_151380_a("passes[" + index + "]");
                        throw error;
                    }
                    index++;
                }
            }
        } catch (Exception failure) {
            JsonException error = JsonException.func_151379_a(failure);
            error.func_151381_b(resourceLocation.func_110623_a());
            throw Throwables.rethrow(error);
        } finally {
            IOUtils.closeQuietly(input);
        }
    }

    private void the(JsonElement jsonElement) {
        if (JsonUtils.func_151211_a(jsonElement)) {
            int intValue = this.it;
            int have = this.have;

            this.the(jsonElement.getAsString(), have, intValue);
            return;
        }
        JsonObject jsonObject = JsonUtils.func_151210_l(jsonElement, "target");
        String text = JsonUtils.func_151200_h(jsonObject, "name");

        int intValue2 = JsonUtils.func_151208_a(jsonObject, "width", this.have);

        int intValue3 = JsonUtils.func_151208_a(jsonObject, "height", this.it);

        if (this.be.containsKey(text)) {
            StringBuilder textBuilder = new StringBuilder().append(text);
            throw Throwables.rethrow(new JsonException(((Object) textBuilder.append(" is already defined")).toString()));
        }

        this.the(text, intValue2, intValue3);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void the(TextureManager textureManager, JsonElement jsonElement) {
        JsonObject jsonObject = JsonUtils.func_151210_l(jsonElement, "pass");
        String text = JsonUtils.func_151200_h(jsonObject, "name");
        String text2 = JsonUtils.func_151200_h(jsonObject, "intarget");
        String text3 = JsonUtils.func_151200_h(jsonObject, "outtarget");
        Framebuffer framebuffer = this.be(text2);
        Framebuffer framebuffer2 = this.be(text3);
        if (framebuffer == null) {
            StringBuilder textBuilder = new StringBuilder().append("Input target '").append(text2);
            throw Throwables.rethrow(new JsonException(((Object) textBuilder.append("' does not exist")).toString()));
        }
        if (framebuffer2 == null) {
            StringBuilder textBuilder2 = new StringBuilder().append("Output target '").append(text3);
            throw Throwables.rethrow(new JsonException(((Object) textBuilder2.append("' does not exist")).toString()));
        }

        Shader shader = this.the(text, framebuffer, framebuffer2);
        JsonArray auxTargets = JsonUtils.func_151213_a(jsonObject, "auxtargets", null);
        if (auxTargets != null) {
            int intValue = 0;
            Iterator<JsonElement> auxIterator = auxTargets.iterator();
            for (; auxIterator.hasNext(); ++intValue) {
                JsonElement jsonElement2 = auxIterator.next();
                try {
                    JsonObject jsonObject2 = JsonUtils.func_151210_l(jsonElement2, "auxtarget");
                    String text4 = JsonUtils.func_151200_h(jsonObject2, "name");
                    String text5 = JsonUtils.func_151200_h(jsonObject2, "id");
                    Framebuffer framebuffer5 = this.be(text5);
                    if (framebuffer5 == null) {
                        StringBuilder textBuilder3 = new StringBuilder().append("textures/effect/").append(text5);

                        ResourceLocation resourceLocation = new ResourceLocation(((Object) textBuilder3.append("Scare.png")).toString());
                        try {
                            this.a.func_110536_a(resourceLocation);
                        } catch (FileNotFoundException fileNotFoundException) {
                            StringBuilder textBuilder4 = new StringBuilder().append("Render target or texture '").append(text5);

                            throw new JsonException(((Object) textBuilder4.append("' does not exist")).toString());
                        }
                        textureManager.func_110577_a(resourceLocation);
                        ITextureObject textureObject = textureManager.func_110581_b(resourceLocation);
                        int intValue2 = JsonUtils.func_151203_m(jsonObject2, "width");
                        int intValue3 = JsonUtils.func_151203_m(jsonObject2, "height");

                        if (JsonUtils.func_151212_i(jsonObject2, "bilinear")) {
                            GL11.glTexParameteri(3553, 10241, 9729);
                            GL11.glTexParameteri(3553, 10240, 9729);
                        } else {
                            GL11.glTexParameteri(3553, 10241, 9728);
                            GL11.glTexParameteri(3553, 10240, 9728);
                        }
                        shader.func_148041_a(text4, textureObject.func_110552_b(), intValue2, intValue3);
                    } else {
                        shader.func_148041_a(text4, framebuffer5, framebuffer5.field_147622_a, framebuffer5.field_147620_b);
                    }
                } catch (Exception exception) {
                    JsonException jsonException = JsonException.func_151379_a(exception);

                    jsonException.func_151381_b("auxtargets[" + intValue + "]");
                    throw Throwables.rethrow(jsonException);
                }
            }
        }
        JsonArray jsonArray = JsonUtils.func_151213_a(jsonObject, "uniforms", null);
        if (jsonArray != null) {
            int intValue4 = 0;
            for (Object uniformElement : jsonArray) {
                try {
                    this.be((JsonElement) uniformElement);
                } catch (Exception exception) {
                    JsonException jsonException = JsonException.func_151379_a(exception);

                    jsonException.func_151380_a("uniforms[" + intValue4 + "]");
                    throw Throwables.rethrow(jsonException);
                }
                ++intValue4;
            }
        }
    }

    private void be(JsonElement jsonElement) {
        JsonObject jsonObject = JsonUtils.func_151210_l(jsonElement, "uniform");
        String text = JsonUtils.func_151200_h(jsonObject, "name");
        ShaderUniform shaderUniform = this.the.get(this.the.size() - 1).func_148043_c().func_147991_a(text);
        if (shaderUniform == null) {
            StringBuilder textBuilder = new StringBuilder();

            textBuilder = textBuilder.append("Uniform '").append(text);

            StringBuilder textBuilder2 = textBuilder;
            throw Throwables.rethrow(new JsonException(textBuilder2.append("' does not exist").toString()));
        }

        float[] floatValueArray = new float[4];
        int index = 0;

        for (JsonElement jsonElement2 : JsonUtils.func_151214_t(jsonObject, "values")) {
            try {
                floatValueArray[index] = JsonUtils.func_151220_d(jsonElement2, "value");
            } catch (Exception exception) {
                JsonException failure = JsonException.func_151379_a(exception);
                failure.func_151380_a("values[" + index + "]");
                throw Throwables.rethrow(failure);
            }

            index++;
        }

        switch (index) {
            case 0:
            default:
                break;
            case 1:
                shaderUniform.func_148090_a(floatValueArray[0]);
                break;
            case 2:
                shaderUniform.func_148087_a(floatValueArray[0], floatValueArray[1]);
                break;
            case 3:
                float floatValue = floatValueArray[0];
                float floatValue2 = floatValueArray[1];
                byte byteValue = 2;
                String text2 = "93";
                byteValue = 1;
                text2 = "41lneh";
                byte byteValue2 = 34;
                shaderUniform.func_148095_a(floatValue, floatValue2, floatValueArray[2]);
                break;
            case 4:
                shaderUniform.func_148081_a(floatValueArray[0], floatValueArray[1], floatValueArray[2], floatValueArray[3]);
        }
    }

    public Framebuffer the(String text) {
        return this.be.get(text);
    }

    public void the(String text, int intValue, int intValue2) {
        Framebuffer framebuffer = new Framebuffer(intValue, intValue2, true);
        framebuffer.func_147604_a(0.0f, 0.0f, 0.0f, 0.0f);

        this.be.put(text, framebuffer);

        if (intValue == this.have && intValue2 == this.it) {
            this.and.add(framebuffer);
        }
    }

    public void the() {
        Iterator iterator = this.be.values().iterator();
        while (iterator.hasNext()) {
            ((Framebuffer) iterator.next()).func_147608_a();
        }

        iterator = this.the.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.the.clear();
                return;
            }

            ((Shader) iterator.next()).func_148044_b();
        }
    }

    public Shader the(String text, Framebuffer framebuffer, Framebuffer framebuffer2) {
        Shader shader;
        try {
            shader = new Shader(this.a, text, framebuffer, framebuffer2);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }

        this.the.add(this.the.size(), shader);
        return shader;
    }

    private void of() {
        this.to = new Matrix4f();

        this.to.setIdentity();

        this.to.m00 = 2.0f / (float) this.of.field_147622_a;

        this.to.m11 = 2.0f / (float) (-this.of.field_147620_b);

        this.to.m22 = -0.0020001999F;

        this.to.m33 = 1.0f;

        this.to.m03 = -1.0F;

        this.to.m13 = 1.0f;

        this.to.m23 = -1.0001999F;
    }

    public void the(int intValue, int intValue2) {
        this.have = this.of.field_147622_a;

        this.it = this.of.field_147620_b;
        this.of();

        for (Shader shader : this.the) {
            shader.func_148045_a(this.to);
        }

        Iterator iterator = this.and.iterator();
        while (iterator.hasNext()) {
            ((Framebuffer) iterator.next()).func_147613_a(intValue, intValue2);
        }
        return;
    }

    public void the(float f) {
        if (!(f < this.that)) {
            this.I = this.I + (f - this.that);
        } else {
            this.I = this.I + (1.0f - this.that);

            this.I = this.I + f;
        }

        this.that = f;
        while (this.I > 20.0F) {
            this.I = this.I - 20.0F;
        }

        Iterator iterator = this.the.iterator();
        while (iterator.hasNext()) {
            ((Shader) iterator.next()).func_148042_a(this.I / 20.0F);
        }
        return;
    }

    public final String be() {
        return this.in;
    }

    private Framebuffer be(String text) {
        Framebuffer framebuffer;

        if (text == null) {
            return null;
        }
        if (!text.equals("minecraft:main")) {
            framebuffer = this.be.get(text);
            return framebuffer;
        }

        framebuffer = this.of;
        return framebuffer;
    }

    public List and() {
        return this.the;
    }
}
