package androidx.media3.exoplayer.smoothstreaming;

import B1.z;
import C1.e;
import C1.k;
import C1.m;
import S8.f;
import T8.AbstractC1093y;
import T8.G;
import Z0.C1276u;
import Z0.a0;
import androidx.media3.exoplayer.X;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;
import p085f1.H;
import p146j1.w;
import p221o1.t;
import p221o1.u;
import p356x1.C;
import p356x1.InterfaceC3270j;
import p356x1.K;
import p356x1.b0;
import p356x1.c0;
import p356x1.m0;
import p386z1.h;

/* JADX INFO: compiled from: SsMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements C, c0.a<h<b>> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final K.a f18162A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1.b f18163B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final m0 f18164C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final InterfaceC3270j f18165D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private C.a f18166E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p341w1.a f18167F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private h<b>[] f18168G = v(0);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private c0 f18169H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b.a f18170q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final H f18171u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final m f18172v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final u f18173w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final e f18174x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final t.a f18175y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final k f18176z;

    public d(p341w1.a aVar, b.a aVar2, H h10, InterfaceC3270j interfaceC3270j, e eVar, u uVar, t.a aVar3, k kVar, K.a aVar4, m mVar, C1.b bVar) {
        this.f18167F = aVar;
        this.f18170q = aVar2;
        this.f18171u = h10;
        this.f18172v = mVar;
        this.f18174x = eVar;
        this.f18173w = uVar;
        this.f18175y = aVar3;
        this.f18176z = kVar;
        this.f18162A = aVar4;
        this.f18163B = bVar;
        this.f18165D = interfaceC3270j;
        this.f18164C = p(aVar, uVar, aVar2);
        this.f18169H = interfaceC3270j.b();
    }

    private h<b> o(z zVar, long j10) {
        int iD = this.f18164C.d(zVar.e());
        return new h<>(this.f18167F.f47950f[iD].f47956a, null, null, this.f18170q.d(this.f18172v, this.f18167F, iD, zVar, this.f18171u, this.f18174x), this, this.f18163B, j10, this.f18173w, this.f18175y, this.f18176z, this.f18162A);
    }

    private static m0 p(p341w1.a aVar, u uVar, b.a aVar2) {
        a0[] a0VarArr = new a0[aVar.f47950f.length];
        int i10 = 0;
        while (true) {
            w1.a.b[] bVarArr = aVar.f47950f;
            if (i10 >= bVarArr.length) {
                return new m0(a0VarArr);
            }
            C1276u[] c1276uArr = bVarArr[i10].f47965j;
            C1276u[] c1276uArr2 = new C1276u[c1276uArr.length];
            for (int i11 = 0; i11 < c1276uArr.length; i11++) {
                C1276u c1276u = c1276uArr[i11];
                c1276uArr2[i11] = aVar2.c(c1276u.a().R(uVar.d(c1276u)).K());
            }
            a0VarArr[i10] = new a0(Integer.toString(i10), c1276uArr2);
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List q(h hVar) {
        return AbstractC1093y.A(Integer.valueOf(hVar.f50431q));
    }

    private static h<b>[] v(int i10) {
        return new h[i10];
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        for (h<b> hVar : this.f18168G) {
            if (hVar.f50431q == 2) {
                return hVar.b(j10, wVar);
            }
        }
        return j10;
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        return this.f18169H.c(x10);
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return this.f18169H.d();
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return this.f18169H.f();
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        this.f18169H.h(j10);
    }

    @Override // p356x1.C
    public void k() {
        this.f18172v.a();
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f18169H.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f18166E = aVar;
        aVar.i(this);
    }

    @Override // p356x1.C
    public long n(long j10) {
        for (h<b> hVar : this.f18168G) {
            hVar.S(j10);
        }
        return j10;
    }

    @Override // p356x1.C
    public long r() {
        return -9223372036854775807L;
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        z zVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            if (b0Var != null) {
                h hVar = (h) b0Var;
                if (zVarArr[i10] == null || !zArr[i10]) {
                    hVar.P();
                    b0VarArr[i10] = null;
                } else {
                    ((b) hVar.E()).c((z) C1774a.f(zVarArr[i10]));
                    arrayList.add(hVar);
                }
            }
            if (b0VarArr[i10] == null && (zVar = zVarArr[i10]) != null) {
                h<b> hVarO = o(zVar, j10);
                arrayList.add(hVarO);
                b0VarArr[i10] = hVarO;
                zArr2[i10] = true;
            }
        }
        h<b>[] hVarArrV = v(arrayList.size());
        this.f18168G = hVarArrV;
        arrayList.toArray(hVarArrV);
        this.f18169H = this.f18165D.a(arrayList, G.k(arrayList, new f() { // from class: androidx.media3.exoplayer.smoothstreaming.c
            @Override // S8.f
            public final Object apply(Object obj) {
                return d.q((h) obj);
            }
        }));
        return j10;
    }

    @Override // p356x1.C
    public m0 t() {
        return this.f18164C;
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        for (h<b> hVar : this.f18168G) {
            hVar.u(j10, z10);
        }
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void g(h<b> hVar) {
        ((C.a) C1774a.f(this.f18166E)).g(this);
    }

    public void x() {
        for (h<b> hVar : this.f18168G) {
            hVar.P();
        }
        this.f18166E = null;
    }

    public void y(p341w1.a aVar) {
        this.f18167F = aVar;
        for (h<b> hVar : this.f18168G) {
            ((b) hVar.E()).h(aVar);
        }
        ((C.a) C1774a.f(this.f18166E)).g(this);
    }
}
