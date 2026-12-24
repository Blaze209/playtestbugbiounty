package androidx.media3.session;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p037c1.C1774a;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaSessionService extends Service {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MediaSessionServiceStub f18536w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C1567l3 f18537x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C1495c3.b f18538y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C1555k f18539z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f18533q = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Handler f18534u = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map<String, C1575m3> f18535v = new p145j0.a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f18532A = false;

    /* JADX INFO: Access modifiers changed from: private */
    static final class MediaSessionServiceStub extends IMediaSessionService.Stub {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final WeakReference<MediaSessionService> f18540q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Handler f18541u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final androidx.media3.session.legacy.m f18542v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Set<IMediaController> f18543w;

        public MediaSessionServiceStub(MediaSessionService mediaSessionService) {
            this.f18540q = new WeakReference<>(mediaSessionService);
            Context applicationContext = mediaSessionService.getApplicationContext();
            this.f18541u = new Handler(applicationContext.getMainLooper());
            this.f18542v = androidx.media3.session.legacy.m.a(applicationContext);
            this.f18543w = Collections.synchronizedSet(new HashSet());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:36:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
        public /* synthetic */ void o0(IMediaController iMediaController, androidx.media3.session.legacy.m.e eVar, C1531h c1531h, boolean z10) throws Throwable {
            this.f18543w.remove(iMediaController);
            boolean z11 = true;
            try {
                MediaSessionService mediaSessionService = this.f18540q.get();
                if (mediaSessionService == null) {
                    try {
                        iMediaController.v(0);
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                C1575m3.g gVar = new C1575m3.g(eVar, c1531h.f19205a, c1531h.f19206b, z10, new MediaSessionStub.a(iMediaController), c1531h.f19209e);
                try {
                    C1575m3 c1575m3T = mediaSessionService.t(gVar);
                    if (c1575m3T == null) {
                        try {
                            iMediaController.v(0);
                            return;
                        } catch (RemoteException unused2) {
                            return;
                        }
                    }
                    mediaSessionService.f(c1575m3T);
                    try {
                        c1575m3T.p(iMediaController, gVar);
                        z11 = false;
                    } catch (Exception e10) {
                        e = e10;
                        z11 = false;
                        p037c1.r.j("MSessionService", "Failed to add a session to session service", e);
                    } catch (Throwable th) {
                        th = th;
                        z11 = false;
                        if (z11) {
                            try {
                                iMediaController.v(0);
                            } catch (RemoteException unused3) {
                            }
                        }
                        throw th;
                    }
                    if (z11) {
                        try {
                            iMediaController.v(0);
                        } catch (RemoteException unused4) {
                            return;
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                p037c1.r.j("MSessionService", "Failed to add a session to session service", e);
                if (z11) {
                    iMediaController.v(0);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public void E4() {
            this.f18540q.clear();
            this.f18541u.removeCallbacksAndMessages(null);
            Iterator<IMediaController> it = this.f18543w.iterator();
            while (it.hasNext()) {
                try {
                    it.next().v(0);
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // androidx.media3.session.IMediaSessionService
        public void g1(final IMediaController iMediaController, Bundle bundle) {
            if (iMediaController == null || bundle == null) {
                return;
            }
            try {
                final C1531h c1531hA = C1531h.a(bundle);
                if (this.f18540q.get() == null) {
                    try {
                        iMediaController.v(0);
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                if (callingPid == 0) {
                    callingPid = c1531hA.f19208d;
                }
                final androidx.media3.session.legacy.m.e eVar = new androidx.media3.session.legacy.m.e(c1531hA.f19207c, callingPid, callingUid);
                final boolean zB = this.f18542v.b(eVar);
                this.f18543w.add(iMediaController);
                try {
                    this.f18541u.post(new Runnable() { // from class: androidx.media3.session.X4
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            this.f18967q.o0(iMediaController, eVar, c1531hA, zB);
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            } catch (RuntimeException e10) {
                p037c1.r.j("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e10);
            }
        }
    }

    private static final class b {
        public static boolean a(IllegalStateException illegalStateException) {
            return W4.a(illegalStateException);
        }
    }

    public interface c {
    }

    private final class d implements C1575m3.h {
        private d() {
        }

        @Override // androidx.media3.session.C1575m3.h
        public void a(C1575m3 c1575m3) {
            MediaSessionService.this.w(c1575m3, false);
        }

        @Override // androidx.media3.session.C1575m3.h
        public boolean b(C1575m3 c1575m3) {
            int i10 = p037c1.S.f22447a;
            if (i10 < 31 || i10 >= 33 || MediaSessionService.this.j().k()) {
                return true;
            }
            return MediaSessionService.this.w(c1575m3, true);
        }
    }

    private static C1575m3.g g(Intent intent) {
        ComponentName component = intent.getComponent();
        return new C1575m3.g(new androidx.media3.session.legacy.m.e(component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService", -1, -1), 1004001300, 6, false, null, Bundle.EMPTY);
    }

    private C1555k h() {
        C1555k c1555k;
        synchronized (this.f18533q) {
            try {
                if (this.f18539z == null) {
                    this.f18539z = new C1555k(this);
                }
                c1555k = this.f18539z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1555k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public c p() {
        synchronized (this.f18533q) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1567l3 j() {
        C1567l3 c1567l3;
        synchronized (this.f18533q) {
            try {
                if (this.f18537x == null) {
                    if (this.f18538y == null) {
                        this.f18538y = new C1563l.d(getApplicationContext()).f();
                    }
                    this.f18537x = new C1567l3(this, this.f18538y, h());
                }
                c1567l3 = this.f18537x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1567l3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(C1567l3 c1567l3, C1575m3 c1575m3) {
        c1567l3.i(c1575m3);
        c1575m3.s(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(L3 l10, Intent intent) {
        C1575m3.g gVarZ = l10.Z();
        if (gVarZ == null) {
            gVarZ = g(intent);
        }
        if (l10.M0(gVarZ, intent)) {
            return;
        }
        p037c1.r.b("MSessionService", "Ignored unrecognized media button intent.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(C1567l3 c1567l3, C1575m3 c1575m3) {
        c1567l3.w(c1575m3);
        c1575m3.a();
    }

    private void s() {
        this.f18534u.post(new Runnable() { // from class: androidx.media3.session.U4
            @Override // java.lang.Runnable
            public final void run() {
                this.f18916q.p();
            }
        });
    }

    public final void f(final C1575m3 c1575m3) {
        C1575m3 c1575m4;
        C1774a.g(c1575m3, "session must not be null");
        boolean z10 = true;
        C1774a.b(!c1575m3.q(), "session is already released");
        synchronized (this.f18533q) {
            c1575m4 = this.f18535v.get(c1575m3.e());
            if (c1575m4 != null && c1575m4 != c1575m3) {
                z10 = false;
            }
            C1774a.b(z10, "Session ID should be unique");
            this.f18535v.put(c1575m3.e(), c1575m3);
        }
        if (c1575m4 == null) {
            final C1567l3 c1567l3J = j();
            p037c1.S.l1(this.f18534u, new Runnable() { // from class: androidx.media3.session.T4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18882q.o(c1567l3J, c1575m3);
                }
            });
        }
    }

    IBinder k() {
        IBinder iBinderAsBinder;
        synchronized (this.f18533q) {
            iBinderAsBinder = ((MediaSessionServiceStub) C1774a.j(this.f18536w)).asBinder();
        }
        return iBinderAsBinder;
    }

    public final List<C1575m3> l() {
        ArrayList arrayList;
        synchronized (this.f18533q) {
            arrayList = new ArrayList(this.f18535v.values());
        }
        return arrayList;
    }

    public boolean m() {
        return j().k();
    }

    public final boolean n(C1575m3 c1575m3) {
        boolean zContainsKey;
        synchronized (this.f18533q) {
            zContainsKey = this.f18535v.containsKey(c1575m3.e());
        }
        return zContainsKey;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String action;
        C1575m3 c1575m3T;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            return k();
        }
        if (!action.equals("android.media.browse.MediaBrowserService") || (c1575m3T = t(C1575m3.g.a())) == null) {
            return null;
        }
        f(c1575m3T);
        return c1575m3T.g();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        synchronized (this.f18533q) {
            this.f18536w = new MediaSessionServiceStub(this);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.f18533q) {
            try {
                MediaSessionServiceStub mediaSessionServiceStub = this.f18536w;
                if (mediaSessionServiceStub != null) {
                    mediaSessionServiceStub.E4();
                    this.f18536w = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i10, int i11) {
        String strE;
        if (intent == null) {
            return 1;
        }
        C1555k c1555kH = h();
        Uri data = intent.getData();
        C1575m3 c1575m3J = data != null ? C1575m3.j(data) : null;
        if (c1555kH.i(intent)) {
            if (c1575m3J == null) {
                c1575m3J = t(C1575m3.g.a());
                if (c1575m3J == null) {
                    return 1;
                }
                f(c1575m3J);
            }
            final L3 l3F = c1575m3J.f();
            l3F.S().post(new Runnable() { // from class: androidx.media3.session.S4
                @Override // java.lang.Runnable
                public final void run() {
                    MediaSessionService.q(l3F, intent);
                }
            });
        } else {
            if (c1575m3J == null || !c1555kH.h(intent) || (strE = c1555kH.e(intent)) == null) {
                return 1;
            }
            j().u(c1575m3J, strE, c1555kH.f(intent));
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (m()) {
            return;
        }
        stopSelf();
    }

    public abstract C1575m3 t(C1575m3.g gVar);

    @Deprecated
    public void u(C1575m3 c1575m3) {
        this.f18532A = true;
    }

    public void v(C1575m3 c1575m3, boolean z10) {
        u(c1575m3);
        if (this.f18532A) {
            j().C(c1575m3, z10);
        }
    }

    boolean w(C1575m3 c1575m3, boolean z10) {
        try {
            v(c1575m3, j().y(c1575m3, z10));
            return true;
        } catch (IllegalStateException e10) {
            if (p037c1.S.f22447a < 31 || !b.a(e10)) {
                throw e10;
            }
            p037c1.r.e("MSessionService", "Failed to start foreground", e10);
            s();
            return false;
        }
    }

    public final void x(final C1575m3 c1575m3) {
        C1774a.g(c1575m3, "session must not be null");
        synchronized (this.f18533q) {
            C1774a.b(this.f18535v.containsKey(c1575m3.e()), "session not found");
            this.f18535v.remove(c1575m3.e());
        }
        final C1567l3 c1567l3J = j();
        p037c1.S.l1(this.f18534u, new Runnable() { // from class: androidx.media3.session.V4
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionService.r(c1567l3J, c1575m3);
            }
        });
    }
}
