package p388z3;

import A3.a;
import D3.e;
import F3.b;
import F3.t;
import K3.i;
import L3.c;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L f50500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a<?, PointF> f50501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, PointF> f50502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f50503f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f50505h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f50498a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f50504g = new b();

    public f(L l10, G3.b bVar, b bVar2) {
        this.f50499b = bVar2.b();
        this.f50500c = l10;
        a<PointF, PointF> aVarJ = bVar2.d().j();
        this.f50501d = aVarJ;
        a<PointF, PointF> aVarJ2 = bVar2.c().j();
        this.f50502e = aVarJ2;
        this.f50503f = bVar2;
        bVar.i(aVarJ);
        bVar.i(aVarJ2);
        aVarJ.a(this);
        aVarJ2.a(this);
    }

    private void g() {
        this.f50505h = false;
        this.f50500c.invalidateSelf();
    }

    @Override // A3.a.b
    public void a() {
        g();
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == t.a.SIMULTANEOUSLY) {
                    this.f50504g.a(uVar);
                    uVar.d(this);
                }
            }
        }
    }

    @Override // D3.f
    public <T> void d(T t10, c<T> cVar) {
        if (t10 == T.f49320k) {
            this.f50501d.o(cVar);
        } else if (t10 == T.f49323n) {
            this.f50502e.o(cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50499b;
    }

    @Override // p388z3.m
    public Path m() {
        if (this.f50505h) {
            return this.f50498a;
        }
        this.f50498a.reset();
        if (this.f50503f.e()) {
            this.f50505h = true;
            return this.f50498a;
        }
        PointF pointFH = this.f50501d.h();
        float f10 = pointFH.x / 2.0f;
        float f11 = pointFH.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f50498a.reset();
        if (this.f50503f.f()) {
            float f14 = -f11;
            this.f50498a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f50498a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f50498a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f50498a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f50498a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f50498a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f50498a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f50498a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f50498a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f50498a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFH2 = this.f50502e.h();
        this.f50498a.offset(pointFH2.x, pointFH2.y);
        this.f50498a.close();
        this.f50504g.b(this.f50498a);
        this.f50505h = true;
        return this.f50498a;
    }
}
