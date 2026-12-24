package p192m2;

import G1.r;
import p037c1.C;
import p037c1.I;
import p037c1.S;

/* JADX INFO: compiled from: SectionReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class E implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f39816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f39817b = new C(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39821f;

    public E(D d10) {
        this.f39816a = d10;
    }

    @Override // p192m2.K
    public void a(I i10, r rVar, K.d dVar) {
        this.f39816a.a(i10, rVar, dVar);
        this.f39821f = true;
    }

    @Override // p192m2.K
    public void b(C c10, int i10) {
        int iF;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iF = c10.f() + c10.H();
        } else {
            iF = -1;
        }
        if (this.f39821f) {
            if (!z10) {
                return;
            }
            this.f39821f = false;
            c10.U(iF);
            this.f39819d = 0;
        }
        while (c10.a() > 0) {
            int i11 = this.f39819d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iH = c10.H();
                    c10.U(c10.f() - 1);
                    if (iH == 255) {
                        this.f39821f = true;
                        return;
                    }
                }
                int iMin = Math.min(c10.a(), 3 - this.f39819d);
                c10.l(this.f39817b.e(), this.f39819d, iMin);
                int i12 = this.f39819d + iMin;
                this.f39819d = i12;
                if (i12 == 3) {
                    this.f39817b.U(0);
                    this.f39817b.T(3);
                    this.f39817b.V(1);
                    int iH2 = this.f39817b.H();
                    int iH3 = this.f39817b.H();
                    this.f39820e = (iH2 & 128) != 0;
                    this.f39818c = (((iH2 & 15) << 8) | iH3) + 3;
                    int iB = this.f39817b.b();
                    int i13 = this.f39818c;
                    if (iB < i13) {
                        this.f39817b.c(Math.min(4098, Math.max(i13, this.f39817b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c10.a(), this.f39818c - this.f39819d);
                c10.l(this.f39817b.e(), this.f39819d, iMin2);
                int i14 = this.f39819d + iMin2;
                this.f39819d = i14;
                int i15 = this.f39818c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f39820e) {
                        this.f39817b.T(i15);
                    } else {
                        if (S.A(this.f39817b.e(), 0, this.f39818c, -1) != 0) {
                            this.f39821f = true;
                            return;
                        }
                        this.f39817b.T(this.f39818c - 4);
                    }
                    this.f39817b.U(0);
                    this.f39816a.b(this.f39817b);
                    this.f39819d = 0;
                }
            }
        }
    }

    @Override // p192m2.K
    public void c() {
        this.f39821f = true;
    }
}
