package p176l1;

import java.nio.ByteBuffer;
import p004a1.b;
import p004a1.d;
import p037c1.C1774a;

/* JADX INFO: compiled from: ChannelMappingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class B extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f38716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f38717j;

    B() {
    }

    @Override // p004a1.d
    public b.a b(b.a aVar) throws b.C0179b {
        int[] iArr = this.f38716i;
        if (iArr == null) {
            return b.a.f13013e;
        }
        if (aVar.f13016c != 2) {
            throw new b.C0179b(aVar);
        }
        boolean z10 = aVar.f13015b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f13015b) {
                throw new b.C0179b(aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new b.a(aVar.f13014a, iArr.length, 2) : b.a.f13013e;
    }

    @Override // p004a1.b
    public void e(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C1774a.f(this.f38717j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferL = l(((iLimit - iPosition) / this.f13019b.f13017d) * this.f13020c.f13017d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferL.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f13019b.f13017d;
        }
        byteBuffer.position(iLimit);
        byteBufferL.flip();
    }

    @Override // p004a1.d
    protected void i() {
        this.f38717j = this.f38716i;
    }

    @Override // p004a1.d
    protected void k() {
        this.f38717j = null;
        this.f38716i = null;
    }

    public void m(int[] iArr) {
        this.f38716i = iArr;
    }
}
