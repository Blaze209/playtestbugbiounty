package com.google.firebase.messaging;

import K7.C0795a;
import M7.C0860j;
import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;
import p213n8.InterfaceC3018h;
import p213n8.InterfaceC3021k;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static c0 f28666n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static ScheduledExecutorService f28668p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y8.e f28669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p184l9.a f28670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f28671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F f28672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X f28673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f28674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f28675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f28676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC3022l<h0> f28677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final K f28678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f28679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f28680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f28665m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static p199m9.b<p242p7.i> f28667o = new p199m9.b() { // from class: com.google.firebase.messaging.p
        @Override // p199m9.b
        public final Object get() {
            return FirebaseMessaging.N();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p154j9.d f28681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p154j9.b<Y8.b> f28683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f28684d;

        a(p154j9.d dVar) {
            this.f28681a = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(p154j9.a aVar) {
            if (c()) {
                FirebaseMessaging.this.W();
            }
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextL = FirebaseMessaging.this.f28669a.l();
            SharedPreferences sharedPreferences = contextL.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextL.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextL.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f28682b) {
                    return;
                }
                Boolean boolE = e();
                this.f28684d = boolE;
                if (boolE == null) {
                    p154j9.b<Y8.b> bVar = new p154j9.b() { // from class: com.google.firebase.messaging.C
                        @Override // p154j9.b
                        public final void a(p154j9.a aVar) {
                            this.f28656a.d(aVar);
                        }
                    };
                    this.f28683c = bVar;
                    this.f28681a.c(Y8.b.class, bVar);
                }
                this.f28682b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f28684d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f28669a.w();
        }

        synchronized void f(boolean z10) {
            try {
                b();
                p154j9.b<Y8.b> bVar = this.f28683c;
                if (bVar != null) {
                    this.f28681a.a(Y8.b.class, bVar);
                    this.f28683c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.f28669a.l().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z10);
                editorEdit.apply();
                if (z10) {
                    FirebaseMessaging.this.W();
                }
                this.f28684d = Boolean.valueOf(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    FirebaseMessaging(Y8.e eVar, p184l9.a aVar, p199m9.b<p334v9.i> bVar, p199m9.b<p169k9.j> bVar2, p214n9.e eVar2, p199m9.b<p242p7.i> bVar3, p154j9.d dVar) {
        this(eVar, aVar, bVar, bVar2, eVar2, bVar3, dVar, new K(eVar.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void M() {
        Q.c(this.f28671c);
        T.g(this.f28671c, this.f28672d, U());
        if (U()) {
            z();
        }
    }

    private void B(String str) {
        if ("[DEFAULT]".equals(this.f28669a.p())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f28669a.p());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C2059m(this.f28671c).k(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC3022l E(String str, c0.a aVar, String str2) {
        u(this.f28671c).g(v(), str, str2, this.f28678j.a());
        if (aVar == null || !str2.equals(aVar.f28781a)) {
            B(str2);
        }
        return C3025o.f(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC3022l F(final String str, final c0.a aVar) {
        return this.f28672d.g().p(this.f28676h, new InterfaceC3021k() { // from class: com.google.firebase.messaging.s
            @Override // p213n8.InterfaceC3021k
            public final AbstractC3022l a(Object obj) {
                return this.f28860a.E(str, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(C3023m c3023m) {
        try {
            this.f28670b.a(K.c(this.f28669a), "FCM");
            c3023m.c(null);
        } catch (Exception e10) {
            c3023m.b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(C3023m c3023m) {
        try {
            C3025o.a(this.f28672d.c());
            u(this.f28671c).d(v(), K.c(this.f28669a));
            c3023m.c(null);
        } catch (Exception e10) {
            c3023m.b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(C3023m c3023m) {
        try {
            c3023m.c(o());
        } catch (Exception e10) {
            c3023m.b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(C0795a c0795a) {
        if (c0795a != null) {
            J.v(c0795a.i());
            z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        if (C()) {
            W();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(h0 h0Var) {
        if (C()) {
            h0Var.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p242p7.i N() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC3022l O(String str, h0 h0Var) {
        return h0Var.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC3022l P(String str, h0 h0Var) {
        return h0Var.u(str);
    }

    private boolean U() {
        Q.c(this.f28671c);
        if (!Q.d(this.f28671c)) {
            return false;
        }
        if (this.f28669a.j(Z8.a.class) != null) {
            return true;
        }
        return J.a() && f28667o != null;
    }

    private synchronized void V() {
        if (!this.f28679k) {
            Y(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        p184l9.a aVar = this.f28670b;
        if (aVar != null) {
            aVar.c();
        } else if (Z(x())) {
            V();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(Y8.e eVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) eVar.j(FirebaseMessaging.class);
        C0860j.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static synchronized FirebaseMessaging t() {
        return getInstance(Y8.e.n());
    }

    private static synchronized c0 u(Context context) {
        try {
            if (f28666n == null) {
                f28666n = new c0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f28666n;
    }

    private String v() {
        return "[DEFAULT]".equals(this.f28669a.p()) ? "" : this.f28669a.r();
    }

    public static p242p7.i y() {
        return f28667o.get();
    }

    private void z() {
        this.f28672d.f().f(this.f28675g, new InterfaceC3018h() { // from class: com.google.firebase.messaging.B
            @Override // p213n8.InterfaceC3018h
            public final void onSuccess(Object obj) {
                this.f28655a.J((C0795a) obj);
            }
        });
    }

    public boolean C() {
        return this.f28674f.c();
    }

    boolean D() {
        return this.f28678j.g();
    }

    @Deprecated
    public void Q(U u10) {
        if (TextUtils.isEmpty(u10.y())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra("app", PendingIntent.getBroadcast(this.f28671c, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        u10.A(intent);
        this.f28671c.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void R(boolean z10) {
        this.f28674f.f(z10);
    }

    public void S(boolean z10) {
        J.y(z10);
        T.g(this.f28671c, this.f28672d, U());
    }

    synchronized void T(boolean z10) {
        this.f28679k = z10;
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC3022l<Void> X(final String str) {
        return this.f28677i.q(new InterfaceC3021k() { // from class: com.google.firebase.messaging.A
            @Override // p213n8.InterfaceC3021k
            public final AbstractC3022l a(Object obj) {
                return FirebaseMessaging.O(str, (h0) obj);
            }
        });
    }

    synchronized void Y(long j10) {
        r(new d0(this, Math.min(Math.max(30L, 2 * j10), f28665m)), j10);
        this.f28679k = true;
    }

    boolean Z(c0.a aVar) {
        return aVar == null || aVar.b(this.f28678j.a());
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC3022l<Void> a0(final String str) {
        return this.f28677i.q(new InterfaceC3021k() { // from class: com.google.firebase.messaging.q
            @Override // p213n8.InterfaceC3021k
            public final AbstractC3022l a(Object obj) {
                return FirebaseMessaging.P(str, (h0) obj);
            }
        });
    }

    String o() throws IOException {
        p184l9.a aVar = this.f28670b;
        if (aVar != null) {
            try {
                return (String) C3025o.a(aVar.b());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final c0.a aVarX = x();
        if (!Z(aVarX)) {
            return aVarX.f28781a;
        }
        final String strC = K.c(this.f28669a);
        try {
            return (String) C3025o.a(this.f28673e.b(strC, new X.a() { // from class: com.google.firebase.messaging.r
                @Override // com.google.firebase.messaging.X.a
                public final AbstractC3022l start() {
                    return this.f28857a.F(strC, aVarX);
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public AbstractC3022l<Void> p() {
        if (this.f28670b != null) {
            final C3023m c3023m = new C3023m();
            this.f28675g.execute(new Runnable() { // from class: com.google.firebase.messaging.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28865q.G(c3023m);
                }
            });
            return c3023m.a();
        }
        if (x() == null) {
            return C3025o.f(null);
        }
        final C3023m c3023m2 = new C3023m();
        C2060n.e().execute(new Runnable() { // from class: com.google.firebase.messaging.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f28867q.H(c3023m2);
            }
        });
        return c3023m2.a();
    }

    public boolean q() {
        return J.a();
    }

    @SuppressLint({"ThreadPoolCreation"})
    void r(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f28668p == null) {
                    f28668p = new ScheduledThreadPoolExecutor(1, new U7.b("TAG"));
                }
                f28668p.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context s() {
        return this.f28671c;
    }

    public AbstractC3022l<String> w() {
        p184l9.a aVar = this.f28670b;
        if (aVar != null) {
            return aVar.b();
        }
        final C3023m c3023m = new C3023m();
        this.f28675g.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f28863q.I(c3023m);
            }
        });
        return c3023m.a();
    }

    c0.a x() {
        return u(this.f28671c).e(v(), K.c(this.f28669a));
    }

    FirebaseMessaging(Y8.e eVar, p184l9.a aVar, p199m9.b<p334v9.i> bVar, p199m9.b<p169k9.j> bVar2, p214n9.e eVar2, p199m9.b<p242p7.i> bVar3, p154j9.d dVar, K k10) {
        this(eVar, aVar, bVar3, dVar, k10, new F(eVar, k10, bVar, bVar2, eVar2), C2060n.f(), C2060n.c(), C2060n.b());
    }

    FirebaseMessaging(Y8.e eVar, p184l9.a aVar, p199m9.b<p242p7.i> bVar, p154j9.d dVar, K k10, F f10, Executor executor, Executor executor2, Executor executor3) {
        this.f28679k = false;
        f28667o = bVar;
        this.f28669a = eVar;
        this.f28670b = aVar;
        this.f28674f = new a(dVar);
        Context contextL = eVar.l();
        this.f28671c = contextL;
        C2061o c2061o = new C2061o();
        this.f28680l = c2061o;
        this.f28678j = k10;
        this.f28672d = f10;
        this.f28673e = new X(executor);
        this.f28675g = executor2;
        this.f28676h = executor3;
        Context contextL2 = eVar.l();
        if (contextL2 instanceof Application) {
            ((Application) contextL2).registerActivityLifecycleCallbacks(c2061o);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextL2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.d(new p184l9.a.InterfaceC0445a() { // from class: com.google.firebase.messaging.w
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f28870q.K();
            }
        });
        AbstractC3022l<h0> abstractC3022lF = h0.f(this, k10, f10, contextL, C2060n.g());
        this.f28677i = abstractC3022lF;
        abstractC3022lF.f(executor2, new InterfaceC3018h() { // from class: com.google.firebase.messaging.y
            @Override // p213n8.InterfaceC3018h
            public final void onSuccess(Object obj) {
                this.f28871a.L((h0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f28872q.M();
            }
        });
    }
}
