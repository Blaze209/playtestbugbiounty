package p044c8;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class K0 extends R0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A0 f22635q;

    K0(A0 a10) {
        this.f22635q = a10;
    }

    @Override // p044c8.R0
    protected final int b() {
        return R0.f((byte) 64);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        R0 r10 = (R0) obj;
        if (R0.f((byte) 64) != r10.b()) {
            return R0.f((byte) 64) - r10.b();
        }
        K0 k10 = (K0) r10;
        A0 a10 = this.f22635q;
        int iF = a10.f();
        A0 a11 = k10.f22635q;
        if (iF != a11.f()) {
            return a10.f() - a11.f();
        }
        return C1825p0.a().compare(a10.u(), k10.f22635q.u());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K0.class == obj.getClass()) {
            return this.f22635q.equals(((K0) obj).f22635q);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(R0.f((byte) 64)), this.f22635q});
    }

    public final A0 p() {
        return this.f22635q;
    }

    public final String toString() {
        AbstractC1811i0 abstractC1811i0C = AbstractC1811i0.d().c();
        byte[] bArrU = this.f22635q.u();
        return "h'" + abstractC1811i0C.e(bArrU, 0, bArrU.length) + "'";
    }
}
