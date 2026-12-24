package U5;

import J5.g;
import K5.C0793u;
import K5.EnumC0787n;
import L4.k;
import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ImageRequestBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set<String> f9503t = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Q5.e f9517n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9521r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f9504a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b.c f9505b = b.c.FULL_FETCH;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9506c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J5.f f9507d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f9508e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J5.c f9509f = J5.c.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.EnumC0134b f9510g = b.EnumC0134b.DEFAULT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9511h = C0793u.J().getIsProgressiveRenderingEnabled();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9512i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9513j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J5.e f9514k = J5.e.HIGH;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f9515l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f9516m = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private J5.b f9518o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f9519p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EnumC0787n f9520q = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f9522s = null;

    /* JADX INFO: compiled from: ImageRequestBuilder.java */
    public static class a extends RuntimeException {
        public a(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private c() {
    }

    private c B(int i10) {
        this.f9506c = i10;
        if (this.f9510g != b.EnumC0134b.DYNAMIC) {
            this.f9522s = null;
        }
        return this;
    }

    public static c b(b bVar) {
        return x(bVar.v()).F(bVar.h()).z(bVar.b()).A(bVar.c()).H(bVar.j()).G(bVar.i()).I(bVar.k()).B(bVar.d()).J(bVar.l()).K(bVar.p()).M(bVar.o()).N(bVar.r()).L(bVar.q()).P(bVar.t()).Q(bVar.z()).C(bVar.e()).D(bVar.f()).E(bVar.g()).O(bVar.s());
    }

    public static boolean s(Uri uri) {
        Set<String> set = f9503t;
        if (set != null && uri != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                if (it.next().equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static c x(Uri uri) {
        return new c().R(uri);
    }

    public c A(b.EnumC0134b enumC0134b) {
        this.f9510g = enumC0134b;
        return this;
    }

    public c C(int i10) {
        this.f9521r = i10;
        return this;
    }

    public c D(String str) {
        this.f9522s = str;
        return this;
    }

    public c E(EnumC0787n enumC0787n) {
        this.f9520q = enumC0787n;
        return this;
    }

    public c F(J5.c cVar) {
        this.f9509f = cVar;
        return this;
    }

    public c G(boolean z10) {
        this.f9513j = z10;
        return this;
    }

    public c H(boolean z10) {
        this.f9512i = z10;
        return this;
    }

    public c I(b.c cVar) {
        this.f9505b = cVar;
        return this;
    }

    public c J(d dVar) {
        this.f9515l = dVar;
        return this;
    }

    public c K(boolean z10) {
        this.f9511h = z10;
        return this;
    }

    public c L(Q5.e eVar) {
        this.f9517n = eVar;
        return this;
    }

    public c M(J5.e eVar) {
        this.f9514k = eVar;
        return this;
    }

    public c N(J5.f fVar) {
        this.f9507d = fVar;
        return this;
    }

    public c O(Boolean bool) {
        this.f9519p = bool;
        return this;
    }

    public c P(g gVar) {
        this.f9508e = gVar;
        return this;
    }

    public c Q(Boolean bool) {
        this.f9516m = bool;
        return this;
    }

    public c R(Uri uri) {
        k.g(uri);
        this.f9504a = uri;
        return this;
    }

    public Boolean S() {
        return this.f9516m;
    }

    protected void T() {
        Uri uri = this.f9504a;
        if (uri == null) {
            throw new a("Source must be set!");
        }
        if (T4.f.n(uri)) {
            if (!this.f9504a.isAbsolute()) {
                throw new a("Resource URI path must be absolute.");
            }
            if (this.f9504a.getPath().isEmpty()) {
                throw new a("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f9504a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new a("Resource URI path must be a resource id.");
            }
        }
        if (T4.f.i(this.f9504a) && !this.f9504a.isAbsolute()) {
            throw new a("Asset URI path must be absolute.");
        }
    }

    public b a() {
        T();
        return new b(this);
    }

    public J5.b c() {
        return this.f9518o;
    }

    public b.EnumC0134b d() {
        return this.f9510g;
    }

    public int e() {
        return this.f9506c;
    }

    public int f() {
        return this.f9521r;
    }

    public String g() {
        return this.f9522s;
    }

    public EnumC0787n h() {
        return this.f9520q;
    }

    public J5.c i() {
        return this.f9509f;
    }

    public boolean j() {
        return this.f9513j;
    }

    public b.c k() {
        return this.f9505b;
    }

    public d l() {
        return this.f9515l;
    }

    public Q5.e m() {
        return this.f9517n;
    }

    public J5.e n() {
        return this.f9514k;
    }

    public J5.f o() {
        return this.f9507d;
    }

    public Boolean p() {
        return this.f9519p;
    }

    public g q() {
        return this.f9508e;
    }

    public Uri r() {
        return this.f9504a;
    }

    public boolean t() {
        return (this.f9506c & 48) == 0 && (T4.f.o(this.f9504a) || s(this.f9504a));
    }

    public boolean u() {
        return this.f9512i;
    }

    public boolean v() {
        return (this.f9506c & 15) == 0;
    }

    public boolean w() {
        return this.f9511h;
    }

    @Deprecated
    public c y(boolean z10) {
        return z10 ? P(g.d()) : P(g.g());
    }

    public c z(J5.b bVar) {
        this.f9518o = bVar;
        return this;
    }
}
