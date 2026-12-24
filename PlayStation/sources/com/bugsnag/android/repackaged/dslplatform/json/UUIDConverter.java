package com.bugsnag.android.repackaged.dslplatform.json;

import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class UUIDConverter {
    public static final UUID MIN_UUID = new UUID(0, 0);
    public static final JsonReader.ReadObject<UUID> READER = new JsonReader.ReadObject<UUID>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.UUIDConverter.1
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public UUID read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return UUIDConverter.deserialize(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<UUID> WRITER = new JsonWriter.WriteObject<UUID>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.UUIDConverter.2
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, UUID uuid) {
            UUIDConverter.serializeNullable(uuid, jsonWriter);
        }
    };
    private static final char[] Lookup = new char[256];
    private static final byte[] Values = new byte[55];

    static {
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = (i10 >> 4) & 15;
            int i12 = i10 & 15;
            Lookup[i10] = (char) (((i11 < 10 ? i11 + 48 : i11 + 87) << 8) + (i12 < 10 ? i12 + 48 : i12 + 87));
        }
        for (char c10 = '0'; c10 <= '9'; c10 = (char) (c10 + 1)) {
            int i13 = c10 - '0';
            Values[i13] = (byte) i13;
        }
        for (char c11 = 'a'; c11 <= 'f'; c11 = (char) (c11 + 1)) {
            Values[c11 - '0'] = (byte) (c11 - 'W');
        }
        for (char c12 = 'A'; c12 <= 'F'; c12 = (char) (c12 + 1)) {
            Values[c12 - '0'] = (byte) (c12 - '7');
        }
    }

    public static UUID deserialize(JsonReader jsonReader) throws ParsingException {
        int i10;
        char[] simpleQuote = jsonReader.readSimpleQuote();
        int currentIndex = jsonReader.getCurrentIndex() - jsonReader.getTokenStart();
        long j10 = 0;
        if (currentIndex != 37 || simpleQuote[8] != '-' || simpleQuote[13] != '-' || simpleQuote[18] != '-' || simpleQuote[23] != '-') {
            if (currentIndex != 33) {
                return UUID.fromString(new String(simpleQuote, 0, currentIndex - 1));
            }
            long j11 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= 16) {
                    break;
                }
                try {
                    j11 = (j11 << 4) + ((long) Values[simpleQuote[i11] - '0']);
                    i11++;
                } catch (ArrayIndexOutOfBoundsException unused) {
                    return UUID.fromString(new String(simpleQuote, 0, 32));
                }
                return UUID.fromString(new String(simpleQuote, 0, 32));
            }
            for (i10 = 16; i10 < 32; i10++) {
                j10 = (j10 << 4) + ((long) Values[simpleQuote[i10] - '0']);
            }
            return new UUID(j11, j10);
        }
        long j12 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            try {
                j12 = (j12 << 4) + ((long) Values[simpleQuote[i12] - '0']);
            } catch (ArrayIndexOutOfBoundsException unused2) {
                return UUID.fromString(new String(simpleQuote, 0, 36));
            }
        }
        for (int i13 = 9; i13 < 13; i13++) {
            j12 = (j12 << 4) + ((long) Values[simpleQuote[i13] - '0']);
        }
        for (int i14 = 14; i14 < 18; i14++) {
            j12 = (j12 << 4) + ((long) Values[simpleQuote[i14] - '0']);
        }
        for (int i15 = 19; i15 < 23; i15++) {
            j10 = (j10 << 4) + ((long) Values[simpleQuote[i15] - '0']);
        }
        for (int i16 = 24; i16 < 36; i16++) {
            j10 = (j10 << 4) + ((long) Values[simpleQuote[i16] - '0']);
        }
        return new UUID(j12, j10);
    }

    public static ArrayList<UUID> deserializeCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(READER);
    }

    public static ArrayList<UUID> deserializeNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(READER);
    }

    public static void serialize(UUID uuid, JsonWriter jsonWriter) {
        serialize(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits(), jsonWriter);
    }

    public static void serializeNullable(UUID uuid, JsonWriter jsonWriter) {
        if (uuid == null) {
            jsonWriter.writeNull();
        } else {
            serialize(uuid, jsonWriter);
        }
    }

    public static void deserializeCollection(JsonReader jsonReader, Collection<UUID> collection) throws ParsingException {
        jsonReader.deserializeCollection(READER, collection);
    }

    public static void deserializeNullableCollection(JsonReader jsonReader, Collection<UUID> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(READER, collection);
    }

    public static void serialize(long j10, long j11, JsonWriter jsonWriter) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) j10;
        int i12 = (int) (j11 >> 32);
        int i13 = (int) j11;
        byte[] bArrEnsureCapacity = jsonWriter.ensureCapacity(38);
        int size = jsonWriter.size();
        bArrEnsureCapacity[size] = JsonWriter.QUOTE;
        char[] cArr = Lookup;
        char c10 = cArr[(i10 >> 24) & 255];
        bArrEnsureCapacity[size + 1] = (byte) (c10 >> '\b');
        bArrEnsureCapacity[size + 2] = (byte) c10;
        char c11 = cArr[(i10 >> 16) & 255];
        bArrEnsureCapacity[size + 3] = (byte) (c11 >> '\b');
        bArrEnsureCapacity[size + 4] = (byte) c11;
        char c12 = cArr[(i10 >> 8) & 255];
        bArrEnsureCapacity[size + 5] = (byte) (c12 >> '\b');
        bArrEnsureCapacity[size + 6] = (byte) c12;
        char c13 = cArr[i10 & 255];
        bArrEnsureCapacity[size + 7] = (byte) (c13 >> '\b');
        bArrEnsureCapacity[size + 8] = (byte) c13;
        bArrEnsureCapacity[size + 9] = 45;
        char c14 = cArr[(i11 >> 24) & 255];
        bArrEnsureCapacity[size + 10] = (byte) (c14 >> '\b');
        bArrEnsureCapacity[size + 11] = (byte) c14;
        char c15 = cArr[(i11 >> 16) & 255];
        bArrEnsureCapacity[size + 12] = (byte) (c15 >> '\b');
        bArrEnsureCapacity[size + 13] = (byte) c15;
        bArrEnsureCapacity[size + 14] = 45;
        char c16 = cArr[(i11 >> 8) & 255];
        bArrEnsureCapacity[size + 15] = (byte) (c16 >> '\b');
        bArrEnsureCapacity[size + 16] = (byte) c16;
        char c17 = cArr[i11 & 255];
        bArrEnsureCapacity[size + 17] = (byte) (c17 >> '\b');
        bArrEnsureCapacity[size + 18] = (byte) c17;
        bArrEnsureCapacity[size + 19] = 45;
        char c18 = cArr[(i12 >> 24) & 255];
        bArrEnsureCapacity[size + 20] = (byte) (c18 >> '\b');
        bArrEnsureCapacity[size + 21] = (byte) c18;
        char c19 = cArr[(i12 >> 16) & 255];
        bArrEnsureCapacity[size + 22] = (byte) (c19 >> '\b');
        bArrEnsureCapacity[size + 23] = (byte) c19;
        bArrEnsureCapacity[size + 24] = 45;
        char c20 = cArr[(i12 >> 8) & 255];
        bArrEnsureCapacity[size + 25] = (byte) (c20 >> '\b');
        bArrEnsureCapacity[size + 26] = (byte) c20;
        char c21 = cArr[i12 & 255];
        bArrEnsureCapacity[size + 27] = (byte) (c21 >> '\b');
        bArrEnsureCapacity[size + 28] = (byte) c21;
        char c22 = cArr[(i13 >> 24) & 255];
        bArrEnsureCapacity[size + 29] = (byte) (c22 >> '\b');
        bArrEnsureCapacity[size + 30] = (byte) c22;
        char c23 = cArr[(i13 >> 16) & 255];
        bArrEnsureCapacity[size + 31] = (byte) (c23 >> '\b');
        bArrEnsureCapacity[size + 32] = (byte) c23;
        char c24 = cArr[(i13 >> 8) & 255];
        bArrEnsureCapacity[size + 33] = (byte) (c24 >> '\b');
        bArrEnsureCapacity[size + 34] = (byte) c24;
        char c25 = cArr[i13 & 255];
        bArrEnsureCapacity[size + 35] = (byte) (c25 >> '\b');
        bArrEnsureCapacity[size + 36] = (byte) c25;
        bArrEnsureCapacity[size + 37] = JsonWriter.QUOTE;
        jsonWriter.advance(38);
    }
}
