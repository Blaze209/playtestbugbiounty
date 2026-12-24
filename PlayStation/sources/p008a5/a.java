package p008a5;

import Q5.c;
import S4.b;
import Z4.e;
import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p345w5.f;
import p345w5.g;
import p345w5.i;
import p345w5.j;
import p345w5.k;
import p345w5.n;

/* JADX INFO: compiled from: ImagePerfMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f13382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f13384c = new j(k.DRAWEE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p025b5.a f13385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p025b5.b f13386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f13387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<g> f13388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13389h;

    public a(b bVar, e eVar) {
        this.f13383b = bVar;
        this.f13382a = eVar;
    }

    private void h() {
        if (this.f13386e == null) {
            this.f13386e = new p025b5.b(this.f13383b, this.f13384c, this);
        }
        if (this.f13385d == null) {
            this.f13385d = new p025b5.a(this.f13383b, this.f13384c);
        }
        if (this.f13387f == null) {
            this.f13387f = new c(this.f13385d);
        }
    }

    @Override // p345w5.i
    public void a(j jVar, p345w5.e eVar) {
        List<g> list;
        jVar.H(eVar);
        if (!this.f13389h || (list = this.f13388g) == null || list.isEmpty()) {
            return;
        }
        if (eVar == p345w5.e.SUCCESS) {
            d();
        }
        f fVarS = jVar.S();
        Iterator<g> it = this.f13388g.iterator();
        while (it.hasNext()) {
            it.next().a(fVarS, eVar);
        }
    }

    @Override // p345w5.i
    public void b(j jVar, n nVar) {
        List<g> list;
        if (!this.f13389h || (list = this.f13388g) == null || list.isEmpty()) {
            return;
        }
        f fVarS = jVar.S();
        Iterator<g> it = this.f13388g.iterator();
        while (it.hasNext()) {
            it.next().b(fVarS, nVar);
        }
    }

    public void c(g gVar) {
        if (gVar == null) {
            return;
        }
        if (this.f13388g == null) {
            this.f13388g = new CopyOnWriteArrayList();
        }
        this.f13388g.add(gVar);
    }

    public void d() {
        p150j5.b bVarB = this.f13382a.b();
        if (bVarB == null || bVarB.e() == null) {
            return;
        }
        Rect bounds = bVarB.e().getBounds();
        this.f13384c.N(bounds.width());
        this.f13384c.M(bounds.height());
    }

    public void e() {
        List<g> list = this.f13388g;
        if (list != null) {
            list.clear();
        }
    }

    public void f() {
        e();
        g(false);
        this.f13384c.w();
    }

    public void g(boolean z10) {
        this.f13389h = z10;
        if (!z10) {
            p025b5.b bVar = this.f13386e;
            if (bVar != null) {
                this.f13382a.S(bVar);
            }
            c cVar = this.f13387f;
            if (cVar != null) {
                this.f13382a.y0(cVar);
                return;
            }
            return;
        }
        h();
        p025b5.b bVar2 = this.f13386e;
        if (bVar2 != null) {
            this.f13382a.k(bVar2);
        }
        c cVar2 = this.f13387f;
        if (cVar2 != null) {
            this.f13382a.i0(cVar2);
        }
    }
}
