package com.bugsnag.android.repackaged.dslplatform.json;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class BoolConverter {
    public static final boolean[] EMPTY_ARRAY = new boolean[0];
    public static final JsonReader.ReadObject<Boolean> READER = new JsonReader.ReadObject<Boolean>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BoolConverter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Boolean read(JsonReader jsonReader) {
            return Boolean.valueOf(BoolConverter.deserialize(jsonReader));
        }
    };
    public static final JsonReader.ReadObject<Boolean> NULLABLE_READER = new JsonReader.ReadObject<Boolean>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BoolConverter.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Boolean read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return Boolean.valueOf(BoolConverter.deserialize(jsonReader));
        }
    };
    public static final JsonWriter.WriteObject<Boolean> WRITER = new JsonWriter.WriteObject<Boolean>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BoolConverter.3
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, Boolean bool) {
            BoolConverter.serializeNullable(bool, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<boolean[]> ARRAY_READER = new JsonReader.ReadObject<boolean[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BoolConverter.4
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public boolean[] read(JsonReader jsonReader) throws ParsingException {
            if (jsonReader.wasNull()) {
                return null;
            }
            if (jsonReader.last() != 91) {
                throw jsonReader.newParseError("Expecting '[' for boolean array start");
            }
            jsonReader.getNextToken();
            return BoolConverter.deserializeBoolArray(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<boolean[]> ARRAY_WRITER = new JsonWriter.WriteObject<boolean[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BoolConverter.5
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, boolean[] zArr) {
            BoolConverter.serialize(zArr, jsonWriter);
        }
    };

    public static boolean deserialize(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.wasTrue()) {
            return true;
        }
        if (jsonReader.wasFalse()) {
            return false;
        }
        throw jsonReader.newParseErrorAt("Found invalid boolean value", 0);
    }

    public static boolean[] deserializeBoolArray(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 93) {
            return EMPTY_ARRAY;
        }
        boolean[] zArrCopyOf = new boolean[4];
        zArrCopyOf[0] = deserialize(jsonReader);
        int i10 = 1;
        while (jsonReader.getNextToken() == 44) {
            jsonReader.getNextToken();
            if (i10 == zArrCopyOf.length) {
                zArrCopyOf = Arrays.copyOf(zArrCopyOf, zArrCopyOf.length << 1);
            }
            zArrCopyOf[i10] = deserialize(jsonReader);
            i10++;
        }
        jsonReader.checkArrayEnd();
        return Arrays.copyOf(zArrCopyOf, i10);
    }

    public static ArrayList<Boolean> deserializeCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(READER);
    }

    public static ArrayList<Boolean> deserializeNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(READER);
    }

    public static void serialize(boolean z10, JsonWriter jsonWriter) {
        if (z10) {
            jsonWriter.writeAscii("true");
        } else {
            jsonWriter.writeAscii("false");
        }
    }

    public static void serializeNullable(Boolean bool, JsonWriter jsonWriter) {
        if (bool == null) {
            jsonWriter.writeNull();
        } else if (bool.booleanValue()) {
            jsonWriter.writeAscii("true");
        } else {
            jsonWriter.writeAscii("false");
        }
    }

    public static void deserializeCollection(JsonReader jsonReader, Collection<Boolean> collection) throws ParsingException {
        jsonReader.deserializeCollection(READER, collection);
    }

    public static void deserializeNullableCollection(JsonReader jsonReader, Collection<Boolean> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(READER, collection);
    }

    public static void serialize(boolean[] zArr, JsonWriter jsonWriter) {
        if (zArr == null) {
            jsonWriter.writeNull();
            return;
        }
        if (zArr.length == 0) {
            jsonWriter.writeAscii("[]");
            return;
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_START);
        jsonWriter.writeAscii(zArr[0] ? "true" : "false");
        for (int i10 = 1; i10 < zArr.length; i10++) {
            jsonWriter.writeAscii(zArr[i10] ? ",true" : ",false");
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_END);
    }
}
