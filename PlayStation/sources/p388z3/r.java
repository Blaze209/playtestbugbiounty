package p388z3;

import A3.a;
import A3.m;
import D3.e;
import F3.t;
import G3.b;
import K3.i;
import L3.c;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f50604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L f50605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f50606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f50607f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f50602a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f50608g = new b();

    public r(L l10, b bVar, F3.r rVar) {
        this.f50603b = rVar.b();
        this.f50604c = rVar.d();
        this.f50605d = l10;
        m mVarJ = rVar.c().j();
        this.f50606e = mVarJ;
        bVar.i(mVarJ);
        mVarJ.a(this);
    }

    private void g() {
        this.f50607f = false;
        this.f50605d.invalidateSelf();
    }

    @Override // A3.a.b
    public void a() {
        g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == t.a.SIMULTANEOUSLY) {
                    this.f50608g.a(uVar);
                    uVar.d(this);
                } else if (!(cVar instanceof s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((s) cVar);
                }
            } else if (!(cVar instanceof s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((s) cVar);
            }
        }
        this.f50606e.r(arrayList);
    }

    @Override // D3.f
    public <T> void d(T t10, c<T> cVar) {
        if (t10 == T.f49309P) {
            this.f50606e.o(cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50603b;
    }

    @Override // p388z3.m
    public Path m() {
        if (this.f50607f && !this.f50606e.k()) {
            return this.f50602a;
        }
        this.f50602a.reset();
        if (this.f50604c) {
            this.f50607f = true;
            return this.f50602a;
        }
        Path pathH = this.f50606e.h();
        if (pathH == null) {
            return this.f50602a;
        }
        this.f50602a.set(pathH);
        this.f50602a.setFillType(Path.FillType.EVEN_ODD);
        this.f50608g.b(this.f50602a);
        this.f50607f = true;
        return this.f50602a;
    }
}
