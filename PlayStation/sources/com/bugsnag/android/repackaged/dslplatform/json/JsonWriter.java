package com.bugsnag.android.repackaged.dslplatform.json;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class JsonWriter {
    public static final byte ARRAY_END = 93;
    public static final byte ARRAY_START = 91;
    public static final byte COMMA = 44;
    public static final byte ESCAPE = 92;
    public static final byte OBJECT_END = 125;
    public static final byte OBJECT_START = 123;
    public static final byte QUOTE = 34;
    public static final byte SEMI = 58;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private byte[] buffer;
    private final Grisu3.FastDtoaBuilder doubleBuilder;
    private long flushed;
    private int position;
    private OutputStream target;
    private final UnknownSerializer unknownSerializer;

    public interface WriteObject<T> {
        void write(JsonWriter jsonWriter, T t10);
    }

    @Deprecated
    public JsonWriter() {
        this(512, (UnknownSerializer) null);
    }

    private void enlargeOrFlush(int i10, int i11) {
        OutputStream outputStream = this.target;
        if (outputStream == null) {
            byte[] bArr = this.buffer;
            this.buffer = Arrays.copyOf(bArr, bArr.length + (bArr.length / 2) + i11);
            return;
        }
        try {
            outputStream.write(this.buffer, 0, i10);
            this.position = 0;
            this.flushed += (long) i10;
            byte[] bArr2 = this.buffer;
            if (i11 > bArr2.length) {
                this.buffer = Arrays.copyOf(bArr2, bArr2.length + (bArr2.length / 2) + i11);
            }
        } catch (IOException e10) {
            throw new SerializationException("Unable to write to target stream.", e10);
        }
    }

    private void writeQuotedString(CharSequence charSequence, int i10, int i11, int i12) {
        byte[] bArr = this.buffer;
        int i13 = i10;
        int i14 = i11;
        while (i13 < i12) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt == '\"') {
                int i15 = i14 + 1;
                bArr[i14] = ESCAPE;
                i14 += 2;
                bArr[i15] = QUOTE;
            } else if (cCharAt == '\\') {
                int i16 = i14 + 1;
                bArr[i14] = ESCAPE;
                i14 += 2;
                bArr[i16] = ESCAPE;
            } else if (cCharAt < ' ') {
                if (cCharAt == '\b') {
                    int i17 = i14 + 1;
                    bArr[i14] = ESCAPE;
                    i14 += 2;
                    bArr[i17] = 98;
                } else if (cCharAt == '\t') {
                    int i18 = i14 + 1;
                    bArr[i14] = ESCAPE;
                    i14 += 2;
                    bArr[i18] = 116;
                } else if (cCharAt == '\n') {
                    int i19 = i14 + 1;
                    bArr[i14] = ESCAPE;
                    i14 += 2;
                    bArr[i19] = 110;
                } else if (cCharAt == '\f') {
                    int i20 = i14 + 1;
                    bArr[i14] = ESCAPE;
                    i14 += 2;
                    bArr[i20] = 102;
                } else if (cCharAt == '\r') {
                    int i21 = i14 + 1;
                    bArr[i14] = ESCAPE;
                    i14 += 2;
                    bArr[i21] = 114;
                } else {
                    bArr[i14] = ESCAPE;
                    bArr[i14 + 1] = 117;
                    bArr[i14 + 2] = 48;
                    bArr[i14 + 3] = 48;
                    switch (cCharAt) {
                        case 0:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 48;
                            break;
                        case 1:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 49;
                            break;
                        case 2:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 50;
                            break;
                        case 3:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 51;
                            break;
                        case 4:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 52;
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 53;
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 54;
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 55;
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        case '\t':
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                        case '\r':
                        default:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 70;
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 66;
                            break;
                        case 14:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 69;
                            break;
                        case 15:
                            bArr[i14 + 4] = 48;
                            bArr[i14 + 5] = 70;
                            break;
                        case 16:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 48;
                            break;
                        case 17:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 49;
                            break;
                        case 18:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 50;
                            break;
                        case 19:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 51;
                            break;
                        case 20:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 52;
                            break;
                        case 21:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 53;
                            break;
                        case 22:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 54;
                            break;
                        case 23:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 55;
                            break;
                        case 24:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 56;
                            break;
                        case 25:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 57;
                            break;
                        case 26:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 65;
                            break;
                        case 27:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 66;
                            break;
                        case 28:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 67;
                            break;
                        case 29:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 68;
                            break;
                        case 30:
                            bArr[i14 + 4] = 49;
                            bArr[i14 + 5] = 69;
                            break;
                    }
                    i14 += 6;
                }
            } else if (cCharAt < 127) {
                bArr[i14] = (byte) cCharAt;
                i14++;
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i13);
                if (Character.isSupplementaryCodePoint(iCodePointAt)) {
                    i13++;
                }
                if (iCodePointAt == 127) {
                    bArr[i14] = (byte) iCodePointAt;
                    i14++;
                } else if (iCodePointAt <= 2047) {
                    int i22 = i14 + 1;
                    bArr[i14] = (byte) (((iCodePointAt >> 6) & 31) | 192);
                    i14 += 2;
                    bArr[i22] = (byte) ((iCodePointAt & 63) | 128);
                } else if (iCodePointAt < 55296 || (iCodePointAt > 57343 && iCodePointAt <= 65535)) {
                    bArr[i14] = (byte) (((iCodePointAt >> 12) & 15) | 224);
                    int i23 = i14 + 2;
                    bArr[i14 + 1] = (byte) (((iCodePointAt >> 6) & 63) | 128);
                    i14 += 3;
                    bArr[i23] = (byte) ((iCodePointAt & 63) | 128);
                } else {
                    if (iCodePointAt < 65536 || iCodePointAt > 1114111) {
                        throw new SerializationException("Unknown unicode codepoint in string! " + Integer.toHexString(iCodePointAt));
                    }
                    bArr[i14] = (byte) (((iCodePointAt >> 18) & 7) | 240);
                    bArr[i14 + 1] = (byte) (((iCodePointAt >> 12) & 63) | 128);
                    int i24 = i14 + 3;
                    bArr[i14 + 2] = (byte) (((iCodePointAt >> 6) & 63) | 128);
                    i14 += 4;
                    bArr[i24] = (byte) ((iCodePointAt & 63) | 128);
                }
            }
            i13++;
        }
        bArr[i14] = QUOTE;
        this.position = i14 + 1;
    }

    void advance(int i10) {
        this.position += i10;
    }

    @Deprecated
    public void close() throws IOException {
        int i10;
        OutputStream outputStream = this.target;
        if (outputStream == null || (i10 = this.position) == 0) {
            return;
        }
        outputStream.write(this.buffer, 0, i10);
        this.position = 0;
        this.flushed = 0L;
    }

    final byte[] ensureCapacity(int i10) {
        int i11 = this.position;
        if (i11 + i10 >= this.buffer.length) {
            enlargeOrFlush(i11, i10);
        }
        return this.buffer;
    }

    public final void flush() {
        int i10;
        OutputStream outputStream = this.target;
        if (outputStream == null || (i10 = this.position) == 0) {
            return;
        }
        try {
            outputStream.write(this.buffer, 0, i10);
            this.flushed += (long) this.position;
            this.position = 0;
        } catch (IOException e10) {
            throw new SerializationException("Unable to write to target stream.", e10);
        }
    }

    public final long flushed() {
        return this.flushed;
    }

    public final byte[] getByteBuffer() {
        return this.buffer;
    }

    public final void reset() {
        reset(null);
    }

    public <T extends JsonObject> void serialize(T[] tArr) {
        writeByte(ARRAY_START);
        if (tArr.length != 0) {
            tArr[0].serialize(this, false);
            for (int i10 = 1; i10 < tArr.length; i10++) {
                writeByte(COMMA);
                tArr[i10].serialize(this, false);
            }
        }
        writeByte(ARRAY_END);
    }

    public void serializeObject(Object obj) {
        if (obj == null) {
            writeNull();
            return;
        }
        UnknownSerializer unknownSerializer = this.unknownSerializer;
        if (unknownSerializer != null) {
            try {
                unknownSerializer.serialize(this, obj);
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        } else {
            throw new ConfigurationException("Unable to serialize: " + obj.getClass() + ".\nCheck that JsonWriter was created through DslJson#newWriter.");
        }
    }

    public void serializeRaw(List list, WriteObject writeObject) {
        serialize(list, writeObject);
    }

    public final int size() {
        return this.position;
    }

    public final byte[] toByteArray() {
        if (this.target == null) {
            return Arrays.copyOf(this.buffer, this.position);
        }
        throw new ConfigurationException("Method is not available when targeting stream");
    }

    public final void toStream(OutputStream outputStream) throws IOException {
        if (this.target != null) {
            throw new ConfigurationException("Method should not be used when targeting streams. Instead use flush() to copy what's remaining in the buffer");
        }
        outputStream.write(this.buffer, 0, this.position);
        this.flushed += (long) this.position;
        this.position = 0;
    }

    public String toString() {
        return new String(this.buffer, 0, this.position, UTF_8);
    }

    public final void writeAscii(String str) {
        int length = str.length();
        int i10 = this.position;
        if (i10 + length >= this.buffer.length) {
            enlargeOrFlush(i10, length);
        }
        str.getBytes(0, length, this.buffer, this.position);
        this.position += length;
    }

    public final void writeBinary(byte[] bArr) {
        int i10 = this.position;
        if ((bArr.length << 1) + i10 + 2 >= this.buffer.length) {
            enlargeOrFlush(i10, (bArr.length << 1) + 2);
        }
        byte[] bArr2 = this.buffer;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        bArr2[i11] = QUOTE;
        int iEncodeToBytes = i12 + Base64.encodeToBytes(bArr, bArr2, i12);
        byte[] bArr3 = this.buffer;
        this.position = iEncodeToBytes + 1;
        bArr3[iEncodeToBytes] = QUOTE;
    }

    public final void writeByte(byte b10) {
        int i10 = this.position;
        if (i10 == this.buffer.length) {
            enlargeOrFlush(i10, 0);
        }
        byte[] bArr = this.buffer;
        int i11 = this.position;
        this.position = i11 + 1;
        bArr[i11] = b10;
    }

    final void writeDouble(double d10) {
        if (d10 == Double.POSITIVE_INFINITY) {
            writeAscii("\"Infinity\"");
            return;
        }
        if (d10 == Double.NEGATIVE_INFINITY) {
            writeAscii("\"-Infinity\"");
            return;
        }
        if (d10 != d10) {
            writeAscii("\"NaN\"");
            return;
        }
        if (d10 == 0.0d) {
            writeAscii("0.0");
            return;
        }
        if (!Grisu3.tryConvert(d10, this.doubleBuilder)) {
            writeAscii(Double.toString(d10));
            return;
        }
        int i10 = this.position;
        if (i10 + 24 >= this.buffer.length) {
            enlargeOrFlush(i10, 24);
        }
        this.position += this.doubleBuilder.copyTo(this.buffer, this.position);
    }

    public final void writeNull() {
        int i10 = this.position;
        if (i10 + 4 >= this.buffer.length) {
            enlargeOrFlush(i10, 0);
        }
        int i11 = this.position;
        byte[] bArr = this.buffer;
        bArr[i11] = 110;
        bArr[i11 + 1] = 117;
        bArr[i11 + 2] = 108;
        bArr[i11 + 3] = 108;
        this.position = i11 + 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void writeQuoted(WriteObject<T> writeObject, T t10) {
        if (t10 instanceof Double) {
            double dDoubleValue = ((Double) t10).doubleValue();
            if (Double.isNaN(dDoubleValue)) {
                writeAscii("\"NaN\"");
                return;
            }
            if (dDoubleValue == Double.POSITIVE_INFINITY) {
                writeAscii("\"Infinity\"");
                return;
            } else {
                if (dDoubleValue == Double.NEGATIVE_INFINITY) {
                    writeAscii("\"-Infinity\"");
                    return;
                }
                writeByte(QUOTE);
                NumberConverter.serialize(dDoubleValue, this);
                writeByte(QUOTE);
                return;
            }
        }
        if (!(t10 instanceof Float)) {
            if (!(t10 instanceof Number)) {
                writeObject.write(this, t10);
                return;
            }
            writeByte(QUOTE);
            writeObject.write(this, t10);
            writeByte(QUOTE);
            return;
        }
        float fFloatValue = ((Float) t10).floatValue();
        if (Float.isNaN(fFloatValue)) {
            writeAscii("\"NaN\"");
            return;
        }
        if (fFloatValue == Float.POSITIVE_INFINITY) {
            writeAscii("\"Infinity\"");
        } else {
            if (fFloatValue == Float.NEGATIVE_INFINITY) {
                writeAscii("\"-Infinity\"");
                return;
            }
            writeByte(QUOTE);
            NumberConverter.serialize(fFloatValue, this);
            writeByte(QUOTE);
        }
    }

    public final void writeRaw(byte[] bArr, int i10, int i11) {
        int i12 = this.position;
        if (i12 + i11 >= this.buffer.length) {
            enlargeOrFlush(i12, i11);
        }
        System.arraycopy(bArr, i10, this.buffer, this.position, i11);
        this.position += i11;
    }

    public final void writeString(String str) {
        int length = str.length();
        int i10 = this.position;
        int i11 = length << 2;
        int i12 = length << 1;
        if (i10 + i11 + i12 + 2 >= this.buffer.length) {
            enlargeOrFlush(i10, i11 + i12 + 2);
        }
        byte[] bArr = this.buffer;
        int i13 = this.position;
        bArr[i13] = QUOTE;
        int i14 = i13 + 1;
        int i15 = 0;
        while (i15 < length) {
            char cCharAt = str.charAt(i15);
            if (cCharAt <= 31 || cCharAt == '\"' || cCharAt == '\\' || cCharAt >= '~') {
                writeQuotedString(str, i15, i14, length);
                return;
            } else {
                bArr[i14] = (byte) cCharAt;
                i15++;
                i14++;
            }
        }
        bArr[i14] = QUOTE;
        this.position = i14 + 1;
    }

    JsonWriter(UnknownSerializer unknownSerializer) {
        this(512, unknownSerializer);
    }

    public final void reset(OutputStream outputStream) {
        this.position = 0;
        this.target = outputStream;
        this.flushed = 0L;
    }

    public void serializeRaw(Collection collection, WriteObject writeObject) {
        serialize(collection, writeObject);
    }

    JsonWriter(int i10, UnknownSerializer unknownSerializer) {
        this(new byte[i10], unknownSerializer);
    }

    public void serializeRaw(Map map, WriteObject writeObject, WriteObject writeObject2) {
        serialize(map, writeObject, writeObject2);
    }

    JsonWriter(byte[] bArr, UnknownSerializer unknownSerializer) {
        this.doubleBuilder = new Grisu3.FastDtoaBuilder();
        this.buffer = bArr;
        this.unknownSerializer = unknownSerializer;
    }

    public final void writeAscii(String str, int i10) {
        int i11 = this.position;
        if (i11 + i10 >= this.buffer.length) {
            enlargeOrFlush(i11, i10);
        }
        str.getBytes(0, i10, this.buffer, this.position);
        this.position += i10;
    }

    public <T extends JsonObject> void serialize(T[] tArr, int i10) {
        writeByte(ARRAY_START);
        if (tArr.length != 0 && i10 != 0) {
            tArr[0].serialize(this, false);
            for (int i11 = 1; i11 < i10; i11++) {
                writeByte(COMMA);
                tArr[i11].serialize(this, false);
            }
        }
        writeByte(ARRAY_END);
    }

    public final void writeAscii(byte[] bArr) {
        int length = bArr.length;
        int i10 = this.position;
        if (i10 + length >= this.buffer.length) {
            enlargeOrFlush(i10, length);
        }
        int i11 = this.position;
        byte[] bArr2 = this.buffer;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            bArr2[i11 + i12] = bArr[i12];
        }
        this.position += length;
    }

    public final void writeString(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = this.position;
        int i11 = length << 2;
        int i12 = length << 1;
        if (i10 + i11 + i12 + 2 >= this.buffer.length) {
            enlargeOrFlush(i10, i11 + i12 + 2);
        }
        byte[] bArr = this.buffer;
        int i13 = this.position;
        bArr[i13] = QUOTE;
        int i14 = i13 + 1;
        int i15 = 0;
        while (i15 < length) {
            char cCharAt = charSequence.charAt(i15);
            if (cCharAt > 31 && cCharAt != '\"' && cCharAt != '\\' && cCharAt < '~') {
                bArr[i14] = (byte) cCharAt;
                i15++;
                i14++;
            } else {
                writeQuotedString(charSequence, i15, i14, length);
                return;
            }
        }
        bArr[i14] = QUOTE;
        this.position = i14 + 1;
    }

    public <T extends JsonObject> void serialize(List<T> list) {
        writeByte(ARRAY_START);
        if (list.size() != 0) {
            list.get(0).serialize(this, false);
            for (int i10 = 1; i10 < list.size(); i10++) {
                writeByte(COMMA);
                list.get(i10).serialize(this, false);
            }
        }
        writeByte(ARRAY_END);
    }

    public final void writeAscii(byte[] bArr, int i10) {
        int i11 = this.position;
        if (i11 + i10 >= this.buffer.length) {
            enlargeOrFlush(i11, i10);
        }
        int i12 = this.position;
        byte[] bArr2 = this.buffer;
        for (int i13 = 0; i13 < i10; i13++) {
            bArr2[i12 + i13] = bArr[i13];
        }
        this.position += i10;
    }

    public <T> void serialize(T[] tArr, WriteObject<T> writeObject) {
        if (tArr == null) {
            writeNull();
            return;
        }
        writeByte(ARRAY_START);
        if (tArr.length != 0) {
            T t10 = tArr[0];
            if (t10 != null) {
                writeObject.write(this, t10);
            } else {
                writeNull();
            }
            for (int i10 = 1; i10 < tArr.length; i10++) {
                writeByte(COMMA);
                T t11 = tArr[i10];
                if (t11 != null) {
                    writeObject.write(this, t11);
                } else {
                    writeNull();
                }
            }
        }
        writeByte(ARRAY_END);
    }

    public <T> void serialize(List<T> list, WriteObject<T> writeObject) {
        if (list == null) {
            writeNull();
            return;
        }
        writeByte(ARRAY_START);
        if (!list.isEmpty()) {
            if (list instanceof RandomAccess) {
                T t10 = list.get(0);
                if (t10 != null) {
                    writeObject.write(this, t10);
                } else {
                    writeNull();
                }
                for (int i10 = 1; i10 < list.size(); i10++) {
                    writeByte(COMMA);
                    T t11 = list.get(i10);
                    if (t11 != null) {
                        writeObject.write(this, t11);
                    } else {
                        writeNull();
                    }
                }
            } else {
                Iterator<T> it = list.iterator();
                T next = it.next();
                if (next != null) {
                    writeObject.write(this, next);
                } else {
                    writeNull();
                }
                while (it.hasNext()) {
                    writeByte(COMMA);
                    T next2 = it.next();
                    if (next2 != null) {
                        writeObject.write(this, next2);
                    } else {
                        writeNull();
                    }
                }
            }
        }
        writeByte(ARRAY_END);
    }

    public <T> void serialize(Collection<T> collection, WriteObject<T> writeObject) {
        if (collection == null) {
            writeNull();
            return;
        }
        writeByte(ARRAY_START);
        if (!collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            T next = it.next();
            if (next != null) {
                writeObject.write(this, next);
            } else {
                writeNull();
            }
            while (it.hasNext()) {
                writeByte(COMMA);
                T next2 = it.next();
                if (next2 != null) {
                    writeObject.write(this, next2);
                } else {
                    writeNull();
                }
            }
        }
        writeByte(ARRAY_END);
    }

    public <K, V> void serialize(Map<K, V> map, WriteObject<K> writeObject, WriteObject<V> writeObject2) {
        if (map == null) {
            writeNull();
            return;
        }
        writeByte(OBJECT_START);
        int size = map.size();
        if (size > 0) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            Map.Entry<K, V> next = it.next();
            writeQuoted(writeObject, next.getKey());
            writeByte(SEMI);
            writeObject2.write(this, next.getValue());
            for (int i10 = 1; i10 < size; i10++) {
                writeByte(COMMA);
                Map.Entry<K, V> next2 = it.next();
                writeQuoted(writeObject, next2.getKey());
                writeByte(SEMI);
                writeObject2.write(this, next2.getValue());
            }
        }
        writeByte(OBJECT_END);
    }
}
