package com.bugsnag.android.repackaged.dslplatform.json;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class NumberConverter {
    private static final BigDecimal BD_MAX_LONG;
    private static final BigDecimal BD_MIN_LONG;
    private static final byte MINUS = 45;
    private static final byte[] MIN_INT;
    private static final byte[] MIN_LONG;
    public static final short[] SHORT_EMPTY_ARRAY = new short[0];
    public static final int[] INT_EMPTY_ARRAY = new int[0];
    public static final long[] LONG_EMPTY_ARRAY = new long[0];
    public static final float[] FLOAT_EMPTY_ARRAY = new float[0];
    public static final double[] DOUBLE_EMPTY_ARRAY = new double[0];
    public static final Short SHORT_ZERO = 0;
    public static final Integer INT_ZERO = 0;
    public static final Long LONG_ZERO = 0L;
    public static final Float FLOAT_ZERO = Float.valueOf(0.0f);
    public static final Double DOUBLE_ZERO = Double.valueOf(0.0d);
    private static final int[] DIGITS = new int[1000];
    private static final int[] DIFF = {111, 222, 444, 888, 1776};
    private static final int[] ERROR = {50, 100, 200, 400, 800};
    private static final int[] SCALE_10 = {10000, 1000, 100, 10, 1};
    private static final double[] POW_10 = {10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d, 9.999999999999999E22d, 1.0E24d, 1.0E25d, 1.0E26d, 1.0E27d, 1.0E28d, 1.0E29d, 1.0E30d, 1.0E31d, 1.0E32d, 1.0E33d, 1.0E34d, 1.0E35d, 1.0E36d, 1.0E37d, 1.0E38d, 1.0E39d, 1.0E40d, 1.0E41d, 1.0E42d, 1.0E43d, 1.0E44d, 1.0E45d, 1.0E46d, 1.0E47d, 1.0E48d, 1.0E49d, 1.0E50d, 1.0E51d, 1.0E52d, 1.0E53d, 1.0E54d, 1.0E55d, 1.0E56d, 1.0E57d, 1.0E58d, 1.0E59d, 1.0E60d, 1.0E61d, 1.0E62d, 1.0E63d, 1.0E64d, 1.0E65d};
    public static final JsonReader.ReadObject<Double> DOUBLE_READER = new JsonReader.ReadObject<Double>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Double read(JsonReader jsonReader) {
            return Double.valueOf(NumberConverter.deserializeDouble(jsonReader));
        }
    };
    public static final JsonReader.ReadObject<Double> NULLABLE_DOUBLE_READER = new JsonReader.ReadObject<Double>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Double read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return Double.valueOf(NumberConverter.deserializeDouble(jsonReader));
        }
    };
    public static final JsonWriter.WriteObject<Double> DOUBLE_WRITER = new JsonWriter.WriteObject<Double>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.3
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, Double d10) {
            NumberConverter.serializeNullable(d10, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<double[]> DOUBLE_ARRAY_READER = new JsonReader.ReadObject<double[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.4
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public double[] read(JsonReader jsonReader) throws ParsingException {
            if (jsonReader.wasNull()) {
                return null;
            }
            if (jsonReader.last() != 91) {
                throw jsonReader.newParseError("Expecting '[' for double array start");
            }
            jsonReader.getNextToken();
            return NumberConverter.deserializeDoubleArray(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<double[]> DOUBLE_ARRAY_WRITER = new JsonWriter.WriteObject<double[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.5
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, double[] dArr) {
            NumberConverter.serialize(dArr, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<Float> FLOAT_READER = new JsonReader.ReadObject<Float>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.6
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Float read(JsonReader jsonReader) {
            return Float.valueOf(NumberConverter.deserializeFloat(jsonReader));
        }
    };
    public static final JsonReader.ReadObject<Float> NULLABLE_FLOAT_READER = new JsonReader.ReadObject<Float>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.7
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Float read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return Float.valueOf(NumberConverter.deserializeFloat(jsonReader));
        }
    };
    public static final JsonWriter.WriteObject<Float> FLOAT_WRITER = new JsonWriter.WriteObject<Float>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.8
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, Float f10) {
            NumberConverter.serializeNullable(f10, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<float[]> FLOAT_ARRAY_READER = new JsonReader.ReadObject<float[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.9
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public float[] read(JsonReader jsonReader) throws ParsingException {
            if (jsonReader.wasNull()) {
                return null;
            }
            if (jsonReader.last() != 91) {
                throw jsonReader.newParseError("Expecting '[' for float array start");
            }
            jsonReader.getNextToken();
            return NumberConverter.deserializeFloatArray(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<float[]> FLOAT_ARRAY_WRITER = new JsonWriter.WriteObject<float[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.10
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, float[] fArr) {
            NumberConverter.serialize(fArr, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<Integer> INT_READER = new JsonReader.ReadObject<Integer>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.11
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Integer read(JsonReader jsonReader) {
            return Integer.valueOf(NumberConverter.deserializeInt(jsonReader));
        }
    };
    public static final JsonReader.ReadObject<Integer> NULLABLE_INT_READER = new JsonReader.ReadObject<Integer>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.12
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Integer read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return Integer.valueOf(NumberConverter.deserializeInt(jsonReader));
        }
    };
    public static final JsonWriter.WriteObject<Integer> INT_WRITER = new JsonWriter.WriteObject<Integer>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.13
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, Integer num) {
            NumberConverter.serializeNullable(num, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<int[]> INT_ARRAY_READER = new JsonReader.ReadObject<int[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.14
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public int[] read(JsonReader jsonReader) throws ParsingException {
            if (jsonReader.wasNull()) {
                return null;
            }
            if (jsonReader.last() != 91) {
                throw jsonReader.newParseError("Expecting '[' for int array start");
            }
            jsonReader.getNextToken();
            return NumberConverter.deserializeIntArray(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<int[]> INT_ARRAY_WRITER = new JsonWriter.WriteObject<int[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.15
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, int[] iArr) {
            NumberConverter.serialize(iArr, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<Short> SHORT_READER = new JsonReader.ReadObject<Short>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.16
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Short read(JsonReader jsonReader) {
            return Short.valueOf(NumberConverter.deserializeShort(jsonReader));
        }
    };
    public static final JsonReader.ReadObject<Short> NULLABLE_SHORT_READER = new JsonReader.ReadObject<Short>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.17
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Short read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return Short.valueOf(NumberConverter.deserializeShort(jsonReader));
        }
    };
    public static final JsonWriter.WriteObject<Short> SHORT_WRITER = new JsonWriter.WriteObject<Short>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.18
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, Short sh) {
            if (sh == null) {
                jsonWriter.writeNull();
            } else {
                NumberConverter.serialize(sh.intValue(), jsonWriter);
            }
        }
    };
    public static final JsonReader.ReadObject<short[]> SHORT_ARRAY_READER = new JsonReader.ReadObject<short[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.19
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public short[] read(JsonReader jsonReader) throws ParsingException {
            if (jsonReader.wasNull()) {
                return null;
            }
            if (jsonReader.last() != 91) {
                throw jsonReader.newParseError("Expecting '[' for short array start");
            }
            jsonReader.getNextToken();
            return NumberConverter.deserializeShortArray(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<short[]> SHORT_ARRAY_WRITER = new JsonWriter.WriteObject<short[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.20
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, short[] sArr) {
            NumberConverter.serialize(sArr, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<Long> LONG_READER = new JsonReader.ReadObject<Long>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.21
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Long read(JsonReader jsonReader) {
            return Long.valueOf(NumberConverter.deserializeLong(jsonReader));
        }
    };
    public static final JsonReader.ReadObject<Long> NULLABLE_LONG_READER = new JsonReader.ReadObject<Long>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.22
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Long read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return Long.valueOf(NumberConverter.deserializeLong(jsonReader));
        }
    };
    public static final JsonWriter.WriteObject<Long> LONG_WRITER = new JsonWriter.WriteObject<Long>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.23
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, Long l10) {
            NumberConverter.serializeNullable(l10, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<long[]> LONG_ARRAY_READER = new JsonReader.ReadObject<long[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.24
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public long[] read(JsonReader jsonReader) throws ParsingException {
            if (jsonReader.wasNull()) {
                return null;
            }
            if (jsonReader.last() != 91) {
                throw jsonReader.newParseError("Expecting '[' for long array start");
            }
            jsonReader.getNextToken();
            return NumberConverter.deserializeLongArray(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<long[]> LONG_ARRAY_WRITER = new JsonWriter.WriteObject<long[]>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.25
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, long[] jArr) {
            NumberConverter.serialize(jArr, jsonWriter);
        }
    };
    public static final JsonReader.ReadObject<BigDecimal> DecimalReader = new JsonReader.ReadObject<BigDecimal>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.26
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public BigDecimal read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return NumberConverter.deserializeDecimal(jsonReader);
        }
    };
    public static final JsonWriter.WriteObject<BigDecimal> DecimalWriter = new JsonWriter.WriteObject<BigDecimal>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.27
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
        public void write(JsonWriter jsonWriter, BigDecimal bigDecimal) {
            NumberConverter.serializeNullable(bigDecimal, jsonWriter);
        }
    };
    static final JsonReader.ReadObject<Number> NumberReader = new JsonReader.ReadObject<Number>() { // from class: com.bugsnag.android.repackaged.dslplatform.json.NumberConverter.28
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonReader.ReadObject
        public Number read(JsonReader jsonReader) {
            if (jsonReader.wasNull()) {
                return null;
            }
            return NumberConverter.deserializeNumber(jsonReader);
        }
    };

    private static class NumberInfo {
        final char[] buffer;
        final int length;

        NumberInfo(char[] cArr, int i10) {
            this.buffer = cArr;
            this.length = i10;
        }
    }

    static {
        int i10;
        int i11 = 0;
        while (true) {
            int[] iArr = DIGITS;
            if (i11 >= iArr.length) {
                MIN_INT = "-2147483648".getBytes();
                MIN_LONG = "-9223372036854775808".getBytes();
                BD_MAX_LONG = BigDecimal.valueOf(Long.MAX_VALUE);
                BD_MIN_LONG = BigDecimal.valueOf(Long.MIN_VALUE);
                return;
            }
            if (i11 < 10) {
                i10 = 33554432;
            } else {
                i10 = i11 < 100 ? 16777216 : 0;
            }
            iArr[i11] = i10 + (((i11 / 100) + 48) << 16) + ((((i11 / 10) % 10) + 48) << 8) + (i11 % 10) + 48;
            i11++;
        }
    }

    private static double approximateDouble(int i10, double d10, int i11) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10);
        int i12 = ((int) (jDoubleToRawLongBits >> 52)) - 1022;
        return Double.longBitsToDouble(jDoubleToRawLongBits + ((long) (((i10 * SCALE_10[i11 + 1]) + ERROR[i12]) / DIFF[i12])));
    }

    private static Number bigDecimalOrDouble(BigDecimal bigDecimal, JsonReader.UnknownNumberParsing unknownNumberParsing) {
        return unknownNumberParsing == JsonReader.UnknownNumberParsing.LONG_AND_BIGDECIMAL ? bigDecimal : Double.valueOf(bigDecimal.doubleValue());
    }

    public static BigDecimal deserializeDecimal(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 34) {
            return parseNumberGeneric(jsonReader.chars, jsonReader.parseString(), jsonReader, true);
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex = jsonReader.getCurrentIndex();
        if (currentIndex == jsonReader.length()) {
            NumberInfo longNumber = readLongNumber(jsonReader, iScanNumber);
            return parseNumberGeneric(longNumber.buffer, longNumber.length, jsonReader, false);
        }
        int i10 = currentIndex - iScanNumber;
        if (i10 > 18) {
            return parseNumberGeneric(jsonReader.prepareBuffer(iScanNumber, i10), i10, jsonReader, false);
        }
        byte[] bArr = jsonReader.buffer;
        return bArr[iScanNumber] == 45 ? parseNegativeDecimal(bArr, jsonReader, iScanNumber, currentIndex) : parsePositiveDecimal(bArr, jsonReader, iScanNumber, currentIndex);
    }

    public static ArrayList<BigDecimal> deserializeDecimalCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(DecimalReader);
    }

    public static ArrayList<BigDecimal> deserializeDecimalNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(DecimalReader);
    }

    public static double deserializeDouble(JsonReader jsonReader) {
        if (jsonReader.last() == 34) {
            return parseDoubleGeneric(jsonReader.readSimpleQuote(), (jsonReader.getCurrentIndex() - jsonReader.getCurrentIndex()) - 1, jsonReader, true);
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex = jsonReader.getCurrentIndex();
        byte[] bArr = jsonReader.buffer;
        return bArr[iScanNumber] == 45 ? -parseDouble(bArr, jsonReader, iScanNumber, currentIndex, 1) : parseDouble(bArr, jsonReader, iScanNumber, currentIndex, 0);
    }

    public static double[] deserializeDoubleArray(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 93) {
            return DOUBLE_EMPTY_ARRAY;
        }
        double[] dArrCopyOf = new double[4];
        dArrCopyOf[0] = deserializeDouble(jsonReader);
        int i10 = 1;
        while (jsonReader.getNextToken() == 44) {
            jsonReader.getNextToken();
            if (i10 == dArrCopyOf.length) {
                dArrCopyOf = Arrays.copyOf(dArrCopyOf, dArrCopyOf.length << 1);
            }
            dArrCopyOf[i10] = deserializeDouble(jsonReader);
            i10++;
        }
        jsonReader.checkArrayEnd();
        return Arrays.copyOf(dArrCopyOf, i10);
    }

    public static ArrayList<Double> deserializeDoubleCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(DOUBLE_READER);
    }

    public static ArrayList<Double> deserializeDoubleNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(DOUBLE_READER);
    }

    public static float deserializeFloat(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 34) {
            return parseFloatGeneric(jsonReader.readSimpleQuote(), (jsonReader.getCurrentIndex() - jsonReader.getCurrentIndex()) - 1, jsonReader, true);
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex = jsonReader.getCurrentIndex();
        if (currentIndex == jsonReader.length()) {
            NumberInfo longNumber = readLongNumber(jsonReader, iScanNumber);
            return parseFloatGeneric(longNumber.buffer, longNumber.length, jsonReader, false);
        }
        byte[] bArr = jsonReader.buffer;
        return bArr[iScanNumber] == 45 ? -parseFloat(bArr, jsonReader, iScanNumber, currentIndex, 1) : parseFloat(bArr, jsonReader, iScanNumber, currentIndex, 0);
    }

    public static float[] deserializeFloatArray(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 93) {
            return FLOAT_EMPTY_ARRAY;
        }
        float[] fArrCopyOf = new float[4];
        fArrCopyOf[0] = deserializeFloat(jsonReader);
        int i10 = 1;
        while (jsonReader.getNextToken() == 44) {
            jsonReader.getNextToken();
            if (i10 == fArrCopyOf.length) {
                fArrCopyOf = Arrays.copyOf(fArrCopyOf, fArrCopyOf.length << 1);
            }
            fArrCopyOf[i10] = deserializeFloat(jsonReader);
            i10++;
        }
        jsonReader.checkArrayEnd();
        return Arrays.copyOf(fArrCopyOf, i10);
    }

    public static ArrayList<Float> deserializeFloatCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(FLOAT_READER);
    }

    public static ArrayList<Float> deserializeFloatNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(FLOAT_READER);
    }

    public static int deserializeInt(JsonReader jsonReader) throws ParsingException {
        int i10;
        byte b10;
        byte b11;
        if (jsonReader.last() == 34) {
            int currentIndex = jsonReader.getCurrentIndex();
            try {
                return parseNumberGeneric(jsonReader.readSimpleQuote(), (jsonReader.getCurrentIndex() - currentIndex) - 1, jsonReader, true).intValueExact();
            } catch (ArithmeticException unused) {
                throw jsonReader.newParseErrorAt("Integer overflow detected", jsonReader.getCurrentIndex() - currentIndex);
            }
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex2 = jsonReader.getCurrentIndex();
        byte[] bArr = jsonReader.buffer;
        byte b12 = bArr[iScanNumber];
        if (b12 != 45) {
            if (b12 == 48 && currentIndex2 > (i10 = iScanNumber + 1) && (b10 = bArr[i10]) >= 48 && b10 <= 57) {
                numberException(jsonReader, iScanNumber, currentIndex2, "Leading zero is not allowed");
            }
            return parsePositiveInt(bArr, jsonReader, iScanNumber, currentIndex2, 0);
        }
        int i11 = iScanNumber + 2;
        if (currentIndex2 > i11 && bArr[iScanNumber + 1] == 48 && (b11 = bArr[i11]) >= 48 && b11 <= 57) {
            numberException(jsonReader, iScanNumber, currentIndex2, "Leading zero is not allowed");
        }
        return parseNegativeInt(bArr, jsonReader, iScanNumber, currentIndex2);
    }

    public static int[] deserializeIntArray(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 93) {
            return INT_EMPTY_ARRAY;
        }
        int[] iArrCopyOf = new int[4];
        iArrCopyOf[0] = deserializeInt(jsonReader);
        int i10 = 1;
        while (jsonReader.getNextToken() == 44) {
            jsonReader.getNextToken();
            if (i10 == iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            }
            iArrCopyOf[i10] = deserializeInt(jsonReader);
            i10++;
        }
        jsonReader.checkArrayEnd();
        return Arrays.copyOf(iArrCopyOf, i10);
    }

    public static ArrayList<Integer> deserializeIntCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(INT_READER);
    }

    public static ArrayList<Integer> deserializeIntNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(INT_READER);
    }

    public static long deserializeLong(JsonReader jsonReader) throws ParsingException {
        boolean z10;
        if (jsonReader.last() == 34) {
            int currentIndex = jsonReader.getCurrentIndex();
            try {
                return parseNumberGeneric(jsonReader.readSimpleQuote(), (jsonReader.getCurrentIndex() - currentIndex) - 1, jsonReader, true).longValueExact();
            } catch (ArithmeticException unused) {
                throw jsonReader.newParseErrorAt("Long overflow detected", jsonReader.getCurrentIndex() - currentIndex);
            }
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex2 = jsonReader.getCurrentIndex();
        byte[] bArr = jsonReader.buffer;
        byte b10 = bArr[iScanNumber];
        char c10 = 3;
        int i10 = 9;
        byte b11 = 48;
        if (b10 == 45) {
            int i11 = iScanNumber + 1;
            if (i11 == currentIndex2) {
                numberException(jsonReader, iScanNumber, currentIndex2, "Digit not found");
            }
            z10 = bArr[i11] == 48;
            int i12 = i11;
            long j10 = 0;
            while (i12 < currentIndex2) {
                int i13 = bArr[i12] - 48;
                if (i13 < 0 || i13 > i10) {
                    if (z10 && i12 > iScanNumber + 2) {
                        numberException(jsonReader, iScanNumber, currentIndex2, "Leading zero is not allowed");
                    }
                    return (i12 <= i11 || !jsonReader.allWhitespace(i12, currentIndex2)) ? parseLongGeneric(jsonReader, iScanNumber, currentIndex2) : j10;
                }
                j10 = ((j10 << c10) + (j10 << 1)) - ((long) i13);
                if (j10 > 0) {
                    numberException(jsonReader, iScanNumber, currentIndex2, "Long overflow detected");
                }
                i12++;
                c10 = 3;
                i10 = 9;
            }
            if (z10 && i12 > iScanNumber + 2) {
                numberException(jsonReader, iScanNumber, currentIndex2, "Leading zero is not allowed");
            }
            return j10;
        }
        if (iScanNumber == currentIndex2) {
            numberException(jsonReader, iScanNumber, currentIndex2, "Digit not found");
        }
        z10 = bArr[iScanNumber] == 48;
        int i14 = iScanNumber;
        long j11 = 0;
        while (i14 < currentIndex2) {
            int i15 = bArr[i14] - b11;
            if (i15 < 0 || i15 > 9) {
                if (z10 && i14 > iScanNumber + 1) {
                    numberException(jsonReader, iScanNumber, currentIndex2, "Leading zero is not allowed");
                }
                if (b10 == 43 && i14 > iScanNumber + 1 && jsonReader.allWhitespace(i14, currentIndex2)) {
                    return j11;
                }
                return (b10 == 43 || i14 <= iScanNumber || !jsonReader.allWhitespace(i14, currentIndex2)) ? parseLongGeneric(jsonReader, iScanNumber, currentIndex2) : j11;
            }
            j11 = (j11 << 3) + (j11 << 1) + ((long) i15);
            if (j11 < 0) {
                numberException(jsonReader, iScanNumber, currentIndex2, "Long overflow detected");
            }
            i14++;
            b11 = 48;
        }
        if (z10 && i14 > iScanNumber + 1) {
            numberException(jsonReader, iScanNumber, currentIndex2, "Leading zero is not allowed");
        }
        return j11;
    }

    public static long[] deserializeLongArray(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 93) {
            return LONG_EMPTY_ARRAY;
        }
        long[] jArrCopyOf = new long[4];
        jArrCopyOf[0] = deserializeLong(jsonReader);
        int i10 = 1;
        while (jsonReader.getNextToken() == 44) {
            jsonReader.getNextToken();
            if (i10 == jArrCopyOf.length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length << 1);
            }
            jArrCopyOf[i10] = deserializeLong(jsonReader);
            i10++;
        }
        jsonReader.checkArrayEnd();
        return Arrays.copyOf(jArrCopyOf, i10);
    }

    public static ArrayList<Long> deserializeLongCollection(JsonReader jsonReader) {
        return jsonReader.deserializeCollectionCustom(LONG_READER);
    }

    public static ArrayList<Long> deserializeLongNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(LONG_READER);
    }

    public static Number deserializeNumber(JsonReader jsonReader) throws ParsingException {
        JsonReader.UnknownNumberParsing unknownNumberParsing = jsonReader.unknownNumbers;
        if (unknownNumberParsing == JsonReader.UnknownNumberParsing.BIGDECIMAL) {
            return deserializeDecimal(jsonReader);
        }
        if (unknownNumberParsing == JsonReader.UnknownNumberParsing.DOUBLE) {
            return Double.valueOf(deserializeDouble(jsonReader));
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex = jsonReader.getCurrentIndex();
        if (currentIndex == jsonReader.length()) {
            NumberInfo longNumber = readLongNumber(jsonReader, iScanNumber);
            return tryLongFromBigDecimal(longNumber.buffer, longNumber.length, jsonReader);
        }
        int i10 = currentIndex - iScanNumber;
        if (i10 > 18) {
            return tryLongFromBigDecimal(jsonReader.prepareBuffer(iScanNumber, i10), i10, jsonReader);
        }
        byte[] bArr = jsonReader.buffer;
        return bArr[iScanNumber] == 45 ? parseNegativeNumber(bArr, jsonReader, iScanNumber, currentIndex) : parsePositiveNumber(bArr, jsonReader, iScanNumber, currentIndex);
    }

    public static short deserializeShort(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 34) {
            int currentIndex = jsonReader.getCurrentIndex();
            try {
                return parseNumberGeneric(jsonReader.readSimpleQuote(), (jsonReader.getCurrentIndex() - currentIndex) - 1, jsonReader, true).shortValueExact();
            } catch (ArithmeticException unused) {
                throw jsonReader.newParseErrorAt("Short overflow detected", jsonReader.getCurrentIndex() - currentIndex);
            }
        }
        int iScanNumber = jsonReader.scanNumber();
        int currentIndex2 = jsonReader.getCurrentIndex();
        byte[] bArr = jsonReader.buffer;
        int negativeInt = bArr[iScanNumber] == 45 ? parseNegativeInt(bArr, jsonReader, iScanNumber, currentIndex2) : parsePositiveInt(bArr, jsonReader, iScanNumber, currentIndex2, 0);
        if (negativeInt < -32768 || negativeInt > 32767) {
            throw jsonReader.newParseErrorAt("Short overflow detected", jsonReader.getCurrentIndex());
        }
        return (short) negativeInt;
    }

    public static short[] deserializeShortArray(JsonReader jsonReader) throws ParsingException {
        if (jsonReader.last() == 93) {
            return SHORT_EMPTY_ARRAY;
        }
        short[] sArrCopyOf = new short[4];
        sArrCopyOf[0] = (short) deserializeInt(jsonReader);
        int i10 = 1;
        while (jsonReader.getNextToken() == 44) {
            jsonReader.getNextToken();
            if (i10 == sArrCopyOf.length) {
                sArrCopyOf = Arrays.copyOf(sArrCopyOf, sArrCopyOf.length << 1);
            }
            sArrCopyOf[i10] = (short) deserializeInt(jsonReader);
            i10++;
        }
        jsonReader.checkArrayEnd();
        return Arrays.copyOf(sArrCopyOf, i10);
    }

    public static void deserializeShortCollection(JsonReader jsonReader, Collection<Short> collection) throws ParsingException {
        jsonReader.deserializeCollection(SHORT_READER, collection);
    }

    public static ArrayList<Short> deserializeShortNullableCollection(JsonReader jsonReader) {
        return jsonReader.deserializeNullableCollectionCustom(SHORT_READER);
    }

    private static double doubleExponent(JsonReader jsonReader, long j10, int i10, double d10, byte[] bArr, int i11, int i12, int i13, int i14) throws ParsingException {
        int positiveInt;
        double d11;
        double d12;
        if (jsonReader.doublePrecision == JsonReader.DoublePrecision.EXACT) {
            int i15 = (i12 - i11) - i13;
            return parseDoubleGeneric(jsonReader.prepareBuffer(i11 + i13, i15), i15, jsonReader, false);
        }
        int i16 = i14 + 1;
        byte b10 = bArr[i16];
        if (b10 == 45) {
            positiveInt = parseNegativeInt(bArr, jsonReader, i16, i12);
        } else {
            positiveInt = b10 == 43 ? parsePositiveInt(bArr, jsonReader, i16, i12, 1) : parsePositiveInt(bArr, jsonReader, i16, i12, 0);
        }
        int i17 = positiveInt - i10;
        if (d10 == 0.0d) {
            if (i17 == 0 || j10 == 0) {
                return j10;
            }
            if (i17 > 0) {
                double[] dArr = POW_10;
                if (i17 < dArr.length) {
                    return j10 * dArr[i17 - 1];
                }
            }
            if (i17 < 0) {
                int i18 = -i17;
                double[] dArr2 = POW_10;
                if (i18 < dArr2.length) {
                    return j10 / dArr2[i18 - 1];
                }
            }
            if (jsonReader.doublePrecision != JsonReader.DoublePrecision.HIGH) {
                if (i17 > 0 && i17 < 300) {
                    return j10 * Math.pow(10.0d, i17);
                }
                if (i17 > -300 && i17 < 0) {
                    return j10 / Math.pow(10.0d, i17);
                }
            }
        } else {
            if (i17 == 0) {
                return j10 + d10;
            }
            if (i17 > 0) {
                double[] dArr3 = POW_10;
                if (i17 < dArr3.length) {
                    double d13 = dArr3[i17 - 1];
                    d11 = d10 * d13;
                    d12 = j10 * d13;
                }
                return d11 + d12;
            }
            if (i17 < 0) {
                int i19 = -i17;
                double[] dArr4 = POW_10;
                if (i19 < dArr4.length) {
                    double d14 = dArr4[i19 - 1];
                    d11 = d10 / d14;
                    d12 = j10 / d14;
                    return d11 + d12;
                }
            }
            if (jsonReader.doublePrecision != JsonReader.DoublePrecision.HIGH) {
                if (i17 > 0 && i17 < 300) {
                    return j10 * Math.pow(10.0d, i17);
                }
                if (i17 > -300 && i17 < 0) {
                    return j10 / Math.pow(10.0d, i17);
                }
            }
        }
        int i20 = (i12 - i11) - i13;
        return parseDoubleGeneric(jsonReader.prepareBuffer(i11 + i13, i20), i20, jsonReader, false);
    }

    private static float floatExponent(JsonReader jsonReader, long j10, int i10, byte[] bArr, int i11, int i12) throws ParsingException {
        int positiveInt;
        byte b10 = bArr[i12];
        if (b10 == 45) {
            positiveInt = parseNegativeInt(bArr, jsonReader, i12, i11);
        } else {
            positiveInt = b10 == 43 ? parsePositiveInt(bArr, jsonReader, i12, i11, 1) : parsePositiveInt(bArr, jsonReader, i12, i11, 0);
        }
        int i13 = positiveInt - i10;
        if (i13 == 0 || j10 == 0) {
            return j10;
        }
        if (i13 > 0) {
            double[] dArr = POW_10;
            if (i13 < dArr.length) {
                return (float) (j10 * dArr[i13 - 1]);
            }
        }
        if (i13 < 0) {
            int i14 = -i13;
            double[] dArr2 = POW_10;
            if (i14 < dArr2.length) {
                return (float) (j10 / dArr2[i14 - 1]);
            }
        }
        return i13 > 0 ? Float.POSITIVE_INFINITY : 0.0f;
    }

    static void numberException(JsonReader jsonReader, int i10, int i11, String str) throws ParsingException {
        int i12 = i11 - i10;
        if (i12 <= jsonReader.maxNumberDigits) {
            throw jsonReader.newParseErrorWith("Error parsing number", i12, "", str, null, ". Error parsing number");
        }
        throw jsonReader.newParseErrorWith("Too many digits detected in number", i12, "", "Too many digits detected in number", Integer.valueOf(i11), "");
    }

    private static double parseDouble(byte[] bArr, JsonReader jsonReader, int i10, int i11, int i12) throws ParsingException {
        byte b10;
        byte b11;
        int i13;
        int i14;
        byte b12;
        int i15;
        int i16;
        byte b13;
        int i17 = (i11 - i10) - i12;
        if (i17 > jsonReader.doubleLengthLimit) {
            if (i11 != jsonReader.length()) {
                return parseDoubleGeneric(jsonReader.prepareBuffer(i10 + i12, i17), i17, jsonReader, false);
            }
            NumberInfo longNumber = readLongNumber(jsonReader, i10 + i12);
            return parseDoubleGeneric(longNumber.buffer, longNumber.length, jsonReader, false);
        }
        int i18 = i10 + i12;
        boolean z10 = bArr[i18] == 48;
        int i19 = i18;
        byte b14 = 32;
        long j10 = 0;
        while (true) {
            b10 = 69;
            b11 = 101;
            if (i19 >= i11 || (b14 = bArr[i19]) == 46 || b14 == 101 || b14 == 69) {
                break;
            }
            int i20 = b14 - 48;
            if (i20 < 0 || i20 > 9) {
                if (z10 && i19 > i18 + 1) {
                    numberException(jsonReader, i10, i11, "Leading zero is not allowed");
                }
                if (i19 > i18 && jsonReader.allWhitespace(i19, i11)) {
                    return j10;
                }
                numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b14));
            }
            j10 = (j10 << 3) + (j10 << 1) + ((long) i20);
            i19++;
        }
        if (i19 == i18) {
            numberException(jsonReader, i10, i11, "Digit not found");
        } else if (z10 && b14 != 46 && i19 > i18 + 1) {
            numberException(jsonReader, i10, i11, "Leading zero is not allowed");
        } else {
            if (i19 == i11) {
                return j10;
            }
            if (b14 == 46) {
                int i21 = i19 + 1;
                if (i21 == i11) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                double d10 = 1.0E15d;
                if (j10 == 0) {
                    i13 = i19 + 16;
                    b14 = bArr[i21];
                    if (b14 == 48 && i11 > i13) {
                        return parseDoubleGeneric(jsonReader.prepareBuffer(i18, i17), i17, jsonReader, false);
                    }
                    if (b14 < 56) {
                        i14 = -1;
                        b12 = b14;
                        d10 = 1.0E14d;
                        i15 = i13;
                        i16 = 1;
                    } else {
                        b12 = b14;
                        i14 = 0;
                        i15 = i13;
                        i16 = 0;
                    }
                } else {
                    i13 = i18 + 16;
                    if (bArr[i18] < 56) {
                        i14 = (i21 - i13) + 14;
                        b12 = b14;
                        d10 = 1.0E14d;
                        i15 = i13;
                        i16 = 1;
                    } else {
                        i14 = (i21 - i13) + 15;
                        b12 = b14;
                        i15 = i13;
                        i16 = 0;
                    }
                }
                if (i15 >= i11) {
                    i15 = i11;
                }
                byte b15 = b12;
                int i22 = i21;
                while (true) {
                    if (i22 >= i15) {
                        b13 = b15;
                        break;
                    }
                    b13 = bArr[i22];
                    if (b13 == b11 || b13 == b10) {
                        break;
                    }
                    int i23 = b13 - 48;
                    if (i23 < 0 || i23 > 9) {
                        if (jsonReader.allWhitespace(i22, i11)) {
                            return j10 / POW_10[(i22 - i21) - 1];
                        }
                        numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) bArr[i22]));
                    }
                    j10 = (j10 << 3) + (j10 << 1) + ((long) i23);
                    i22++;
                    b15 = b13;
                    b11 = 101;
                    b10 = 69;
                }
                if (i22 == i11) {
                    return j10 / POW_10[(i22 - i21) - 1];
                }
                if (b13 == 101 || b13 == 69) {
                    return doubleExponent(jsonReader, j10, i22 - i21, 0.0d, bArr, i10, i11, i12, i22);
                }
                if (jsonReader.doublePrecision == JsonReader.DoublePrecision.HIGH) {
                    return parseDoubleGeneric(jsonReader.prepareBuffer(i18, i17), i17, jsonReader, false);
                }
                int i24 = 0;
                int i25 = i18 + 18;
                if (i25 >= i11) {
                    i25 = i11;
                }
                int i26 = i22;
                while (i26 < i25) {
                    b13 = bArr[i26];
                    if (b13 == 101 || b13 == 69) {
                        break;
                    }
                    int i27 = b13 - 48;
                    if (i27 < 0 || i27 > 9) {
                        if (jsonReader.allWhitespace(i26, i11)) {
                            return approximateDouble(i24, j10 / d10, (i26 - i22) - i16);
                        }
                        numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) bArr[i26]));
                    }
                    i24 = (i24 << 3) + (i24 << 1) + i27;
                    i26++;
                }
                double dApproximateDouble = approximateDouble(i24, j10 / d10, (i26 - i22) - i16);
                int i28 = i26;
                while (i28 < i11 && b13 >= 48 && b13 <= 57) {
                    b13 = bArr[i28];
                    i28++;
                }
                if (b13 == 101 || b13 == 69) {
                    return doubleExponent(jsonReader, 0L, i14, dApproximateDouble, bArr, i10, i11, i12, i28);
                }
                if (i14 > 0) {
                    return dApproximateDouble * POW_10[i14 - 1];
                }
                return i14 < 0 ? dApproximateDouble / POW_10[(-i14) - 1] : dApproximateDouble;
            }
            if (b14 == 101 || b14 == 69) {
                return doubleExponent(jsonReader, j10, 0, 0.0d, bArr, i10, i11, i12, i19);
            }
        }
        return j10;
    }

    private static double parseDoubleGeneric(char[] cArr, int i10, JsonReader jsonReader, boolean z10) throws ParsingException {
        int i11;
        char c10;
        int i12 = i10;
        while (i12 > 0 && Character.isWhitespace(cArr[i12 - 1])) {
            i12--;
        }
        if (i12 > jsonReader.maxNumberDigits) {
            throw jsonReader.newParseErrorWith("Too many digits detected in number", i10, "", "Too many digits detected in number", Integer.valueOf(i12), "");
        }
        int i13 = cArr[0] == '-' ? 1 : 0;
        if (cArr[i13] == '0' && i12 > (i11 = i13 + 1) && (c10 = cArr[i11]) >= '0' && c10 <= '9') {
            throw jsonReader.newParseErrorAt("Leading zero is not allowed. Error parsing number", i10 + (z10 ? 2 : 0));
        }
        try {
            return Double.parseDouble(new String(cArr, 0, i12));
        } catch (NumberFormatException e10) {
            throw jsonReader.newParseErrorAt("Error parsing number", i10 + (z10 ? 2 : 0), e10);
        }
    }

    private static float parseFloat(byte[] bArr, JsonReader jsonReader, int i10, int i11, int i12) throws ParsingException {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        int i17;
        int i18 = i10 + i12;
        boolean z11 = bArr[i18] == 48;
        int i19 = i18;
        byte b10 = 32;
        long j10 = 0;
        while (true) {
            i13 = 9;
            if (i19 >= i11 || (b10 = bArr[i19]) == 46 || b10 == 101 || b10 == 69) {
                break;
            }
            int i20 = b10 - 48;
            if (i20 < 0 || i20 > 9) {
                if (z11 && i19 > i18 + 1) {
                    numberException(jsonReader, i10, i11, "Leading zero is not allowed");
                }
                if (i19 > i18 && jsonReader.allWhitespace(i19, i11)) {
                    return j10;
                }
                numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b10));
            }
            j10 = (j10 << 3) + (j10 << 1) + ((long) i20);
            i19++;
        }
        if (i19 == i18) {
            numberException(jsonReader, i10, i11, "Digit not found");
        } else if (z11 && b10 != 46 && i19 > i18 + 1) {
            numberException(jsonReader, i10, i11, "Leading zero is not allowed");
        } else {
            if (i19 > i18 + 18) {
                int i21 = (i11 - i10) - i12;
                return parseFloatGeneric(jsonReader.prepareBuffer(i18, i21), i21, jsonReader, false);
            }
            if (i19 == i11) {
                return j10;
            }
            if (b10 == 46) {
                int i22 = i19 + 1;
                if (i22 == i11) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                if (j10 == 0) {
                    i15 = i19 + 2;
                    while (i22 < i11 && bArr[i22] == 48) {
                        i22++;
                    }
                    i14 = i22 + 17;
                    i16 = 0;
                } else {
                    i14 = i18 + 17;
                    i15 = i22;
                    i16 = 1;
                }
                if (i14 >= i11) {
                    i14 = i11;
                }
                while (true) {
                    if (i22 >= i14) {
                        z10 = false;
                        break;
                    }
                    b10 = bArr[i22];
                    if (b10 == 101 || b10 == 69) {
                        i22++;
                        z10 = true;
                        break;
                    }
                    int i23 = b10 - 48;
                    if (i23 < 0 || i23 > i13) {
                        if (jsonReader.allWhitespace(i22, i11)) {
                            return (float) (j10 / POW_10[(i22 - i15) - i16]);
                        }
                        numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b10));
                    }
                    j10 = (j10 << 3) + (j10 << 1) + ((long) i23);
                    i22++;
                    i13 = 9;
                }
                if (i22 != i14 || z10) {
                    i17 = i22 - i16;
                } else {
                    i17 = (i22 + 1) - i16;
                    while (i22 < i11 && b10 >= 48 && b10 <= 57) {
                        b10 = bArr[i22];
                        i22++;
                    }
                }
                int i24 = i22;
                int currentIndex = i11;
                byte[] bArr2 = bArr;
                while (i24 == currentIndex && jsonReader.length() == currentIndex) {
                    int iScanNumber = jsonReader.scanNumber();
                    currentIndex = jsonReader.getCurrentIndex();
                    bArr2 = jsonReader.buffer;
                    i24 = iScanNumber;
                    while (i24 < currentIndex && b10 >= 48 && b10 <= 57) {
                        b10 = bArr2[i24];
                        i24++;
                    }
                }
                if (b10 == 101 || b10 == 69) {
                    return floatExponent(jsonReader, j10, i17 - i15, bArr2, currentIndex, i24);
                }
                int i25 = i17 - i15;
                if (i25 > 0) {
                    return (float) (j10 / POW_10[i25 - 1]);
                }
                return i25 < 0 ? (float) (j10 * POW_10[(-i25) - 1]) : j10;
            }
            if (b10 == 101 || b10 == 69) {
                return floatExponent(jsonReader, j10, 0, bArr, i11, i19 + 1);
            }
        }
        return j10;
    }

    private static float parseFloatGeneric(char[] cArr, int i10, JsonReader jsonReader, boolean z10) throws ParsingException {
        int i11;
        char c10;
        int i12 = i10;
        while (i12 > 0 && Character.isWhitespace(cArr[i12 - 1])) {
            i12--;
        }
        if (i12 > jsonReader.maxNumberDigits) {
            throw jsonReader.newParseErrorWith("Too many digits detected in number", i10, "", "Too many digits detected in number", Integer.valueOf(i12), "");
        }
        int i13 = cArr[0] == '-' ? 1 : 0;
        if (cArr[i13] == '0' && i12 > (i11 = i13 + 1) && (c10 = cArr[i11]) >= '0' && c10 <= '9') {
            throw jsonReader.newParseErrorAt("Leading zero is not allowed. Error parsing number", i10 + (z10 ? 2 : 0));
        }
        try {
            return Float.parseFloat(new String(cArr, 0, i12));
        } catch (NumberFormatException e10) {
            throw jsonReader.newParseErrorAt("Error parsing number", i10 + (z10 ? 2 : 0), e10);
        }
    }

    private static long parseLongGeneric(JsonReader jsonReader, int i10, int i11) throws ParsingException {
        int i12 = i11 - i10;
        char[] cArrPrepareBuffer = jsonReader.prepareBuffer(i10, i12);
        if (i12 > 0 && cArrPrepareBuffer[i12 - 1] == '.') {
            numberException(jsonReader, i10, i11, "Number ends with a dot");
        }
        BigDecimal numberGeneric = parseNumberGeneric(cArrPrepareBuffer, i12, jsonReader, false);
        if (numberGeneric.scale() > 0) {
            numberException(jsonReader, i10, i11, "Expecting long, but found decimal value ", numberGeneric);
        }
        return numberGeneric.longValue();
    }

    private static BigDecimal parseNegativeDecimal(byte[] bArr, JsonReader jsonReader, int i10, int i11) throws ParsingException {
        int i12;
        int positiveInt;
        int positiveInt2;
        int i13 = i10 + 1;
        boolean z10 = bArr[i13] == 48;
        long j10 = 0;
        byte b10 = 32;
        int i14 = i13;
        while (true) {
            i12 = 9;
            if (i14 >= i11 || (b10 = bArr[i14]) == 46 || b10 == 101 || b10 == 69) {
                break;
            }
            int i15 = b10 - 48;
            if (i15 < 0 || i15 > 9) {
                if (z10 && i14 > i10 + 2) {
                    numberException(jsonReader, i10, i11, "Leading zero is not allowed");
                }
                if (i14 > i13 && jsonReader.allWhitespace(i14, i11)) {
                    return BigDecimal.valueOf(j10);
                }
                numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b10));
            }
            j10 = ((j10 << 3) + (j10 << 1)) - ((long) i15);
            i14++;
        }
        if (i14 == i13) {
            numberException(jsonReader, i10, i11, "Digit not found");
        } else if (z10 && b10 != 46 && i14 > i10 + 2) {
            numberException(jsonReader, i10, i11, "Leading zero is not allowed");
        } else {
            if (i14 == i11) {
                return BigDecimal.valueOf(j10);
            }
            if (b10 == 46) {
                int i16 = i14 + 1;
                if (i16 == i11) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                int i17 = i16;
                while (i17 < i11) {
                    b10 = bArr[i17];
                    if (b10 == 101 || b10 == 69) {
                        break;
                    }
                    int i18 = b10 - 48;
                    if (i18 < 0 || i18 > i12) {
                        if (jsonReader.allWhitespace(i17, i11)) {
                            return BigDecimal.valueOf(j10, i17 - i16);
                        }
                        numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b10));
                    }
                    j10 = ((j10 << 3) + (j10 << 1)) - ((long) i18);
                    i17++;
                    i12 = 9;
                }
                if (i17 == i11) {
                    return BigDecimal.valueOf(j10, i11 - i16);
                }
                if (b10 != 101 && b10 != 69) {
                    return BigDecimal.valueOf(j10, i11 - i16);
                }
                int i19 = i17 + 1;
                byte b11 = bArr[i19];
                if (b11 == 45) {
                    positiveInt2 = parseNegativeInt(bArr, jsonReader, i19, i11);
                } else {
                    positiveInt2 = b11 == 43 ? parsePositiveInt(bArr, jsonReader, i19, i11, 1) : parsePositiveInt(bArr, jsonReader, i19, i11, 0);
                }
                return BigDecimal.valueOf(j10, (i17 - i16) - positiveInt2);
            }
            if (b10 == 101 || b10 == 69) {
                int i20 = i14 + 1;
                byte b12 = bArr[i20];
                if (b12 == 45) {
                    positiveInt = parseNegativeInt(bArr, jsonReader, i20, i11);
                } else {
                    positiveInt = b12 == 43 ? parsePositiveInt(bArr, jsonReader, i20, i11, 1) : parsePositiveInt(bArr, jsonReader, i20, i11, 0);
                }
                return BigDecimal.valueOf(j10, -positiveInt);
            }
        }
        return BigDecimal.valueOf(j10);
    }

    private static int parseNegativeInt(byte[] bArr, JsonReader jsonReader, int i10, int i11) throws ParsingException {
        int i12 = i10 + 1;
        if (i12 == i11) {
            numberException(jsonReader, i10, i11, "Digit not found");
        }
        int i13 = 0;
        for (int i14 = i12; i14 < i11; i14++) {
            int i15 = bArr[i14] - 48;
            if (i15 < 0 || i15 > 9) {
                if (i14 > i12 && jsonReader.allWhitespace(i14, i11)) {
                    return i13;
                }
                if (i14 == i11 - 1 && bArr[i14] == 46) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                int i16 = i11 - i10;
                BigDecimal numberGeneric = parseNumberGeneric(jsonReader.prepareBuffer(i10, i16), i16, jsonReader, false);
                if (numberGeneric.scale() > 0) {
                    numberException(jsonReader, i10, i11, "Expecting int but found decimal value", numberGeneric);
                }
                return numberGeneric.intValue();
            }
            i13 = ((i13 << 3) + (i13 << 1)) - i15;
            if (i13 > 0) {
                numberException(jsonReader, i10, i11, "Integer overflow detected");
            }
        }
        return i13;
    }

    private static Number parseNegativeNumber(byte[] bArr, JsonReader jsonReader, int i10, int i11) throws ParsingException {
        int positiveInt;
        int positiveInt2;
        int i12 = i10 + 1;
        boolean z10 = bArr[i12] == 48;
        long j10 = 0;
        byte b10 = 32;
        int i13 = i12;
        while (i13 < i11 && (b10 = bArr[i13]) != 46 && b10 != 101 && b10 != 69) {
            int i14 = b10 - 48;
            if (i14 < 0 || i14 > 9) {
                if (z10 && i13 > i10 + 2) {
                    numberException(jsonReader, i10, i11, "Leading zero is not allowed");
                }
                if (i13 > i12 && jsonReader.allWhitespace(i13, i11)) {
                    return Long.valueOf(j10);
                }
                int i15 = i11 - i10;
                return tryLongFromBigDecimal(jsonReader.prepareBuffer(i10, i15), i15, jsonReader);
            }
            j10 = ((j10 << 3) + (j10 << 1)) - ((long) i14);
            i13++;
        }
        if (i13 == i12) {
            numberException(jsonReader, i10, i11, "Digit not found");
        } else if (z10 && b10 != 46 && i13 > i10 + 2) {
            numberException(jsonReader, i10, i11, "Leading zero is not allowed");
        } else {
            if (i13 == i11) {
                return Long.valueOf(j10);
            }
            if (b10 == 46) {
                int i16 = i13 + 1;
                if (i16 == i11) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                int i17 = i16;
                while (i17 < i11) {
                    b10 = bArr[i17];
                    if (b10 == 101 || b10 == 69) {
                        break;
                    }
                    int i18 = b10 - 48;
                    if (i18 < 0 || i18 > 9) {
                        if (jsonReader.allWhitespace(i17, i11)) {
                            return BigDecimal.valueOf(j10, i17 - i16);
                        }
                        int i19 = i11 - i10;
                        return tryLongFromBigDecimal(jsonReader.prepareBuffer(i10, i19), i19, jsonReader);
                    }
                    j10 = ((j10 << 3) + (j10 << 1)) - ((long) i18);
                    i17++;
                }
                if (i17 == i11) {
                    return bigDecimalOrDouble(BigDecimal.valueOf(j10, i11 - i16), jsonReader.unknownNumbers);
                }
                if (b10 != 101 && b10 != 69) {
                    return bigDecimalOrDouble(BigDecimal.valueOf(j10, i11 - i16), jsonReader.unknownNumbers);
                }
                int i20 = i17 + 1;
                byte b11 = bArr[i20];
                if (b11 == 45) {
                    positiveInt2 = parseNegativeInt(bArr, jsonReader, i20, i11);
                } else {
                    positiveInt2 = b11 == 43 ? parsePositiveInt(bArr, jsonReader, i20, i11, 1) : parsePositiveInt(bArr, jsonReader, i20, i11, 0);
                }
                return bigDecimalOrDouble(BigDecimal.valueOf(j10, (i17 - i16) - positiveInt2), jsonReader.unknownNumbers);
            }
            if (b10 == 101 || b10 == 69) {
                int i21 = i13 + 1;
                byte b12 = bArr[i21];
                if (b12 == 45) {
                    positiveInt = parseNegativeInt(bArr, jsonReader, i21, i11);
                } else {
                    positiveInt = b12 == 43 ? parsePositiveInt(bArr, jsonReader, i21, i11, 1) : parsePositiveInt(bArr, jsonReader, i21, i11, 0);
                }
                return bigDecimalOrDouble(BigDecimal.valueOf(j10, -positiveInt), jsonReader.unknownNumbers);
            }
        }
        return bigDecimalOrDouble(BigDecimal.valueOf(j10), jsonReader.unknownNumbers);
    }

    private static BigDecimal parseNumberGeneric(char[] cArr, int i10, JsonReader jsonReader, boolean z10) throws ParsingException {
        int i11;
        char c10;
        int i12 = i10;
        while (i12 > 0 && Character.isWhitespace(cArr[i12 - 1])) {
            i12--;
        }
        if (i12 > jsonReader.maxNumberDigits) {
            throw jsonReader.newParseErrorWith("Too many digits detected in number", i10, "", "Too many digits detected in number", Integer.valueOf(i12), "");
        }
        int i13 = cArr[0] == '-' ? 1 : 0;
        if (cArr[i13] == '0' && i12 > (i11 = i13 + 1) && (c10 = cArr[i11]) >= '0' && c10 <= '9') {
            throw jsonReader.newParseErrorAt("Leading zero is not allowed. Error parsing number", i10 + (z10 ? 2 : 0));
        }
        try {
            return new BigDecimal(cArr, 0, i12);
        } catch (NumberFormatException e10) {
            throw jsonReader.newParseErrorAt("Error parsing number", i10 + (z10 ? 2 : 0), e10);
        }
    }

    private static BigDecimal parsePositiveDecimal(byte[] bArr, JsonReader jsonReader, int i10, int i11) throws ParsingException {
        int i12;
        int positiveInt;
        int positiveInt2;
        boolean z10 = bArr[i10] == 48;
        long j10 = 0;
        byte b10 = 32;
        int i13 = i10;
        while (true) {
            i12 = 9;
            if (i13 >= i11 || (b10 = bArr[i13]) == 46 || b10 == 101 || b10 == 69) {
                break;
            }
            int i14 = b10 - 48;
            if (i14 < 0 || i14 > 9) {
                if (z10 && i13 > i10 + 1) {
                    numberException(jsonReader, i10, i11, "Leading zero is not allowed");
                }
                if (i13 > i10 && jsonReader.allWhitespace(i13, i11)) {
                    return BigDecimal.valueOf(j10);
                }
                numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b10));
            }
            j10 = (j10 << 3) + (j10 << 1) + ((long) i14);
            i13++;
        }
        if (i13 == i10) {
            numberException(jsonReader, i10, i11, "Digit not found");
        } else if (z10 && b10 != 46 && i13 > i10 + 1) {
            numberException(jsonReader, i10, i11, "Leading zero is not allowed");
        } else {
            if (i13 == i11) {
                return BigDecimal.valueOf(j10);
            }
            if (b10 == 46) {
                int i15 = i13 + 1;
                if (i15 == i11) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                int i16 = i15;
                while (i16 < i11) {
                    b10 = bArr[i16];
                    if (b10 == 101 || b10 == 69) {
                        break;
                    }
                    int i17 = b10 - 48;
                    if (i17 < 0 || i17 > i12) {
                        if (jsonReader.allWhitespace(i16, i11)) {
                            return BigDecimal.valueOf(j10, i16 - i15);
                        }
                        numberException(jsonReader, i10, i11, "Unknown digit", Character.valueOf((char) b10));
                    }
                    j10 = (j10 << 3) + (j10 << 1) + ((long) i17);
                    i16++;
                    i12 = 9;
                }
                if (i16 == i11) {
                    return BigDecimal.valueOf(j10, i11 - i15);
                }
                if (b10 != 101 && b10 != 69) {
                    return BigDecimal.valueOf(j10, i11 - i15);
                }
                int i18 = i16 + 1;
                byte b11 = bArr[i18];
                if (b11 == 45) {
                    positiveInt2 = parseNegativeInt(bArr, jsonReader, i18, i11);
                } else {
                    positiveInt2 = b11 == 43 ? parsePositiveInt(bArr, jsonReader, i18, i11, 1) : parsePositiveInt(bArr, jsonReader, i18, i11, 0);
                }
                return BigDecimal.valueOf(j10, (i16 - i15) - positiveInt2);
            }
            if (b10 == 101 || b10 == 69) {
                int i19 = i13 + 1;
                byte b12 = bArr[i19];
                if (b12 == 45) {
                    positiveInt = parseNegativeInt(bArr, jsonReader, i19, i11);
                } else {
                    positiveInt = b12 == 43 ? parsePositiveInt(bArr, jsonReader, i19, i11, 1) : parsePositiveInt(bArr, jsonReader, i19, i11, 0);
                }
                return BigDecimal.valueOf(j10, -positiveInt);
            }
        }
        return BigDecimal.valueOf(j10);
    }

    private static int parsePositiveInt(byte[] bArr, JsonReader jsonReader, int i10, int i11, int i12) throws ParsingException {
        int i13 = i12 + i10;
        if (i13 == i11) {
            numberException(jsonReader, i10, i11, "Digit not found");
        }
        int i14 = 0;
        for (int i15 = i13; i15 < i11; i15++) {
            int i16 = bArr[i15] - 48;
            if (i16 < 0 || i16 > 9) {
                if (i15 > i13 && jsonReader.allWhitespace(i15, i11)) {
                    return i14;
                }
                if (i15 == i11 - 1 && bArr[i15] == 46) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                int i17 = i11 - i10;
                BigDecimal numberGeneric = parseNumberGeneric(jsonReader.prepareBuffer(i10, i17), i17, jsonReader, false);
                if (numberGeneric.scale() > 0) {
                    numberException(jsonReader, i10, i11, "Expecting int but found decimal value", numberGeneric);
                }
                return numberGeneric.intValue();
            }
            i14 = (i14 << 3) + (i14 << 1) + i16;
            if (i14 < 0) {
                numberException(jsonReader, i10, i11, "Integer overflow detected");
            }
        }
        return i14;
    }

    private static Number parsePositiveNumber(byte[] bArr, JsonReader jsonReader, int i10, int i11) throws ParsingException {
        int positiveInt;
        int positiveInt2;
        boolean z10 = bArr[i10] == 48;
        long j10 = 0;
        byte b10 = 32;
        int i12 = i10;
        while (i12 < i11 && (b10 = bArr[i12]) != 46 && b10 != 101 && b10 != 69) {
            int i13 = b10 - 48;
            if (i13 < 0 || i13 > 9) {
                if (z10 && i12 > i10 + 1) {
                    numberException(jsonReader, i10, i11, "Leading zero is not allowed");
                }
                if (i12 > i10 && jsonReader.allWhitespace(i12, i11)) {
                    return Long.valueOf(j10);
                }
                int i14 = i11 - i10;
                return tryLongFromBigDecimal(jsonReader.prepareBuffer(i10, i14), i14, jsonReader);
            }
            j10 = ((long) i13) + (j10 << 3) + (j10 << 1);
            i12++;
        }
        if (i12 == i10) {
            numberException(jsonReader, i10, i11, "Digit not found");
        } else if (z10 && b10 != 46 && i12 > i10 + 1) {
            numberException(jsonReader, i10, i11, "Leading zero is not allowed");
        } else {
            if (i12 == i11) {
                return Long.valueOf(j10);
            }
            if (b10 == 46) {
                int i15 = i12 + 1;
                if (i15 == i11) {
                    numberException(jsonReader, i10, i11, "Number ends with a dot");
                }
                int i16 = i15;
                while (i16 < i11) {
                    b10 = bArr[i16];
                    if (b10 == 101 || b10 == 69) {
                        break;
                    }
                    int i17 = b10 - 48;
                    if (i17 < 0 || i17 > 9) {
                        if (jsonReader.allWhitespace(i16, i11)) {
                            return BigDecimal.valueOf(j10, i16 - i15);
                        }
                        int i18 = i11 - i10;
                        return tryLongFromBigDecimal(jsonReader.prepareBuffer(i10, i18), i18, jsonReader);
                    }
                    j10 = (j10 << 3) + (j10 << 1) + ((long) i17);
                    i16++;
                }
                if (i16 == i11) {
                    return bigDecimalOrDouble(BigDecimal.valueOf(j10, i11 - i15), jsonReader.unknownNumbers);
                }
                if (b10 != 101 && b10 != 69) {
                    return BigDecimal.valueOf(j10, i11 - i15);
                }
                int i19 = i16 + 1;
                byte b11 = bArr[i19];
                if (b11 == 45) {
                    positiveInt2 = parseNegativeInt(bArr, jsonReader, i19, i11);
                } else {
                    positiveInt2 = b11 == 43 ? parsePositiveInt(bArr, jsonReader, i19, i11, 1) : parsePositiveInt(bArr, jsonReader, i19, i11, 0);
                }
                return bigDecimalOrDouble(BigDecimal.valueOf(j10, (i16 - i15) - positiveInt2), jsonReader.unknownNumbers);
            }
            if (b10 == 101 || b10 == 69) {
                int i20 = i12 + 1;
                byte b12 = bArr[i20];
                if (b12 == 45) {
                    positiveInt = parseNegativeInt(bArr, jsonReader, i20, i11);
                } else {
                    positiveInt = b12 == 43 ? parsePositiveInt(bArr, jsonReader, i20, i11, 1) : parsePositiveInt(bArr, jsonReader, i20, i11, 0);
                }
                return bigDecimalOrDouble(BigDecimal.valueOf(j10, -positiveInt), jsonReader.unknownNumbers);
            }
        }
        return bigDecimalOrDouble(BigDecimal.valueOf(j10), jsonReader.unknownNumbers);
    }

    static int read2(char[] cArr, int i10) {
        int i11 = cArr[i10] - '0';
        return (((i11 << 3) + (i11 << 1)) + cArr[i10 + 1]) - 48;
    }

    static int read4(char[] cArr, int i10) {
        int i11 = cArr[i10 + 1] - '0';
        int i12 = cArr[i10 + 2] - '0';
        return ((((((((cArr[i10] - '0') * 1000) + (i11 << 6)) + (i11 << 5)) + (i11 << 2)) + (i12 << 3)) + (i12 << 1)) + cArr[i10 + 3]) - 48;
    }

    private static NumberInfo readLongNumber(JsonReader jsonReader, int i10) throws ParsingException {
        int length = jsonReader.length() - i10;
        char[] cArrPrepareBuffer = jsonReader.prepareBuffer(i10, length);
        while (jsonReader.length() == jsonReader.getCurrentIndex() && !jsonReader.isEndOfStream()) {
            jsonReader.scanNumber();
            int currentIndex = jsonReader.getCurrentIndex();
            int i11 = length + currentIndex;
            int i12 = jsonReader.maxNumberDigits;
            if (i11 > i12) {
                throw jsonReader.newParseErrorFormat("Too many digits detected in number", i11, "Number of digits larger than %d. Unable to read number", Integer.valueOf(i12));
            }
            char[] cArr = new char[i11];
            System.arraycopy(cArrPrepareBuffer, 0, cArr, 0, length);
            System.arraycopy(jsonReader.prepareBuffer(0, currentIndex), 0, cArr, length, currentIndex);
            length = i11;
            cArrPrepareBuffer = cArr;
        }
        return new NumberInfo(cArrPrepareBuffer, length);
    }

    public static void serialize(double d10, JsonWriter jsonWriter) {
        jsonWriter.writeDouble(d10);
    }

    public static void serializeNullable(Double d10, JsonWriter jsonWriter) {
        if (d10 == null) {
            jsonWriter.writeNull();
        } else {
            serialize(d10.doubleValue(), jsonWriter);
        }
    }

    private static Number tryLongFromBigDecimal(char[] cArr, int i10, JsonReader jsonReader) throws ParsingException {
        BigDecimal numberGeneric = parseNumberGeneric(cArr, i10, jsonReader, false);
        if (numberGeneric.scale() == 0 && numberGeneric.precision() <= 19) {
            if (numberGeneric.signum() == 1) {
                if (numberGeneric.compareTo(BD_MAX_LONG) <= 0) {
                    return Long.valueOf(numberGeneric.longValue());
                }
            } else if (numberGeneric.compareTo(BD_MIN_LONG) >= 0) {
                return Long.valueOf(numberGeneric.longValue());
            }
        }
        return bigDecimalOrDouble(numberGeneric, jsonReader.unknownNumbers);
    }

    static void write2(int i10, byte[] bArr, int i11) {
        int i12 = DIGITS[i10];
        bArr[i11] = (byte) (i12 >> 8);
        bArr[i11 + 1] = (byte) i12;
    }

    static void write3(int i10, byte[] bArr, int i11) {
        int i12 = DIGITS[i10];
        bArr[i11] = (byte) (i12 >> 16);
        bArr[i11 + 1] = (byte) (i12 >> 8);
        bArr[i11 + 2] = (byte) i12;
    }

    static void write4(int i10, byte[] bArr, int i11) {
        if (i10 > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i10);
        }
        int i12 = i10 / 1000;
        int i13 = DIGITS[i10 - (i12 * 1000)];
        bArr[i11] = (byte) (i12 + 48);
        bArr[i11 + 1] = (byte) (i13 >> 16);
        bArr[i11 + 2] = (byte) (i13 >> 8);
        bArr[i11 + 3] = (byte) i13;
    }

    private static void writeBuf(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 >> 16);
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) i10;
    }

    private static int writeFirstBuf(byte[] bArr, int i10, int i11) {
        int i12 = i10 >> 24;
        if (i12 == 0) {
            int i13 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 16);
            i11 += 2;
            bArr[i13] = (byte) (i10 >> 8);
        } else if (i12 == 1) {
            bArr[i11] = (byte) (i10 >> 8);
            i11++;
        }
        bArr[i11] = (byte) i10;
        return 3 - i12;
    }

    public static void deserializeDecimalCollection(JsonReader jsonReader, Collection<BigDecimal> collection) throws ParsingException {
        jsonReader.deserializeCollection(DecimalReader, collection);
    }

    public static void deserializeDecimalNullableCollection(JsonReader jsonReader, Collection<BigDecimal> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(DecimalReader, collection);
    }

    public static void deserializeDoubleCollection(JsonReader jsonReader, Collection<Double> collection) throws ParsingException {
        jsonReader.deserializeCollection(DOUBLE_READER, collection);
    }

    public static void deserializeDoubleNullableCollection(JsonReader jsonReader, Collection<Double> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(DOUBLE_READER, collection);
    }

    public static void deserializeFloatCollection(JsonReader jsonReader, Collection<Float> collection) throws ParsingException {
        jsonReader.deserializeCollection(FLOAT_READER, collection);
    }

    public static void deserializeFloatNullableCollection(JsonReader jsonReader, Collection<Float> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(FLOAT_READER, collection);
    }

    public static void deserializeIntCollection(JsonReader jsonReader, Collection<Integer> collection) throws ParsingException {
        jsonReader.deserializeCollection(INT_READER, collection);
    }

    public static void deserializeIntNullableCollection(JsonReader jsonReader, Collection<Integer> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(INT_READER, collection);
    }

    public static void deserializeLongCollection(JsonReader jsonReader, Collection<Long> collection) throws ParsingException {
        jsonReader.deserializeCollection(LONG_READER, collection);
    }

    public static void deserializeLongNullableCollection(JsonReader jsonReader, Collection<Long> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(LONG_READER, collection);
    }

    public static void deserializeShortNullableCollection(JsonReader jsonReader, Collection<Short> collection) throws ParsingException {
        jsonReader.deserializeNullableCollection(SHORT_READER, collection);
    }

    public static void serialize(double[] dArr, JsonWriter jsonWriter) {
        if (dArr == null) {
            jsonWriter.writeNull();
            return;
        }
        if (dArr.length == 0) {
            jsonWriter.writeAscii("[]");
            return;
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_START);
        serialize(dArr[0], jsonWriter);
        for (int i10 = 1; i10 < dArr.length; i10++) {
            jsonWriter.writeByte(JsonWriter.COMMA);
            serialize(dArr[i10], jsonWriter);
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_END);
    }

    public static void serializeNullable(Float f10, JsonWriter jsonWriter) {
        if (f10 == null) {
            jsonWriter.writeNull();
        } else {
            serialize(f10.floatValue(), jsonWriter);
        }
    }

    static void numberException(JsonReader jsonReader, int i10, int i11, String str, Object obj) throws ParsingException {
        int i12 = i11 - i10;
        if (i12 > jsonReader.maxNumberDigits) {
            throw jsonReader.newParseErrorWith("Too many digits detected in number", i12, "", "Too many digits detected in number", Integer.valueOf(i11), "");
        }
        throw jsonReader.newParseErrorWith("Error parsing number", i12, "", str, obj, ". Error parsing number");
    }

    public static void serializeNullable(Integer num, JsonWriter jsonWriter) {
        if (num == null) {
            jsonWriter.writeNull();
        } else {
            serialize(num.intValue(), jsonWriter);
        }
    }

    public static void serializeNullable(Long l10, JsonWriter jsonWriter) {
        if (l10 == null) {
            jsonWriter.writeNull();
        } else {
            serialize(l10.longValue(), jsonWriter);
        }
    }

    public static void serializeNullable(BigDecimal bigDecimal, JsonWriter jsonWriter) {
        if (bigDecimal == null) {
            jsonWriter.writeNull();
        } else {
            jsonWriter.writeAscii(bigDecimal.toString());
        }
    }

    public static void serialize(float f10, JsonWriter jsonWriter) {
        if (f10 == Float.POSITIVE_INFINITY) {
            jsonWriter.writeAscii("\"Infinity\"");
            return;
        }
        if (f10 == Float.NEGATIVE_INFINITY) {
            jsonWriter.writeAscii("\"-Infinity\"");
        } else if (f10 != f10) {
            jsonWriter.writeAscii("\"NaN\"");
        } else {
            jsonWriter.writeAscii(Float.toString(f10));
        }
    }

    public static void serialize(float[] fArr, JsonWriter jsonWriter) {
        if (fArr == null) {
            jsonWriter.writeNull();
            return;
        }
        if (fArr.length == 0) {
            jsonWriter.writeAscii("[]");
            return;
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_START);
        serialize(fArr[0], jsonWriter);
        for (int i10 = 1; i10 < fArr.length; i10++) {
            jsonWriter.writeByte(JsonWriter.COMMA);
            serialize(fArr[i10], jsonWriter);
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_END);
    }

    public static void serialize(int i10, JsonWriter jsonWriter) {
        byte[] bArrEnsureCapacity = jsonWriter.ensureCapacity(11);
        int size = jsonWriter.size();
        jsonWriter.advance(serialize(bArrEnsureCapacity, size, i10) - size);
    }

    private static int serialize(byte[] bArr, int i10, int i11) {
        int iWriteFirstBuf;
        if (i11 < 0) {
            if (i11 == Integer.MIN_VALUE) {
                int i12 = 0;
                while (true) {
                    byte[] bArr2 = MIN_INT;
                    if (i12 < bArr2.length) {
                        bArr[i10 + i12] = bArr2[i12];
                        i12++;
                    } else {
                        return i10 + bArr2.length;
                    }
                }
            } else {
                i11 = -i11;
                bArr[i10] = MINUS;
                i10++;
            }
        }
        int i13 = i11 / 1000;
        if (i13 == 0) {
            return i10 + writeFirstBuf(bArr, DIGITS[i11], i10);
        }
        int i14 = i11 - (i13 * 1000);
        int i15 = i13 / 1000;
        if (i15 == 0) {
            int[] iArr = DIGITS;
            int i16 = iArr[i14];
            int iWriteFirstBuf2 = writeFirstBuf(bArr, iArr[i13], i10);
            writeBuf(bArr, i16, i10 + iWriteFirstBuf2);
            return i10 + 3 + iWriteFirstBuf2;
        }
        int i17 = i15 / 1000;
        int[] iArr2 = DIGITS;
        int i18 = iArr2[i14];
        int i19 = iArr2[i13 - (i15 * 1000)];
        if (i17 == 0) {
            iWriteFirstBuf = i10 + writeFirstBuf(bArr, iArr2[i15], i10);
        } else {
            bArr[i10] = (byte) (i17 + 48);
            writeBuf(bArr, iArr2[i15 - (i17 * 1000)], i10 + 1);
            iWriteFirstBuf = i10 + 4;
        }
        writeBuf(bArr, i19, iWriteFirstBuf);
        writeBuf(bArr, i18, iWriteFirstBuf + 3);
        return iWriteFirstBuf + 6;
    }

    public static void serialize(int[] iArr, JsonWriter jsonWriter) {
        if (iArr == null) {
            jsonWriter.writeNull();
            return;
        }
        if (iArr.length == 0) {
            jsonWriter.writeAscii("[]");
            return;
        }
        byte[] bArrEnsureCapacity = jsonWriter.ensureCapacity((iArr.length * 11) + 2);
        int size = jsonWriter.size();
        bArrEnsureCapacity[size] = JsonWriter.ARRAY_START;
        int iSerialize = serialize(bArrEnsureCapacity, size + 1, iArr[0]);
        for (int i10 = 1; i10 < iArr.length; i10++) {
            bArrEnsureCapacity[iSerialize] = JsonWriter.COMMA;
            iSerialize = serialize(bArrEnsureCapacity, iSerialize + 1, iArr[i10]);
        }
        bArrEnsureCapacity[iSerialize] = JsonWriter.ARRAY_END;
        jsonWriter.advance((iSerialize + 1) - jsonWriter.size());
    }

    public static void serialize(short[] sArr, JsonWriter jsonWriter) {
        if (sArr == null) {
            jsonWriter.writeNull();
            return;
        }
        if (sArr.length == 0) {
            jsonWriter.writeAscii("[]");
            return;
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_START);
        serialize((int) sArr[0], jsonWriter);
        for (int i10 = 1; i10 < sArr.length; i10++) {
            jsonWriter.writeByte(JsonWriter.COMMA);
            serialize((int) sArr[i10], jsonWriter);
        }
        jsonWriter.writeByte(JsonWriter.ARRAY_END);
    }

    public static void serialize(long j10, JsonWriter jsonWriter) {
        byte[] bArrEnsureCapacity = jsonWriter.ensureCapacity(21);
        int size = jsonWriter.size();
        jsonWriter.advance(serialize(bArrEnsureCapacity, size, j10) - size);
    }

    private static int serialize(byte[] bArr, int i10, long j10) {
        int iWriteFirstBuf;
        if (j10 < 0) {
            if (j10 == Long.MIN_VALUE) {
                int i11 = 0;
                while (true) {
                    byte[] bArr2 = MIN_LONG;
                    if (i11 < bArr2.length) {
                        bArr[i10 + i11] = bArr2[i11];
                        i11++;
                    } else {
                        return i10 + bArr2.length;
                    }
                }
            } else {
                j10 = -j10;
                bArr[i10] = MINUS;
                i10++;
            }
        }
        long j11 = j10 / 1000;
        if (j11 == 0) {
            return i10 + writeFirstBuf(bArr, DIGITS[(int) j10], i10);
        }
        int i12 = (int) (j10 - (j11 * 1000));
        long j12 = j11 / 1000;
        if (j12 == 0) {
            int[] iArr = DIGITS;
            int i13 = iArr[i12];
            int iWriteFirstBuf2 = writeFirstBuf(bArr, iArr[(int) j11], i10);
            writeBuf(bArr, i13, i10 + iWriteFirstBuf2);
            return i10 + 3 + iWriteFirstBuf2;
        }
        int i14 = (int) (j11 - (j12 * 1000));
        long j13 = j12 / 1000;
        if (j13 == 0) {
            int[] iArr2 = DIGITS;
            int i15 = iArr2[i12];
            int i16 = iArr2[i14];
            int iWriteFirstBuf3 = i10 + writeFirstBuf(bArr, iArr2[(int) j12], i10);
            writeBuf(bArr, i16, iWriteFirstBuf3);
            writeBuf(bArr, i15, iWriteFirstBuf3 + 3);
            return iWriteFirstBuf3 + 6;
        }
        int i17 = (int) (j12 - (j13 * 1000));
        int i18 = (int) (j13 / 1000);
        if (i18 == 0) {
            int[] iArr3 = DIGITS;
            int i19 = iArr3[i12];
            int i20 = iArr3[i14];
            int i21 = iArr3[i17];
            int iWriteFirstBuf4 = i10 + writeFirstBuf(bArr, iArr3[(int) j13], i10);
            writeBuf(bArr, i21, iWriteFirstBuf4);
            writeBuf(bArr, i20, iWriteFirstBuf4 + 3);
            writeBuf(bArr, i19, iWriteFirstBuf4 + 6);
            return iWriteFirstBuf4 + 9;
        }
        int i22 = (int) (j13 - ((long) (i18 * 1000)));
        int i23 = i18 / 1000;
        if (i23 == 0) {
            int[] iArr4 = DIGITS;
            int i24 = iArr4[i12];
            int i25 = iArr4[i14];
            int i26 = iArr4[i17];
            int i27 = iArr4[i22];
            int iWriteFirstBuf5 = i10 + writeFirstBuf(bArr, iArr4[i18], i10);
            writeBuf(bArr, i27, iWriteFirstBuf5);
            writeBuf(bArr, i26, iWriteFirstBuf5 + 3);
            writeBuf(bArr, i25, iWriteFirstBuf5 + 6);
            writeBuf(bArr, i24, iWriteFirstBuf5 + 9);
            return iWriteFirstBuf5 + 12;
        }
        int i28 = i23 / 1000;
        int[] iArr5 = DIGITS;
        int i29 = iArr5[i12];
        int i30 = iArr5[i14];
        int i31 = iArr5[i17];
        int i32 = iArr5[i22];
        int i33 = iArr5[i18 - (i23 * 1000)];
        if (i28 == 0) {
            iWriteFirstBuf = i10 + writeFirstBuf(bArr, iArr5[i23], i10);
        } else {
            bArr[i10] = (byte) (i28 + 48);
            writeBuf(bArr, iArr5[i23 - (i28 * 1000)], i10 + 1);
            iWriteFirstBuf = i10 + 4;
        }
        writeBuf(bArr, i33, iWriteFirstBuf);
        writeBuf(bArr, i32, iWriteFirstBuf + 3);
        writeBuf(bArr, i31, iWriteFirstBuf + 6);
        writeBuf(bArr, i30, iWriteFirstBuf + 9);
        writeBuf(bArr, i29, iWriteFirstBuf + 12);
        return iWriteFirstBuf + 15;
    }

    public static void serialize(long[] jArr, JsonWriter jsonWriter) {
        if (jArr == null) {
            jsonWriter.writeNull();
            return;
        }
        if (jArr.length == 0) {
            jsonWriter.writeAscii("[]");
            return;
        }
        byte[] bArrEnsureCapacity = jsonWriter.ensureCapacity((jArr.length * 21) + 2);
        int size = jsonWriter.size();
        bArrEnsureCapacity[size] = JsonWriter.ARRAY_START;
        int iSerialize = serialize(bArrEnsureCapacity, size + 1, jArr[0]);
        for (int i10 = 1; i10 < jArr.length; i10++) {
            bArrEnsureCapacity[iSerialize] = JsonWriter.COMMA;
            iSerialize = serialize(bArrEnsureCapacity, iSerialize + 1, jArr[i10]);
        }
        bArrEnsureCapacity[iSerialize] = JsonWriter.ARRAY_END;
        jsonWriter.advance((iSerialize + 1) - jsonWriter.size());
    }

    public static void serialize(BigDecimal bigDecimal, JsonWriter jsonWriter) {
        jsonWriter.writeAscii(bigDecimal.toString());
    }
}
