package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class ColorValue extends Value {
    public boolean the;

    public ColorValue(String text, int intValue) {
        super(text, intValue);
        Integer value = intValue;

        ((Value) this).setValue(value);
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive((Number) ((Value) this).getValue());
    }

    @Override
    public void fromJson(JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            Integer asInt = jsonElement.getAsInt();

            ((Value) this).setValue(asInt);
        }
    }

    public boolean the() {
        return this.the;
    }

    public void the(boolean flag) {
        this.the = flag;
    }

    public float[] be() {
        float f;
        float floatValue;
        float floatValue2;
        float[] fArray;

        float floatValue3;
        float floatValue4;
        float floatValue5;
        fArray = new float[3];
        Integer value = (Integer) ((Value) this).getValue();
        Integer value2 = (Integer) ((Value) this).getValue();
        int intValue = Math.max(((Number) value).intValue() >>> 16 & 255, ((Number) value2).intValue() >>> 8 & 255);
        if ((((Number) ((Integer) ((Value) this).getValue())).intValue() & 255) > intValue) {
            intValue = ((Number) ((Integer) ((Value) this).getValue())).intValue() & 255;
        }
        Integer value3 = (Integer) ((Value) this).getValue();
        Integer value4 = (Integer) ((Value) this).getValue();
        int intValue2 = Math.min(((Number) value3).intValue() >>> 16 & 255, ((Number) value4).intValue() >>> 8 & 255);
        if ((((Number) ((Integer) ((Value) this).getValue())).intValue() & 255) < intValue2) {
            intValue2 = ((Number) ((Integer) ((Value) this).getValue())).intValue() & 255;
        }
        floatValue2 = (float) intValue / 255.0F;
        float floatValue6 = floatValue = intValue != 0 ? (float)(intValue - intValue2) / (float) intValue : 0.0f;
        if (floatValue != 0.0f) {

            float floatValue7 = (float)(intValue - (((Number)((Integer)((Value) this).getValue())).intValue() >>> 16 & 255)) / (float)(intValue - intValue2);
            floatValue5 = (float)(intValue - (((Number)((Integer)((Value) this).getValue())).intValue() >>> 8 & 255)) / (float)(intValue - intValue2);
            floatValue4 = (float)(intValue - (((Number)((Integer)((Value) this).getValue())).intValue() & 255)) / (float)(intValue - intValue2);
            if ((((Number) ((Integer) ((Value) this).getValue())).intValue() >>> 16 & 255)
                    != intValue) {
                floatValue3 =
                        (((Number) ((Integer) ((Value) this).getValue())).intValue() >>> 8 & 255)
                                        == intValue
                                ? 2.0f + floatValue7 - floatValue4
                                : 4.0F + floatValue5 - floatValue7;

            } else {
                floatValue3 = floatValue4 - floatValue5;
            }

            if ((f = floatValue3 / 6.0F) < 0.0f) {
                f += 1.0f;
            }

        } else {
            f = 0.0f;
        }

        fArray[0] = f;
        fArray[1] = floatValue;
        fArray[2] = floatValue2;
        return fArray;
    }
}
