package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p194m4.p;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Z3.k f23259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p007a4.d f23260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p007a4.b f23261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p024b4.h f23262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p040c4.a f23263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p040c4.a f23264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p024b4.a.InterfaceC0274a f23265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p024b4.i f23266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p194m4.d f23267k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p.b f23270n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p040c4.a f23271o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23272p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<com.bumptech.glide.request.g<Object>> f23273q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, m<?, ?>> f23257a = new p145j0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f23258b = new f.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23268l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.c.a f23269m = new a();

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements com.bumptech.glide.c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        public com.bumptech.glide.request.h b() {
            return new com.bumptech.glide.request.h();
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    static final class b {
        b() {
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class c {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class C0290d {
        private C0290d() {
        }
    }

    com.bumptech.glide.c a(Context context) {
        if (this.f23263g == null) {
            this.f23263g = p040c4.a.S();
        }
        if (this.f23264h == null) {
            this.f23264h = p040c4.a.D();
        }
        if (this.f23271o == null) {
            this.f23271o = p040c4.a.t();
        }
        if (this.f23266j == null) {
            this.f23266j = new b4.i.a(context).a();
        }
        if (this.f23267k == null) {
            this.f23267k = new p194m4.f();
        }
        if (this.f23260d == null) {
            int iB = this.f23266j.b();
            if (iB > 0) {
                this.f23260d = new p007a4.j(iB);
            } else {
                this.f23260d = new p007a4.e();
            }
        }
        if (this.f23261e == null) {
            this.f23261e = new p007a4.i(this.f23266j.a());
        }
        if (this.f23262f == null) {
            this.f23262f = new p024b4.g(this.f23266j.d());
        }
        if (this.f23265i == null) {
            this.f23265i = new p024b4.f(context);
        }
        if (this.f23259c == null) {
            this.f23259c = new Z3.k(this.f23262f, this.f23265i, this.f23264h, this.f23263g, p040c4.a.T(), this.f23271o, this.f23272p);
        }
        List<com.bumptech.glide.request.g<Object>> list = this.f23273q;
        if (list == null) {
            this.f23273q = Collections.emptyList();
        } else {
            this.f23273q = Collections.unmodifiableList(list);
        }
        f fVarB = this.f23258b.b();
        return new com.bumptech.glide.c(context, this.f23259c, this.f23262f, this.f23260d, this.f23261e, new p(this.f23270n, fVarB), this.f23267k, this.f23268l, this.f23269m, this.f23257a, this.f23273q, fVarB);
    }

    void b(p.b bVar) {
        this.f23270n = bVar;
    }
}
