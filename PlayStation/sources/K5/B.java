package K5;

import I5.C0748d;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.facebook.imagepipeline.producers.C1869a;
import com.facebook.imagepipeline.producers.C1875g;
import com.facebook.imagepipeline.producers.C1876h;
import com.facebook.imagepipeline.producers.C1877i;
import com.facebook.imagepipeline.producers.C1878j;
import com.facebook.imagepipeline.producers.C1879k;
import com.facebook.imagepipeline.producers.C1880l;
import com.facebook.imagepipeline.producers.C1884p;
import com.facebook.imagepipeline.producers.C1885q;
import com.facebook.imagepipeline.producers.C1887t;
import com.facebook.imagepipeline.producers.C1890w;
import com.facebook.imagepipeline.producers.C1891x;
import com.facebook.imagepipeline.producers.C1893z;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.Z;
import com.facebook.imagepipeline.producers.b0;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.l0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.q0;
import com.facebook.imagepipeline.producers.s0;
import com.facebook.imagepipeline.producers.u0;
import com.facebook.imagepipeline.producers.v0;

/* JADX INFO: compiled from: ProducerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ContentResolver f4579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Resources f4580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AssetManager f4581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final O4.a f4582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final M5.c f4583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final M5.f f4584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final EnumC0787n f4585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f4586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f4587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final InterfaceC0789p f4588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final O4.i f4589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final L4.n<InterfaceC0776c> f4590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final I5.x<F4.d, O4.h> f4591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final I5.x<F4.d, O5.e> f4592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final I5.k f4593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final C0748d<F4.d> f4594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final C0748d<F4.d> f4595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final H5.d f4596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final int f4597s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final int f4598t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f4599u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final C0774a f4600v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final int f4601w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final boolean f4602x;

    public B(Context context, O4.a aVar, M5.c cVar, M5.f fVar, EnumC0787n enumC0787n, boolean z10, boolean z11, InterfaceC0789p interfaceC0789p, O4.i iVar, I5.x<F4.d, O5.e> xVar, I5.x<F4.d, O4.h> xVar2, L4.n<InterfaceC0776c> nVar, I5.k kVar, H5.d dVar, int i10, int i11, boolean z12, int i12, C0774a c0774a, boolean z13, int i13) {
        this.f4579a = context.getApplicationContext().getContentResolver();
        this.f4580b = context.getApplicationContext().getResources();
        this.f4581c = context.getApplicationContext().getAssets();
        this.f4582d = aVar;
        this.f4583e = cVar;
        this.f4584f = fVar;
        this.f4585g = enumC0787n;
        this.f4586h = z10;
        this.f4587i = z11;
        this.f4588j = interfaceC0789p;
        this.f4589k = iVar;
        this.f4592n = xVar;
        this.f4591m = xVar2;
        this.f4590l = nVar;
        this.f4593o = kVar;
        this.f4596r = dVar;
        this.f4594p = new C0748d<>(i13);
        this.f4595q = new C0748d<>(i13);
        this.f4597s = i10;
        this.f4598t = i11;
        this.f4599u = z12;
        this.f4601w = i12;
        this.f4600v = c0774a;
        this.f4602x = z13;
    }

    public static C1869a a(e0<O5.j> e0Var) {
        return new C1869a(e0Var);
    }

    public static C1880l h(e0<O5.j> e0Var, e0<O5.j> e0Var2) {
        return new C1880l(e0Var, e0Var2);
    }

    public b0 A(e0<P4.a<O5.e>> e0Var) {
        return new b0(this.f4592n, this.f4593o, e0Var);
    }

    public c0 B(e0<P4.a<O5.e>> e0Var) {
        return new c0(e0Var, this.f4596r, this.f4588j.getBackgroundExecutor());
    }

    public j0 C() {
        return new j0(this.f4588j.e(), this.f4589k, this.f4579a);
    }

    public l0 D(e0<O5.j> e0Var, boolean z10, W5.d dVar) {
        return new l0(this.f4588j.getBackgroundExecutor(), this.f4589k, e0Var, z10, dVar);
    }

    public <T> o0<T> E(e0<T> e0Var) {
        return new o0<>(e0Var);
    }

    public <T> s0<T> F(e0<T> e0Var) {
        return new s0<>(5, this.f4588j.getLightWeightBackgroundExecutor(), e0Var);
    }

    public u0 G(v0<O5.j>[] v0VarArr) {
        return new u0(v0VarArr);
    }

    public <T> e0<T> b(e0<T> e0Var, q0 q0Var) {
        return new p0(e0Var, q0Var);
    }

    public C1875g c(e0<P4.a<O5.e>> e0Var) {
        return new C1875g(this.f4592n, this.f4593o, e0Var);
    }

    public C1876h d(e0<P4.a<O5.e>> e0Var) {
        return new C1876h(this.f4593o, e0Var);
    }

    public C1877i e(e0<P4.a<O5.e>> e0Var) {
        return new C1877i(this.f4592n, this.f4593o, e0Var);
    }

    public C1878j f(e0<P4.a<O5.e>> e0Var) {
        return new C1878j(e0Var, this.f4597s, this.f4598t, this.f4599u);
    }

    public C1879k g(e0<P4.a<O5.e>> e0Var) {
        return new C1879k(this.f4591m, this.f4590l, this.f4593o, this.f4594p, this.f4595q, e0Var);
    }

    public C1884p i() {
        return new C1884p(this.f4589k);
    }

    public C1885q j(e0<O5.j> e0Var) {
        return new C1885q(this.f4582d, this.f4588j.getDecodeExecutor(), this.f4583e, this.f4584f, this.f4585g, this.f4586h, this.f4587i, e0Var, this.f4601w, this.f4600v, null, L4.o.f5599b);
    }

    public C1887t k(e0<P4.a<O5.e>> e0Var) {
        return new C1887t(e0Var, this.f4588j.getBackgroundScheduledExecutorService());
    }

    public C1890w l(e0<O5.j> e0Var) {
        return new C1890w(this.f4590l, this.f4593o, e0Var);
    }

    public C1891x m(e0<O5.j> e0Var) {
        return new C1891x(this.f4590l, this.f4593o, e0Var);
    }

    public C1893z n(e0<O5.j> e0Var) {
        return new C1893z(this.f4593o, this.f4602x, e0Var);
    }

    public e0<O5.j> o(e0<O5.j> e0Var) {
        return new com.facebook.imagepipeline.producers.A(this.f4591m, this.f4593o, e0Var);
    }

    public com.facebook.imagepipeline.producers.B p(e0<O5.j> e0Var) {
        return new com.facebook.imagepipeline.producers.B(this.f4590l, this.f4593o, this.f4594p, this.f4595q, e0Var);
    }

    public com.facebook.imagepipeline.producers.I q() {
        return new com.facebook.imagepipeline.producers.I(this.f4588j.e(), this.f4589k, this.f4581c);
    }

    public com.facebook.imagepipeline.producers.J r() {
        return new com.facebook.imagepipeline.producers.J(this.f4588j.e(), this.f4589k, this.f4579a);
    }

    public com.facebook.imagepipeline.producers.K s() {
        return new com.facebook.imagepipeline.producers.K(this.f4588j.e(), this.f4589k, this.f4579a);
    }

    public LocalExifThumbnailProducer t() {
        return new LocalExifThumbnailProducer(this.f4588j.f(), this.f4589k, this.f4579a);
    }

    public com.facebook.imagepipeline.producers.N u() {
        return new com.facebook.imagepipeline.producers.N(this.f4588j.e(), this.f4589k);
    }

    public com.facebook.imagepipeline.producers.O v() {
        return new com.facebook.imagepipeline.producers.O(this.f4588j.e(), this.f4589k, this.f4580b);
    }

    public com.facebook.imagepipeline.producers.T w() {
        return new com.facebook.imagepipeline.producers.T(this.f4588j.getBackgroundExecutor(), this.f4579a);
    }

    public com.facebook.imagepipeline.producers.U x() {
        return new com.facebook.imagepipeline.producers.U(this.f4588j.e(), this.f4579a);
    }

    public e0<O5.j> y(Y y10) {
        return new X(this.f4589k, this.f4582d, y10);
    }

    public Z z(e0<O5.j> e0Var) {
        return new Z(this.f4590l, this.f4593o, this.f4589k, this.f4582d, e0Var);
    }
}
