package p249q;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.T0;
import A.X;
import A.Z0;
import F.n;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.concurrent.futures.c;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p279s.g;
import p279s.j;
import p279s.k;
import p309u.s;
import p309u.v;
import p309u.y;
import p309u.z;
import p340w0.f;
import p354x.C;
import p354x.C3236g0;

/* JADX INFO: renamed from: q.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
final class C3072d1 implements InterfaceC3075e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f44288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<X> f44289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f44290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    U1.a f44291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    U1 f44292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Z0 f44293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<AbstractC0616g0, Surface> f44294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List<AbstractC0616g0> f44295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c f44296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    q<Void> f44297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    androidx.concurrent.futures.c.a<Void> f44298k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<AbstractC0616g0, Long> f44299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f44300m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z f44301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s f44302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final g f44303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final y f44304q;

    /* JADX INFO: renamed from: q.d1$b */
    /* JADX INFO: compiled from: CaptureSession.java */
    class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (C3072d1.this.f44288a) {
                try {
                    Z0 z10 = C3072d1.this.f44293f;
                    if (z10 == null) {
                        return;
                    }
                    X xK = z10.k();
                    C3236g0.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    C3072d1 c3072d1 = C3072d1.this;
                    c3072d1.f(Collections.singletonList(c3072d1.f44301n.a(xK)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q.d1$c */
    /* JADX INFO: compiled from: CaptureSession.java */
    enum c {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: renamed from: q.d1$d */
    /* JADX INFO: compiled from: CaptureSession.java */
    final class d extends U1.c {
        d() {
        }

        @Override // q.U1.c
        public void r(U1 u10) {
            synchronized (C3072d1.this.f44288a) {
                try {
                    switch (C3072d1.this.f44296i.ordinal()) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + C3072d1.this.f44296i);
                        case 3:
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            C3072d1.this.q();
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            C3236g0.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    C3236g0.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + C3072d1.this.f44296i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // q.U1.c
        public void s(U1 u10) {
            synchronized (C3072d1.this.f44288a) {
                try {
                    switch (C3072d1.this.f44296i.ordinal()) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + C3072d1.this.f44296i);
                        case 3:
                            C3072d1 c3072d1 = C3072d1.this;
                            c3072d1.f44296i = c.OPENED;
                            c3072d1.f44292e = u10;
                            C3236g0.a("CaptureSession", "Attempting to send capture request onConfigured");
                            C3072d1 c3072d2 = C3072d1.this;
                            c3072d2.v(c3072d2.f44293f);
                            C3072d1.this.u();
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            C3072d1.this.f44292e = u10;
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            u10.close();
                            break;
                    }
                    C3236g0.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + C3072d1.this.f44296i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // q.U1.c
        public void t(U1 u10) {
            synchronized (C3072d1.this.f44288a) {
                try {
                    if (C3072d1.this.f44296i.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + C3072d1.this.f44296i);
                    }
                    C3236g0.a("CaptureSession", "CameraCaptureSession.onReady() " + C3072d1.this.f44296i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // q.U1.c
        public void u(U1 u10) {
            synchronized (C3072d1.this.f44288a) {
                try {
                    if (C3072d1.this.f44296i == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + C3072d1.this.f44296i);
                    }
                    C3236g0.a("CaptureSession", "onSessionFinished()");
                    C3072d1.this.q();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    C3072d1(g gVar) {
        this(gVar, new T0(Collections.emptyList()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public q<Void> y(List<Surface> list, Z0 z10, CameraDevice cameraDevice) {
        synchronized (this.f44288a) {
            try {
                int iOrdinal = this.f44296i.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f44294g.clear();
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            this.f44294g.put(this.f44295h.get(i10), list.get(i10));
                        }
                        this.f44296i = c.OPENING;
                        C3236g0.a("CaptureSession", "Opening capture session.");
                        U1.c cVarW = f2.w(this.f44290c, new f2.a(z10.l()));
                        p234p.a aVar = new p234p.a(z10.f());
                        X.a aVarK = X.a.k(z10.k());
                        ArrayList arrayList = new ArrayList();
                        String strF0 = aVar.f0(null);
                        for (Z0.f fVar : z10.h()) {
                            k kVarR = r(fVar, this.f44294g, strF0);
                            if (this.f44299l.containsKey(fVar.f())) {
                                kVarR.h(this.f44299l.get(fVar.f()).longValue());
                            }
                            arrayList.add(kVarR);
                        }
                        p279s.q qVarI = this.f44291d.i(z10.m(), s(arrayList), cVarW);
                        if (z10.p() == 5 && z10.g() != null) {
                            qVarI.f(j.b(z10.g()));
                        }
                        try {
                            CaptureRequest captureRequestF = I0.f(aVarK.h(), cameraDevice, this.f44304q);
                            if (captureRequestF != null) {
                                qVarI.g(captureRequestF);
                            }
                            return this.f44291d.n(cameraDevice, qVarI, this.f44295h);
                        } catch (CameraAccessException e10) {
                            return n.n(e10);
                        }
                    }
                    if (iOrdinal != 4) {
                        return n.n(new CancellationException("openCaptureSession() not execute in state: " + this.f44296i));
                    }
                }
                return n.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f44296i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private CameraCaptureSession.CaptureCallback p(List<AbstractC0633p> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<AbstractC0633p> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Y0.a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return Z.a(arrayList);
    }

    private k r(Z0.f fVar, Map<AbstractC0616g0, Surface> map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesD;
        Surface surface = map.get(fVar.f());
        f.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        k kVar = new k(fVar.g(), surface);
        if (str != null) {
            kVar.g(str);
        } else {
            kVar.g(fVar.d());
        }
        if (fVar.c() == 0) {
            kVar.f(1);
        } else if (fVar.c() == 1) {
            kVar.f(2);
        }
        if (!fVar.e().isEmpty()) {
            kVar.b();
            Iterator<AbstractC0616g0> it = fVar.e().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                f.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                kVar.a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesD = this.f44303p.d()) == null) {
            jLongValue = 1;
        } else {
            C cB = fVar.b();
            Long lA = p279s.d.a(cB, dynamicRangeProfilesD);
            if (lA == null) {
                C3236g0.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + cB);
                jLongValue = 1;
            } else {
                jLongValue = lA.longValue();
            }
        }
        kVar.e(jLongValue);
        return kVar;
    }

    private List<k> s(List<k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (k kVar : list) {
            if (!arrayList.contains(kVar.d())) {
                arrayList.add(kVar.d());
                arrayList2.add(kVar);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (this.f44288a) {
            try {
                if (this.f44296i == c.OPENED) {
                    v(this.f44293f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        synchronized (this.f44288a) {
            if (this.f44289b.isEmpty()) {
                return;
            }
            try {
                t(this.f44289b);
                this.f44289b.clear();
            } catch (Throwable th) {
                this.f44289b.clear();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object z(androidx.concurrent.futures.c.a aVar) {
        String str;
        synchronized (this.f44288a) {
            f.j(this.f44298k == null, "Release completer expected to be null");
            this.f44298k = aVar;
            str = "Release[session=" + this + "]";
        }
        return str;
    }

    void B() {
        synchronized (this.f44288a) {
            if (this.f44296i == c.OPENED) {
                try {
                    this.f44292e.a();
                } catch (CameraAccessException e10) {
                    C3236g0.d("CaptureSession", "Unable to stop repeating.", e10);
                }
            } else {
                C3236g0.c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f44296i);
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public void a(Z0 z10) {
        synchronized (this.f44288a) {
            try {
                switch (this.f44296i.ordinal()) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f44296i);
                    case 1:
                    case 2:
                    case 3:
                        this.f44293f = z10;
                        break;
                    case 4:
                        this.f44293f = z10;
                        if (z10 == null) {
                            return;
                        }
                        if (!this.f44294g.keySet().containsAll(z10.o())) {
                            C3236g0.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            C3236g0.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            v(this.f44293f);
                        }
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public void b() {
        ArrayList<X> arrayList;
        synchronized (this.f44288a) {
            try {
                if (this.f44289b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f44289b);
                    this.f44289b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (X x10 : arrayList) {
                Iterator<AbstractC0633p> it = x10.c().iterator();
                while (it.hasNext()) {
                    it.next().a(x10.f());
                }
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public q<Void> c(final Z0 z10, final CameraDevice cameraDevice, U1.a aVar) {
        synchronized (this.f44288a) {
            try {
                if (this.f44296i.ordinal() == 1) {
                    this.f44296i = c.GET_SURFACE;
                    ArrayList arrayList = new ArrayList(z10.o());
                    this.f44295h = arrayList;
                    this.f44291d = aVar;
                    F.d dVarF = F.d.a(aVar.l(arrayList, 5000L)).f(new F.a() { // from class: q.a1
                        @Override // F.a
                        public final q apply(Object obj) {
                            return this.f44249a.y(z10, cameraDevice, (List) obj);
                        }
                    }, this.f44291d.b());
                    n.j(dVarF, new a(), this.f44291d.b());
                    return n.B(dVarF);
                }
                C3236g0.c("CaptureSession", "Open not allowed in state: " + this.f44296i);
                return n.n(new IllegalStateException("open() should not allow the state: " + this.f44296i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public void close() {
        synchronized (this.f44288a) {
            try {
                int iOrdinal = this.f44296i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f44296i);
                }
                if (iOrdinal == 1) {
                    this.f44296i = c.RELEASED;
                } else if (iOrdinal == 2) {
                    f.h(this.f44291d, "The Opener shouldn't null in state:" + this.f44296i);
                    this.f44291d.stop();
                    this.f44296i = c.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    f.h(this.f44291d, "The Opener shouldn't null in state:" + this.f44296i);
                    this.f44291d.stop();
                    this.f44296i = c.CLOSED;
                    this.f44302o.i();
                    this.f44293f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public q<Void> d(boolean z10) {
        synchronized (this.f44288a) {
            switch (this.f44296i.ordinal()) {
                case 0:
                    throw new IllegalStateException("release() should not be possible in state: " + this.f44296i);
                case 2:
                    f.h(this.f44291d, "The Opener shouldn't null in state:" + this.f44296i);
                    this.f44291d.stop();
                case 1:
                    this.f44296i = c.RELEASED;
                    return n.p(null);
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    U1 u10 = this.f44292e;
                    if (u10 != null) {
                        if (z10) {
                            try {
                                u10.c();
                            } catch (CameraAccessException e10) {
                                C3236g0.d("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.f44292e.close();
                        break;
                    }
                case 3:
                    this.f44296i = c.RELEASING;
                    this.f44302o.i();
                    f.h(this.f44291d, "The Opener shouldn't null in state:" + this.f44296i);
                    if (this.f44291d.stop()) {
                        q();
                        return n.p(null);
                    }
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    if (this.f44297j == null) {
                        this.f44297j = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.Z0
                            @Override // androidx.concurrent.futures.c.InterfaceC0194c
                            public final Object a(c.a aVar) {
                                return this.f44243a.z(aVar);
                            }
                        });
                    }
                    return this.f44297j;
                default:
                    return n.p(null);
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public List<X> e() {
        List<X> listUnmodifiableList;
        synchronized (this.f44288a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f44289b);
        }
        return listUnmodifiableList;
    }

    @Override // p249q.InterfaceC3075e1
    public void f(List<X> list) {
        synchronized (this.f44288a) {
            try {
                switch (this.f44296i.ordinal()) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f44296i);
                    case 1:
                    case 2:
                    case 3:
                        this.f44289b.addAll(list);
                        break;
                    case 4:
                        this.f44289b.addAll(list);
                        u();
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public Z0 g() {
        Z0 z10;
        synchronized (this.f44288a) {
            z10 = this.f44293f;
        }
        return z10;
    }

    @Override // p249q.InterfaceC3075e1
    public boolean h() {
        boolean z10;
        synchronized (this.f44288a) {
            try {
                c cVar = this.f44296i;
                z10 = cVar == c.OPENED || cVar == c.OPENING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // p249q.InterfaceC3075e1
    public void i(Map<AbstractC0616g0, Long> map) {
        synchronized (this.f44288a) {
            this.f44299l = map;
        }
    }

    void n() {
        synchronized (this.f44288a) {
            if (this.f44296i == c.OPENED) {
                try {
                    this.f44292e.c();
                } catch (CameraAccessException e10) {
                    C3236g0.d("CaptureSession", "Unable to abort captures.", e10);
                }
            } else {
                C3236g0.c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f44296i);
            }
        }
    }

    void q() {
        c cVar = this.f44296i;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            C3236g0.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f44296i = cVar2;
        this.f44292e = null;
        androidx.concurrent.futures.c.a<Void> aVar = this.f44298k;
        if (aVar != null) {
            aVar.c(null);
            this.f44298k = null;
        }
    }

    int t(List<X> list) {
        synchronized (this.f44288a) {
            try {
                if (this.f44296i != c.OPENED) {
                    C3236g0.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    P0 p10 = new P0();
                    ArrayList arrayList = new ArrayList();
                    C3236g0.a("CaptureSession", "Issuing capture request.");
                    boolean z10 = false;
                    for (X x10 : list) {
                        if (!x10.i().isEmpty()) {
                            Iterator<AbstractC0616g0> it = x10.i().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (x10.k() == 2) {
                                        z10 = true;
                                    }
                                    X.a aVarK = X.a.k(x10);
                                    if (x10.k() == 5 && x10.d() != null) {
                                        aVarK.p(x10.d());
                                    }
                                    Z0 z11 = this.f44293f;
                                    if (z11 != null) {
                                        aVarK.e(z11.k().g());
                                    }
                                    aVarK.e(x10.g());
                                    CaptureRequest captureRequestE = I0.e(aVarK.h(), this.f44292e.j(), this.f44294g, false, this.f44304q);
                                    if (captureRequestE != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<AbstractC0633p> it2 = x10.c().iterator();
                                        while (it2.hasNext()) {
                                            Y0.b(it2.next(), arrayList2);
                                        }
                                        p10.a(captureRequestE, arrayList2);
                                        arrayList.add(captureRequestE);
                                        break;
                                    }
                                    C3236g0.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                AbstractC0616g0 next = it.next();
                                if (!this.f44294g.containsKey(next)) {
                                    C3236g0.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                    break;
                                }
                            }
                        } else {
                            C3236g0.a("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        C3236g0.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return -1;
                    }
                    if (this.f44300m.a(arrayList, z10)) {
                        this.f44292e.a();
                        p10.c(new P0.a() { // from class: q.c1
                            @Override // q.P0.a
                            public final void a(CameraCaptureSession cameraCaptureSession, int i10, boolean z12) {
                                this.f44279a.w(cameraCaptureSession, i10, z12);
                            }
                        });
                    }
                    if (this.f44301n.b(arrayList, z10)) {
                        p10.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                    }
                    return this.f44292e.f(arrayList, p10);
                } catch (CameraAccessException e10) {
                    C3236g0.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void u() {
        this.f44302o.e().d(new Runnable() { // from class: q.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44270q.x();
            }
        }, E.c.b());
    }

    int v(Z0 z10) {
        synchronized (this.f44288a) {
            try {
                if (z10 == null) {
                    C3236g0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.f44296i != c.OPENED) {
                    C3236g0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                X xK = z10.k();
                if (xK.i().isEmpty()) {
                    C3236g0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f44292e.a();
                    } catch (CameraAccessException e10) {
                        C3236g0.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    C3236g0.a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestE = I0.e(xK, this.f44292e.j(), this.f44294g, true, this.f44304q);
                    if (captureRequestE == null) {
                        C3236g0.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    return this.f44292e.k(captureRequestE, this.f44302o.d(p(xK.c(), new CameraCaptureSession.CaptureCallback[0])));
                } catch (CameraAccessException e11) {
                    C3236g0.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    C3072d1(g gVar, T0 t10) {
        this.f44288a = new Object();
        this.f44289b = new ArrayList();
        this.f44294g = new HashMap();
        this.f44295h = Collections.emptyList();
        this.f44296i = c.UNINITIALIZED;
        this.f44299l = new HashMap();
        this.f44300m = new v();
        this.f44301n = new z();
        this.f44296i = c.INITIALIZED;
        this.f44303p = gVar;
        this.f44290c = new d();
        this.f44302o = new s(t10.a(CaptureNoResponseQuirk.class));
        this.f44304q = new y(t10);
    }

    /* JADX INFO: renamed from: q.d1$a */
    /* JADX INFO: compiled from: CaptureSession.java */
    class a implements F.c<Void> {
        a() {
        }

        @Override // F.c
        public void a(Throwable th) {
            synchronized (C3072d1.this.f44288a) {
                try {
                    C3072d1.this.f44291d.stop();
                    int iOrdinal = C3072d1.this.f44296i.ordinal();
                    if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                        C3236g0.m("CaptureSession", "Opening session with fail " + C3072d1.this.f44296i, th);
                        C3072d1.this.q();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
