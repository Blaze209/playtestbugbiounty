package p356x1;

import C1.b;
import G1.O;
import Z0.InterfaceC1267k;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p131i1.c;
import p131i1.f;

/* JADX INFO: compiled from: SampleDataQueue.java */
/* JADX INFO: loaded from: classes.dex */
class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f48946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f48948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f48949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f48950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f48951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f48952g;

    /* JADX INFO: compiled from: SampleDataQueue.java */
    private static final class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f48953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f48954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C1.a f48955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f48956d;

        public a(long j10, int i10) {
            d(j10, i10);
        }

        @Override // C1.b.a
        public C1.a a() {
            return (C1.a) C1774a.f(this.f48955c);
        }

        public a b() {
            this.f48955c = null;
            a aVar = this.f48956d;
            this.f48956d = null;
            return aVar;
        }

        public void c(C1.a aVar, a aVar2) {
            this.f48955c = aVar;
            this.f48956d = aVar2;
        }

        public void d(long j10, int i10) {
            C1774a.h(this.f48955c == null);
            this.f48953a = j10;
            this.f48954b = j10 + ((long) i10);
        }

        public int e(long j10) {
            return ((int) (j10 - this.f48953a)) + this.f48955c.f1104b;
        }

        @Override // C1.b.a
        public b.a next() {
            a aVar = this.f48956d;
            if (aVar == null || aVar.f48955c == null) {
                return null;
            }
            return aVar;
        }
    }

    public Y(b bVar) {
        this.f48946a = bVar;
        int iF = bVar.f();
        this.f48947b = iF;
        this.f48948c = new C(32);
        a aVar = new a(0L, iF);
        this.f48949d = aVar;
        this.f48950e = aVar;
        this.f48951f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f48955c == null) {
            return;
        }
        this.f48946a.e(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j10) {
        while (j10 >= aVar.f48954b) {
            aVar = aVar.f48956d;
        }
        return aVar;
    }

    private void g(int i10) {
        long j10 = this.f48952g + ((long) i10);
        this.f48952g = j10;
        a aVar = this.f48951f;
        if (j10 == aVar.f48954b) {
            this.f48951f = aVar.f48956d;
        }
    }

    private int h(int i10) {
        a aVar = this.f48951f;
        if (aVar.f48955c == null) {
            aVar.c(this.f48946a.b(), new a(this.f48951f.f48954b, this.f48947b));
        }
        return Math.min(i10, (int) (this.f48951f.f48954b - this.f48952g));
    }

    private static a i(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarD = d(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarD.f48954b - j10));
            byteBuffer.put(aVarD.f48955c.f1103a, aVarD.e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f48954b) {
                aVarD = aVarD.f48956d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j10, byte[] bArr, int i10) {
        a aVarD = d(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarD.f48954b - j10));
            System.arraycopy(aVarD.f48955c.f1103a, aVarD.e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f48954b) {
                aVarD = aVarD.f48956d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, f fVar, a0.b bVar, C c10) {
        long j10 = bVar.f48998b;
        int iN = 1;
        c10.Q(1);
        a aVarJ = j(aVar, j10, c10.e(), 1);
        long j11 = j10 + 1;
        byte b10 = c10.e()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        c cVar = fVar.f36814v;
        byte[] bArr = cVar.f36799a;
        if (bArr == null) {
            cVar.f36799a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j11, cVar.f36799a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            c10.Q(2);
            aVarJ2 = j(aVarJ2, j12, c10.e(), 2);
            j12 += 2;
            iN = c10.N();
        }
        int i11 = iN;
        int[] iArr = cVar.f36802d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f36803e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            c10.Q(i12);
            aVarJ2 = j(aVarJ2, j12, c10.e(), i12);
            j12 += (long) i12;
            c10.U(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = c10.N();
                iArr4[i13] = c10.L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f48997a - ((int) (j12 - bVar.f48998b));
        }
        O.a aVar2 = (O.a) S.l(bVar.f48999c);
        cVar.c(i11, iArr2, iArr4, aVar2.f2740b, cVar.f36799a, aVar2.f2739a, aVar2.f2741c, aVar2.f2742d);
        long j13 = bVar.f48998b;
        int i14 = (int) (j12 - j13);
        bVar.f48998b = j13 + ((long) i14);
        bVar.f48997a -= i14;
        return aVarJ2;
    }

    private static a l(a aVar, f fVar, a0.b bVar, C c10) {
        if (fVar.w()) {
            aVar = k(aVar, fVar, bVar, c10);
        }
        if (!fVar.l()) {
            fVar.u(bVar.f48997a);
            return i(aVar, bVar.f48998b, fVar.f36815w, bVar.f48997a);
        }
        c10.Q(4);
        a aVarJ = j(aVar, bVar.f48998b, c10.e(), 4);
        int iL = c10.L();
        bVar.f48998b += 4;
        bVar.f48997a -= 4;
        fVar.u(iL);
        a aVarI = i(aVarJ, bVar.f48998b, fVar.f36815w, iL);
        bVar.f48998b += (long) iL;
        int i10 = bVar.f48997a - iL;
        bVar.f48997a = i10;
        fVar.y(i10);
        return i(aVarI, bVar.f48998b, fVar.f36818z, bVar.f48997a);
    }

    public void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f48949d;
            if (j10 < aVar.f48954b) {
                break;
            }
            this.f48946a.a(aVar.f48955c);
            this.f48949d = this.f48949d.b();
        }
        if (this.f48950e.f48953a < aVar.f48953a) {
            this.f48950e = aVar;
        }
    }

    public void c(long j10) {
        C1774a.a(j10 <= this.f48952g);
        this.f48952g = j10;
        if (j10 != 0) {
            a aVar = this.f48949d;
            if (j10 != aVar.f48953a) {
                while (this.f48952g > aVar.f48954b) {
                    aVar = aVar.f48956d;
                }
                a aVar2 = (a) C1774a.f(aVar.f48956d);
                a(aVar2);
                a aVar3 = new a(aVar.f48954b, this.f48947b);
                aVar.f48956d = aVar3;
                if (this.f48952g == aVar.f48954b) {
                    aVar = aVar3;
                }
                this.f48951f = aVar;
                if (this.f48950e == aVar2) {
                    this.f48950e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f48949d);
        a aVar4 = new a(this.f48952g, this.f48947b);
        this.f48949d = aVar4;
        this.f48950e = aVar4;
        this.f48951f = aVar4;
    }

    public long e() {
        return this.f48952g;
    }

    public void f(f fVar, a0.b bVar) {
        l(this.f48950e, fVar, bVar, this.f48948c);
    }

    public void m(f fVar, a0.b bVar) {
        this.f48950e = l(this.f48950e, fVar, bVar, this.f48948c);
    }

    public void n() {
        a(this.f48949d);
        this.f48949d.d(0L, this.f48947b);
        a aVar = this.f48949d;
        this.f48950e = aVar;
        this.f48951f = aVar;
        this.f48952g = 0L;
        this.f48946a.c();
    }

    public void o() {
        this.f48950e = this.f48949d;
    }

    public int p(InterfaceC1267k interfaceC1267k, int i10, boolean z10) throws EOFException {
        int iH = h(i10);
        a aVar = this.f48951f;
        int i11 = interfaceC1267k.read(aVar.f48955c.f1103a, aVar.e(this.f48952g), iH);
        if (i11 != -1) {
            g(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(C c10, int i10) {
        while (i10 > 0) {
            int iH = h(i10);
            a aVar = this.f48951f;
            c10.l(aVar.f48955c.f1103a, aVar.e(this.f48952g), iH);
            i10 -= iH;
            g(iH);
        }
    }
}
