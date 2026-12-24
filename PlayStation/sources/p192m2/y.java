package p192m2;

import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.I;
import p037c1.r;

/* JADX INFO: compiled from: PesReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class y implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2985m f40178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f40179b = new B(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40180c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private I f40182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f40184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f40185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f40188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f40189l;

    public y(InterfaceC2985m interfaceC2985m) {
        this.f40178a = interfaceC2985m;
    }

    private boolean e(C c10, byte[] bArr, int i10) {
        int iMin = Math.min(c10.a(), i10 - this.f40181d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c10.V(iMin);
        } else {
            c10.l(bArr, this.f40181d, iMin);
        }
        int i11 = this.f40181d + iMin;
        this.f40181d = i11;
        return i11 == i10;
    }

    private boolean f() {
        this.f40179b.p(0);
        int iH = this.f40179b.h(24);
        if (iH != 1) {
            r.i("PesReader", "Unexpected start code prefix: " + iH);
            this.f40187j = -1;
            return false;
        }
        this.f40179b.r(8);
        int iH2 = this.f40179b.h(16);
        this.f40179b.r(5);
        this.f40188k = this.f40179b.g();
        this.f40179b.r(2);
        this.f40183f = this.f40179b.g();
        this.f40184g = this.f40179b.g();
        this.f40179b.r(6);
        int iH3 = this.f40179b.h(8);
        this.f40186i = iH3;
        if (iH2 == 0) {
            this.f40187j = -1;
        } else {
            int i10 = (iH2 - 3) - iH3;
            this.f40187j = i10;
            if (i10 < 0) {
                r.i("PesReader", "Found negative packet payload size: " + this.f40187j);
                this.f40187j = -1;
            }
        }
        return true;
    }

    private void g() {
        this.f40179b.p(0);
        this.f40189l = -9223372036854775807L;
        if (this.f40183f) {
            this.f40179b.r(4);
            long jH = ((long) this.f40179b.h(3)) << 30;
            this.f40179b.r(1);
            long jH2 = jH | ((long) (this.f40179b.h(15) << 15));
            this.f40179b.r(1);
            long jH3 = jH2 | ((long) this.f40179b.h(15));
            this.f40179b.r(1);
            if (!this.f40185h && this.f40184g) {
                this.f40179b.r(4);
                long jH4 = ((long) this.f40179b.h(3)) << 30;
                this.f40179b.r(1);
                long jH5 = jH4 | ((long) (this.f40179b.h(15) << 15));
                this.f40179b.r(1);
                long jH6 = jH5 | ((long) this.f40179b.h(15));
                this.f40179b.r(1);
                this.f40182e.b(jH6);
                this.f40185h = true;
            }
            this.f40189l = this.f40182e.b(jH3);
        }
    }

    private void h(int i10) {
        this.f40180c = i10;
        this.f40181d = 0;
    }

    @Override // p192m2.K
    public void a(I i10, G1.r rVar, K.d dVar) {
        this.f40182e = i10;
        this.f40178a.d(rVar, dVar);
    }

    @Override // p192m2.K
    public void b(C c10, int i10) {
        C1774a.j(this.f40182e);
        if ((i10 & 1) != 0) {
            int i11 = this.f40180c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    r.i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f40187j != -1) {
                        r.i("PesReader", "Unexpected start indicator: expected " + this.f40187j + " more bytes");
                    }
                    this.f40178a.e(c10.g() == 0);
                }
            }
            h(1);
        }
        while (c10.a() > 0) {
            int i12 = this.f40180c;
            if (i12 == 0) {
                c10.V(c10.a());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (e(c10, this.f40179b.f22412a, Math.min(10, this.f40186i)) && e(c10, null, this.f40186i)) {
                        g();
                        i10 |= this.f40188k ? 4 : 0;
                        this.f40178a.f(this.f40189l, i10);
                        h(3);
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = c10.a();
                    int i13 = this.f40187j;
                    int i14 = i13 == -1 ? 0 : iA - i13;
                    if (i14 > 0) {
                        iA -= i14;
                        c10.T(c10.f() + iA);
                    }
                    this.f40178a.b(c10);
                    int i15 = this.f40187j;
                    if (i15 != -1) {
                        int i16 = i15 - iA;
                        this.f40187j = i16;
                        if (i16 == 0) {
                            this.f40178a.e(false);
                            h(1);
                        }
                    }
                }
            } else if (e(c10, this.f40179b.f22412a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // p192m2.K
    public void c() {
        this.f40180c = 0;
        this.f40181d = 0;
        this.f40185h = false;
        this.f40178a.c();
    }

    public boolean d(boolean z10) {
        return this.f40180c == 3 && this.f40187j == -1 && !(z10 && (this.f40178a instanceof n));
    }
}
