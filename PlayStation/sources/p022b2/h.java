package p022b2;

import G1.H;
import G1.S;
import T8.AbstractC1093y;
import Z0.C1276u;
import java.util.Arrays;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: OpusReader.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f21839o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f21840p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21841n;

    h() {
    }

    private static boolean n(C c10, byte[] bArr) {
        if (c10.a() < bArr.length) {
            return false;
        }
        int iF = c10.f();
        byte[] bArr2 = new byte[bArr.length];
        c10.l(bArr2, 0, bArr.length);
        c10.U(iF);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(C c10) {
        return n(c10, f21839o);
    }

    @Override // p022b2.i
    protected long f(C c10) {
        return c(H.e(c10.e()));
    }

    @Override // p022b2.i
    protected boolean i(C c10, long j10, i.b bVar) {
        if (n(c10, f21839o)) {
            byte[] bArrCopyOf = Arrays.copyOf(c10.e(), c10.g());
            int iC = H.c(bArrCopyOf);
            List<byte[]> listA = H.a(bArrCopyOf);
            if (bVar.f21855a != null) {
                return true;
            }
            bVar.f21855a = new C1276u.b().o0("audio/opus").N(iC).p0(48000).b0(listA).K();
            return true;
        }
        byte[] bArr = f21840p;
        if (!n(c10, bArr)) {
            C1774a.j(bVar.f21855a);
            return false;
        }
        C1774a.j(bVar.f21855a);
        if (this.f21841n) {
            return true;
        }
        this.f21841n = true;
        c10.V(bArr.length);
        Z0.H hD = S.d(AbstractC1093y.w(S.k(c10, false, false).f2755b));
        if (hD == null) {
            return true;
        }
        bVar.f21855a = bVar.f21855a.a().h0(hD.b(bVar.f21855a.f12334k)).K();
        return true;
    }

    @Override // p022b2.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f21841n = false;
        }
    }
}
