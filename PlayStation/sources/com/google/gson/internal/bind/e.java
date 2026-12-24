package com.google.gson.internal.bind;

import com.google.gson.p;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonTreeReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends B9.a {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Reader f28941M = new a();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Object f28942N = new Object();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Object[] f28943I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f28944J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private String[] f28945K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int[] f28946L;

    /* JADX INFO: compiled from: JsonTreeReader.java */
    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: JsonTreeReader.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28947a;

        static {
            int[] iArr = new int[B9.b.values().length];
            f28947a = iArr;
            try {
                iArr[B9.b.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28947a[B9.b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28947a[B9.b.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28947a[B9.b.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private String B0() {
        return " at path " + m();
    }

    private void W1(B9.b bVar) {
        if (J1() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + J1() + B0());
    }

    private String Y1(boolean z10) {
        W1(B9.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) Z1()).next();
        String str = (String) entry.getKey();
        this.f28945K[this.f28944J - 1] = z10 ? "<skipped>" : str;
        c2(entry.getValue());
        return str;
    }

    private Object Z1() {
        return this.f28943I[this.f28944J - 1];
    }

    private Object a2() {
        Object[] objArr = this.f28943I;
        int i10 = this.f28944J - 1;
        this.f28944J = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private String b0(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f28944J;
            if (i10 >= i11) {
                return sb2.toString();
            }
            Object[] objArr = this.f28943I;
            Object obj = objArr[i10];
            if (obj instanceof com.google.gson.h) {
                i10++;
                if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                    int i12 = this.f28946L[i10];
                    if (z10 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                        i12--;
                    }
                    sb2.append('[');
                    sb2.append(i12);
                    sb2.append(']');
                }
            } else if ((obj instanceof com.google.gson.n) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f28945K[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i10++;
        }
    }

    private void c2(Object obj) {
        int i10 = this.f28944J;
        Object[] objArr = this.f28943I;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f28943I = Arrays.copyOf(objArr, i11);
            this.f28946L = Arrays.copyOf(this.f28946L, i11);
            this.f28945K = (String[]) Arrays.copyOf(this.f28945K, i11);
        }
        Object[] objArr2 = this.f28943I;
        int i12 = this.f28944J;
        this.f28944J = i12 + 1;
        objArr2[i12] = obj;
    }

    @Override // B9.a
    public void I() {
        W1(B9.b.END_ARRAY);
        a2();
        a2();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // B9.a
    public B9.b J1() throws B9.d {
        if (this.f28944J == 0) {
            return B9.b.END_DOCUMENT;
        }
        Object objZ1 = Z1();
        if (objZ1 instanceof Iterator) {
            boolean z10 = this.f28943I[this.f28944J - 2] instanceof com.google.gson.n;
            Iterator it = (Iterator) objZ1;
            if (!it.hasNext()) {
                return z10 ? B9.b.END_OBJECT : B9.b.END_ARRAY;
            }
            if (z10) {
                return B9.b.NAME;
            }
            c2(it.next());
            return J1();
        }
        if (objZ1 instanceof com.google.gson.n) {
            return B9.b.BEGIN_OBJECT;
        }
        if (objZ1 instanceof com.google.gson.h) {
            return B9.b.BEGIN_ARRAY;
        }
        if (objZ1 instanceof p) {
            p pVar = (p) objZ1;
            if (pVar.B()) {
                return B9.b.STRING;
            }
            if (pVar.y()) {
                return B9.b.BOOLEAN;
            }
            if (pVar.A()) {
                return B9.b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objZ1 instanceof com.google.gson.m) {
            return B9.b.NULL;
        }
        if (objZ1 == f28942N) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new B9.d("Custom JsonElement subclass " + objZ1.getClass().getName() + " is not supported");
    }

    @Override // B9.a
    public boolean L0() {
        W1(B9.b.BOOLEAN);
        boolean zS = ((p) a2()).s();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return zS;
    }

    @Override // B9.a
    public void S() {
        W1(B9.b.END_OBJECT);
        this.f28945K[this.f28944J - 1] = null;
        a2();
        a2();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // B9.a
    public double T0() throws B9.d {
        B9.b bVarJ1 = J1();
        B9.b bVar = B9.b.NUMBER;
        if (bVarJ1 != bVar && bVarJ1 != B9.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarJ1 + B0());
        }
        double dT = ((p) Z1()).t();
        if (!m0() && (Double.isNaN(dT) || Double.isInfinite(dT))) {
            throw new B9.d("JSON forbids NaN and infinities: " + dT);
        }
        a2();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return dT;
    }

    @Override // B9.a
    public void T1() throws B9.d {
        int i10 = b.f28947a[J1().ordinal()];
        if (i10 == 1) {
            Y1(true);
            return;
        }
        if (i10 == 2) {
            I();
            return;
        }
        if (i10 == 3) {
            S();
            return;
        }
        if (i10 != 4) {
            a2();
            int i11 = this.f28944J;
            if (i11 > 0) {
                int[] iArr = this.f28946L;
                int i12 = i11 - 1;
                iArr[i12] = iArr[i12] + 1;
            }
        }
    }

    @Override // B9.a
    public int V0() throws B9.d {
        B9.b bVarJ1 = J1();
        B9.b bVar = B9.b.NUMBER;
        if (bVarJ1 != bVar && bVarJ1 != B9.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarJ1 + B0());
        }
        int iU = ((p) Z1()).u();
        a2();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return iU;
    }

    com.google.gson.k X1() throws B9.d {
        B9.b bVarJ1 = J1();
        if (bVarJ1 != B9.b.NAME && bVarJ1 != B9.b.END_ARRAY && bVarJ1 != B9.b.END_OBJECT && bVarJ1 != B9.b.END_DOCUMENT) {
            com.google.gson.k kVar = (com.google.gson.k) Z1();
            T1();
            return kVar;
        }
        throw new IllegalStateException("Unexpected " + bVarJ1 + " when reading a JsonElement.");
    }

    @Override // B9.a
    public long Y0() throws B9.d {
        B9.b bVarJ1 = J1();
        B9.b bVar = B9.b.NUMBER;
        if (bVarJ1 != bVar && bVarJ1 != B9.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarJ1 + B0());
        }
        long jV = ((p) Z1()).v();
        a2();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return jV;
    }

    @Override // B9.a
    public String b1() {
        return Y1(false);
    }

    public void b2() {
        W1(B9.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) Z1()).next();
        c2(entry.getValue());
        c2(new p((String) entry.getKey()));
    }

    @Override // B9.a
    public void c() {
        W1(B9.b.BEGIN_ARRAY);
        c2(((com.google.gson.h) Z1()).iterator());
        this.f28946L[this.f28944J - 1] = 0;
    }

    @Override // B9.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f28943I = new Object[]{f28942N};
        this.f28944J = 1;
    }

    @Override // B9.a
    public String e0() {
        return b0(true);
    }

    @Override // B9.a
    public boolean j0() throws B9.d {
        B9.b bVarJ1 = J1();
        return (bVarJ1 == B9.b.END_OBJECT || bVarJ1 == B9.b.END_ARRAY || bVarJ1 == B9.b.END_DOCUMENT) ? false : true;
    }

    @Override // B9.a
    public String m() {
        return b0(false);
    }

    @Override // B9.a
    public void n1() {
        W1(B9.b.NULL);
        a2();
        int i10 = this.f28944J;
        if (i10 > 0) {
            int[] iArr = this.f28946L;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // B9.a
    public void p() {
        W1(B9.b.BEGIN_OBJECT);
        c2(((com.google.gson.n) Z1()).r().iterator());
    }

    @Override // B9.a
    public String toString() {
        return e.class.getSimpleName() + B0();
    }

    @Override // B9.a
    public String u1() throws B9.d {
        B9.b bVarJ1 = J1();
        B9.b bVar = B9.b.STRING;
        if (bVarJ1 == bVar || bVarJ1 == B9.b.NUMBER) {
            String strX = ((p) a2()).x();
            int i10 = this.f28944J;
            if (i10 > 0) {
                int[] iArr = this.f28946L;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return strX;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarJ1 + B0());
    }
}
