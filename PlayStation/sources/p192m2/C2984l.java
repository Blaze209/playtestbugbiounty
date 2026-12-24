package p192m2;

import G1.O;
import G1.r;
import Z0.C1276u;
import java.util.Collections;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: renamed from: m2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DvbSubtitleReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2984l implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<K.a> f39970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f39971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f39975f = -9223372036854775807L;

    public C2984l(List<K.a> list) {
        this.f39970a = list;
        this.f39971b = new O[list.size()];
    }

    private boolean a(C c10, int i10) {
        if (c10.a() == 0) {
            return false;
        }
        if (c10.H() != i10) {
            this.f39972c = false;
        }
        this.f39973d--;
        return this.f39972c;
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        if (this.f39972c) {
            if (this.f39973d != 2 || a(c10, 32)) {
                if (this.f39973d != 1 || a(c10, 0)) {
                    int iF = c10.f();
                    int iA = c10.a();
                    for (O o10 : this.f39971b) {
                        c10.U(iF);
                        o10.b(c10, iA);
                    }
                    this.f39974e += iA;
                }
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f39972c = false;
        this.f39975f = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f39971b.length; i10++) {
            K.a aVar = this.f39970a.get(i10);
            dVar.a();
            O oE = rVar.e(dVar.c(), 3);
            oE.f(new C1276u.b().a0(dVar.b()).o0("application/dvbsubs").b0(Collections.singletonList(aVar.f39868c)).e0(aVar.f39866a).K());
            this.f39971b[i10] = oE;
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
        if (this.f39972c) {
            C1774a.h(this.f39975f != -9223372036854775807L);
            for (O o10 : this.f39971b) {
                o10.a(this.f39975f, 1, this.f39974e, 0, null);
            }
            this.f39972c = false;
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f39972c = true;
        this.f39975f = j10;
        this.f39974e = 0;
        this.f39973d = 2;
    }
}
