package com.google.android.gms.common.api.internal;

import M7.C0853c;
import M7.C0857g;
import M7.C0861k;
import M7.C0862l;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import p213n8.AbstractC3022l;
import p213n8.InterfaceC3016f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class Z implements InterfaceC3016f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2023g f26573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2013b f26575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26577e;

    Z(C2023g c2023g, int i10, C2013b c2013b, long j10, long j11, String str, String str2) {
        this.f26573a = c2023g;
        this.f26574b = i10;
        this.f26575c = c2013b;
        this.f26576d = j10;
        this.f26577e = j11;
    }

    static Z b(C2023g c2023g, int i10, C2013b c2013b) {
        boolean zS;
        if (!c2023g.e()) {
            return null;
        }
        C0862l c0862lA = C0861k.b().a();
        if (c0862lA == null) {
            zS = true;
        } else {
            if (!c0862lA.r()) {
                return null;
            }
            zS = c0862lA.s();
            N nT = c2023g.t(c2013b);
            if (nT != null) {
                if (!(nT.t() instanceof com.google.android.gms.common.internal.a)) {
                    return null;
                }
                com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) nT.t();
                if (aVar.I() && !aVar.k()) {
                    C0853c c0853cC = c(nT, aVar, i10);
                    if (c0853cC == null) {
                        return null;
                    }
                    nT.E();
                    zS = c0853cC.t();
                }
            }
        }
        return new Z(c2023g, i10, c2013b, zS ? System.currentTimeMillis() : 0L, zS ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C0853c c(N n10, com.google.android.gms.common.internal.a aVar, int i10) {
        int[] iArrP;
        int[] iArrR;
        C0853c c0853cG = aVar.G();
        if (c0853cG == null || !c0853cG.s() || ((iArrP = c0853cG.p()) != null ? !T7.b.a(iArrP, i10) : !((iArrR = c0853cG.r()) == null || !T7.b.a(iArrR, i10))) || n10.q() >= c0853cG.i()) {
            return null;
        }
        return c0853cG;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
      0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p213n8.InterfaceC3016f
    public final void a(AbstractC3022l abstractC3022l) {
        N nT;
        int iT;
        int i10;
        int i11;
        int i12;
        long j10;
        long j11;
        int iElapsedRealtime;
        if (this.f26573a.e()) {
            C0862l c0862lA = C0861k.b().a();
            if ((c0862lA == null || c0862lA.r()) && (nT = this.f26573a.t(this.f26575c)) != null && (nT.t() instanceof com.google.android.gms.common.internal.a)) {
                com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) nT.t();
                int i13 = 0;
                boolean zS = this.f26576d > 0;
                int iY = aVar.y();
                int iP = 100;
                if (c0862lA != null) {
                    zS &= c0862lA.s();
                    int i14 = c0862lA.i();
                    int iP2 = c0862lA.p();
                    iT = c0862lA.t();
                    if (aVar.I() && !aVar.k()) {
                        C0853c c0853cC = c(nT, aVar, this.f26574b);
                        if (c0853cC == null) {
                            return;
                        }
                        boolean z10 = c0853cC.t() && this.f26576d > 0;
                        iP2 = c0853cC.i();
                        zS = z10;
                    }
                    i11 = i14;
                    i10 = iP2;
                } else {
                    iT = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                C2023g c2023g = this.f26573a;
                if (abstractC3022l.o()) {
                    i12 = 0;
                } else if (abstractC3022l.m()) {
                    i13 = iP;
                    i12 = -1;
                } else {
                    Exception excJ = abstractC3022l.j();
                    if (excJ instanceof L7.b) {
                        Status statusA = ((L7.b) excJ).a();
                        iP = statusA.p();
                        com.google.android.gms.common.a aVarI = statusA.i();
                        if (aVarI == null) {
                            i13 = iP;
                            i12 = -1;
                        } else {
                            i12 = aVarI.i();
                            i13 = iP;
                        }
                    } else {
                        i13 = 101;
                        i12 = -1;
                    }
                }
                if (zS) {
                    long j12 = this.f26576d;
                    long j13 = this.f26577e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
                    j11 = jCurrentTimeMillis;
                    j10 = j12;
                } else {
                    j10 = 0;
                    j11 = 0;
                    iElapsedRealtime = -1;
                }
                c2023g.E(new C0857g(this.f26574b, i13, i12, j10, j11, null, null, iY, iElapsedRealtime), iT, i11, i10);
            }
        }
    }
}
