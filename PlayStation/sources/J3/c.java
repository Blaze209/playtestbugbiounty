package J3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import ze.A;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String[] f4151z = new String[128];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f4152q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int[] f4153u = new int[32];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String[] f4154v = new String[32];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int[] f4155w = new int[32];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f4156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f4157y;

    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f4158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final A f4159b;

        private a(String[] strArr, A a10) {
            this.f4158a = strArr;
            this.f4159b = a10;
        }

        public static a a(String... strArr) {
            try {
                C3376h[] c3376hArr = new C3376h[strArr.length];
                C3373e c3373e = new C3373e();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    c.T0(c3373e, strArr[i10]);
                    c3373e.readByte();
                    c3376hArr[i10] = c3373e.b1();
                }
                return new a((String[]) strArr.clone(), A.r(c3376hArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: compiled from: JsonReader.java */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f4151z[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f4151z;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void T0(InterfaceC3374f interfaceC3374f, String str) {
        String str2;
        String[] strArr = f4151z;
        interfaceC3374f.Y(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        interfaceC3374f.K0(str, i10, i11);
                    }
                    interfaceC3374f.A0(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    interfaceC3374f.K0(str, i10, i11);
                }
                interfaceC3374f.A0(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            interfaceC3374f.K0(str, i10, length);
        }
        interfaceC3374f.Y(34);
    }

    public static c i0(InterfaceC3375g interfaceC3375g) {
        return new e(interfaceC3375g);
    }

    public abstract void A();

    public abstract void B0();

    public abstract boolean D();

    public abstract boolean I();

    public abstract void L0();

    public abstract double S();

    public abstract int T();

    final J3.b V0(String str) throws J3.b {
        throw new J3.b(str + " at path " + m());
    }

    public abstract String b0();

    public abstract void c();

    public abstract String e0();

    public abstract b j0();

    public final String m() {
        return d.a(this.f4152q, this.f4153u, this.f4154v, this.f4155w);
    }

    final void m0(int i10) {
        int i11 = this.f4152q;
        int[] iArr = this.f4153u;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new J3.a("Nesting too deep at " + m());
            }
            this.f4153u = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f4154v;
            this.f4154v = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f4155w;
            this.f4155w = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f4153u;
        int i12 = this.f4152q;
        this.f4152q = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract void p();

    public abstract void t();

    public abstract int v0(a aVar);
}
