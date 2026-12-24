package p044c8;

import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class A0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final A0 f22603u = new C1840x0(F0.f22620d);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Comparator f22604v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final C1844z0 f22605w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22606q = 0;

    static {
        int i10 = C1827q0.f22732a;
        f22605w = new C1844z0(null);
        f22604v = new C1830s0();
    }

    A0() {
    }

    static int r(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static A0 t(byte[] bArr, int i10, int i11) {
        r(0, i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return new C1840x0(bArr2);
    }

    public abstract byte b(int i10);

    abstract byte c(int i10);

    public abstract boolean equals(Object obj);

    public abstract int f();

    public final int hashCode() {
        int iN = this.f22606q;
        if (iN == 0) {
            int iF = f();
            iN = n(iF, 0, iF);
            if (iN == 0) {
                iN = 1;
            }
            this.f22606q = iN;
        }
        return iN;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1828r0(this);
    }

    protected abstract void m(byte[] bArr, int i10, int i11, int i12);

    protected abstract int n(int i10, int i11, int i12);

    public abstract A0 o(int i10, int i11);

    public abstract InputStream p();

    public abstract ByteBuffer q();

    protected final int s() {
        return this.f22606q;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()), f() <= 50 ? G0.a(this) : G0.a(o(0, 47)).concat("..."));
    }

    public final byte[] u() {
        int iF = f();
        if (iF == 0) {
            return F0.f22620d;
        }
        byte[] bArr = new byte[iF];
        m(bArr, 0, 0, iF);
        return bArr;
    }
}
