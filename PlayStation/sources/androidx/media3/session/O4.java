package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaSessionLegacyStub.java */
/* JADX INFO: loaded from: classes.dex */
class O4 extends MediaSessionCompat.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f18593r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1523g<androidx.media3.session.legacy.m.e> f18594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L3 f18595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.session.legacy.m f18596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f18597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f18598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MediaSessionCompat f18599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f18600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ComponentName f18601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private androidx.media3.session.legacy.t f18602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile long f18603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.common.util.concurrent.j<Bitmap> f18604p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18605q;

    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    private static final class c {
        public static void a(MediaSessionCompat mediaSessionCompat, ComponentName componentName) {
            ((MediaSession) C1774a.f(mediaSessionCompat.d())).setMediaButtonBroadcastReceiver(componentName);
        }
    }

    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    private static class d extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1523g<androidx.media3.session.legacy.m.e> f18612a;

        public d(Looper looper, C1523g<androidx.media3.session.legacy.m.e> c1523g) {
            super(looper);
            this.f18612a = c1523g;
        }

        public void a(C1575m3.g gVar, long j10) {
            removeMessages(1001, gVar);
            sendMessageDelayed(obtainMessage(1001, gVar), j10);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1575m3.g gVar = (C1575m3.g) message.obj;
            if (this.f18612a.n(gVar)) {
                try {
                    ((C1575m3.f) C1774a.j(gVar.c())).v(0);
                } catch (RemoteException unused) {
                }
                this.f18612a.v(gVar);
            }
        }
    }

    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    private static final class e implements C1575m3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.session.legacy.m.e f18613a;

        public e(androidx.media3.session.legacy.m.e eVar) {
            this.f18613a = eVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != e.class) {
                return false;
            }
            return p037c1.S.f(this.f18613a, ((e) obj).f18613a);
        }

        public int hashCode() {
            return p340w0.b.b(this.f18613a);
        }
    }

    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    private final class g extends BroadcastReceiver {
        private g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            KeyEvent keyEvent;
            if (p037c1.S.f(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
                Uri data = intent.getData();
                if (p037c1.S.f(data, data) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                    O4.this.f18599k.b().c(keyEvent);
                }
            }
        }

        /* synthetic */ g(O4 o10, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    interface h {
        void a(C1575m3.g gVar);
    }

    static {
        f18593r = p037c1.S.f22447a >= 31 ? 33554432 : 0;
    }

    public O4(L3 l10, Uri uri, Handler handler) {
        ComponentName componentNameB0;
        boolean z10;
        PendingIntent broadcast;
        this.f18595g = l10;
        Context contextU = l10.U();
        this.f18596h = androidx.media3.session.legacy.m.a(contextU);
        this.f18597i = new f();
        C1523g<androidx.media3.session.legacy.m.e> c1523g = new C1523g<>(l10);
        this.f18594f = c1523g;
        this.f18603o = 300000L;
        this.f18598j = new d(l10.S().getLooper(), c1523g);
        ComponentName componentNameL1 = l1(contextU);
        this.f18601m = componentNameL1;
        if (componentNameL1 == null || p037c1.S.f22447a < 31) {
            componentNameB0 = B0(contextU, "androidx.media3.session.MediaLibraryService");
            componentNameB0 = componentNameB0 == null ? B0(contextU, "androidx.media3.session.MediaSessionService") : componentNameB0;
            z10 = (componentNameB0 == null || componentNameB0.equals(componentNameL1)) ? false : true;
        } else {
            z10 = false;
            componentNameB0 = componentNameL1;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        a aVar = null;
        if (componentNameB0 == null) {
            g gVar = new g(this, aVar);
            this.f18600l = gVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme((String) p037c1.S.l(uri.getScheme()));
            p037c1.S.o1(contextU, gVar, intentFilter);
            intent.setPackage(contextU.getPackageName());
            broadcast = PendingIntent.getBroadcast(contextU, 0, intent, f18593r);
            componentNameB0 = new ComponentName(contextU, contextU.getClass());
        } else {
            intent.setComponent(componentNameB0);
            if (z10) {
                broadcast = p037c1.S.f22447a >= 26 ? PendingIntent.getForegroundService(contextU, 0, intent, f18593r) : PendingIntent.getService(contextU, 0, intent, f18593r);
            } else {
                broadcast = PendingIntent.getBroadcast(contextU, 0, intent, f18593r);
            }
            this.f18600l = null;
        }
        String strJoin = TextUtils.join(".", new String[]{"androidx.media3.session.id", l10.W()});
        int i10 = p037c1.S.f22447a;
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(contextU, strJoin, i10 < 31 ? componentNameB0 : null, i10 >= 31 ? null : broadcast, l10.e0().c());
        this.f18599k = mediaSessionCompat;
        if (i10 >= 31 && componentNameL1 != null) {
            c.a(mediaSessionCompat, componentNameL1);
        }
        PendingIntent pendingIntentB0 = l10.b0();
        if (pendingIntentB0 != null) {
            mediaSessionCompat.u(pendingIntentB0);
        }
        mediaSessionCompat.j(this, handler);
    }

    private static ComponentName B0(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    private void E0(final Z0.A a10, final boolean z10) {
        u0(31, new h() { // from class: androidx.media3.session.z4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19908a.M0(a10, z10, gVar);
            }
        }, this.f18599k.c(), false);
    }

    private void F0(final androidx.media3.session.legacy.i iVar, final int i10) {
        if (iVar != null) {
            if (i10 == -1 || i10 >= 0) {
                u0(20, new h() { // from class: androidx.media3.session.p4
                    @Override // androidx.media3.session.O4.h
                    public final void a(C1575m3.g gVar) {
                        this.f19749a.N0(iVar, i10, gVar);
                    }
                }, this.f18599k.c(), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H0() {
        N6 n6A0 = this.f18595g.a0();
        return n6A0.k1().c(17) && n6A0.u().c(17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I0(h hVar, C1575m3.g gVar) {
        try {
            hVar.a(gVar);
        } catch (RemoteException e10) {
            p037c1.r.j("MediaSessionLegacyStub", "Exception in " + gVar, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(int i10, androidx.media3.session.legacy.m.e eVar, final h hVar, boolean z10) {
        if (this.f18595g.l0()) {
            return;
        }
        if (!this.f18599k.g()) {
            p037c1.r.i("MediaSessionLegacyStub", "Ignore incoming player command before initialization. command=" + i10 + ", pid=" + eVar.b());
            return;
        }
        final C1575m3.g gVarT1 = t1(eVar);
        if (gVarT1 == null) {
            return;
        }
        if (!this.f18594f.o(gVarT1, i10)) {
            if (i10 != 1 || this.f18595g.a0().w()) {
                return;
            }
            p037c1.r.i("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        if (this.f18595g.P0(gVarT1, i10) != 0) {
            return;
        }
        this.f18595g.I(gVarT1, new Runnable() { // from class: androidx.media3.session.D4
            @Override // java.lang.Runnable
            public final void run() {
                O4.I0(hVar, gVarT1);
            }
        }).run();
        if (z10) {
            this.f18595g.Q0(gVarT1, new Z0.N.b.a().a(i10).f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(W6 w10, int i10, androidx.media3.session.legacy.m.e eVar, h hVar) {
        if (this.f18595g.l0()) {
            return;
        }
        if (!this.f18599k.g()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Ignore incoming session command before initialization. command=");
            sb2.append(w10 == null ? Integer.valueOf(i10) : w10.f18957b);
            sb2.append(", pid=");
            sb2.append(eVar.b());
            p037c1.r.i("MediaSessionLegacyStub", sb2.toString());
            return;
        }
        C1575m3.g gVarT1 = t1(eVar);
        if (gVarT1 == null) {
            return;
        }
        if (w10 != null) {
            if (!this.f18594f.q(gVarT1, w10)) {
                return;
            }
        } else if (!this.f18594f.p(gVarT1, i10)) {
            return;
        }
        try {
            hVar.a(gVarT1);
        } catch (RemoteException e10) {
            p037c1.r.j("MediaSessionLegacyStub", "Exception in " + gVarT1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(C1575m3.g gVar) {
        p037c1.S.F0(this.f18595g.a0(), this.f18595g.c1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(Z0.A a10, boolean z10, C1575m3.g gVar) {
        com.google.common.util.concurrent.k.a(this.f18595g.S0(gVar, AbstractC1093y.A(a10), -1, -9223372036854775807L), new a(gVar, z10), com.google.common.util.concurrent.t.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(androidx.media3.session.legacy.i iVar, int i10, C1575m3.g gVar) {
        if (TextUtils.isEmpty(iVar.r())) {
            p037c1.r.i("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
        } else {
            com.google.common.util.concurrent.k.a(this.f18595g.H0(gVar, AbstractC1093y.A(C1579n.v(iVar))), new b(gVar, i10), com.google.common.util.concurrent.t.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(W6 w10, Bundle bundle, ResultReceiver resultReceiver, C1575m3.g gVar) {
        L3 l10 = this.f18595g;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        com.google.common.util.concurrent.q<a7> qVarJ0 = l10.J0(gVar, w10, bundle);
        if (resultReceiver != null) {
            n1(resultReceiver, qVarJ0);
        } else {
            G0(qVarJ0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(W6 w10, Bundle bundle, C1575m3.g gVar) {
        L3 l10 = this.f18595g;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        G0(l10.J0(gVar, w10, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0(C1575m3.g gVar) {
        this.f18595g.a0().E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(C1575m3.g gVar) {
        p037c1.S.D0(this.f18595g.a0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(C1575m3.g gVar) {
        this.f18595g.h0(gVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(C1575m3.g gVar) {
        this.f18595g.a0().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(androidx.media3.session.legacy.i iVar, C1575m3.g gVar) {
        String strR = iVar.r();
        if (TextUtils.isEmpty(strR)) {
            p037c1.r.i("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
            return;
        }
        N6 n6A0 = this.f18595g.a0();
        if (!n6A0.S0(17)) {
            p037c1.r.i("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
            return;
        }
        Z0.Y yW0 = n6A0.w0();
        Z0.Y.d dVar = new Z0.Y.d();
        for (int i10 = 0; i10 < yW0.t(); i10++) {
            if (TextUtils.equals(yW0.r(i10, dVar).f12029c.f11672a, strR)) {
                n6A0.T(i10);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(C1575m3.g gVar) {
        this.f18595g.a0().F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(long j10, C1575m3.g gVar) {
        this.f18595g.a0().j(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(float f10, C1575m3.g gVar) {
        this.f18595g.a0().d(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0(Z0.Q q10, C1575m3.g gVar) {
        Z0.A aN1 = this.f18595g.a0().n1();
        if (aN1 == null) {
            return;
        }
        G0(this.f18595g.U0(gVar, aN1.f11672a, q10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(int i10, C1575m3.g gVar) {
        this.f18595g.a0().f(C1579n.U(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(int i10, C1575m3.g gVar) {
        this.f18595g.a0().y(C1579n.a0(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(C1575m3.g gVar) {
        this.f18595g.a0().D0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1(C1575m3.g gVar) {
        this.f18595g.a0().f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(C1575m3.g gVar) {
        this.f18595g.a0().W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(C1575m3.g gVar) {
        this.f18595g.a0().H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(long j10, C1575m3.g gVar) {
        this.f18595g.a0().Z((int) j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g1(C1575m3.g gVar) {
        this.f18595g.a0().stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void h1(com.google.common.util.concurrent.q qVar, ResultReceiver resultReceiver) {
        a7 a7Var;
        try {
            a7Var = (a7) C1774a.g((a7) qVar.get(), "SessionResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            p037c1.r.j("MediaSessionLegacyStub", "Custom command failed", e);
            a7Var = new a7(-1);
        } catch (CancellationException e11) {
            p037c1.r.j("MediaSessionLegacyStub", "Custom command cancelled", e11);
            a7Var = new a7(1);
        } catch (ExecutionException e12) {
            e = e12;
            p037c1.r.j("MediaSessionLegacyStub", "Custom command failed", e);
            a7Var = new a7(-1);
        }
        resultReceiver.send(a7Var.f19058a, a7Var.f19059b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i1(N6 n10) {
        this.f18599k.n(n10.e1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(N6 n10) {
        this.f18599k.n(n10.e1());
        this.f18597i.K(n10.u().c(17) ? n10.w0() : Z0.Y.f11991a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1(N6 n10) {
        int i10 = n10.S0(20) ? 4 : 0;
        if (this.f18605q != i10) {
            this.f18605q = i10;
            this.f18599k.k(i10);
        }
    }

    private static ComponentName l1(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            return new ComponentName(activityInfo.packageName, activityInfo.name);
        }
        if (listQueryBroadcastReceivers.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + listQueryBroadcastReceivers.size());
    }

    private static void n1(final ResultReceiver resultReceiver, final com.google.common.util.concurrent.q<a7> qVar) {
        qVar.d(new Runnable() { // from class: androidx.media3.session.E4
            @Override // java.lang.Runnable
            public final void run() {
                O4.h1(qVar, resultReceiver);
            }
        }, com.google.common.util.concurrent.t.a());
    }

    private static void o1(MediaSessionCompat mediaSessionCompat, PendingIntent pendingIntent) {
        mediaSessionCompat.l(pendingIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p1(MediaSessionCompat mediaSessionCompat, androidx.media3.session.legacy.j jVar) {
        mediaSessionCompat.m(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q1(MediaSessionCompat mediaSessionCompat, List<MediaSessionCompat.h> list) {
        mediaSessionCompat.q(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r1(MediaSessionCompat mediaSessionCompat, CharSequence charSequence) {
        if (!H0()) {
            charSequence = null;
        }
        mediaSessionCompat.r(charSequence);
    }

    private static Z0.A t0(String str, Uri uri, String str2, Bundle bundle) {
        Z0.A.c cVar = new Z0.A.c();
        if (str == null) {
            str = "";
        }
        return cVar.c(str).e(new Z0.A.i.a().f(uri).g(str2).e(bundle).d()).a();
    }

    private C1575m3.g t1(androidx.media3.session.legacy.m.e eVar) {
        C1575m3.g gVarK = this.f18594f.k(eVar);
        if (gVarK == null) {
            e eVar2 = new e(eVar);
            C1575m3.g gVar = new C1575m3.g(eVar, 0, 0, this.f18596h.b(eVar), eVar2, Bundle.EMPTY);
            C1575m3.e eVarI0 = this.f18595g.I0(gVar);
            if (!eVarI0.f19651a) {
                try {
                    eVar2.v(0);
                    return null;
                } catch (RemoteException unused) {
                    return null;
                }
            }
            this.f18594f.e(gVar.g(), gVar, eVarI0.f19652b, eVarI0.f19653c);
            gVarK = gVar;
        }
        this.f18598j.a(gVarK, this.f18603o);
        return gVarK;
    }

    private void u0(final int i10, final h hVar, final androidx.media3.session.legacy.m.e eVar, final boolean z10) {
        if (this.f18595g.l0()) {
            return;
        }
        if (eVar != null) {
            p037c1.S.l1(this.f18595g.S(), new Runnable() { // from class: androidx.media3.session.A4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18223q.J0(i10, eVar, hVar, z10);
                }
            });
            return;
        }
        p037c1.r.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i10);
    }

    private void v0(int i10, h hVar) {
        x0(null, i10, hVar, this.f18599k.c());
    }

    private void w0(W6 w10, h hVar) {
        x0(w10, 0, hVar, this.f18599k.c());
    }

    private void x0(final W6 w10, final int i10, final h hVar, final androidx.media3.session.legacy.m.e eVar) {
        Object objValueOf;
        if (eVar != null) {
            p037c1.S.l1(this.f18595g.S(), new Runnable() { // from class: androidx.media3.session.B4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18242q.K0(w10, i10, eVar, hVar);
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("RemoteUserInfo is null, ignoring command=");
        if (w10 == null) {
            objValueOf = w10;
            objValueOf = Integer.valueOf(i10);
        }
        objValueOf = w10;
        sb2.append(objValueOf);
        p037c1.r.b("MediaSessionLegacyStub", sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String y0(Throwable th) {
        return "Failed to load bitmap: " + th.getMessage();
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void A() {
        if (this.f18595g.a0().S0(7)) {
            u0(7, new h() { // from class: androidx.media3.session.r4
                @Override // androidx.media3.session.O4.h
                public final void a(C1575m3.g gVar) {
                    this.f19783a.d1(gVar);
                }
            }, this.f18599k.c(), true);
        } else {
            u0(6, new h() { // from class: androidx.media3.session.s4
                @Override // androidx.media3.session.O4.h
                public final void a(C1575m3.g gVar) {
                    this.f19797a.e1(gVar);
                }
            }, this.f18599k.c(), true);
        }
    }

    public C1575m3.f A0() {
        return this.f18597i;
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void B(final long j10) {
        if (j10 < 0) {
            return;
        }
        u0(10, new h() { // from class: androidx.media3.session.m4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19671a.f1(j10, gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void C() {
        u0(3, new h() { // from class: androidx.media3.session.y4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19900a.g1(gVar);
            }
        }, this.f18599k.c(), true);
    }

    public MediaSessionCompat C0() {
        return this.f18599k;
    }

    void D0(androidx.media3.session.legacy.m.e eVar) {
        u0(1, new h() { // from class: androidx.media3.session.C4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f18263a.L0(gVar);
            }
        }, eVar, true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void b(androidx.media3.session.legacy.i iVar) {
        F0(iVar, -1);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void c(androidx.media3.session.legacy.i iVar, int i10) {
        F0(iVar, i10);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void d(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        C1774a.j(str);
        if (TextUtils.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN", str) && resultReceiver != null) {
            resultReceiver.send(0, this.f18595g.e0().j());
        } else {
            final W6 w10 = new W6(str, Bundle.EMPTY);
            w0(w10, new h() { // from class: androidx.media3.session.v4
                @Override // androidx.media3.session.O4.h
                public final void a(C1575m3.g gVar) {
                    this.f19838a.O0(w10, bundle, resultReceiver, gVar);
                }
            });
        }
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void e(String str, final Bundle bundle) {
        final W6 w10 = new W6(str, Bundle.EMPTY);
        w0(w10, new h() { // from class: androidx.media3.session.n4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19721a.P0(w10, bundle, gVar);
            }
        });
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void f() {
        u0(12, new h() { // from class: androidx.media3.session.l4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19300a.Q0(gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public boolean g(Intent intent) {
        return this.f18595g.M0(new C1575m3.g((androidx.media3.session.legacy.m.e) C1774a.f(this.f18599k.c()), 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void h() {
        u0(1, new h() { // from class: androidx.media3.session.L4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f18511a.R0(gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void i() {
        u0(1, new h() { // from class: androidx.media3.session.J4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f18438a.S0(gVar);
            }
        }, this.f18599k.c(), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void j(String str, Bundle bundle) {
        E0(t0(str, null, null, bundle), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void k(String str, Bundle bundle) {
        E0(t0(null, null, str, bundle), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void l(Uri uri, Bundle bundle) {
        E0(t0(null, uri, null, bundle), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void m() {
        u0(2, new h() { // from class: androidx.media3.session.x4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19884a.T0(gVar);
            }
        }, this.f18599k.c(), true);
    }

    public void m1() {
        if (p037c1.S.f22447a < 31) {
            if (this.f18601m == null) {
                o1(this.f18599k, null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", this.f18595g.f0());
                intent.setComponent(this.f18601m);
                o1(this.f18599k, PendingIntent.getBroadcast(this.f18595g.U(), 0, intent, f18593r));
            }
        }
        if (this.f18600l != null) {
            this.f18595g.U().unregisterReceiver(this.f18600l);
        }
        this.f18599k.h();
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void n(String str, Bundle bundle) {
        E0(t0(str, null, null, bundle), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void o(String str, Bundle bundle) {
        E0(t0(null, null, str, bundle), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void p(Uri uri, Bundle bundle) {
        E0(t0(null, uri, null, bundle), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void q(final androidx.media3.session.legacy.i iVar) {
        if (iVar == null) {
            return;
        }
        u0(20, new h() { // from class: androidx.media3.session.w4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19854a.U0(iVar, gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void r() {
        u0(11, new h() { // from class: androidx.media3.session.u4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19820a.V0(gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void s(final long j10) {
        u0(5, new h() { // from class: androidx.media3.session.I4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f18416a.W0(j10, gVar);
            }
        }, this.f18599k.c(), true);
    }

    boolean s0() {
        return this.f18601m != null;
    }

    public void s1() {
        this.f18599k.i(true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void u(final float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        u0(13, new h() { // from class: androidx.media3.session.M4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f18524a.X0(f10, gVar);
            }
        }, this.f18599k.c(), true);
    }

    public void u1(final N6 n10) {
        p037c1.S.l1(this.f18595g.S(), new Runnable() { // from class: androidx.media3.session.F4
            @Override // java.lang.Runnable
            public final void run() {
                this.f18340q.i1(n10);
            }
        });
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void v(androidx.media3.session.legacy.s sVar) {
        w(sVar, null);
    }

    public void v1(final N6 n10) {
        p037c1.S.l1(this.f18595g.S(), new Runnable() { // from class: androidx.media3.session.q4
            @Override // java.lang.Runnable
            public final void run() {
                this.f19772q.j1(n10);
            }
        });
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void w(androidx.media3.session.legacy.s sVar, Bundle bundle) {
        final Z0.Q qS = C1579n.S(sVar);
        if (qS != null) {
            v0(40010, new h() { // from class: androidx.media3.session.o4
                @Override // androidx.media3.session.O4.h
                public final void a(C1575m3.g gVar) {
                    this.f19738a.Y0(qS, gVar);
                }
            });
            return;
        }
        p037c1.r.i("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + sVar);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void x(final int i10) {
        u0(15, new h() { // from class: androidx.media3.session.t4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f19808a.Z0(i10, gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void y(final int i10) {
        u0(14, new h() { // from class: androidx.media3.session.K4
            @Override // androidx.media3.session.O4.h
            public final void a(C1575m3.g gVar) {
                this.f18462a.a1(i10, gVar);
            }
        }, this.f18599k.c(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void z() {
        if (this.f18595g.a0().S0(9)) {
            u0(9, new h() { // from class: androidx.media3.session.G4
                @Override // androidx.media3.session.O4.h
                public final void a(C1575m3.g gVar) {
                    this.f18391a.b1(gVar);
                }
            }, this.f18599k.c(), true);
        } else {
            u0(8, new h() { // from class: androidx.media3.session.H4
                @Override // androidx.media3.session.O4.h
                public final void a(C1575m3.g gVar) {
                    this.f18404a.c1(gVar);
                }
            }, this.f18599k.c(), true);
        }
    }

    public C1523g<androidx.media3.session.legacy.m.e> z0() {
        return this.f18594f;
    }

    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    class a implements com.google.common.util.concurrent.j<C1575m3.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1575m3.g f18606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18607b;

        a(C1575m3.g gVar, boolean z10) {
            this.f18606a = gVar;
            this.f18607b = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(C1575m3.i iVar, boolean z10, C1575m3.g gVar) {
            N6 n6A0 = O4.this.f18595g.a0();
            K6.i(n6A0, iVar);
            int iB = n6A0.b();
            if (iB == 1) {
                n6A0.z1();
            } else if (iB == 4) {
                n6A0.A1();
            }
            if (z10) {
                n6A0.y1();
            }
            O4.this.f18595g.Q0(gVar, new Z0.N.b.a().c(31, 2).e(1, z10).f());
        }

        @Override // com.google.common.util.concurrent.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final C1575m3.i iVar) {
            Handler handlerS = O4.this.f18595g.S();
            L3 l10 = O4.this.f18595g;
            final C1575m3.g gVar = this.f18606a;
            final boolean z10 = this.f18607b;
            p037c1.S.l1(handlerS, l10.I(gVar, new Runnable() { // from class: androidx.media3.session.N4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18559q.c(iVar, z10, gVar);
                }
            }));
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
        }
    }

    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    class b implements com.google.common.util.concurrent.j<List<Z0.A>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1575m3.g f18609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18610b;

        b(C1575m3.g gVar, int i10) {
            this.f18609a = gVar;
            this.f18610b = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(int i10, List list, C1575m3.g gVar) {
            if (i10 == -1) {
                O4.this.f18595g.a0().u0(list);
            } else {
                O4.this.f18595g.a0().d0(i10, list);
            }
            O4.this.f18595g.Q0(gVar, new Z0.N.b.a().a(20).f());
        }

        @Override // com.google.common.util.concurrent.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final List<Z0.A> list) {
            Handler handlerS = O4.this.f18595g.S();
            L3 l10 = O4.this.f18595g;
            final C1575m3.g gVar = this.f18609a;
            final int i10 = this.f18610b;
            p037c1.S.l1(handlerS, l10.I(gVar, new Runnable() { // from class: androidx.media3.session.P4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18643q.c(i10, list, gVar);
                }
            }));
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
    final class f implements C1575m3.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Uri f18616c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Z0.G f18614a = Z0.G.f11814J;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18615b = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f18617d = -9223372036854775807L;

        /* JADX INFO: compiled from: MediaSessionLegacyStub.java */
        class a implements com.google.common.util.concurrent.j<Bitmap> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Z0.G f18619a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f18620b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Uri f18621c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f18622d;

            a(Z0.G g10, String str, Uri uri, long j10) {
                this.f18619a = g10;
                this.f18620b = str;
                this.f18621c = uri;
                this.f18622d = j10;
            }

            @Override // com.google.common.util.concurrent.j
            public void a(Throwable th) {
                if (this != O4.this.f18604p) {
                    return;
                }
                p037c1.r.i("MediaSessionLegacyStub", O4.y0(th));
            }

            @Override // com.google.common.util.concurrent.j
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap) {
                if (this != O4.this.f18604p) {
                    return;
                }
                O4.p1(O4.this.f18599k, C1579n.F(this.f18619a, this.f18620b, this.f18621c, this.f18622d, bitmap));
                O4.this.f18595g.N0();
            }
        }

        public f() {
        }

        private void H(List<com.google.common.util.concurrent.q<Bitmap>> list, Z0.Y y10, List<Z0.A> list2) {
            Bitmap bitmap;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                com.google.common.util.concurrent.q<Bitmap> qVar = list.get(i10);
                if (qVar != null) {
                    try {
                        bitmap = (Bitmap) com.google.common.util.concurrent.k.b(qVar);
                    } catch (CancellationException | ExecutionException e10) {
                        p037c1.r.c("MediaSessionLegacyStub", "Failed to get bitmap", e10);
                        bitmap = null;
                    }
                } else {
                    bitmap = null;
                }
                arrayList.add(C1579n.Q(list2.get(i10), i10, bitmap));
            }
            if (p037c1.S.f22447a >= 21) {
                O4.q1(O4.this.f18599k, arrayList);
                return;
            }
            List listJ = K6.j(arrayList, 262144);
            if (listJ.size() != y10.t()) {
                p037c1.r.g("MediaSessionLegacyStub", "Sending " + listJ.size() + " items out of " + y10.t());
            }
            O4.q1(O4.this.f18599k, listJ);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void I(AtomicInteger atomicInteger, List list, List list2, Z0.Y y10) {
            if (atomicInteger.incrementAndGet() == list.size()) {
                H(list2, y10, list);
            }
        }

        private void J() {
            Bitmap bitmap;
            Z0.A.h hVar;
            N6 n6A0 = O4.this.f18595g.a0();
            Z0.A aN1 = n6A0.n1();
            Z0.G gT1 = n6A0.t1();
            long jS1 = n6A0.w1() ? -9223372036854775807L : n6A0.s1();
            String str = aN1 != null ? aN1.f11672a : "";
            Uri uri = (aN1 == null || (hVar = aN1.f11673b) == null) ? null : hVar.f11771a;
            if (Objects.equals(this.f18614a, gT1) && Objects.equals(this.f18615b, str) && Objects.equals(this.f18616c, uri) && this.f18617d == jS1) {
                return;
            }
            this.f18615b = str;
            this.f18616c = uri;
            this.f18614a = gT1;
            this.f18617d = jS1;
            com.google.common.util.concurrent.q<Bitmap> qVarC = O4.this.f18595g.T().c(gT1);
            if (qVarC != null) {
                O4.this.f18604p = null;
                if (qVarC.isDone()) {
                    try {
                        bitmap = (Bitmap) com.google.common.util.concurrent.k.b(qVarC);
                    } catch (CancellationException | ExecutionException e10) {
                        p037c1.r.i("MediaSessionLegacyStub", O4.y0(e10));
                        bitmap = null;
                    }
                } else {
                    O4.this.f18604p = new a(gT1, str, uri, jS1);
                    com.google.common.util.concurrent.j jVar = O4.this.f18604p;
                    Handler handlerS = O4.this.f18595g.S();
                    Objects.requireNonNull(handlerS);
                    com.google.common.util.concurrent.k.a(qVarC, jVar, new M0.a(handlerS));
                }
                bitmap = null;
            } else {
                bitmap = null;
            }
            O4.p1(O4.this.f18599k, C1579n.F(gT1, str, uri, jS1, bitmap));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void K(final Z0.Y y10) {
            if (!O4.this.H0() || y10.u()) {
                O4.q1(O4.this.f18599k, null);
                return;
            }
            final List<Z0.A> listA = C1579n.A(y10);
            final ArrayList arrayList = new ArrayList();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            Runnable runnable = new Runnable() { // from class: androidx.media3.session.R4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18847q.I(atomicInteger, listA, arrayList, y10);
                }
            };
            for (int i10 = 0; i10 < listA.size(); i10++) {
                Z0.G g10 = listA.get(i10).f11676e;
                if (g10.f11868k == null) {
                    arrayList.add(null);
                    runnable.run();
                } else {
                    com.google.common.util.concurrent.q<Bitmap> qVarB = O4.this.f18595g.T().b(g10.f11868k);
                    arrayList.add(qVarB);
                    Handler handlerS = O4.this.f18595g.S();
                    Objects.requireNonNull(handlerS);
                    qVarB.d(runnable, new M0.a(handlerS));
                }
            }
        }

        @Override // androidx.media3.session.C1575m3.f
        public void B(int i10, Z0.A a10, int i11) {
            J();
            if (a10 == null) {
                O4.this.f18599k.s(0);
            } else {
                O4.this.f18599k.s(C1579n.i0(a10.f11676e.f11866i));
            }
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void E(int i10, boolean z10) {
            O4.this.f18599k.v(C1579n.N(z10));
        }

        @Override // androidx.media3.session.C1575m3.f
        public void a(int i10, boolean z10) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void c(int i10, Z0.Y y10, int i11) {
            K(y10);
            J();
        }

        @Override // androidx.media3.session.C1575m3.f
        public void d(int i10, Z0.G g10) {
            J();
        }

        @Override // androidx.media3.session.C1575m3.f
        public void e(int i10, Z0.G g10) {
            CharSequence charSequenceL = O4.this.f18599k.b().l();
            CharSequence charSequence = g10.f11858a;
            if (TextUtils.equals(charSequenceL, charSequence)) {
                return;
            }
            O4 o10 = O4.this;
            o10.r1(o10.f18599k, charSequence);
        }

        @Override // androidx.media3.session.C1575m3.f
        public void h(int i10, Z0.N.b bVar) {
            N6 n6A0 = O4.this.f18595g.a0();
            O4.this.k1(n6A0);
            O4.this.u1(n6A0);
        }

        @Override // androidx.media3.session.C1575m3.f
        public void i(int i10, int i11) {
            O4.this.f18599k.t(C1579n.M(i11));
        }

        @Override // androidx.media3.session.C1575m3.f
        public void j(int i10, Z0.N.e eVar, Z0.N.e eVar2, int i11) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void k(int i10, Z0.L l10) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void n(int i10, C1259c c1259c) {
            if (O4.this.f18595g.a0().M().f12258a == 0) {
                O4.this.f18599k.o(C1579n.h0(c1259c));
            }
        }

        @Override // androidx.media3.session.C1575m3.f
        public void p(int i10, C1270n c1270n) {
            N6 n6A0 = O4.this.f18595g.a0();
            O4.this.f18602n = n6A0.i1();
            if (O4.this.f18602n != null) {
                O4.this.f18599k.p(O4.this.f18602n);
            } else {
                O4.this.f18599k.o(C1579n.h0(n6A0.j1()));
            }
        }

        @Override // androidx.media3.session.C1575m3.f
        public void q(int i10, Z6 z10, boolean z11, boolean z12, int i11) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void r(int i10, int i11) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void s(int i10, boolean z10, int i11) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void t(int i10, int i11, Z0.L l10) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void u(int i10, int i11, boolean z10) {
            if (O4.this.f18602n != null) {
                androidx.media3.session.legacy.t tVar = O4.this.f18602n;
                if (z10) {
                    i11 = 0;
                }
                tVar.h(i11);
            }
        }

        @Override // androidx.media3.session.C1575m3.f
        public void w(int i10, Z0.M m10) {
            O4 o10 = O4.this;
            o10.u1(o10.f18595g.a0());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void z(int i10, N6 n10, N6 n11) {
            Z0.Y yO1 = n11.o1();
            if (n10 == null || !p037c1.S.f(n10.o1(), yO1)) {
                c(i10, yO1, 0);
            }
            Z0.G gU1 = n11.u1();
            if (n10 == null || !p037c1.S.f(n10.u1(), gU1)) {
                e(i10, gU1);
            }
            Z0.G gT1 = n11.t1();
            if (n10 == null || !p037c1.S.f(n10.t1(), gT1)) {
                d(i10, gT1);
            }
            if (n10 == null || n10.z0() != n11.z0()) {
                E(i10, n11.z0());
            }
            if (n10 == null || n10.h() != n11.h()) {
                i(i10, n11.h());
            }
            p(i10, n11.M());
            O4.this.k1(n11);
            Z0.A aN1 = n11.n1();
            if (n10 == null || !p037c1.S.f(n10.n1(), aN1)) {
                B(i10, aN1, 3);
            } else {
                O4.this.u1(n11);
            }
        }

        @Override // androidx.media3.session.C1575m3.f
        public void v(int i10) {
        }
    }

    private static <T> void G0(Future<T> future) {
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat.b
    public void t(boolean z10) {
    }
}
