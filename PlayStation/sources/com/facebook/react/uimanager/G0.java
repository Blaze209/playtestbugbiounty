package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: TransformHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ThreadLocal<double[]> f25116a = new a();

    /* JADX INFO: compiled from: TransformHelper.java */
    class a extends ThreadLocal<double[]> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public double[] initialValue() {
            return new double[16];
        }
    }

    /* JADX INFO: compiled from: TransformHelper.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25117a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            f25117a = iArr;
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25117a[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static double a(ReadableMap readableMap, String str) {
        double d10;
        boolean z10 = true;
        if (readableMap.getType(str) == ReadableType.String) {
            String string = readableMap.getString(str);
            if (string.endsWith("rad")) {
                string = string.substring(0, string.length() - 3);
            } else if (string.endsWith("deg")) {
                string = string.substring(0, string.length() - 3);
                z10 = false;
            }
            d10 = Float.parseFloat(string);
        } else {
            d10 = readableMap.getDouble(str);
        }
        return z10 ? d10 : X.l(d10);
    }

    private static float[] b(float f10, float f11, ReadableArray readableArray, boolean z10) {
        if (readableArray == null) {
            return null;
        }
        if (f11 == 0.0f && f10 == 0.0f) {
            return null;
        }
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        float[] fArr = new float[3];
        fArr[0] = f12;
        fArr[1] = f13;
        fArr[2] = 0.0f;
        int i10 = 0;
        while (i10 < readableArray.size() && i10 < 3) {
            int i11 = b.f25117a[readableArray.getType(i10).ordinal()];
            if (i11 == 1) {
                fArr[i10] = (float) readableArray.getDouble(i10);
            } else if (i11 == 2 && z10) {
                String string = readableArray.getString(i10);
                if (string.endsWith("%")) {
                    fArr[i10] = ((i10 == 0 ? f10 : f11) * Float.parseFloat(string.substring(0, string.length() - 1))) / 100.0f;
                }
            }
            i10++;
        }
        return new float[]{(-f12) + fArr[0], (-f13) + fArr[1], fArr[2]};
    }

    private static double c(String str, double d10) {
        try {
            return str.endsWith("%") ? (Double.parseDouble(str.substring(0, str.length() - 1)) * d10) / 100.0d : Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            M4.a.J("ReactNative", "Invalid translate value: " + str);
            return 0.0d;
        }
    }

    public static void d(ReadableArray readableArray, double[] dArr, float f10, float f11, ReadableArray readableArray2, boolean z10) {
        int i10;
        int i11;
        int i12;
        double[] dArr2 = f25116a.get();
        X.r(dArr);
        float[] fArrB = b(f10, f11, readableArray2, z10);
        int i13 = 1;
        if (fArrB != null) {
            X.r(dArr2);
            X.j(dArr2, fArrB[0], fArrB[1], fArrB[2]);
            X.p(dArr, dArr, dArr2);
        }
        int i14 = 16;
        if (readableArray.size() == 16 && readableArray.getType(0) == ReadableType.Number) {
            X.r(dArr2);
            for (int i15 = 0; i15 < readableArray.size(); i15++) {
                dArr2[i15] = readableArray.getDouble(i15);
            }
            X.p(dArr, dArr, dArr2);
        } else {
            int size = readableArray.size();
            int i16 = 0;
            while (i16 < size) {
                ReadableMap map = readableArray.getMap(i16);
                String strNextKey = map.keySetIterator().nextKey();
                X.r(dArr2);
                if ("matrix".equals(strNextKey)) {
                    ReadableArray array = map.getArray(strNextKey);
                    for (int i17 = 0; i17 < i14; i17++) {
                        dArr2[i17] = array.getDouble(i17);
                    }
                } else if ("perspective".equals(strNextKey)) {
                    X.a(dArr2, map.getDouble(strNextKey));
                } else if ("rotateX".equals(strNextKey)) {
                    X.b(dArr2, a(map, strNextKey));
                } else if ("rotateY".equals(strNextKey)) {
                    X.c(dArr2, a(map, strNextKey));
                } else {
                    if ("rotate".equals(strNextKey) || "rotateZ".equals(strNextKey)) {
                        i10 = i16;
                        i11 = i14;
                        i12 = size;
                        X.d(dArr2, a(map, strNextKey));
                    } else if ("scale".equals(strNextKey)) {
                        double d10 = map.getDouble(strNextKey);
                        X.e(dArr2, d10);
                        X.f(dArr2, d10);
                    } else if ("scaleX".equals(strNextKey)) {
                        X.e(dArr2, map.getDouble(strNextKey));
                    } else if ("scaleY".equals(strNextKey)) {
                        X.f(dArr2, map.getDouble(strNextKey));
                    } else {
                        int i18 = size;
                        if ("translate".equals(strNextKey)) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            ReadableType type = array2.getType(0);
                            ReadableType readableType = ReadableType.String;
                            double dC = (type == readableType && z10) ? c(array2.getString(0), f10) : array2.getDouble(0);
                            i10 = i16;
                            double dC2 = (array2.getType(i13) == readableType && z10) ? c(array2.getString(i13), f11) : array2.getDouble(i13);
                            i12 = i18;
                            i11 = 16;
                            X.j(dArr2, dC, dC2, array2.size() > 2 ? array2.getDouble(2) : 0.0d);
                        } else {
                            i10 = i16;
                            i12 = i18;
                            i11 = 16;
                            if ("translateX".equals(strNextKey)) {
                                X.i(dArr2, (map.getType(strNextKey) == ReadableType.String && z10) ? c(map.getString(strNextKey), f10) : map.getDouble(strNextKey), 0.0d);
                            } else if ("translateY".equals(strNextKey)) {
                                X.i(dArr2, 0.0d, (map.getType(strNextKey) == ReadableType.String && z10) ? c(map.getString(strNextKey), f11) : map.getDouble(strNextKey));
                            } else if ("skewX".equals(strNextKey)) {
                                X.g(dArr2, a(map, strNextKey));
                            } else if ("skewY".equals(strNextKey)) {
                                X.h(dArr2, a(map, strNextKey));
                            } else {
                                M4.a.J("ReactNative", "Unsupported transform type: " + strNextKey);
                            }
                        }
                    }
                    X.p(dArr, dArr, dArr2);
                    i16 = i10 + 1;
                    i14 = i11;
                    size = i12;
                    i13 = 1;
                }
                i10 = i16;
                i11 = i14;
                i12 = size;
                X.p(dArr, dArr, dArr2);
                i16 = i10 + 1;
                i14 = i11;
                size = i12;
                i13 = 1;
            }
        }
        if (fArrB != null) {
            X.r(dArr2);
            X.j(dArr2, -fArrB[0], -fArrB[1], -fArrB[2]);
            X.p(dArr, dArr, dArr2);
        }
    }
}
