package U5;

import J5.g;
import K5.EnumC0787n;
import L4.i;
import L4.k;
import android.net.Uri;
import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: ImageRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final L4.e<b, Uri> f9466A = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f9467y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f9468z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC0134b f9470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f9471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f9473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f9476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final J5.c f9477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final J5.f f9478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f9479k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final J5.b f9480l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final J5.e f9481m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c f9482n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f9483o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f9484p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f9485q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Boolean f9486r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f9487s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Q5.e f9488t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Boolean f9489u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final EnumC0787n f9490v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f9491w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f9492x;

    /* JADX INFO: compiled from: ImageRequest.java */
    class a implements L4.e<b, Uri> {
        a() {
        }

        @Override // L4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Uri apply(b bVar) {
            if (bVar != null) {
                return bVar.v();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: U5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageRequest.java */
    public enum EnumC0134b {
        SMALL,
        DEFAULT,
        DYNAMIC
    }

    /* JADX INFO: compiled from: ImageRequest.java */
    public enum c {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f9502q;

        c(int i10) {
            this.f9502q = i10;
        }

        public static c b(c cVar, c cVar2) {
            return cVar.d() > cVar2.d() ? cVar : cVar2;
        }

        public int d() {
            return this.f9502q;
        }
    }

    protected b(U5.c cVar) {
        this.f9470b = cVar.d();
        Uri uriR = cVar.r();
        this.f9471c = uriR;
        this.f9472d = x(uriR);
        this.f9474f = cVar.w();
        this.f9475g = cVar.u();
        this.f9476h = cVar.j();
        this.f9477i = cVar.i();
        this.f9478j = cVar.o();
        this.f9479k = cVar.q() == null ? g.d() : cVar.q();
        this.f9480l = cVar.c();
        this.f9481m = cVar.n();
        this.f9482n = cVar.k();
        boolean zT = cVar.t();
        this.f9484p = zT;
        int iE = cVar.e();
        this.f9483o = zT ? iE : iE | 48;
        this.f9485q = cVar.v();
        this.f9486r = cVar.S();
        this.f9487s = cVar.l();
        this.f9488t = cVar.m();
        this.f9489u = cVar.p();
        this.f9490v = cVar.h();
        this.f9492x = cVar.f();
        this.f9491w = cVar.g();
    }

    public static b a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return U5.c.x(uri).a();
    }

    private static int x(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (T4.f.o(uri)) {
            return 0;
        }
        if (uri.getPath() != null && T4.f.m(uri)) {
            return N4.a.c(N4.a.b(uri.getPath())) ? 2 : 3;
        }
        if (T4.f.l(uri)) {
            return 4;
        }
        if (T4.f.i(uri)) {
            return 5;
        }
        if (T4.f.n(uri)) {
            return 6;
        }
        if (T4.f.h(uri)) {
            return 7;
        }
        return T4.f.p(uri) ? 8 : -1;
    }

    public J5.b b() {
        return this.f9480l;
    }

    public EnumC0134b c() {
        return this.f9470b;
    }

    public int d() {
        return this.f9483o;
    }

    public int e() {
        return this.f9492x;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (f9467y) {
            int i10 = this.f9469a;
            int i11 = bVar.f9469a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
        }
        if (this.f9475g != bVar.f9475g || this.f9484p != bVar.f9484p || this.f9485q != bVar.f9485q || !i.a(this.f9471c, bVar.f9471c) || !i.a(this.f9470b, bVar.f9470b) || !i.a(this.f9491w, bVar.f9491w) || !i.a(this.f9473e, bVar.f9473e) || !i.a(this.f9480l, bVar.f9480l) || !i.a(this.f9477i, bVar.f9477i) || !i.a(this.f9478j, bVar.f9478j) || !i.a(this.f9481m, bVar.f9481m) || !i.a(this.f9482n, bVar.f9482n) || !i.a(Integer.valueOf(this.f9483o), Integer.valueOf(bVar.f9483o)) || !i.a(this.f9486r, bVar.f9486r) || !i.a(this.f9489u, bVar.f9489u) || !i.a(this.f9490v, bVar.f9490v) || !i.a(this.f9479k, bVar.f9479k) || this.f9476h != bVar.f9476h) {
            return false;
        }
        d dVar = this.f9487s;
        F4.d dVarC = dVar != null ? dVar.c() : null;
        d dVar2 = bVar.f9487s;
        return i.a(dVarC, dVar2 != null ? dVar2.c() : null) && this.f9492x == bVar.f9492x;
    }

    public String f() {
        return this.f9491w;
    }

    public EnumC0787n g() {
        return this.f9490v;
    }

    public J5.c h() {
        return this.f9477i;
    }

    public int hashCode() {
        boolean z10 = f9468z;
        int iA = z10 ? this.f9469a : 0;
        if (iA == 0) {
            d dVar = this.f9487s;
            iA = p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(p026b6.a.a(0, this.f9470b), this.f9471c), Boolean.valueOf(this.f9475g)), this.f9480l), this.f9481m), this.f9482n), Integer.valueOf(this.f9483o)), Boolean.valueOf(this.f9484p)), Boolean.valueOf(this.f9485q)), this.f9477i), this.f9486r), this.f9478j), this.f9479k), dVar != null ? dVar.c() : null), this.f9489u), this.f9490v), Integer.valueOf(this.f9492x)), Boolean.valueOf(this.f9476h));
            if (z10) {
                this.f9469a = iA;
            }
        }
        return iA;
    }

    public boolean i() {
        return Build.VERSION.SDK_INT >= 29 && this.f9476h;
    }

    public boolean j() {
        return this.f9475g;
    }

    public c k() {
        return this.f9482n;
    }

    public d l() {
        return this.f9487s;
    }

    public int m() {
        J5.f fVar = this.f9478j;
        if (fVar != null) {
            return fVar.com.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String;
        }
        return 2048;
    }

    public int n() {
        J5.f fVar = this.f9478j;
        if (fVar != null) {
            return fVar.com.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String;
        }
        return 2048;
    }

    public J5.e o() {
        return this.f9481m;
    }

    public boolean p() {
        return this.f9474f;
    }

    public Q5.e q() {
        return this.f9488t;
    }

    public J5.f r() {
        return this.f9478j;
    }

    public Boolean s() {
        return this.f9489u;
    }

    public g t() {
        return this.f9479k;
    }

    public String toString() {
        return i.b(this).b("uri", this.f9471c).b("cacheChoice", this.f9470b).b("decodeOptions", this.f9477i).b("postprocessor", this.f9487s).b("priority", this.f9481m).b("resizeOptions", this.f9478j).b("rotationOptions", this.f9479k).b("bytesRange", this.f9480l).b("resizingAllowedOverride", this.f9489u).b("downsampleOverride", this.f9490v).c("progressiveRenderingEnabled", this.f9474f).c("localThumbnailPreviewsEnabled", this.f9475g).c("loadThumbnailOnly", this.f9476h).b("lowestPermittedRequestLevel", this.f9482n).a("cachesDisabled", this.f9483o).c("isDiskCacheEnabled", this.f9484p).c("isMemoryCacheEnabled", this.f9485q).b("decodePrefetches", this.f9486r).a("delayMs", this.f9492x).toString();
    }

    public synchronized File u() {
        try {
            if (this.f9473e == null) {
                k.g(this.f9471c.getPath());
                this.f9473e = new File(this.f9471c.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9473e;
    }

    public Uri v() {
        return this.f9471c;
    }

    public int w() {
        return this.f9472d;
    }

    public boolean y(int i10) {
        return (i10 & d()) == 0;
    }

    public Boolean z() {
        return this.f9486r;
    }
}
