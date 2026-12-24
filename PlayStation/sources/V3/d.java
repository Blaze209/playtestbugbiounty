package V3;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f9792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9793c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9791a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9794d = 0;

    private boolean b() {
        return this.f9793c.f9779b != 0;
    }

    private int d() {
        try {
            return this.f9792b.get() & 255;
        } catch (Exception unused) {
            this.f9793c.f9779b = 1;
            return 0;
        }
    }

    private void e() {
        this.f9793c.f9781d.f9767a = n();
        this.f9793c.f9781d.f9768b = n();
        this.f9793c.f9781d.f9769c = n();
        this.f9793c.f9781d.f9770d = n();
        int iD = d();
        boolean z10 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f9793c.f9781d;
        bVar.f9771e = (iD & 64) != 0;
        if (z10) {
            bVar.f9777k = g(iPow);
        } else {
            bVar.f9777k = null;
        }
        this.f9793c.f9781d.f9776j = this.f9792b.position();
        s();
        if (b()) {
            return;
        }
        c cVar = this.f9793c;
        cVar.f9780c++;
        cVar.f9782e.add(cVar.f9781d);
    }

    private void f() {
        int iD = d();
        this.f9794d = iD;
        if (iD <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.f9794d;
                if (i10 >= i12) {
                    return;
                }
                i11 = i12 - i10;
                this.f9792b.get(this.f9791a, i10, i11);
                i10 += i11;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f9794d, e10);
                }
                this.f9793c.f9779b = 1;
                return;
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f9792b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f9793c.f9779b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f9793c.f9780c <= i10) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    r();
                } else if (iD2 == 249) {
                    this.f9793c.f9781d = new b();
                    j();
                } else if (iD2 == 254) {
                    r();
                } else if (iD2 != 255) {
                    r();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f9791a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        r();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f9793c;
                if (cVar.f9781d == null) {
                    cVar.f9781d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f9793c.f9779b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f9793c.f9781d;
        int i10 = (iD & 28) >> 2;
        bVar.f9773g = i10;
        if (i10 == 0) {
            bVar.f9773g = 1;
        }
        bVar.f9772f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f9793c.f9781d;
        bVar2.f9775i = iN * 10;
        bVar2.f9774h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f9793c.f9779b = 1;
            return;
        }
        l();
        if (!this.f9793c.f9785h || b()) {
            return;
        }
        c cVar = this.f9793c;
        cVar.f9778a = g(cVar.f9786i);
        c cVar2 = this.f9793c;
        cVar2.f9789l = cVar2.f9778a[cVar2.f9787j];
    }

    private void l() {
        this.f9793c.f9783f = n();
        this.f9793c.f9784g = n();
        int iD = d();
        c cVar = this.f9793c;
        cVar.f9785h = (iD & 128) != 0;
        cVar.f9786i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f9793c.f9787j = d();
        this.f9793c.f9788k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f9791a;
            if (bArr[0] == 1) {
                this.f9793c.f9790m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f9794d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f9792b.getShort();
    }

    private void o() {
        this.f9792b = null;
        Arrays.fill(this.f9791a, (byte) 0);
        this.f9793c = new c();
        this.f9794d = 0;
    }

    private void r() {
        int iD;
        do {
            iD = d();
            this.f9792b.position(Math.min(this.f9792b.position() + iD, this.f9792b.limit()));
        } while (iD > 0);
    }

    private void s() {
        d();
        r();
    }

    public void a() {
        this.f9792b = null;
        this.f9793c = null;
    }

    public c c() {
        if (this.f9792b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f9793c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f9793c;
            if (cVar.f9780c < 0) {
                cVar.f9779b = 1;
            }
        }
        return this.f9793c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f9792b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f9792b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public d q(byte[] bArr) {
        if (bArr != null) {
            p(ByteBuffer.wrap(bArr));
        } else {
            this.f9792b = null;
            this.f9793c.f9779b = 2;
        }
        return this;
    }
}
