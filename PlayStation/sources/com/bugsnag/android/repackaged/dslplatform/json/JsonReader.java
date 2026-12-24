package com.bugsnag.android.repackaged.dslplatform.json;

import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Formatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class JsonReader<TContext> {
    private static final boolean[] WHITESPACE;
    private static final EOFException eof;
    private static final Charset utf8 = Charset.forName("UTF-8");
    protected byte[] buffer;
    private int bufferLenWithExtraSpace;
    protected char[] chars;
    public final TContext context;
    private int currentIndex;
    private long currentPosition;
    protected final int doubleLengthLimit;
    protected final DoublePrecision doublePrecision;
    private final StringBuilder error;
    private final Formatter errorFormatter;
    protected final ErrorInfo errorInfo;
    private final StringCache keyCache;
    private byte last;
    private int lastNameLen;
    private int length;
    protected final int maxNumberDigits;
    private final int maxStringBuffer;
    private int nameEnd;
    private final byte[] originalBuffer;
    private final int originalBufferLenWithExtraSpace;
    private int readLimit;
    private InputStream stream;
    private final char[] tmp;
    private int tokenStart;
    private final TypeLookup typeLookup;
    protected final UnknownNumberParsing unknownNumbers;
    private final StringCache valuesCache;

    public interface BindObject<T> {
        T bind(JsonReader jsonReader, T t10);
    }

    public enum DoublePrecision {
        EXACT(0),
        HIGH(1),
        DEFAULT(3),
        LOW(4);

        final int level;

        DoublePrecision(int i10) {
            this.level = i10;
        }
    }

    private static class EmptyEOFException extends EOFException {
        private EmptyEOFException() {
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public enum ErrorInfo {
        WITH_STACK_TRACE,
        DESCRIPTION_AND_POSITION,
        DESCRIPTION_ONLY,
        MINIMAL
    }

    public interface ReadJsonObject<T extends JsonObject> {
        T deserialize(JsonReader jsonReader);
    }

    public interface ReadObject<T> {
        T read(JsonReader jsonReader);
    }

    public enum UnknownNumberParsing {
        LONG_AND_BIGDECIMAL,
        LONG_AND_DOUBLE,
        BIGDECIMAL,
        DOUBLE
    }

    private static class WithObjectReader<T extends JsonObject> implements Iterator<T> {
        private boolean hasNext = true;
        private final JsonReader json;
        private final ReadJsonObject<T> reader;

        WithObjectReader(ReadJsonObject<T> readJsonObject, JsonReader jsonReader) {
            this.reader = readJsonObject;
            this.json = jsonReader;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasNext;
        }

        @Override // java.util.Iterator
        public T next() {
            T t10;
            try {
                byte bLast = this.json.last();
                if (bLast == 110) {
                    if (!this.json.wasNull()) {
                        throw this.json.newParseErrorAt("Expecting 'null' as null constant", 0);
                    }
                    t10 = null;
                } else {
                    if (bLast != 123) {
                        throw this.json.newParseError("Expecting '{' for object start in iteration");
                    }
                    this.json.getNextToken();
                    t10 = (T) this.reader.deserialize(this.json);
                }
                boolean z10 = this.json.getNextToken() == 44;
                this.hasNext = z10;
                if (z10) {
                    this.json.getNextToken();
                } else if (this.json.last() != 93) {
                    throw this.json.newParseError("Expecting ']' for iteration end");
                }
                return t10;
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }

    static {
        boolean[] zArr = new boolean[256];
        WHITESPACE = zArr;
        zArr[137] = true;
        zArr[138] = true;
        zArr[139] = true;
        zArr[140] = true;
        zArr[141] = true;
        zArr[160] = true;
        zArr[32] = true;
        zArr[97] = true;
        zArr[98] = true;
        zArr[99] = true;
        eof = new EmptyEOFException();
    }

    private JsonReader(char[] cArr, byte[] bArr, int i10, TContext tcontext, StringCache stringCache, StringCache stringCache2, TypeLookup typeLookup, ErrorInfo errorInfo, DoublePrecision doublePrecision, UnknownNumberParsing unknownNumberParsing, int i11, int i12) {
        this.currentIndex = 0;
        this.currentPosition = 0L;
        this.last = (byte) 32;
        StringBuilder sb2 = new StringBuilder(0);
        this.error = sb2;
        this.errorFormatter = new Formatter(sb2);
        this.tmp = cArr;
        this.buffer = bArr;
        this.length = i10;
        int length = bArr.length - 38;
        this.bufferLenWithExtraSpace = length;
        this.context = tcontext;
        this.chars = cArr;
        this.keyCache = stringCache;
        this.valuesCache = stringCache2;
        this.typeLookup = typeLookup;
        this.errorInfo = errorInfo;
        this.doublePrecision = doublePrecision;
        this.unknownNumbers = unknownNumberParsing;
        this.maxNumberDigits = i11;
        this.maxStringBuffer = i12;
        this.doubleLengthLimit = doublePrecision.level + 15;
        this.originalBuffer = bArr;
        this.originalBufferLenWithExtraSpace = length;
    }

    private int calcHashAndCopyName(long j10, int i10) throws ParsingException {
        int i11 = i10 - this.tokenStart;
        long j11 = this.currentPosition - ((long) i11);
        while (true) {
            char[] cArr = this.chars;
            if (cArr.length >= i11) {
                break;
            }
            this.chars = Arrays.copyOf(cArr, cArr.length * 2);
        }
        int i12 = 0;
        while (i12 < i11) {
            this.chars[i12] = (char) this.buffer[this.tokenStart + i12];
            i12++;
        }
        this.currentIndex = i10;
        while (true) {
            byte b10 = read();
            if (b10 == 92) {
                b10 = read();
            } else if (b10 == 34) {
                this.nameEnd = -1;
                this.lastNameLen = i12;
                return (int) j10;
            }
            char[] cArr2 = this.chars;
            if (i12 == cArr2.length) {
                this.chars = Arrays.copyOf(cArr2, cArr2.length * 2);
            }
            int i13 = i12 + 1;
            this.chars[i12] = (char) b10;
            j10 = (j10 ^ ((long) b10)) * 16777619;
            if (isEndOfStream()) {
                throw newParseErrorAt("JSON string was not closed with a double quote", (int) j11);
            }
            i12 = i13;
        }
    }

    private int calcWeakHashAndCopyName(int i10, int i11) throws ParsingException {
        int i12 = i11 - this.tokenStart;
        long j10 = this.currentPosition - ((long) i12);
        while (true) {
            char[] cArr = this.chars;
            if (cArr.length >= i12) {
                break;
            }
            this.chars = Arrays.copyOf(cArr, cArr.length * 2);
        }
        int i13 = 0;
        while (i13 < i12) {
            this.chars[i13] = (char) this.buffer[this.tokenStart + i13];
            i13++;
        }
        this.currentIndex = i11;
        while (true) {
            byte b10 = read();
            if (b10 == 92) {
                b10 = read();
            } else if (b10 == 34) {
                this.nameEnd = -1;
                this.lastNameLen = i13;
                return i10;
            }
            char[] cArr2 = this.chars;
            if (i13 == cArr2.length) {
                this.chars = Arrays.copyOf(cArr2, cArr2.length * 2);
            }
            int i14 = i13 + 1;
            this.chars[i13] = (char) b10;
            i10 += b10;
            if (isEndOfStream()) {
                throw newParseErrorAt("JSON string was not closed with a double quote", (int) j10);
            }
            i13 = i14;
        }
    }

    private int hexToInt(byte b10) throws ParsingException {
        if (b10 >= 48 && b10 <= 57) {
            return b10 - 48;
        }
        if (b10 >= 65 && b10 <= 70) {
            return b10 - 55;
        }
        if (b10 < 97 || b10 > 102) {
            throw newParseErrorWith("Could not parse unicode escape, expected a hexadecimal digit", Byte.valueOf(b10));
        }
        return b10 - 87;
    }

    private int prepareNextBlock() {
        int i10 = this.length;
        int i11 = this.currentIndex;
        int i12 = i10 - i11;
        byte[] bArr = this.buffer;
        System.arraycopy(bArr, i11, bArr, 0, i12);
        int fully = readFully(this.buffer, this.stream, i12);
        long j10 = this.currentPosition;
        int i13 = this.currentIndex;
        this.currentPosition = j10 + ((long) i13);
        if (fully == i12) {
            int i14 = this.length - i13;
            this.readLimit = i14;
            this.length = i14;
            this.currentIndex = 0;
        } else {
            int i15 = this.bufferLenWithExtraSpace;
            if (fully < i15) {
                i15 = fully;
            }
            this.readLimit = i15;
            this.length = fully;
            this.currentIndex = 0;
        }
        return fully;
    }

    private static int readFully(byte[] bArr, InputStream inputStream, int i10) {
        int i11;
        while (i10 < bArr.length && (i11 = inputStream.read(bArr, i10, bArr.length - i10)) != -1) {
            i10 += i11;
        }
        return i10;
    }

    private Object readNull(Class<?> cls) throws ParsingException {
        if (!wasNull()) {
            throw newParseErrorAt("Expecting 'null' as null constant", 0);
        }
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        return cls == Character.TYPE ? (char) 0 : null;
    }

    private byte skipString() throws ParsingException {
        byte b10 = read();
        boolean z10 = false;
        while (true) {
            if (b10 == 34 && !z10) {
                return getNextToken();
            }
            z10 = !z10 && b10 == 92;
            b10 = read();
        }
    }

    private boolean wasWhiteSpace() {
        byte b10 = this.last;
        if (b10 != -96 && b10 != 32) {
            switch (b10) {
                case -31:
                    int i10 = this.currentIndex;
                    if (i10 + 1 < this.length) {
                        byte[] bArr = this.buffer;
                        if (bArr[i10] == -102 && bArr[i10 + 1] == -128) {
                            this.currentIndex = i10 + 2;
                            this.last = (byte) 32;
                            return true;
                        }
                    }
                    return false;
                case -30:
                    int i11 = this.currentIndex;
                    if (i11 + 1 >= this.length) {
                        return false;
                    }
                    byte[] bArr2 = this.buffer;
                    byte b11 = bArr2[i11];
                    byte b12 = bArr2[i11 + 1];
                    if (b11 == -127 && b12 == -97) {
                        this.currentIndex = i11 + 2;
                        this.last = (byte) 32;
                        return true;
                    }
                    if (b11 != -128) {
                        return false;
                    }
                    if (b12 != -88 && b12 != -87 && b12 != -81) {
                        switch (b12) {
                            case -128:
                            case -127:
                            case -126:
                            case -125:
                            case -124:
                            case -123:
                            case -122:
                            case -121:
                            case -120:
                            case -119:
                            case -118:
                                break;
                            default:
                                return false;
                        }
                    }
                    this.currentIndex = i11 + 2;
                    this.last = (byte) 32;
                    return true;
                case -29:
                    int i12 = this.currentIndex;
                    if (i12 + 1 < this.length) {
                        byte[] bArr3 = this.buffer;
                        if (bArr3[i12] == -128 && bArr3[i12 + 1] == -128) {
                            this.currentIndex = i12 + 2;
                            this.last = (byte) 32;
                            return true;
                        }
                    }
                    return false;
                default:
                    switch (b10) {
                        case 9:
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                        case 13:
                            break;
                        default:
                            return false;
                    }
                    break;
            }
        }
        return true;
    }

    final boolean allWhitespace(int i10, int i11) {
        byte[] bArr = this.buffer;
        while (i10 < i11) {
            if (!WHITESPACE[bArr[i10] + 128]) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public final StringBuilder appendString(StringBuilder sb2) throws ParsingException {
        sb2.append(this.chars, 0, parseString());
        return sb2;
    }

    public final int calcHash() throws ParsingException {
        int i10;
        if (this.last != 34) {
            throw newParseError("Expecting '\"' for attribute name start");
        }
        int i11 = this.currentIndex;
        this.tokenStart = i11;
        long j10 = -2128831035;
        if (this.stream != null) {
            while (true) {
                i10 = this.readLimit;
                if (i11 >= i10) {
                    break;
                }
                byte[] bArr = this.buffer;
                byte b10 = bArr[i11];
                if (b10 == 92) {
                    if (i11 == i10 - 1) {
                        return calcHashAndCopyName(j10, i11);
                    }
                    i11++;
                    b10 = bArr[i11];
                } else if (b10 == 34) {
                    break;
                }
                i11++;
                j10 = (j10 ^ ((long) b10)) * 16777619;
            }
            if (i11 >= i10) {
                return calcHashAndCopyName(j10, i11);
            }
            int i12 = i11 + 1;
            this.currentIndex = i12;
            this.nameEnd = i12;
        } else {
            while (true) {
                byte[] bArr2 = this.buffer;
                if (i11 >= bArr2.length) {
                    break;
                }
                int i13 = i11 + 1;
                byte b11 = bArr2[i11];
                if (b11 != 92) {
                    i11 = i13;
                    if (b11 == 34) {
                        break;
                    }
                } else {
                    if (i13 == bArr2.length) {
                        throw newParseError("Expecting '\"' for attribute name end");
                    }
                    i11 += 2;
                    b11 = bArr2[i13];
                }
                j10 = (j10 ^ ((long) b11)) * 16777619;
            }
            this.currentIndex = i11;
            this.nameEnd = i11;
        }
        return (int) j10;
    }

    public final int calcWeakHash() throws ParsingException {
        int i10;
        if (this.last != 34) {
            throw newParseError("Expecting '\"' for attribute name start");
        }
        int i11 = this.currentIndex;
        this.tokenStart = i11;
        int i12 = 0;
        if (this.stream != null) {
            while (true) {
                i10 = this.readLimit;
                if (i11 >= i10) {
                    break;
                }
                byte[] bArr = this.buffer;
                byte b10 = bArr[i11];
                if (b10 == 92) {
                    if (i11 == i10 - 1) {
                        return calcWeakHashAndCopyName(i12, i11);
                    }
                    i11++;
                    b10 = bArr[i11];
                } else if (b10 == 34) {
                    break;
                }
                i11++;
                i12 += b10;
            }
            if (i11 >= i10) {
                return calcWeakHashAndCopyName(i12, i11);
            }
            int i13 = i11 + 1;
            this.currentIndex = i13;
            this.nameEnd = i13;
        } else {
            while (true) {
                byte[] bArr2 = this.buffer;
                if (i11 >= bArr2.length) {
                    break;
                }
                int i14 = i11 + 1;
                byte b11 = bArr2[i11];
                if (b11 != 92) {
                    i11 = i14;
                    if (b11 == 34) {
                        break;
                    }
                } else {
                    if (i14 == bArr2.length) {
                        throw newParseError("Expecting '\"' for attribute name end");
                    }
                    i11 += 2;
                    b11 = bArr2[i14];
                }
                i12 += b11;
            }
            this.currentIndex = i11;
            this.nameEnd = i11;
        }
        return i12;
    }

    public final void checkArrayEnd() throws ParsingException {
        if (this.last != 93) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting ']' as array end");
            }
            throw newParseErrorAt("Unexpected end of JSON in collection", 0, eof);
        }
    }

    public final void checkObjectEnd() throws ParsingException {
        if (this.last != 125) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting '}' as object end");
            }
            throw newParseErrorAt("Unexpected end of JSON in object", 0, eof);
        }
    }

    public final void comma() throws ParsingException {
        if (getNextToken() != 44) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting ','");
            }
            throw newParseErrorAt("Unexpected end in JSON", 0, eof);
        }
    }

    public final <T, S extends T> void deserializeCollection(ReadObject<S> readObject, Collection<T> collection) throws ParsingException {
        collection.add(readObject.read(this));
        while (getNextToken() == 44) {
            getNextToken();
            collection.add(readObject.read(this));
        }
        checkArrayEnd();
    }

    public final <T, S extends T> ArrayList<T> deserializeCollectionCustom(ReadObject<S> readObject) throws ParsingException {
        ArrayList<T> arrayList = new ArrayList<>(4);
        deserializeCollection(readObject, arrayList);
        return arrayList;
    }

    public final <T, S extends T> void deserializeNullableCollection(ReadObject<S> readObject, Collection<T> collection) throws ParsingException {
        if (wasNull()) {
            collection.add(null);
        } else {
            collection.add(readObject.read(this));
        }
        while (getNextToken() == 44) {
            getNextToken();
            if (wasNull()) {
                collection.add(null);
            } else {
                collection.add(readObject.read(this));
            }
        }
        checkArrayEnd();
    }

    public final <T, S extends T> ArrayList<T> deserializeNullableCollectionCustom(ReadObject<S> readObject) throws ParsingException {
        ArrayList<T> arrayList = new ArrayList<>(4);
        deserializeNullableCollection(readObject, arrayList);
        return arrayList;
    }

    public final void endArray() throws ParsingException {
        if (getNextToken() != 93) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting ']' as array end");
            }
            throw newParseErrorAt("Unexpected end in JSON", 0, eof);
        }
    }

    public final void endObject() throws ParsingException {
        if (getNextToken() != 125) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting '}' as object end");
            }
            throw newParseErrorAt("Unexpected end in JSON", 0, eof);
        }
    }

    public final int fillName() throws ParsingException {
        int iCalcHash = calcHash();
        if (read() == 58 || (wasWhiteSpace() && getNextToken() == 58)) {
            return iCalcHash;
        }
        throw newParseError("Expecting ':' after attribute name");
    }

    public final int fillNameWeakHash() throws ParsingException {
        int iCalcWeakHash = calcWeakHash();
        if (read() == 58 || (wasWhiteSpace() && getNextToken() == 58)) {
            return iCalcWeakHash;
        }
        throw newParseError("Expecting ':' after attribute name");
    }

    final int findNonWhitespace(int i10) {
        byte[] bArr = this.buffer;
        for (int i11 = i10 - 1; i11 > 0; i11--) {
            if (!WHITESPACE[bArr[i11] + 128]) {
                return i11 + 1;
            }
        }
        return 0;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final int getLastHash() {
        long j10 = -2128831035;
        if (this.stream == null || this.nameEnd != -1) {
            int i10 = this.nameEnd - 1;
            for (int i11 = this.tokenStart; i11 < i10; i11++) {
                j10 = (j10 ^ ((long) this.buffer[i11])) * 16777619;
            }
        } else {
            for (int i12 = 0; i12 < this.lastNameLen; i12++) {
                j10 = (j10 ^ ((long) ((byte) this.chars[i12]))) * 16777619;
            }
        }
        return (int) j10;
    }

    public final String getLastName() {
        if (this.stream != null && this.nameEnd == -1) {
            return new String(this.chars, 0, this.lastNameLen);
        }
        byte[] bArr = this.buffer;
        int i10 = this.tokenStart;
        return new String(bArr, i10, (this.nameEnd - i10) - 1, "UTF-8");
    }

    public final byte getNextToken() throws ParsingException {
        read();
        if (WHITESPACE[this.last + 128]) {
            while (wasWhiteSpace()) {
                read();
            }
        }
        return this.last;
    }

    public final int getTokenStart() {
        return this.tokenStart;
    }

    final boolean isEndOfStream() {
        if (this.stream == null) {
            return this.length == this.currentIndex;
        }
        return this.length == this.currentIndex && prepareNextBlock() == 0;
    }

    public final <T extends JsonObject> Iterator<T> iterateOver(ReadJsonObject<T> readJsonObject) {
        return new WithObjectReader(readJsonObject, this);
    }

    public final <T> Iterator<T> iterateOverCustom(ReadObject<T> readObject) {
        return new WithReader(readObject, this);
    }

    public final byte last() {
        return this.last;
    }

    public final int length() {
        return this.length;
    }

    public final ParsingException newParseError(String str) {
        return newParseError(str, 0);
    }

    public final ParsingException newParseErrorAt(String str, int i10) {
        ErrorInfo errorInfo = this.errorInfo;
        if (errorInfo == ErrorInfo.MINIMAL || errorInfo == ErrorInfo.DESCRIPTION_ONLY) {
            return ParsingException.create(str, false);
        }
        this.error.setLength(0);
        this.error.append(str);
        this.error.append(" ");
        positionDescription(i10, this.error);
        return ParsingException.create(this.error.toString(), withStackTrace());
    }

    public final ParsingException newParseErrorFormat(String str, int i10, String str2, Object... objArr) {
        if (this.errorInfo == ErrorInfo.MINIMAL) {
            return ParsingException.create(str, false);
        }
        this.error.setLength(0);
        this.errorFormatter.format(str2, objArr);
        if (this.errorInfo == ErrorInfo.DESCRIPTION_ONLY) {
            return ParsingException.create(this.error.toString(), false);
        }
        this.error.append(" ");
        positionDescription(i10, this.error);
        return ParsingException.create(this.error.toString(), withStackTrace());
    }

    public final ParsingException newParseErrorWith(String str, Object obj) {
        return newParseErrorWith(str, 0, "", str, obj, "");
    }

    public final <T> T next(Class<T> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("manifest can't be null");
        }
        if (this.typeLookup == null) {
            throw new ConfigurationException("typeLookup is not defined for this JsonReader. Unable to lookup specified type " + cls);
        }
        if (getNextToken() == 110) {
            return (T) readNull(cls);
        }
        ReadObject<T> readObjectTryFindReader = this.typeLookup.tryFindReader(cls);
        if (readObjectTryFindReader != null) {
            return readObjectTryFindReader.read(this);
        }
        throw new ConfigurationException("Reader not found for " + cls + ". Check if reader was registered");
    }

    final int parseString() throws ParsingException {
        int iHexToInt;
        int iHexToInt2;
        int i10 = this.currentIndex;
        if (this.last != 34) {
            throw newParseError("Expecting '\"' for string start");
        }
        int i11 = this.length;
        if (i10 == i11) {
            throw newParseErrorAt("Premature end of JSON string", 0);
        }
        char[] cArrCopyOf = this.chars;
        int length = i11 - i10;
        if (cArrCopyOf.length < length) {
            length = cArrCopyOf.length;
        }
        int i12 = i10;
        int i13 = 0;
        while (i13 < length) {
            int i14 = i12 + 1;
            byte b10 = this.buffer[i12];
            if (b10 == 34) {
                this.currentIndex = i14;
                return i13;
            }
            if ((b10 ^ JsonWriter.ESCAPE) < 1) {
                i12 = i14;
                break;
            }
            cArrCopyOf[i13] = (char) b10;
            i13++;
            i12 = i14;
        }
        if (i13 == cArrCopyOf.length) {
            char[] cArr = this.chars;
            int length2 = cArr.length * 2;
            int i15 = this.maxStringBuffer;
            if (length2 > i15) {
                throw newParseErrorWith("Maximum string buffer limit exceeded", Integer.valueOf(i15));
            }
            cArrCopyOf = Arrays.copyOf(cArr, length2);
            this.chars = cArrCopyOf;
        }
        int length3 = cArrCopyOf.length;
        int i16 = i12 - 1;
        this.currentIndex = i16;
        int i17 = i16 - i10;
        while (!isEndOfStream()) {
            int i18 = read();
            if (i18 == 34) {
                return i17;
            }
            if (i18 == 92) {
                if (i17 >= length3 - 6) {
                    char[] cArr2 = this.chars;
                    int length4 = cArr2.length * 2;
                    int i19 = this.maxStringBuffer;
                    if (length4 > i19) {
                        throw newParseErrorWith("Maximum string buffer limit exceeded", Integer.valueOf(i19));
                    }
                    cArrCopyOf = Arrays.copyOf(cArr2, length4);
                    this.chars = cArrCopyOf;
                    length3 = cArrCopyOf.length;
                }
                byte[] bArr = this.buffer;
                int i20 = this.currentIndex;
                int i21 = i20 + 1;
                this.currentIndex = i21;
                byte b11 = bArr[i20];
                if (b11 == 34 || b11 == 47 || b11 == 92) {
                    i18 = b11;
                } else if (b11 == 98) {
                    i18 = 8;
                } else if (b11 == 102) {
                    i18 = 12;
                } else if (b11 == 110) {
                    i18 = 10;
                } else if (b11 == 114) {
                    i18 = 13;
                } else if (b11 == 116) {
                    i18 = 9;
                } else {
                    if (b11 != 117) {
                        throw newParseErrorWith("Invalid escape combination detected", Integer.valueOf(b11));
                    }
                    this.currentIndex = i20 + 2;
                    int iHexToInt3 = hexToInt(bArr[i21]) << 12;
                    byte[] bArr2 = this.buffer;
                    int i22 = this.currentIndex;
                    this.currentIndex = i22 + 1;
                    int iHexToInt4 = iHexToInt3 + (hexToInt(bArr2[i22]) << 8);
                    byte[] bArr3 = this.buffer;
                    int i23 = this.currentIndex;
                    this.currentIndex = i23 + 1;
                    iHexToInt = iHexToInt4 + (hexToInt(bArr3[i23]) << 4);
                    byte[] bArr4 = this.buffer;
                    int i24 = this.currentIndex;
                    this.currentIndex = i24 + 1;
                    iHexToInt2 = hexToInt(bArr4[i24]);
                    i18 = iHexToInt + iHexToInt2;
                }
                cArrCopyOf[i17] = (char) i18;
                i17++;
            } else {
                if ((i18 & 128) != 0) {
                    if (i17 >= length3 - 4) {
                        char[] cArr3 = this.chars;
                        int length5 = cArr3.length * 2;
                        int i25 = this.maxStringBuffer;
                        if (length5 > i25) {
                            throw newParseErrorWith("Maximum string buffer limit exceeded", Integer.valueOf(i25));
                        }
                        char[] cArrCopyOf2 = Arrays.copyOf(cArr3, length5);
                        this.chars = cArrCopyOf2;
                        cArrCopyOf = cArrCopyOf2;
                        length3 = cArrCopyOf2.length;
                    }
                    byte[] bArr5 = this.buffer;
                    int i26 = this.currentIndex;
                    int i27 = i26 + 1;
                    this.currentIndex = i27;
                    byte b12 = bArr5[i26];
                    if ((i18 & 224) == 192) {
                        iHexToInt = (i18 & 31) << 6;
                        iHexToInt2 = b12 & 63;
                    } else {
                        int i28 = i26 + 2;
                        this.currentIndex = i28;
                        byte b13 = bArr5[i27];
                        if ((i18 & 240) == 224) {
                            iHexToInt = ((i18 & 15) << 12) + ((b12 & 63) << 6);
                            iHexToInt2 = b13 & 63;
                        } else {
                            this.currentIndex = i26 + 3;
                            byte b14 = bArr5[i28];
                            if ((i18 & 248) != 240) {
                                throw newParseErrorAt("Invalid unicode character detected", 0);
                            }
                            i18 = ((i18 & 7) << 18) + ((b12 & 63) << 12) + ((b13 & 63) << 6) + (b14 & 63);
                            if (i18 >= 65536) {
                                if (i18 >= 1114112) {
                                    throw newParseErrorAt("Invalid unicode character detected", 0);
                                }
                                int i29 = i18 - 65536;
                                int i30 = i17 + 1;
                                cArrCopyOf[i17] = (char) ((i29 >>> 10) + 55296);
                                i17 += 2;
                                cArrCopyOf[i30] = (char) ((i29 & 1023) + 56320);
                            }
                        }
                    }
                    i18 = iHexToInt + iHexToInt2;
                } else if (i17 >= length3) {
                    char[] cArr4 = this.chars;
                    int length6 = cArr4.length * 2;
                    int i31 = this.maxStringBuffer;
                    if (length6 > i31) {
                        throw newParseErrorWith("Maximum string buffer limit exceeded", Integer.valueOf(i31));
                    }
                    char[] cArrCopyOf3 = Arrays.copyOf(cArr4, length6);
                    this.chars = cArrCopyOf3;
                    cArrCopyOf = cArrCopyOf3;
                    length3 = cArrCopyOf3.length;
                }
                cArrCopyOf[i17] = (char) i18;
                i17++;
            }
        }
        throw newParseErrorAt("JSON string was not closed with a double quote", 0);
    }

    public String positionDescription() {
        return positionDescription(0);
    }

    public final long positionInStream() {
        return this.currentPosition + ((long) this.currentIndex);
    }

    final char[] prepareBuffer(int i10, int i11) throws ParsingException {
        char[] cArr;
        if (i11 > this.maxNumberDigits) {
            throw newParseErrorWith("Too many digits detected in number", i11, "", "Too many digits detected in number", Integer.valueOf(i11), "");
        }
        while (true) {
            cArr = this.chars;
            if (cArr.length >= i11) {
                break;
            }
            this.chars = Arrays.copyOf(cArr, cArr.length * 2);
        }
        byte[] bArr = this.buffer;
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = (char) bArr[i10 + i12];
        }
        return cArr;
    }

    public final JsonReader<TContext> process(InputStream inputStream) {
        this.currentPosition = 0L;
        this.currentIndex = 0;
        this.stream = inputStream;
        if (inputStream != null) {
            int i10 = this.length;
            int i11 = this.bufferLenWithExtraSpace;
            if (i10 >= i11) {
                i10 = i11;
            }
            this.readLimit = i10;
            int fully = readFully(this.buffer, inputStream, 0);
            int i12 = this.bufferLenWithExtraSpace;
            if (fully < i12) {
                i12 = fully;
            }
            this.readLimit = i12;
            this.length = fully;
        }
        return this;
    }

    public final byte read() throws ParsingException {
        if (this.stream != null && this.currentIndex > this.readLimit) {
            prepareNextBlock();
        }
        int i10 = this.currentIndex;
        if (i10 >= this.length) {
            throw ParsingException.create("Unexpected end of JSON input", eof, withStackTrace());
        }
        byte[] bArr = this.buffer;
        this.currentIndex = i10 + 1;
        byte b10 = bArr[i10];
        this.last = b10;
        return b10;
    }

    public final <T> T[] readArray(ReadObject<T> readObject, T[] tArr) throws ParsingException {
        if (wasNull()) {
            return null;
        }
        if (this.last != 91) {
            throw newParseError("Expecting '[' as array start");
        }
        if (getNextToken() == 93) {
            return tArr;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(readObject.read(this));
        while (getNextToken() == 44) {
            getNextToken();
            arrayList.add(readObject.read(this));
        }
        checkArrayEnd();
        return (T[]) arrayList.toArray(tArr);
    }

    public final byte[] readBase64() throws ParsingException {
        if (this.stream != null && Base64.findEnd(this.buffer, this.currentIndex) == this.buffer.length) {
            int string = parseString();
            byte[] bArr = new byte[string];
            for (int i10 = 0; i10 < string; i10++) {
                bArr[i10] = (byte) this.chars[i10];
            }
            return Base64.decodeFast(bArr, 0, string);
        }
        if (this.last != 34) {
            throw newParseError("Expecting '\"' for base64 start");
        }
        int i11 = this.currentIndex;
        int iFindEnd = Base64.findEnd(this.buffer, i11);
        byte[] bArr2 = this.buffer;
        this.currentIndex = iFindEnd + 1;
        byte b10 = bArr2[iFindEnd];
        this.last = b10;
        if (b10 == 34) {
            return Base64.decodeFast(bArr2, i11, iFindEnd);
        }
        throw newParseError("Expecting '\"' for base64 end");
    }

    public final <T> ArrayList<T> readCollection(ReadObject<T> readObject) throws ParsingException {
        if (wasNull()) {
            return null;
        }
        if (this.last != 91) {
            throw newParseError("Expecting '[' as collection start");
        }
        if (getNextToken() == 93) {
            return new ArrayList<>(0);
        }
        ArrayList<T> arrayList = new ArrayList<>(4);
        arrayList.add(readObject.read(this));
        while (getNextToken() == 44) {
            getNextToken();
            arrayList.add(readObject.read(this));
        }
        checkArrayEnd();
        return arrayList;
    }

    public final String readKey() throws ParsingException {
        int string = parseString();
        StringCache stringCache = this.keyCache;
        String str = stringCache != null ? stringCache.get(this.chars, string) : new String(this.chars, 0, string);
        if (getNextToken() != 58) {
            throw newParseError("Expecting ':' after attribute name");
        }
        getNextToken();
        return str;
    }

    public final <K, V> LinkedHashMap<K, V> readMap(ReadObject<K> readObject, ReadObject<V> readObject2) throws ParsingException {
        if (wasNull()) {
            return null;
        }
        if (this.last != 123) {
            throw newParseError("Expecting '{' as map start");
        }
        if (getNextToken() == 125) {
            return new LinkedHashMap<>(0);
        }
        LinkedHashMap<K, V> linkedHashMap = new LinkedHashMap<>(4);
        K k10 = readObject.read(this);
        if (k10 == null) {
            throw newParseErrorAt("Null detected as key", 0);
        }
        if (getNextToken() != 58) {
            throw newParseError("Expecting ':' after key attribute");
        }
        getNextToken();
        linkedHashMap.put(k10, readObject2.read(this));
        while (getNextToken() == 44) {
            getNextToken();
            K k11 = readObject.read(this);
            if (k11 == null) {
                throw newParseErrorAt("Null detected as key", 0);
            }
            if (getNextToken() != 58) {
                throw newParseError("Expecting ':' after key attribute");
            }
            getNextToken();
            linkedHashMap.put(k11, readObject2.read(this));
        }
        checkObjectEnd();
        return linkedHashMap;
    }

    @Deprecated
    public String readNext() throws ParsingException {
        int i10 = this.currentIndex - 1;
        skip();
        return new String(this.buffer, i10, (this.currentIndex - i10) - 1, "UTF-8");
    }

    @Deprecated
    public final char[] readNumber() {
        char[] cArr;
        int i10 = this.currentIndex;
        this.tokenStart = i10 - 1;
        char[] cArr2 = this.tmp;
        byte b10 = this.last;
        cArr2[0] = (char) b10;
        int i11 = 1;
        while (true) {
            cArr = this.tmp;
            if (i11 >= cArr.length || i10 >= this.length) {
                break;
            }
            int i12 = i10 + 1;
            b10 = this.buffer[i10];
            if (b10 == 44 || b10 == 125 || b10 == 93) {
                break;
            }
            cArr[i11] = (char) b10;
            i11++;
            i10 = i12;
        }
        this.currentIndex += i11 - 1;
        this.last = b10;
        return cArr;
    }

    public final <T> LinkedHashSet<T> readSet(ReadObject<T> readObject) throws ParsingException {
        if (wasNull()) {
            return null;
        }
        if (this.last != 91) {
            throw newParseError("Expecting '[' as set start");
        }
        if (getNextToken() == 93) {
            return new LinkedHashSet<>(0);
        }
        LinkedHashSet<T> linkedHashSet = new LinkedHashSet<>(4);
        linkedHashSet.add(readObject.read(this));
        while (getNextToken() == 44) {
            getNextToken();
            linkedHashSet.add(readObject.read(this));
        }
        checkArrayEnd();
        return linkedHashSet;
    }

    public final char[] readSimpleQuote() throws ParsingException {
        char[] cArr;
        if (this.last != 34) {
            throw newParseError("Expecting '\"' for string start");
        }
        int i10 = this.currentIndex;
        this.tokenStart = i10;
        int i11 = 0;
        while (true) {
            try {
                cArr = this.tmp;
                if (i11 >= cArr.length) {
                    break;
                }
                int i12 = i10 + 1;
                byte b10 = this.buffer[i10];
                if (b10 == 34) {
                    i10 = i12;
                    break;
                }
                cArr[i11] = (char) b10;
                i11++;
                i10 = i12;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw newParseErrorAt("JSON string was not closed with a double quote", 0);
            }
        }
        if (i10 > this.length) {
            throw newParseErrorAt("JSON string was not closed with a double quote", 0);
        }
        this.currentIndex = i10;
        return cArr;
    }

    public final String readSimpleString() throws ParsingException {
        char[] cArr;
        if (this.last != 34) {
            throw newParseError("Expecting '\"' for string start");
        }
        int i10 = this.currentIndex;
        int i11 = 0;
        while (true) {
            try {
                cArr = this.tmp;
                if (i11 >= cArr.length) {
                    break;
                }
                int i12 = i10 + 1;
                byte b10 = this.buffer[i10];
                if (b10 == 34) {
                    i10 = i12;
                    break;
                }
                int i13 = i11 + 1;
                cArr[i11] = (char) b10;
                i11 = i13;
                i10 = i12;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw newParseErrorAt("JSON string was not closed with a double quote", 0);
            }
        }
        if (i10 > this.length) {
            throw newParseErrorAt("JSON string was not closed with a double quote", 0);
        }
        this.currentIndex = i10;
        return new String(cArr, 0, i11);
    }

    public final String readString() throws ParsingException {
        int string = parseString();
        StringCache stringCache = this.valuesCache;
        return stringCache == null ? new String(this.chars, 0, string) : stringCache.get(this.chars, string);
    }

    @Deprecated
    public final void reset(InputStream inputStream) {
        process(inputStream);
    }

    public final int scanNumber() {
        int i10 = this.currentIndex;
        this.tokenStart = i10 - 1;
        byte b10 = this.last;
        int i11 = 1;
        while (i10 < this.length) {
            int i12 = i10 + 1;
            b10 = this.buffer[i10];
            if (b10 == 44 || b10 == 125 || b10 == 93) {
                break;
            }
            i11++;
            i10 = i12;
        }
        this.currentIndex += i11 - 1;
        this.last = b10;
        return this.tokenStart;
    }

    public final void semicolon() throws ParsingException {
        if (getNextToken() != 58) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting ':'");
            }
            throw newParseErrorAt("Unexpected end in JSON", 0, eof);
        }
    }

    public final byte skip() throws ParsingException {
        byte b10;
        byte b11 = this.last;
        if (b11 == 34) {
            return skipString();
        }
        if (b11 == 123) {
            byte nextToken = getNextToken();
            if (nextToken == 125) {
                return getNextToken();
            }
            if (nextToken != 34) {
                throw newParseError("Expecting '\"' for attribute name");
            }
            if (skipString() != 58) {
                throw newParseError("Expecting ':' after attribute name");
            }
            getNextToken();
            byte bSkip = skip();
            while (bSkip == 44) {
                if (getNextToken() != 34) {
                    throw newParseError("Expecting '\"' for attribute name");
                }
                if (skipString() != 58) {
                    throw newParseError("Expecting ':' after attribute name");
                }
                getNextToken();
                bSkip = skip();
            }
            if (bSkip == 125) {
                return getNextToken();
            }
            throw newParseError("Expecting '}' for object end");
        }
        if (b11 == 91) {
            getNextToken();
            byte bSkip2 = skip();
            while (bSkip2 == 44) {
                getNextToken();
                bSkip2 = skip();
            }
            if (bSkip2 == 93) {
                return getNextToken();
            }
            throw newParseError("Expecting ']' for array end");
        }
        if (b11 == 110) {
            if (wasNull()) {
                return getNextToken();
            }
            throw newParseErrorAt("Expecting 'null' for null constant", 0);
        }
        if (b11 == 116) {
            if (wasTrue()) {
                return getNextToken();
            }
            throw newParseErrorAt("Expecting 'true' for true constant", 0);
        }
        if (b11 == 102) {
            if (wasFalse()) {
                return getNextToken();
            }
            throw newParseErrorAt("Expecting 'false' for false constant", 0);
        }
        while (true) {
            b10 = this.last;
            if (b10 == 44 || b10 == 125 || b10 == 93) {
                break;
            }
            read();
        }
        return b10;
    }

    public final void startArray() throws ParsingException {
        if (getNextToken() != 91) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting '[' as array start");
            }
            throw newParseErrorAt("Unexpected end in JSON", 0, eof);
        }
    }

    public final void startAttribute(String str) throws ParsingException {
        while (getNextToken() == 34) {
            fillNameWeakHash();
            if (wasLastName(str)) {
                return;
            }
            getNextToken();
            if (skip() != 44) {
                throw newParseErrorWith("Unable to find attribute", str);
            }
        }
        throw newParseError("Expecting '\"' as attribute start");
    }

    public final void startObject() throws ParsingException {
        if (getNextToken() != 123) {
            if (this.currentIndex < this.length) {
                throw newParseError("Expecting '{' as object start");
            }
            throw newParseErrorAt("Unexpected end in JSON", 0, eof);
        }
    }

    public String toString() {
        return new String(this.buffer, 0, this.length, utf8);
    }

    public final boolean wasFalse() throws ParsingException {
        if (this.last != 102) {
            return false;
        }
        int i10 = this.currentIndex;
        if (i10 + 3 < this.length) {
            byte[] bArr = this.buffer;
            if (bArr[i10] == 97 && bArr[i10 + 1] == 108 && bArr[i10 + 2] == 115 && bArr[i10 + 3] == 101) {
                this.currentIndex = i10 + 4;
                this.last = (byte) 101;
                return true;
            }
        }
        throw newParseErrorAt("Invalid false constant found", 0);
    }

    public final boolean wasLastName(String str) {
        if (this.stream == null || this.nameEnd != -1) {
            if (str.length() != (this.nameEnd - this.tokenStart) - 1) {
                return false;
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (str.charAt(i10) != this.buffer[this.tokenStart + i10]) {
                    return false;
                }
            }
            return true;
        }
        if (str.length() != this.lastNameLen) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) != this.chars[i11]) {
                return false;
            }
        }
        return true;
    }

    public final boolean wasNull() throws ParsingException {
        if (this.last != 110) {
            return false;
        }
        int i10 = this.currentIndex;
        if (i10 + 2 < this.length) {
            byte[] bArr = this.buffer;
            if (bArr[i10] == 117 && bArr[i10 + 1] == 108 && bArr[i10 + 2] == 108) {
                this.currentIndex = i10 + 3;
                this.last = (byte) 108;
                return true;
            }
        }
        throw newParseErrorAt("Invalid null constant found", 0);
    }

    public final boolean wasTrue() throws ParsingException {
        if (this.last != 116) {
            return false;
        }
        int i10 = this.currentIndex;
        if (i10 + 2 < this.length) {
            byte[] bArr = this.buffer;
            if (bArr[i10] == 114 && bArr[i10 + 1] == 117 && bArr[i10 + 2] == 101) {
                this.currentIndex = i10 + 3;
                this.last = (byte) 101;
                return true;
            }
        }
        throw newParseErrorAt("Invalid true constant found", 0);
    }

    boolean withStackTrace() {
        return this.errorInfo == ErrorInfo.WITH_STACK_TRACE;
    }

    public final ParsingException newParseError(String str, int i10) {
        if (this.errorInfo == ErrorInfo.MINIMAL) {
            return ParsingException.create(str, false);
        }
        this.error.setLength(0);
        this.error.append(str);
        this.error.append(". Found ");
        this.error.append((char) this.last);
        if (this.errorInfo == ErrorInfo.DESCRIPTION_ONLY) {
            return ParsingException.create(this.error.toString(), false);
        }
        this.error.append(" ");
        positionDescription(i10, this.error);
        return ParsingException.create(this.error.toString(), withStackTrace());
    }

    public final ParsingException newParseErrorWith(String str, int i10, String str2, String str3, Object obj, String str4) {
        if (this.errorInfo == ErrorInfo.MINIMAL) {
            return ParsingException.create(str, false);
        }
        this.error.setLength(0);
        this.error.append(str2);
        this.error.append(str3);
        if (obj != null) {
            this.error.append(": '");
            this.error.append(obj.toString());
            this.error.append("'");
        }
        this.error.append(str4);
        if (this.errorInfo == ErrorInfo.DESCRIPTION_ONLY) {
            return ParsingException.create(this.error.toString(), false);
        }
        this.error.append(" ");
        positionDescription(i10, this.error);
        return ParsingException.create(this.error.toString(), withStackTrace());
    }

    public String positionDescription(int i10) {
        StringBuilder sb2 = new StringBuilder(60);
        positionDescription(i10, sb2);
        return sb2.toString();
    }

    public final long positionInStream(int i10) {
        return (this.currentPosition + ((long) this.currentIndex)) - ((long) i10);
    }

    @Deprecated
    final void reset(int i10) {
        process(null, i10);
    }

    public final StringBuffer appendString(StringBuffer stringBuffer) throws ParsingException {
        stringBuffer.append(this.chars, 0, parseString());
        return stringBuffer;
    }

    final void reset() {
        this.buffer = this.originalBuffer;
        this.bufferLenWithExtraSpace = this.originalBufferLenWithExtraSpace;
        this.currentIndex = 0;
        this.length = 0;
        this.readLimit = 0;
        this.stream = null;
    }

    private void positionDescription(int i10, StringBuilder sb2) {
        sb2.append("at position: ");
        sb2.append(positionInStream(i10));
        int i11 = this.currentIndex;
        if (i11 > i10) {
            try {
                int iMin = Math.min(i11 - i10, 20);
                String str = new String(this.buffer, (this.currentIndex - i10) - iMin, iMin, utf8);
                sb2.append(", following: `");
                sb2.append(str);
                sb2.append('`');
            } catch (Exception unused) {
            }
        }
        int i12 = this.currentIndex;
        int i13 = i12 - i10;
        int i14 = this.readLimit;
        if (i13 < i14) {
            try {
                String str2 = new String(this.buffer, this.currentIndex - i10, Math.min((i14 - i12) + i10, 20), utf8);
                sb2.append(", before: `");
                sb2.append(str2);
                sb2.append('`');
            } catch (Exception unused2) {
            }
        }
    }

    public final <T extends JsonObject> ArrayList<T> deserializeCollection(ReadJsonObject<T> readJsonObject) throws ParsingException {
        ArrayList<T> arrayList = new ArrayList<>(4);
        deserializeCollection(readJsonObject, arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends JsonObject> void deserializeCollection(ReadJsonObject<T> readJsonObject, Collection<T> collection) throws ParsingException {
        if (this.last == 123) {
            getNextToken();
            collection.add(readJsonObject.deserialize(this));
            while (getNextToken() == 44) {
                if (getNextToken() == 123) {
                    getNextToken();
                    collection.add(readJsonObject.deserialize(this));
                } else {
                    throw newParseError("Expecting '{' as object start within a collection");
                }
            }
            checkArrayEnd();
            return;
        }
        throw newParseError("Expecting '{' as collection start");
    }

    public final ParsingException newParseErrorAt(String str, int i10, Exception exc) {
        if (exc != null) {
            if (this.errorInfo == ErrorInfo.MINIMAL) {
                return ParsingException.create(str, exc, false);
            }
            this.error.setLength(0);
            String message = exc.getMessage();
            if (message != null && message.length() > 0) {
                this.error.append(message);
                if (!message.endsWith(".")) {
                    this.error.append(".");
                }
                this.error.append(" ");
            }
            this.error.append(str);
            if (this.errorInfo == ErrorInfo.DESCRIPTION_ONLY) {
                return ParsingException.create(this.error.toString(), exc, false);
            }
            this.error.append(" ");
            positionDescription(i10, this.error);
            return ParsingException.create(this.error.toString(), withStackTrace());
        }
        throw new IllegalArgumentException("cause can't be null");
    }

    public final JsonReader<TContext> process(byte[] bArr, int i10) {
        if (bArr != null) {
            this.buffer = bArr;
            this.bufferLenWithExtraSpace = bArr.length - 38;
        }
        if (i10 <= this.buffer.length) {
            this.currentIndex = 0;
            this.length = i10;
            this.stream = null;
            this.readLimit = i10;
            return this;
        }
        throw new IllegalArgumentException("length can't be longer than buffer.length");
    }

    public final boolean wasLastName(byte[] bArr) {
        if (this.stream != null && this.nameEnd == -1) {
            if (bArr.length != this.lastNameLen) {
                return false;
            }
            for (int i10 = 0; i10 < bArr.length; i10++) {
                if (bArr[i10] != this.chars[i10]) {
                    return false;
                }
            }
            return true;
        }
        if (bArr.length != (this.nameEnd - this.tokenStart) - 1) {
            return false;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (bArr[i11] != this.buffer[this.tokenStart + i11]) {
                return false;
            }
        }
        return true;
    }

    public final <T> T next(ReadObject<T> readObject) throws ParsingException {
        if (readObject != null) {
            if (getNextToken() == 110) {
                if (wasNull()) {
                    return null;
                }
                throw newParseErrorAt("Expecting 'null' as null constant", 0);
            }
            return readObject.read(this);
        }
        throw new IllegalArgumentException("reader can't be null");
    }

    public final <T extends JsonObject> ArrayList<T> deserializeNullableCollection(ReadJsonObject<T> readJsonObject) throws ParsingException {
        ArrayList<T> arrayList = new ArrayList<>(4);
        deserializeNullableCollection(readJsonObject, arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends JsonObject> void deserializeNullableCollection(ReadJsonObject<T> readJsonObject, Collection<T> collection) throws ParsingException {
        if (this.last == 123) {
            getNextToken();
            collection.add(readJsonObject.deserialize(this));
        } else if (wasNull()) {
            collection.add(null);
        } else {
            throw newParseError("Expecting '{' as collection start");
        }
        while (getNextToken() == 44) {
            if (getNextToken() == 123) {
                getNextToken();
                collection.add(readJsonObject.deserialize(this));
            } else if (wasNull()) {
                collection.add(null);
            } else {
                throw newParseError("Expecting '{' as object start within a collection");
            }
        }
        checkArrayEnd();
    }

    public final <T> T next(Class<T> cls, T t10) {
        if (cls == null) {
            throw new IllegalArgumentException("manifest can't be null");
        }
        if (t10 != null) {
            if (this.typeLookup != null) {
                if (getNextToken() == 110) {
                    return (T) readNull(cls);
                }
                BindObject<T> bindObjectTryFindBinder = this.typeLookup.tryFindBinder(cls);
                if (bindObjectTryFindBinder != null) {
                    return bindObjectTryFindBinder.bind(this, t10);
                }
                throw new ConfigurationException("Binder not found for " + cls + ". Check if binder was registered");
            }
            throw new ConfigurationException("typeLookup is not defined for this JsonReader. Unable to lookup specified type " + cls);
        }
        throw new IllegalArgumentException("instance can't be null");
    }

    private static class WithReader<T> implements Iterator<T> {
        private boolean hasNext = true;
        private final JsonReader json;
        private final ReadObject<T> reader;

        WithReader(ReadObject<T> readObject, JsonReader jsonReader) {
            this.reader = readObject;
            this.json = jsonReader;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasNext;
        }

        @Override // java.util.Iterator
        public T next() {
            T t10;
            try {
                if (this.json.last() != 110) {
                    t10 = this.reader.read(this.json);
                } else {
                    if (!this.json.wasNull()) {
                        throw this.json.newParseErrorAt("Expecting 'null' as null constant", 0);
                    }
                    t10 = null;
                }
                boolean z10 = this.json.getNextToken() == 44;
                this.hasNext = z10;
                if (z10) {
                    this.json.getNextToken();
                } else if (this.json.last() != 93) {
                    throw this.json.newParseError("Expecting ']' for iteration end");
                }
                return t10;
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }

    public final <T> T next(BindObject<T> bindObject, T t10) throws ParsingException {
        if (bindObject == null) {
            throw new IllegalArgumentException("binder can't be null");
        }
        if (t10 != null) {
            if (getNextToken() == 110) {
                if (wasNull()) {
                    return null;
                }
                throw newParseErrorAt("Expecting 'null' as null constant", 0);
            }
            return bindObject.bind(this, t10);
        }
        throw new IllegalArgumentException("instance can't be null");
    }

    @Deprecated
    public JsonReader(byte[] bArr, TContext tcontext) {
        this(bArr, tcontext, (StringCache) null, (StringCache) null);
    }

    @Deprecated
    public JsonReader(byte[] bArr, TContext tcontext, StringCache stringCache, StringCache stringCache2) {
        this(bArr, bArr.length, tcontext, new char[64], stringCache, stringCache2);
    }

    @Deprecated
    public JsonReader(byte[] bArr, TContext tcontext, char[] cArr) {
        this(bArr, bArr.length, tcontext, cArr);
        if (cArr == null) {
            throw new IllegalArgumentException("tmp buffer provided as null.");
        }
    }

    @Deprecated
    public JsonReader(byte[] bArr, int i10, TContext tcontext) {
        this(bArr, i10, tcontext, new char[64]);
    }

    @Deprecated
    public JsonReader(byte[] bArr, int i10, TContext tcontext, char[] cArr) {
        this(bArr, i10, tcontext, cArr, null, null);
    }

    @Deprecated
    public JsonReader(byte[] bArr, int i10, TContext tcontext, char[] cArr, StringCache stringCache, StringCache stringCache2) {
        this(cArr, bArr, i10, tcontext, stringCache, stringCache2, (TypeLookup) null, ErrorInfo.WITH_STACK_TRACE, DoublePrecision.DEFAULT, UnknownNumberParsing.LONG_AND_BIGDECIMAL, 512, 268435456);
        if (cArr != null) {
            if (i10 <= bArr.length) {
                if (i10 < bArr.length) {
                    bArr[i10] = 0;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("length can't be longer than buffer.length");
        }
        throw new IllegalArgumentException("tmp buffer provided as null.");
    }

    JsonReader(byte[] bArr, int i10, TContext tcontext, char[] cArr, StringCache stringCache, StringCache stringCache2, TypeLookup typeLookup, ErrorInfo errorInfo, DoublePrecision doublePrecision, UnknownNumberParsing unknownNumberParsing, int i11, int i12) {
        this(cArr, bArr, i10, tcontext, stringCache, stringCache2, typeLookup, errorInfo, doublePrecision, unknownNumberParsing, i11, i12);
        if (cArr != null) {
            if (i10 <= bArr.length) {
                if (i10 < bArr.length) {
                    bArr[i10] = 0;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("length can't be longer than buffer.length");
        }
        throw new IllegalArgumentException("tmp buffer provided as null.");
    }
}
