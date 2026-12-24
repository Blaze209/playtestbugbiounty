package p221o1;

import C1.k;
import T8.e0;
import W8.f;
import Z0.A;
import android.net.Uri;
import java.util.Map;
import p037c1.C1774a;
import p037c1.S;
import p085f1.InterfaceC2176g;
import p085f1.q;

/* JADX INFO: renamed from: o1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultDrmSessionManagerProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3051l implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f41612a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private A.f f41613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f41614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC2176g.a f41615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f41616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f41617f;

    private u b(A.f fVar) {
        InterfaceC2176g.a aVarC = this.f41615d;
        if (aVarC == null) {
            aVarC = new q.b().c(this.f41616e);
        }
        Uri uri = fVar.f11730c;
        J j10 = new J(uri == null ? null : uri.toString(), fVar.f11735h, aVarC);
        e0<Map.Entry<String, String>> it = fVar.f11732e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            j10.e(next.getKey(), next.getValue());
        }
        C3047h.b bVarF = new C3047h.b().g(fVar.f11728a, I.f41518d).d(fVar.f11733f).e(fVar.f11734g).f(f.m(fVar.f11737j));
        k kVar = this.f41617f;
        if (kVar != null) {
            bVarF.c(kVar);
        }
        C3047h c3047hA = bVarF.a(j10);
        c3047hA.F(0, fVar.d());
        return c3047hA;
    }

    @Override // p221o1.w
    public u a(A a10) {
        u uVar;
        C1774a.f(a10.f11673b);
        A.f fVar = a10.f11673b.f11773c;
        if (fVar == null) {
            return u.f41638a;
        }
        synchronized (this.f41612a) {
            try {
                if (!S.f(fVar, this.f41613b)) {
                    this.f41613b = fVar;
                    this.f41614c = b(fVar);
                }
                uVar = (u) C1774a.f(this.f41614c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }
}
