package p388z3;

import A3.a;
import A3.d;
import F3.t;
import G3.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.b> f50616c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t.a f50617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, Float> f50618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a<?, Float> f50619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<?, Float> f50620g;

    public u(b bVar, t tVar) {
        this.f50614a = tVar.c();
        this.f50615b = tVar.g();
        this.f50617d = tVar.f();
        d dVarJ = tVar.e().j();
        this.f50618e = dVarJ;
        d dVarJ2 = tVar.b().j();
        this.f50619f = dVarJ2;
        d dVarJ3 = tVar.d().j();
        this.f50620g = dVarJ3;
        bVar.i(dVarJ);
        bVar.i(dVarJ2);
        bVar.i(dVarJ3);
        dVarJ.a(this);
        dVarJ2.a(this);
        dVarJ3.a(this);
    }

    @Override // A3.a.b
    public void a() {
        for (int i10 = 0; i10 < this.f50616c.size(); i10++) {
            this.f50616c.get(i10).a();
        }
    }

    void d(a.b bVar) {
        this.f50616c.add(bVar);
    }

    public a<?, Float> e() {
        return this.f50619f;
    }

    public a<?, Float> g() {
        return this.f50620g;
    }

    public a<?, Float> i() {
        return this.f50618e;
    }

    t.a j() {
        return this.f50617d;
    }

    public boolean k() {
        return this.f50615b;
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
    }
}
