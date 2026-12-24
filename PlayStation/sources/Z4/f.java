package Z4;

import I5.k;
import K5.C0792t;
import O5.l;
import android.content.Context;
import android.net.Uri;
import java.util.Set;

/* JADX INFO: compiled from: PipelineDraweeControllerBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends p057d5.b<f, U5.b, P4.a<O5.e>, l> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C0792t f12746t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h f12747u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private L4.f<N5.a> f12748v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p345w5.g f12749w;

    /* JADX INFO: compiled from: PipelineDraweeControllerBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12750a;

        static {
            int[] iArr = new int[d5.b.c.values().length];
            f12750a = iArr;
            try {
                iArr[d5.b.c.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12750a[d5.b.c.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12750a[d5.b.c.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(Context context, h hVar, C0792t c0792t, Set<p057d5.d> set, Set<p345w5.b> set2) {
        super(context, set, set2);
        this.f12746t = c0792t;
        this.f12747u = hVar;
    }

    public static U5.b.c I(d5.b.c cVar) {
        int i10 = a.f12750a[cVar.ordinal()];
        if (i10 == 1) {
            return U5.b.c.FULL_FETCH;
        }
        if (i10 == 2) {
            return U5.b.c.DISK_CACHE;
        }
        if (i10 == 3) {
            return U5.b.c.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cVar + "is not supported. ");
    }

    private F4.d J() {
        U5.b bVarO = o();
        k cacheKeyFactory = this.f12746t.getCacheKeyFactory();
        if (cacheKeyFactory == null || bVarO == null) {
            return null;
        }
        return bVarO.l() != null ? cacheKeyFactory.a(bVarO, g()) : cacheKeyFactory.b(bVarO, g());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.b
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public com.facebook.datasource.c<P4.a<O5.e>> j(p150j5.a aVar, String str, U5.b bVar, Object obj, d5.b.c cVar) {
        return this.f12746t.m(bVar, obj, I(cVar), L(aVar), str);
    }

    protected Q5.e L(p150j5.a aVar) {
        if (aVar instanceof e) {
            return ((e) aVar).p0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.b
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public e y() {
        if (V5.b.d()) {
            V5.b.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            p150j5.a aVarQ = q();
            String strF = p057d5.b.f();
            e eVarC = aVarQ instanceof e ? (e) aVarQ : this.f12747u.c();
            eVarC.r0(z(eVarC, strF), strF, J(), g(), this.f12748v);
            eVarC.s0(this.f12749w, this);
            return eVarC;
        } finally {
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    public f N(p345w5.g gVar) {
        this.f12749w = gVar;
        return s();
    }

    @Override // p150j5.d
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public f c(Uri uri) {
        return uri == null ? (f) super.E(null) : (f) super.E(U5.c.x(uri).P(J5.g.e()).a());
    }
}
