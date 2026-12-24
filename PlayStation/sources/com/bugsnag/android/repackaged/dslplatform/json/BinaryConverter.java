package com.bugsnag.android.repackaged.dslplatform.json;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class BinaryConverter {
    static final JsonReader.ReadObject<byte[]> Base64Reader = new JsonReader.ReadObject<byte[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BinaryConverter.1
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public byte[] read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return BinaryConverter.deserialize(jsonReader);
        }
    };
    static final JsonWriter.WriteObject<byte[]> Base64Writer = new JsonWriter.WriteObject<byte[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.BinaryConverter.2
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, byte[] bArr) {
            BinaryConverter.serialize(bArr, jsonWriter);
        }
    };

    public static byte[] deserialize(JsonReader jsonReader) {
        return jsonReader.readBase64();
    }

    public static ArrayList<byte[]> deserializeCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(Base64Reader);
    }

    public static ArrayList<byte[]> deserializeNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(Base64Reader);
    }

    public static void serialize(byte[] bArr, JsonWriter jsonWriter) {
        if (bArr == null) {
            jsonWriter.writeNull();
        } else if (bArr.length == 0) {
            jsonWriter.writeAscii("\"\"");
        } else {
            jsonWriter.writeBinary(bArr);
        }
    }

    public static void deserializeCollection(JsonReader jsonReader, Collection<byte[]> collection) throws ParsingException {
        jsonReader.deserializeCollection(Base64Reader, collection);
    }

    public static void deserializeNullableCollection(JsonReader jsonReader, Collection<byte[]> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(Base64Reader, collection);
    }
}
