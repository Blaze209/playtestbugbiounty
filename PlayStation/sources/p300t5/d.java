package p300t5;

import C5.c;
import E5.b;
import I5.n;
import L4.o;
import N5.a;
import O5.e;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p225o5.f;
import p255q5.k;

/* JADX INFO: compiled from: DefaultBitmapAnimationDrawableFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f46781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f46782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f46783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S4.b f46784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H5.d f46785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n<F4.d, e> f46786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L4.n<Integer> f46787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L4.n<Integer> f46788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final L4.n<Boolean> f46789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final L4.n<Boolean> f46790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final L4.n<Boolean> f46791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final L4.n<Integer> f46792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final L4.n<Integer> f46793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final L4.n<Boolean> f46794n = o.f5599b;

    public d(b bVar, ScheduledExecutorService scheduledExecutorService, ExecutorService executorService, S4.b bVar2, H5.d dVar, n<F4.d, e> nVar, L4.n<Integer> nVar2, L4.n<Integer> nVar3, L4.n<Boolean> nVar4, L4.n<Boolean> nVar5, L4.n<Boolean> nVar6, L4.n<Integer> nVar7, L4.n<Integer> nVar8) {
        this.f46781a = bVar;
        this.f46782b = scheduledExecutorService;
        this.f46783c = executorService;
        this.f46784d = bVar2;
        this.f46785e = dVar;
        this.f46786f = nVar;
        this.f46787g = nVar2;
        this.f46788h = nVar3;
        this.f46789i = nVar4;
        this.f46790j = nVar5;
        this.f46792l = nVar7;
        this.f46791k = nVar6;
        this.f46793m = nVar8;
    }

    private C5.a c(C5.e eVar) {
        c cVarD = eVar.d();
        return this.f46781a.a(eVar, new Rect(0, 0, cVarD.getWidth(), cVarD.getHeight()));
    }

    private E5.c d(C5.e eVar) {
        return new E5.c(new p210n5.a(eVar.hashCode(), this.f46789i.get().booleanValue()), this.f46786f);
    }

    private p180l5.a e(C5.e eVar, Bitmap.Config config, p375y5.c cVar) {
        p225o5.d dVar;
        p225o5.b bVarG;
        C5.a aVarC = c(eVar);
        p270r5.a aVar = new p270r5.a(aVarC);
        p195m5.b bVarF = f(eVar);
        p270r5.b bVar = new p270r5.b(bVarF, aVarC, this.f46790j.get().booleanValue());
        int iIntValue = this.f46788h.get().intValue();
        if (iIntValue > 0) {
            dVar = new p225o5.d(iIntValue);
            bVarG = g(bVar, config);
        } else {
            dVar = null;
            bVarG = null;
        }
        return p180l5.c.r(new p195m5.a(this.f46785e, bVarF, aVar, bVar, this.f46790j.get().booleanValue(), this.f46790j.get().booleanValue() ? new f(eVar.e(), aVar, bVar, new k(this.f46785e, this.f46792l.get().intValue(), this.f46793m.get().intValue()), this.f46791k.get().booleanValue()) : dVar, bVarG, null), this.f46784d, this.f46782b);
    }

    private p195m5.b f(C5.e eVar) {
        int iIntValue = this.f46787g.get().intValue();
        if (iIntValue == 1) {
            return new p210n5.b(d(eVar), true);
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? new p210n5.d() : new p210n5.c();
        }
        return new p210n5.b(d(eVar), false);
    }

    private p225o5.b g(p195m5.c cVar, Bitmap.Config config) {
        H5.d dVar = this.f46785e;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return new p225o5.c(dVar, cVar, config, this.f46783c);
    }

    @Override // N5.a
    public Drawable a(e eVar) {
        if (!b(eVar)) {
            return null;
        }
        O5.c cVar = (O5.c) eVar;
        c cVarB0 = cVar.B0();
        p180l5.a aVarE = e((C5.e) L4.k.g(cVar.L0()), cVarB0 != null ? cVarB0.r() : null, null);
        return this.f46794n.get().booleanValue() ? new p285s5.f(aVarE) : new p285s5.b(aVarE);
    }

    @Override // N5.a
    public boolean b(e eVar) {
        return eVar instanceof O5.c;
    }
}
