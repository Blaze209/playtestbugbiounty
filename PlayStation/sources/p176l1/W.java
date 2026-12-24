package p176l1;

import G1.H;
import W8.i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import p004a1.b;
import p037c1.C1774a;
import p037c1.S;
import p131i1.f;

/* JADX INFO: compiled from: OggOpusAudioPacketizer.java */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f38869d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f38870e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f38871a = b.f13012a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38873c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38872b = 2;

    private ByteBuffer b(ByteBuffer byteBuffer, byte[] bArr) {
        int i10;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = (i11 + 255) / 255;
        int length = i12 + 27 + i11;
        if (this.f38872b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f38869d.length;
            length += f38870e.length + length2;
            i10 = length2;
        } else {
            i10 = 0;
        }
        ByteBuffer byteBufferC = c(length);
        if (this.f38872b == 2) {
            if (bArr != null) {
                e(byteBufferC, bArr);
            } else {
                byteBufferC.put(f38869d);
            }
            byteBufferC.put(f38870e);
        }
        int iJ = this.f38873c + H.j(byteBuffer);
        this.f38873c = iJ;
        f(byteBufferC, iJ, this.f38872b, i12, false);
        for (int i13 = 0; i13 < i12; i13++) {
            if (i11 >= 255) {
                byteBufferC.put((byte) -1);
                i11 -= 255;
            } else {
                byteBufferC.put((byte) i11);
                i11 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferC.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
        if (this.f38872b == 2) {
            byte[] bArrArray = byteBufferC.array();
            int iArrayOffset = byteBufferC.arrayOffset() + i10;
            byte[] bArr2 = f38870e;
            byteBufferC.putInt(i10 + bArr2.length + 22, S.A(bArrArray, iArrayOffset + bArr2.length, byteBufferC.limit() - byteBufferC.position(), 0));
        } else {
            byteBufferC.putInt(22, S.A(byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position(), 0));
        }
        this.f38872b++;
        return byteBufferC;
    }

    private ByteBuffer c(int i10) {
        if (this.f38871a.capacity() < i10) {
            this.f38871a = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f38871a.clear();
        }
        return this.f38871a;
    }

    private void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(i.a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, S.A(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void f(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z10 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(i.a(i11));
    }

    public void a(f fVar, List<byte[]> list) {
        C1774a.f(fVar.f36815w);
        if (fVar.f36815w.limit() - fVar.f36815w.position() == 0) {
            return;
        }
        this.f38871a = b(fVar.f36815w, (this.f38872b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        fVar.j();
        fVar.u(this.f38871a.remaining());
        fVar.f36815w.put(this.f38871a);
        fVar.v();
    }

    public void d() {
        this.f38871a = b.f13012a;
        this.f38873c = 0;
        this.f38872b = 2;
    }
}
