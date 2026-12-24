package com.google.firebase.installations;

import M7.C0860j;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.firebase.installations.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p029b9.w;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements p214n9.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f28621m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f28622n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y8.e f28623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p259q9.c f28624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p244p9.c f28625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f28626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w<p244p9.b> f28627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p214n9.g f28628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f28629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f28630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f28631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f28632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set<p229o9.a> f28633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<h> f28634l;

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f28635a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f28635a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f28637b;

        static {
            int[] iArr = new int[q9.f.b.values().length];
            f28637b = iArr;
            try {
                iArr[q9.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28637b[q9.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28637b[q9.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[q9.d.b.values().length];
            f28636a = iArr2;
            try {
                iArr2[q9.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28636a[q9.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(final Y8.e eVar, p199m9.b<p169k9.i> bVar, ExecutorService executorService, Executor executor) {
        this(executorService, executor, eVar, new p259q9.c(eVar.l(), bVar), new p244p9.c(eVar), i.c(), new w(new p199m9.b() { // from class: n9.a
            @Override // p199m9.b
            public final Object get() {
                return c.x(eVar);
            }
        }), new p214n9.g());
    }

    private p244p9.d A(p244p9.d dVar) throws d {
        p259q9.d dVarD = this.f28624b.d(l(), dVar.d(), s(), m(), (dVar.d() == null || dVar.d().length() != 11) ? null : o().i());
        int i10 = b.f28636a[dVarD.e().ordinal()];
        if (i10 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f28626d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
    }

    private void B(Exception exc) {
        synchronized (this.f28629g) {
            try {
                Iterator<h> it = this.f28634l.iterator();
                while (it.hasNext()) {
                    if (it.next().b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void C(p244p9.d dVar) {
        synchronized (this.f28629g) {
            try {
                Iterator<h> it = this.f28634l.iterator();
                while (it.hasNext()) {
                    if (it.next().a(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void D(String str) {
        this.f28632j = str;
    }

    private synchronized void E(p244p9.d dVar, p244p9.d dVar2) {
        if (this.f28633k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<p229o9.a> it = this.f28633k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    private AbstractC3022l<g> f() {
        C3023m c3023m = new C3023m();
        h(new e(this.f28626d, c3023m));
        return c3023m.a();
    }

    private AbstractC3022l<String> g() {
        C3023m c3023m = new C3023m();
        h(new f(c3023m));
        return c3023m.a();
    }

    private void h(h hVar) {
        synchronized (this.f28629g) {
            this.f28634l.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void u(boolean z10) {
        p244p9.d dVarA;
        p244p9.d dVarQ = q();
        try {
            if (dVarQ.i() || dVarQ.l()) {
                dVarA = A(dVarQ);
            } else {
                if (!z10 && !this.f28626d.f(dVarQ)) {
                    return;
                }
                dVarA = k(dVarQ);
            }
            t(dVarA);
            E(dVarQ, dVarA);
            if (dVarA.k()) {
                D(dVarA.d());
            }
            if (dVarA.i()) {
                B(new d(d.a.BAD_CONFIG));
            } else if (dVarA.j()) {
                B(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                C(dVarA);
            }
        } catch (d e10) {
            B(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void w(final boolean z10) {
        p244p9.d dVarR = r();
        if (z10) {
            dVarR = dVarR.p();
        }
        C(dVarR);
        this.f28631i.execute(new Runnable() { // from class: n9.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f40809q.u(z10);
            }
        });
    }

    private p244p9.d k(p244p9.d dVar) throws d {
        p259q9.f fVarE = this.f28624b.e(l(), dVar.d(), s(), dVar.f());
        int i10 = b.f28637b[fVarE.b().ordinal()];
        if (i10 == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f28626d.b());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        D(null);
        return dVar.r();
    }

    private synchronized String n() {
        return this.f28632j;
    }

    private p244p9.b o() {
        return this.f28627e.get();
    }

    public static c p(Y8.e eVar) {
        C0860j.b(eVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) eVar.j(p214n9.e.class);
    }

    private p244p9.d q() {
        p244p9.d dVarD;
        synchronized (f28621m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f28623a.l(), "generatefid.lock");
                try {
                    dVarD = this.f28625c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private p244p9.d r() {
        p244p9.d dVarD;
        synchronized (f28621m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f28623a.l(), "generatefid.lock");
                try {
                    dVarD = this.f28625c.d();
                    if (dVarD.j()) {
                        dVarD = this.f28625c.b(dVarD.t(z(dVarD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private void t(p244p9.d dVar) {
        synchronized (f28621m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f28623a.l(), "generatefid.lock");
                try {
                    this.f28625c.b(dVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        w(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p244p9.b x(Y8.e eVar) {
        return new p244p9.b(eVar);
    }

    private void y() {
        C0860j.g(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0860j.g(s(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0860j.g(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0860j.b(i.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0860j.b(i.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String z(p244p9.d dVar) {
        if ((!this.f28623a.p().equals("CHIME_ANDROID_SDK") && !this.f28623a.x()) || !dVar.m()) {
            return this.f28628f.a();
        }
        String strF = o().f();
        return TextUtils.isEmpty(strF) ? this.f28628f.a() : strF;
    }

    @Override // p214n9.e
    public AbstractC3022l<g> a(final boolean z10) {
        y();
        AbstractC3022l<g> abstractC3022lF = f();
        this.f28630h.execute(new Runnable() { // from class: n9.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f40807q.w(z10);
            }
        });
        return abstractC3022lF;
    }

    @Override // p214n9.e
    public AbstractC3022l<String> getId() {
        y();
        String strN = n();
        if (strN != null) {
            return C3025o.f(strN);
        }
        AbstractC3022l<String> abstractC3022lG = g();
        this.f28630h.execute(new Runnable() { // from class: n9.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f40806q.v();
            }
        });
        return abstractC3022lG;
    }

    String l() {
        return this.f28623a.q().b();
    }

    String m() {
        return this.f28623a.q().c();
    }

    String s() {
        return this.f28623a.q().g();
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(ExecutorService executorService, Executor executor, Y8.e eVar, p259q9.c cVar, p244p9.c cVar2, i iVar, w<p244p9.b> wVar, p214n9.g gVar) {
        this.f28629g = new Object();
        this.f28633k = new HashSet();
        this.f28634l = new ArrayList();
        this.f28623a = eVar;
        this.f28624b = cVar;
        this.f28625c = cVar2;
        this.f28626d = iVar;
        this.f28627e = wVar;
        this.f28628f = gVar;
        this.f28630h = executorService;
        this.f28631i = executor;
    }
}
