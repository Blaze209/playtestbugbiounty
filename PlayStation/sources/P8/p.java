package P8;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.InterfaceC3016f;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f7170o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f7172b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f7178h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f7182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f7183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.review.i f7184n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f7174d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f7175e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f7176f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f7180j = new IBinder.DeathRecipient() { // from class: P8.h
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            p.h(this.f7162a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f7181k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7173c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f7179i = new WeakReference(null);

    public p(Context context, e eVar, String str, Intent intent, com.google.android.play.core.review.i iVar, k kVar, byte[] bArr) {
        this.f7171a = context;
        this.f7172b = eVar;
        this.f7178h = intent;
        this.f7184n = iVar;
    }

    public static /* synthetic */ void h(p pVar) {
        pVar.f7172b.d("reportBinderDeath", new Object[0]);
        k kVar = (k) pVar.f7179i.get();
        if (kVar != null) {
            pVar.f7172b.d("calling onBinderDied", new Object[0]);
            kVar.zza();
        } else {
            pVar.f7172b.d("%s : Binder has died.", pVar.f7173c);
            Iterator it = pVar.f7174d.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(pVar.s());
            }
            pVar.f7174d.clear();
        }
        pVar.t();
    }

    static /* bridge */ /* synthetic */ void m(p pVar, f fVar) {
        if (pVar.f7183m != null || pVar.f7177g) {
            if (!pVar.f7177g) {
                fVar.run();
                return;
            } else {
                pVar.f7172b.d("Waiting to bind to the service.", new Object[0]);
                pVar.f7174d.add(fVar);
                return;
            }
        }
        pVar.f7172b.d("Initiate binding to the service.", new Object[0]);
        pVar.f7174d.add(fVar);
        o oVar = new o(pVar, null);
        pVar.f7182l = oVar;
        pVar.f7177g = true;
        if (pVar.f7171a.bindService(pVar.f7178h, oVar, 1)) {
            return;
        }
        pVar.f7172b.d("Failed to bind to the service.", new Object[0]);
        pVar.f7177g = false;
        Iterator it = pVar.f7174d.iterator();
        while (it.hasNext()) {
            ((f) it.next()).c(new q());
        }
        pVar.f7174d.clear();
    }

    static /* bridge */ /* synthetic */ void n(p pVar) {
        pVar.f7172b.d("linkToDeath", new Object[0]);
        try {
            pVar.f7183m.asBinder().linkToDeath(pVar.f7180j, 0);
        } catch (RemoteException e10) {
            pVar.f7172b.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(p pVar) {
        pVar.f7172b.d("unlinkToDeath", new Object[0]);
        pVar.f7183m.asBinder().unlinkToDeath(pVar.f7180j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f7173c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        synchronized (this.f7176f) {
            try {
                Iterator it = this.f7175e.iterator();
                while (it.hasNext()) {
                    ((C3023m) it.next()).d(s());
                }
                this.f7175e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Handler c() {
        Handler handler;
        Map map = f7170o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f7173c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f7173c, 10);
                    handlerThread.start();
                    map.put(this.f7173c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f7173c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f7183m;
    }

    public final void p(f fVar, final C3023m c3023m) {
        synchronized (this.f7176f) {
            this.f7175e.add(c3023m);
            c3023m.a().c(new InterfaceC3016f() { // from class: P8.g
                @Override // p213n8.InterfaceC3016f
                public final void a(AbstractC3022l abstractC3022l) {
                    this.f7160a.q(c3023m, abstractC3022l);
                }
            });
        }
        synchronized (this.f7176f) {
            try {
                if (this.f7181k.getAndIncrement() > 0) {
                    this.f7172b.a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c().post(new i(this, fVar.b(), fVar));
    }

    final /* synthetic */ void q(C3023m c3023m, AbstractC3022l abstractC3022l) {
        synchronized (this.f7176f) {
            this.f7175e.remove(c3023m);
        }
    }

    public final void r(C3023m c3023m) {
        synchronized (this.f7176f) {
            this.f7175e.remove(c3023m);
        }
        synchronized (this.f7176f) {
            try {
                if (this.f7181k.get() > 0 && this.f7181k.decrementAndGet() > 0) {
                    this.f7172b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    c().post(new j(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
