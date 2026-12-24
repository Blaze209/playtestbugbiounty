package p030ba;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: ba.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteArray.java */
/* JADX INFO: loaded from: classes2.dex */
class C1743c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f22235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22236b = 0;

    public C1743c(int i10) {
        this.f22235a = ByteBuffer.allocate(i10);
    }

    private void c(int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        int iPosition = this.f22235a.position();
        this.f22235a.position(0);
        byteBufferAllocate.put(this.f22235a);
        byteBufferAllocate.position(iPosition);
        this.f22235a = byteBufferAllocate;
    }

    public void a() {
        this.f22235a.clear();
        this.f22235a.position(0);
        this.f22236b = 0;
    }

    public void b(int i10) {
        o(i10, false);
    }

    public byte d(int i10) {
        if (i10 < 0 || this.f22236b <= i10) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i10), Integer.valueOf(this.f22236b)));
        }
        return this.f22235a.get(i10);
    }

    public boolean e(int i10) {
        return ((1 << (i10 % 8)) & d(i10 / 8)) != 0;
    }

    public int f(int i10, int i11) {
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        while (i12 < i11) {
            if (e(i10 + i12)) {
                i14 += i13;
            }
            i12++;
            i13 *= 2;
        }
        return i14;
    }

    public int g(int i10, int i11) {
        int i12 = 1;
        int i13 = i11 - 1;
        int i14 = 0;
        while (i13 >= 0) {
            if (e(i10 + i13)) {
                i14 += i12;
            }
            i13--;
            i12 *= 2;
        }
        return i14;
    }

    public int h() {
        return this.f22236b;
    }

    public void i(int i10) {
        int iCapacity = this.f22235a.capacity();
        int i11 = this.f22236b;
        if (iCapacity < i11 + 1) {
            c(i11 + 1024);
        }
        this.f22235a.put((byte) i10);
        this.f22236b++;
    }

    public void j(C1743c c1743c, int i10, int i11) {
        l(c1743c.f22235a.array(), i10, i11);
    }

    public void k(byte[] bArr) {
        int iCapacity = this.f22235a.capacity();
        int i10 = this.f22236b;
        if (iCapacity < bArr.length + i10) {
            c(i10 + bArr.length + 1024);
        }
        this.f22235a.put(bArr);
        this.f22236b += bArr.length;
    }

    public void l(byte[] bArr, int i10, int i11) {
        int iCapacity = this.f22235a.capacity();
        int i12 = this.f22236b;
        if (iCapacity < i12 + i11) {
            c(i12 + i11 + 1024);
        }
        this.f22235a.put(bArr, i10, i11);
        this.f22236b += i11;
    }

    public boolean m(int[] iArr) {
        boolean zE = e(iArr[0]);
        iArr[0] = iArr[0] + 1;
        return zE;
    }

    public int n(int[] iArr, int i10) {
        int iF = f(iArr[0], i10);
        iArr[0] = iArr[0] + i10;
        return iF;
    }

    public void o(int i10, boolean z10) {
        int i11 = i10 / 8;
        int i12 = i10 % 8;
        byte bD = d(i11);
        this.f22235a.put(i11, (byte) (z10 ? (1 << i12) | bD : (~(1 << i12)) & bD));
    }

    public void p(int i10) {
        if (this.f22235a.capacity() <= i10) {
            return;
        }
        int i11 = this.f22236b;
        byte[] bArrR = r(i11 - i10, i11);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrR);
        this.f22235a = byteBufferWrap;
        byteBufferWrap.position(bArrR.length);
        this.f22236b = bArrR.length;
    }

    public byte[] q(int i10) {
        return r(i10, h());
    }

    public byte[] r(int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < 0 || i10 < 0 || this.f22236b < i11) {
            throw new IllegalArgumentException(String.format("Bad range: beginIndex=%d, endIndex=%d, length=%d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(this.f22236b)));
        }
        byte[] bArr = new byte[i12];
        if (i12 != 0) {
            System.arraycopy(this.f22235a.array(), i10, bArr, 0, i12);
        }
        return bArr;
    }
}
