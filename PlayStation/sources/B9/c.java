package B9;

import com.google.gson.e;
import com.google.gson.v;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Pattern f1045E = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String[] f1046F = new String[128];

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String[] f1047G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private v f1048A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f1049B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f1050C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f1051D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Writer f1052q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int[] f1053u = new int[32];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1054v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private e f1055w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f1056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f1057y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1058z;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f1046F[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f1046F;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f1047G = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        T0(6);
        this.f1048A = v.LEGACY_STRICT;
        this.f1051D = true;
        Objects.requireNonNull(writer, "out == null");
        this.f1052q = writer;
        Y0(e.f28884d);
    }

    private c A(int i10, int i11, char c10) throws IOException {
        int iL0 = L0();
        if (iL0 != i11 && iL0 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f1050C != null) {
            throw new IllegalStateException("Dangling name: " + this.f1050C);
        }
        this.f1054v--;
        if (iL0 == i11) {
            m0();
        }
        this.f1052q.write(c10);
        return this;
    }

    private c B0(int i10, char c10) throws IOException {
        c();
        T0(i10);
        this.f1052q.write(c10);
        return this;
    }

    private int L0() {
        int i10 = this.f1054v;
        if (i10 != 0) {
            return this.f1053u[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void N1() throws IOException {
        if (this.f1050C != null) {
            b();
            t1(this.f1050C);
            this.f1050C = null;
        }
    }

    private void T0(int i10) {
        int i11 = this.f1054v;
        int[] iArr = this.f1053u;
        if (i11 == iArr.length) {
            this.f1053u = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f1053u;
        int i12 = this.f1054v;
        this.f1054v = i12 + 1;
        iArr2[i12] = i10;
    }

    private void V0(int i10) {
        this.f1053u[this.f1054v - 1] = i10;
    }

    private void b() throws IOException {
        int iL0 = L0();
        if (iL0 == 5) {
            this.f1052q.write(this.f1057y);
        } else if (iL0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m0();
        V0(4);
    }

    private void c() throws IOException {
        int iL0 = L0();
        if (iL0 == 1) {
            V0(2);
            m0();
            return;
        }
        if (iL0 == 2) {
            this.f1052q.append((CharSequence) this.f1057y);
            m0();
        } else {
            if (iL0 == 4) {
                this.f1052q.append((CharSequence) this.f1056x);
                V0(5);
                return;
            }
            if (iL0 != 6) {
                if (iL0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f1048A != v.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            V0(7);
        }
    }

    private static boolean i0(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void m0() throws IOException {
        if (this.f1058z) {
            return;
        }
        this.f1052q.write(this.f1055w.b());
        int i10 = this.f1054v;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f1052q.write(this.f1055w.a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void t1(String str) throws IOException {
        String str2;
        String[] strArr = this.f1049B ? f1047G : f1046F;
        this.f1052q.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f1052q.write(str, i10, i11 - i10);
                    }
                    this.f1052q.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f1052q.write(str, i10, i11 - i10);
                }
                this.f1052q.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f1052q.write(str, i10, length - i10);
        }
        this.f1052q.write(34);
    }

    public c D() {
        return A(1, 2, ']');
    }

    public c I() {
        return A(3, 5, '}');
    }

    public c J1(Boolean bool) throws IOException {
        if (bool == null) {
            return v0();
        }
        N1();
        c();
        this.f1052q.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c K1(Number number) throws IOException {
        if (number == null) {
            return v0();
        }
        N1();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!i0(cls) && !f1045E.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (this.f1048A != v.LENIENT) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        c();
        this.f1052q.append((CharSequence) string);
        return this;
    }

    public c L1(String str) throws IOException {
        if (str == null) {
            return v0();
        }
        N1();
        c();
        t1(str);
        return this;
    }

    public c M1(boolean z10) throws IOException {
        N1();
        c();
        this.f1052q.write(z10 ? "true" : "false");
        return this;
    }

    public final boolean S() {
        return this.f1051D;
    }

    public final v T() {
        return this.f1048A;
    }

    public final void Y0(e eVar) {
        Objects.requireNonNull(eVar);
        this.f1055w = eVar;
        this.f1057y = ",";
        if (eVar.c()) {
            this.f1056x = ": ";
            if (this.f1055w.b().isEmpty()) {
                this.f1057y = ", ";
            }
        } else {
            this.f1056x = ":";
        }
        this.f1058z = this.f1055w.b().isEmpty() && this.f1055w.a().isEmpty();
    }

    public final boolean b0() {
        return this.f1049B;
    }

    public final void b1(boolean z10) {
        this.f1049B = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1052q.close();
        int i10 = this.f1054v;
        if (i10 > 1 || (i10 == 1 && this.f1053u[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f1054v = 0;
    }

    public final void d1(boolean z10) {
        this.f1051D = z10;
    }

    public boolean e0() {
        return this.f1048A == v.LENIENT;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f1054v == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f1052q.flush();
    }

    public c j0(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f1050C != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iL0 = L0();
        if (iL0 != 3 && iL0 != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f1050C = str;
        return this;
    }

    public final void n1(v vVar) {
        Objects.requireNonNull(vVar);
        this.f1048A = vVar;
    }

    public c p() throws IOException {
        N1();
        return B0(1, '[');
    }

    public c t() throws IOException {
        N1();
        return B0(3, '{');
    }

    public c u1(double d10) throws IOException {
        N1();
        if (this.f1048A == v.LENIENT || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            c();
            this.f1052q.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    public c v0() throws IOException {
        if (this.f1050C != null) {
            if (!this.f1051D) {
                this.f1050C = null;
                return this;
            }
            N1();
        }
        c();
        this.f1052q.write("null");
        return this;
    }

    public c w1(long j10) throws IOException {
        N1();
        c();
        this.f1052q.write(Long.toString(j10));
        return this;
    }
}
