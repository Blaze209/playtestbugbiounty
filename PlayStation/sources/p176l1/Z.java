package p176l1;

import java.nio.ByteBuffer;
import p004a1.b;
import p004a1.d;
import p037c1.S;

/* JADX INFO: compiled from: TrimmingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class Z extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f38893m = S.f22452f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38894n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38895o;

    @Override // p004a1.d
    public b.a b(b.a aVar) throws b.C0179b {
        if (aVar.f13016c != 2) {
            throw new b.C0179b(aVar);
        }
        this.f38891k = true;
        return (this.f38889i == 0 && this.f38890j == 0) ? b.a.f13013e : aVar;
    }

    @Override // p004a1.d, p004a1.b
    public ByteBuffer d() {
        int i10;
        if (super.f() && (i10 = this.f38894n) > 0) {
            l(i10).put(this.f38893m, 0, this.f38894n).flip();
            this.f38894n = 0;
        }
        return super.d();
    }

    @Override // p004a1.b
    public void e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f38892l);
        this.f38895o += (long) (iMin / this.f13019b.f13017d);
        this.f38892l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f38892l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f38894n + i11) - this.f38893m.length;
        ByteBuffer byteBufferL = l(length);
        int iS = S.s(length, 0, this.f38894n);
        byteBufferL.put(this.f38893m, 0, iS);
        int iS2 = S.s(length - iS, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iS2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iS2;
        int i13 = this.f38894n - iS;
        this.f38894n = i13;
        byte[] bArr = this.f38893m;
        System.arraycopy(bArr, iS, bArr, 0, i13);
        byteBuffer.get(this.f38893m, this.f38894n, i12);
        this.f38894n += i12;
        byteBufferL.flip();
    }

    @Override // p004a1.d, p004a1.b
    public boolean f() {
        return super.f() && this.f38894n == 0;
    }

    @Override // p004a1.d
    protected void i() {
        if (this.f38891k) {
            this.f38891k = false;
            int i10 = this.f38890j;
            int i11 = this.f13019b.f13017d;
            this.f38893m = new byte[i10 * i11];
            this.f38892l = this.f38889i * i11;
        }
        this.f38894n = 0;
    }

    @Override // p004a1.d
    protected void j() {
        if (this.f38891k) {
            int i10 = this.f38894n;
            if (i10 > 0) {
                this.f38895o += (long) (i10 / this.f13019b.f13017d);
            }
            this.f38894n = 0;
        }
    }

    @Override // p004a1.d
    protected void k() {
        this.f38893m = S.f22452f;
    }

    public long m() {
        return this.f38895o;
    }

    public void n() {
        this.f38895o = 0L;
    }

    public void o(int i10, int i11) {
        this.f38889i = i10;
        this.f38890j = i11;
    }
}
