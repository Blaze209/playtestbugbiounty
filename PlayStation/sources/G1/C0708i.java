package G1;

import Z0.InterfaceC1267k;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: G1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0708i implements InterfaceC0716q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1267k f2844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2846d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2849g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f2847e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2843a = new byte[4096];

    static {
        Z0.F.a("media3.extractor");
    }

    public C0708i(InterfaceC1267k interfaceC1267k, long j10, long j11) {
        this.f2844b = interfaceC1267k;
        this.f2846d = j10;
        this.f2845c = j11;
    }

    private void o(int i10) {
        if (i10 != -1) {
            this.f2846d += (long) i10;
        }
    }

    private void p(int i10) {
        int i11 = this.f2848f + i10;
        byte[] bArr = this.f2847e;
        if (i11 > bArr.length) {
            this.f2847e = Arrays.copyOf(this.f2847e, p037c1.S.s(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int q(byte[] bArr, int i10, int i11) {
        int i12 = this.f2849g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f2847e, 0, bArr, i10, iMin);
        u(iMin);
        return iMin;
    }

    private int r(byte[] bArr, int i10, int i11, int i12, boolean z10) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f2844b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int s(int i10) {
        int iMin = Math.min(this.f2849g, i10);
        u(iMin);
        return iMin;
    }

    private void u(int i10) {
        int i11 = this.f2849g - i10;
        this.f2849g = i11;
        this.f2848f = 0;
        byte[] bArr = this.f2847e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f2847e = bArr2;
    }

    @Override // G1.InterfaceC0716q
    public int b(int i10) throws EOFException, InterruptedIOException {
        int iS = s(i10);
        if (iS == 0) {
            byte[] bArr = this.f2843a;
            iS = r(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        o(iS);
        return iS;
    }

    @Override // G1.InterfaceC0716q
    public boolean c(byte[] bArr, int i10, int i11, boolean z10) throws EOFException, InterruptedIOException {
        int iQ = q(bArr, i10, i11);
        while (iQ < i11 && iQ != -1) {
            iQ = r(bArr, i10, i11, iQ, z10);
        }
        o(iQ);
        return iQ != -1;
    }

    @Override // G1.InterfaceC0716q
    public boolean d(byte[] bArr, int i10, int i11, boolean z10) {
        if (!l(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f2847e, this.f2848f - i11, bArr, i10, i11);
        return true;
    }

    @Override // G1.InterfaceC0716q
    public long e() {
        return this.f2846d + ((long) this.f2848f);
    }

    @Override // G1.InterfaceC0716q
    public void f(int i10) throws EOFException, InterruptedIOException {
        l(i10, false);
    }

    @Override // G1.InterfaceC0716q
    public int g(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        int iMin;
        p(i11);
        int i12 = this.f2849g;
        int i13 = this.f2848f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            iMin = r(this.f2847e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f2849g += iMin;
        } else {
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(this.f2847e, this.f2848f, bArr, i10, iMin);
        this.f2848f += iMin;
        return iMin;
    }

    @Override // G1.InterfaceC0716q
    public long getLength() {
        return this.f2845c;
    }

    @Override // G1.InterfaceC0716q
    public long getPosition() {
        return this.f2846d;
    }

    @Override // G1.InterfaceC0716q
    public void i() {
        this.f2848f = 0;
    }

    @Override // G1.InterfaceC0716q
    public void j(int i10) throws EOFException, InterruptedIOException {
        t(i10, false);
    }

    @Override // G1.InterfaceC0716q
    public boolean l(int i10, boolean z10) throws EOFException, InterruptedIOException {
        p(i10);
        int iR = this.f2849g - this.f2848f;
        while (iR < i10) {
            iR = r(this.f2847e, this.f2848f, i10, iR, z10);
            if (iR == -1) {
                return false;
            }
            this.f2849g = this.f2848f + iR;
        }
        this.f2848f += i10;
        return true;
    }

    @Override // G1.InterfaceC0716q
    public void n(byte[] bArr, int i10, int i11) {
        d(bArr, i10, i11, false);
    }

    @Override // G1.InterfaceC0716q, Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        int iQ = q(bArr, i10, i11);
        if (iQ == 0) {
            iQ = r(bArr, i10, i11, 0, true);
        }
        o(iQ);
        return iQ;
    }

    @Override // G1.InterfaceC0716q
    public void readFully(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        c(bArr, i10, i11, false);
    }

    public boolean t(int i10, boolean z10) throws EOFException, InterruptedIOException {
        int iS = s(i10);
        while (iS < i10 && iS != -1) {
            iS = r(this.f2843a, -iS, Math.min(i10, this.f2843a.length + iS), iS, z10);
        }
        o(iS);
        return iS != -1;
    }
}
