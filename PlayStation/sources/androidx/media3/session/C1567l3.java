package androidx.media3.session;

import T8.AbstractC1093y;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: androidx.media3.session.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaNotificationManager.java */
/* JADX INFO: loaded from: classes.dex */
final class C1567l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaSessionService f19286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1495c3.b f19287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1495c3.a f19288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.core.app.q f19289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f19290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Intent f19291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<C1575m3, com.google.common.util.concurrent.q<C1658x>> f19292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C1495c3 f19294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19295j;

    /* JADX INFO: renamed from: androidx.media3.session.l3$b */
    /* JADX INFO: compiled from: MediaNotificationManager.java */
    private static class b {
        public static void a(MediaSessionService mediaSessionService, boolean z10) {
            mediaSessionService.stopForeground(z10 ? 1 : 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.session.l3$c */
    /* JADX INFO: compiled from: MediaNotificationManager.java */
    static final class c implements C1658x.c, Z0.N.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final MediaSessionService f19298q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final C1575m3 f19299u;

        public c(MediaSessionService mediaSessionService, C1575m3 c1575m3) {
            this.f19298q = mediaSessionService;
            this.f19299u = c1575m3;
        }

        @Override // androidx.media3.session.C1658x.c
        public void I(C1658x c1658x, X6 x10) {
            this.f19298q.w(this.f19299u, false);
        }

        @Override // androidx.media3.session.C1658x.c
        public void a0(C1658x c1658x) {
            if (this.f19298q.n(this.f19299u)) {
                this.f19298q.x(this.f19299u);
            }
            this.f19298q.w(this.f19299u, false);
        }

        @Override // androidx.media3.session.C1658x.c
        public void d0(C1658x c1658x, List<C1483b> list) {
            this.f19298q.w(this.f19299u, false);
        }

        @Override // Z0.N.d
        public void e0(Z0.N n10, Z0.N.c cVar) {
            if (cVar.b(4, 5, 14, 0)) {
                this.f19298q.w(this.f19299u, false);
            }
        }

        public void k0(boolean z10) {
            if (z10) {
                this.f19298q.w(this.f19299u, false);
            }
        }
    }

    public C1567l3(MediaSessionService mediaSessionService, C1495c3.b bVar, C1495c3.a aVar) {
        this.f19286a = mediaSessionService;
        this.f19287b = bVar;
        this.f19288c = aVar;
        this.f19289d = androidx.core.app.q.i(mediaSessionService);
        final Handler handler = new Handler(Looper.getMainLooper());
        this.f19290e = new Executor() { // from class: androidx.media3.session.d3
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                p037c1.S.l1(handler, runnable);
            }
        };
        this.f19291f = new Intent(mediaSessionService, mediaSessionService.getClass());
        this.f19292g = new HashMap();
        this.f19295j = false;
    }

    @SuppressLint({"InlinedApi"})
    private void A(C1495c3 c1495c3) {
        androidx.core.content.b.p(this.f19286a, this.f19291f);
        p037c1.S.y1(this.f19286a, c1495c3.f19104a, c1495c3.f19105b, 2, "mediaPlayback");
        this.f19295j = true;
    }

    private void B(boolean z10) {
        int i10 = p037c1.S.f22447a;
        if (i10 >= 24) {
            b.a(this.f19286a, z10);
        } else {
            this.f19286a.stopForeground(z10 || i10 < 21);
        }
        this.f19295j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void r(C1575m3 c1575m3, C1495c3 c1495c3, boolean z10) {
        if (p037c1.S.f22447a >= 21) {
            c1495c3.f19105b.extras.putParcelable("android.mediaSession", (MediaSession.Token) c1575m3.l().e().i());
        }
        this.f19294i = c1495c3;
        if (z10) {
            A(c1495c3);
        } else {
            this.f19289d.o(c1495c3.f19104a, c1495c3.f19105b);
            t(false);
        }
    }

    private C1658x j(C1575m3 c1575m3) {
        com.google.common.util.concurrent.q<C1658x> qVar = this.f19292g.get(c1575m3);
        if (qVar == null || !qVar.isDone()) {
            return null;
        }
        try {
            return (C1658x) com.google.common.util.concurrent.k.b(qVar);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void l(com.google.common.util.concurrent.q qVar, c cVar, C1575m3 c1575m3) {
        try {
            C1658x c1658x = (C1658x) qVar.get(0L, TimeUnit.MILLISECONDS);
            cVar.k0(z(c1575m3));
            c1658x.F(cVar);
        } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
            this.f19286a.x(c1575m3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(C1575m3 c1575m3, final String str, final Bundle bundle, final C1658x c1658x) {
        if (this.f19287b.b(c1575m3, str, bundle)) {
            return;
        }
        this.f19290e.execute(new Runnable() { // from class: androidx.media3.session.g3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19189q.n(c1658x, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(final int i10, final C1575m3 c1575m3, final C1495c3 c1495c3) {
        this.f19290e.execute(new Runnable() { // from class: androidx.media3.session.k3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19257q.p(i10, c1575m3, c1495c3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(final C1575m3 c1575m3, AbstractC1093y abstractC1093y, C1495c3.b.a aVar, final boolean z10) {
        final C1495c3 c1495c3A = this.f19287b.a(c1575m3, abstractC1093y, this.f19288c, aVar);
        this.f19290e.execute(new Runnable() { // from class: androidx.media3.session.j3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19242q.r(c1575m3, c1495c3A, z10);
            }
        });
    }

    private void t(boolean z10) {
        C1495c3 c1495c3;
        List<C1575m3> listL = this.f19286a.l();
        for (int i10 = 0; i10 < listL.size(); i10++) {
            if (y(listL.get(i10), false)) {
                return;
            }
        }
        B(z10);
        if (!z10 || (c1495c3 = this.f19294i) == null) {
            return;
        }
        this.f19289d.b(c1495c3.f19104a);
        this.f19293h++;
        this.f19294i = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void p(int i10, C1575m3 c1575m3, C1495c3 c1495c3) {
        if (i10 == this.f19293h) {
            r(c1575m3, c1495c3, y(c1575m3, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void n(C1658x c1658x, String str, Bundle bundle) {
        W6 next;
        T8.e0<W6> it = c1658x.f1().f18974a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.f18956a == 0 && next.f18957b.equals(str)) {
                break;
            }
        }
        if (next == null || !c1658x.f1().c(next)) {
            return;
        }
        com.google.common.util.concurrent.k.a(c1658x.o1(new W6(str, bundle), Bundle.EMPTY), new a(str), com.google.common.util.concurrent.t.a());
    }

    private boolean z(C1575m3 c1575m3) {
        C1658x c1658xJ = j(c1575m3);
        return (c1658xJ == null || c1658xJ.w0().u() || c1658xJ.b() == 1) ? false : true;
    }

    public void C(final C1575m3 c1575m3, final boolean z10) {
        C1658x c1658x;
        if (!this.f19286a.n(c1575m3) || !z(c1575m3)) {
            t(true);
            return;
        }
        final int i10 = this.f19293h + 1;
        this.f19293h = i10;
        com.google.common.util.concurrent.q<C1658x> qVar = this.f19292g.get(c1575m3);
        if (qVar == null || !qVar.isDone()) {
            c1658x = null;
        } else {
            try {
                c1658x = (C1658x) com.google.common.util.concurrent.k.b(qVar);
            } catch (ExecutionException unused) {
                c1658x = null;
            }
        }
        final AbstractC1093y<C1483b> abstractC1093yG1 = c1658x != null ? c1658x.g1() : AbstractC1093y.z();
        final C1495c3.b.a aVar = new C1495c3.b.a() { // from class: androidx.media3.session.h3
            @Override // androidx.media3.session.C1495c3.b.a
            public final void a(C1495c3 c1495c3) {
                this.f19217a.q(i10, c1575m3, c1495c3);
            }
        };
        p037c1.S.l1(new Handler(c1575m3.i().V0()), new Runnable() { // from class: androidx.media3.session.i3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19228q.s(c1575m3, abstractC1093yG1, aVar, z10);
            }
        });
    }

    public void i(final C1575m3 c1575m3) {
        if (this.f19292g.containsKey(c1575m3)) {
            return;
        }
        final c cVar = new c(this.f19286a, c1575m3);
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
        final com.google.common.util.concurrent.q<C1658x> qVarB = new C1658x.a(this.f19286a, c1575m3.n()).e(bundle).f(cVar).d(Looper.getMainLooper()).b();
        this.f19292g.put(c1575m3, qVarB);
        qVarB.d(new Runnable() { // from class: androidx.media3.session.f3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19165q.l(qVarB, cVar, c1575m3);
            }
        }, this.f19290e);
    }

    public boolean k() {
        return this.f19295j;
    }

    public void u(final C1575m3 c1575m3, final String str, final Bundle bundle) {
        final C1658x c1658xJ = j(c1575m3);
        if (c1658xJ == null) {
            return;
        }
        p037c1.S.l1(new Handler(c1575m3.i().V0()), new Runnable() { // from class: androidx.media3.session.e3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19148q.o(c1575m3, str, bundle, c1658xJ);
            }
        });
    }

    public void w(C1575m3 c1575m3) {
        com.google.common.util.concurrent.q<C1658x> qVarRemove = this.f19292g.remove(c1575m3);
        if (qVarRemove != null) {
            C1658x.m1(qVarRemove);
        }
    }

    boolean y(C1575m3 c1575m3, boolean z10) {
        C1658x c1658xJ = j(c1575m3);
        return c1658xJ != null && (c1658xJ.w() || z10) && (c1658xJ.b() == 3 || c1658xJ.b() == 2);
    }

    /* JADX INFO: renamed from: androidx.media3.session.l3$a */
    /* JADX INFO: compiled from: MediaNotificationManager.java */
    class a implements com.google.common.util.concurrent.j<a7> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19296a;

        a(String str) {
            this.f19296a = str;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            p037c1.r.j("MediaNtfMng", "custom command " + this.f19296a + " produced an error: " + th.getMessage(), th);
        }

        @Override // com.google.common.util.concurrent.j
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(a7 a7Var) {
        }
    }
}
