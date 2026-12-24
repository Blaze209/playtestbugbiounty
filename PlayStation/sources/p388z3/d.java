package p388z3;

import A3.a;
import A3.p;
import D3.e;
import D3.f;
import E3.n;
import F3.c;
import F3.q;
import G3.b;
import K3.j;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements e, m, a.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f50487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f50488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f50489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f50490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f50491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f50492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f50494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final L f50495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<m> f50496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p f50497k;

    public d(L l10, b bVar, q qVar, C3296k c3296k) {
        this(l10, bVar, qVar.c(), qVar.d(), g(l10, c3296k, bVar, qVar.b()), i(qVar.b()));
    }

    private static List<c> g(L l10, C3296k c3296k, b bVar, List<c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVarA = list.get(i10).a(l10, c3296k, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    static n i(List<c> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof n) {
                return (n) cVar;
            }
        }
        return null;
    }

    private boolean n() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f50494h.size(); i11++) {
            if ((this.f50494h.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // A3.a.b
    public void a() {
        this.f50495i.invalidateSelf();
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f50494h.size());
        arrayList.addAll(list);
        for (int size = this.f50494h.size() - 1; size >= 0; size--) {
            c cVar = this.f50494h.get(size);
            cVar.c(arrayList, this.f50494h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        p pVar = this.f50497k;
        if (pVar != null) {
            pVar.c(t10, cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        if (eVar.g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                int iE = i10 + eVar.e(getName(), i10);
                for (int i11 = 0; i11 < this.f50494h.size(); i11++) {
                    c cVar = this.f50494h.get(i11);
                    if (cVar instanceof f) {
                        ((f) cVar).e(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f50489c.set(matrix);
        p pVar = this.f50497k;
        if (pVar != null) {
            this.f50489c.preConcat(pVar.f());
        }
        this.f50491e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f50494h.size() - 1; size >= 0; size--) {
            c cVar = this.f50494h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).f(this.f50491e, this.f50489c, z10);
                rectF.union(this.f50491e);
            }
        }
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50492f;
    }

    @Override // p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f50493g) {
            return;
        }
        this.f50489c.set(matrix);
        p pVar = this.f50497k;
        if (pVar != null) {
            this.f50489c.preConcat(pVar.f());
            i10 = (int) (((((this.f50497k.h() == null ? 100 : this.f50497k.h().h().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f50495i.f0() && n() && i10 != 255;
        if (z10) {
            this.f50488b.set(0.0f, 0.0f, 0.0f, 0.0f);
            f(this.f50488b, this.f50489c, true);
            this.f50487a.setAlpha(i10);
            j.n(canvas, this.f50488b, this.f50487a);
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.f50494h.size() - 1; size >= 0; size--) {
            c cVar = this.f50494h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).h(canvas, this.f50489c, i10);
            }
        }
        if (z10) {
            canvas.restore();
        }
    }

    public List<c> j() {
        return this.f50494h;
    }

    List<m> k() {
        if (this.f50496j == null) {
            this.f50496j = new ArrayList();
            for (int i10 = 0; i10 < this.f50494h.size(); i10++) {
                c cVar = this.f50494h.get(i10);
                if (cVar instanceof m) {
                    this.f50496j.add((m) cVar);
                }
            }
        }
        return this.f50496j;
    }

    Matrix l() {
        p pVar = this.f50497k;
        if (pVar != null) {
            return pVar.f();
        }
        this.f50489c.reset();
        return this.f50489c;
    }

    @Override // p388z3.m
    public Path m() {
        this.f50489c.reset();
        p pVar = this.f50497k;
        if (pVar != null) {
            this.f50489c.set(pVar.f());
        }
        this.f50490d.reset();
        if (this.f50493g) {
            return this.f50490d;
        }
        for (int size = this.f50494h.size() - 1; size >= 0; size--) {
            c cVar = this.f50494h.get(size);
            if (cVar instanceof m) {
                this.f50490d.addPath(((m) cVar).m(), this.f50489c);
            }
        }
        return this.f50490d;
    }

    d(L l10, b bVar, String str, boolean z10, List<c> list, n nVar) {
        this.f50487a = new p373y3.a();
        this.f50488b = new RectF();
        this.f50489c = new Matrix();
        this.f50490d = new Path();
        this.f50491e = new RectF();
        this.f50492f = str;
        this.f50495i = l10;
        this.f50493g = z10;
        this.f50494h = list;
        if (nVar != null) {
            p pVarB = nVar.b();
            this.f50497k = pVarB;
            pVarB.a(bVar);
            this.f50497k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).g(list.listIterator(list.size()));
        }
    }
}
