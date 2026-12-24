package p272r7;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p287s7.j;
import p287s7.l;
import p302t7.d;
import p362x7.c;
import p362x7.g;
import p362x7.i;
import p377y7.f;
import p377y7.r;
import p377y7.s;
import p377y7.v;
import p377y7.w;
import p377y7.x;
import p392z7.C3354g;
import p392z7.C3355h;
import p392z7.C3356i;
import p392z7.C3357j;
import p392z7.InterfaceC3351d;
import p392z7.M;
import p392z7.N;
import p392z7.V;

/* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes2.dex */
final class e extends u {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Provider<f> f45665A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Provider<x> f45666B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Provider<c> f45667C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Provider<r> f45668D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Provider<v> f45669E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Provider<t> f45670F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Provider<Executor> f45671q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Provider<Context> f45672u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Provider f45673v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Provider f45674w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Provider f45675x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Provider<String> f45676y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Provider<M> f45677z;

    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    private static final class b implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f45678a;

        private b() {
        }

        @Override // r7.u.a
        public u b() {
            d.a(this.f45678a, Context.class);
            return new e(this.f45678a);
        }

        @Override // r7.u.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f45678a = (Context) d.b(context);
            return this;
        }
    }

    public static u.a p() {
        return new b();
    }

    private void t(Context context) {
        this.f45671q = p302t7.a.a(k.a());
        p302t7.b bVarA = p302t7.c.a(context);
        this.f45672u = bVarA;
        j jVarA = j.a(bVarA, B7.c.a(), B7.d.a());
        this.f45673v = jVarA;
        this.f45674w = p302t7.a.a(l.a(this.f45672u, jVarA));
        this.f45675x = V.a(this.f45672u, C3354g.a(), C3356i.a());
        this.f45676y = p302t7.a.a(C3355h.a(this.f45672u));
        this.f45677z = p302t7.a.a(N.a(B7.c.a(), B7.d.a(), C3357j.a(), this.f45675x, this.f45676y));
        g gVarB = g.b(B7.c.a());
        this.f45665A = gVarB;
        i iVarA = i.a(this.f45672u, this.f45677z, gVarB, B7.d.a());
        this.f45666B = iVarA;
        Provider<Executor> provider = this.f45671q;
        Provider provider2 = this.f45674w;
        Provider<M> provider3 = this.f45677z;
        this.f45667C = p362x7.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider<Context> provider4 = this.f45672u;
        Provider provider5 = this.f45674w;
        Provider<M> provider6 = this.f45677z;
        this.f45668D = s.a(provider4, provider5, provider6, this.f45666B, this.f45671q, provider6, B7.c.a(), B7.d.a(), this.f45677z);
        Provider<Executor> provider7 = this.f45671q;
        Provider<M> provider8 = this.f45677z;
        this.f45669E = w.a(provider7, provider8, this.f45666B, provider8);
        this.f45670F = p302t7.a.a(v.a(B7.c.a(), B7.d.a(), this.f45667C, this.f45668D, this.f45669E));
    }

    @Override // p272r7.u
    InterfaceC3351d b() {
        return this.f45677z.get();
    }

    @Override // p272r7.u
    t c() {
        return this.f45670F.get();
    }

    private e(Context context) {
        t(context);
    }
}
