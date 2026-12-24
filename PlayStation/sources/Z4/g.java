package Z4;

import J4.i;
import K5.C0792t;
import K5.x;
import L4.n;
import android.content.Context;
import java.util.Set;

/* JADX INFO: compiled from: PipelineDraweeControllerBuilderSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements n<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0792t f12752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f12753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<p057d5.d> f12754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<p345w5.b> f12755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p345w5.g f12756f;

    public g(Context context, b bVar) {
        this(context, x.l(), bVar);
    }

    @Override // L4.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f get() {
        return new f(this.f12751a, this.f12753c, this.f12752b, this.f12754d, this.f12755e).N(this.f12756f);
    }

    public g(Context context, x xVar, b bVar) {
        this(context, xVar, null, null, bVar);
    }

    public g(Context context, x xVar, Set<p057d5.d> set, Set<p345w5.b> set2, b bVar) {
        this.f12751a = context;
        C0792t c0792tJ = xVar.j();
        this.f12752b = c0792tJ;
        if (bVar != null && bVar.d() != null) {
            this.f12753c = bVar.d();
        } else {
            this.f12753c = new h();
        }
        this.f12753c.a(context.getResources(), p041c5.a.b(), xVar.b(context), i.S(), c0792tJ.q(), bVar != null ? bVar.a() : null, bVar != null ? bVar.b() : null);
        this.f12754d = set;
        this.f12755e = set2;
        this.f12756f = bVar != null ? bVar.c() : null;
    }
}
