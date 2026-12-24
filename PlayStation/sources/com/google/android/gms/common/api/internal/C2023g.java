package com.google.android.gms.common.api.internal;

import M7.C0857g;
import M7.C0861k;
import M7.C0862l;
import M7.C0864n;
import M7.C0865o;
import M7.InterfaceC0866p;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2023g implements Handler.Callback {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Status f26603I = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Status f26604J = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final Object f26605K = new Object();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static C2023g f26606L;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Handler f26613G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private volatile boolean f26614H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C0864n f26617v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InterfaceC0866p f26618w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Context f26619x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.gms.common.d f26620y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final M7.z f26621z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f26615q = 10000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f26616u = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AtomicInteger f26607A = new AtomicInteger(1);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final AtomicInteger f26608B = new AtomicInteger(0);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Map f26609C = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C2043z f26610D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Set f26611E = new p145j0.b();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Set f26612F = new p145j0.b();

    private C2023g(Context context, Looper looper, com.google.android.gms.common.d dVar) {
        this.f26614H = true;
        this.f26619x = context;
        Z7.i iVar = new Z7.i(looper, this);
        this.f26613G = iVar;
        this.f26620y = dVar;
        this.f26621z = new M7.z(dVar);
        if (T7.g.a(context)) {
            this.f26614H = false;
        }
        iVar.sendMessage(iVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (f26605K) {
            try {
                C2023g c2023g = f26606L;
                if (c2023g != null) {
                    c2023g.f26608B.incrementAndGet();
                    Handler handler = c2023g.f26613G;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status g(C2013b c2013b, com.google.android.gms.common.a aVar) {
        return new Status(aVar, "API: " + c2013b.b() + " is not available on this device. Connection failed with: " + String.valueOf(aVar));
    }

    @ResultIgnorabilityUnspecified
    private final N h(L7.f fVar) {
        Map map = this.f26609C;
        C2013b c2013bR = fVar.r();
        N n10 = (N) map.get(c2013bR);
        if (n10 == null) {
            n10 = new N(this, fVar);
            this.f26609C.put(c2013bR, n10);
        }
        if (n10.a()) {
            this.f26612F.add(c2013bR);
        }
        n10.C();
        return n10;
    }

    private final InterfaceC0866p i() {
        if (this.f26618w == null) {
            this.f26618w = C0865o.a(this.f26619x);
        }
        return this.f26618w;
    }

    private final void j() {
        C0864n c0864n = this.f26617v;
        if (c0864n != null) {
            if (c0864n.i() > 0 || e()) {
                i().g(c0864n);
            }
            this.f26617v = null;
        }
    }

    private final void k(C3023m c3023m, int i10, L7.f fVar) {
        Z zB;
        if (i10 == 0 || (zB = Z.b(this, i10, fVar.r())) == null) {
            return;
        }
        AbstractC3022l abstractC3022lA = c3023m.a();
        final Handler handler = this.f26613G;
        handler.getClass();
        abstractC3022lA.b(new Executor() { // from class: com.google.android.gms.common.api.internal.H
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, zB);
    }

    @ResultIgnorabilityUnspecified
    public static C2023g u(Context context) {
        C2023g c2023g;
        synchronized (f26605K) {
            try {
                if (f26606L == null) {
                    f26606L = new C2023g(context.getApplicationContext(), com.google.android.gms.common.internal.d.c().getLooper(), com.google.android.gms.common.d.n());
                }
                c2023g = f26606L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2023g;
    }

    public final void C(L7.f fVar, int i10, AbstractC2017d abstractC2017d) {
        this.f26613G.sendMessage(this.f26613G.obtainMessage(4, new C2018d0(new r0(i10, abstractC2017d), this.f26608B.get(), fVar)));
    }

    public final void D(L7.f fVar, int i10, AbstractC2037t abstractC2037t, C3023m c3023m, r rVar) {
        k(c3023m, abstractC2037t.d(), fVar);
        this.f26613G.sendMessage(this.f26613G.obtainMessage(4, new C2018d0(new t0(i10, abstractC2037t, c3023m, rVar), this.f26608B.get(), fVar)));
    }

    final void E(C0857g c0857g, int i10, long j10, int i11) {
        this.f26613G.sendMessage(this.f26613G.obtainMessage(18, new C2012a0(c0857g, i10, j10, i11)));
    }

    public final void F(com.google.android.gms.common.a aVar, int i10) {
        if (f(aVar, i10)) {
            return;
        }
        Handler handler = this.f26613G;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, aVar));
    }

    public final void G() {
        Handler handler = this.f26613G;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void H(L7.f fVar) {
        Handler handler = this.f26613G;
        handler.sendMessage(handler.obtainMessage(7, fVar));
    }

    public final void b(C2043z c2043z) {
        synchronized (f26605K) {
            try {
                if (this.f26610D != c2043z) {
                    this.f26610D = c2043z;
                    this.f26611E.clear();
                }
                this.f26611E.addAll(c2043z.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(C2043z c2043z) {
        synchronized (f26605K) {
            try {
                if (this.f26610D == c2043z) {
                    this.f26610D = null;
                    this.f26611E.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean e() {
        if (this.f26616u) {
            return false;
        }
        C0862l c0862lA = C0861k.b().a();
        if (c0862lA != null && !c0862lA.r()) {
            return false;
        }
        int iA = this.f26621z.a(this.f26619x, 203400000);
        return iA == -1 || iA == 0;
    }

    @ResultIgnorabilityUnspecified
    final boolean f(com.google.android.gms.common.a aVar, int i10) {
        return this.f26620y.y(this.f26619x, aVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x022d  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ef, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x022d, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        N n10 = null;
        switch (i10) {
            case 1:
                this.f26615q = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f26613G.removeMessages(12);
                for (C2013b c2013b : this.f26609C.keySet()) {
                    Handler handler = this.f26613G;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c2013b), this.f26615q);
                }
                return true;
            case 2:
                w0 w0Var = (w0) message.obj;
                for (C2013b c2013b2 : w0Var.a()) {
                    N n11 = (N) this.f26609C.get(c2013b2);
                    if (n11 == null) {
                        w0Var.b(c2013b2, new com.google.android.gms.common.a(13), null);
                        return true;
                    }
                    if (n11.N()) {
                        w0Var.b(c2013b2, com.google.android.gms.common.a.f26475x, n11.t().l());
                    } else {
                        com.google.android.gms.common.a aVarR = n11.r();
                        if (aVarR != null) {
                            w0Var.b(c2013b2, aVarR, null);
                        } else {
                            n11.H(w0Var);
                            n11.C();
                        }
                    }
                }
                return true;
            case 3:
                for (N n12 : this.f26609C.values()) {
                    n12.B();
                    n12.C();
                }
                return true;
            case 4:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 13:
                C2018d0 c2018d0 = (C2018d0) message.obj;
                N nH = (N) this.f26609C.get(c2018d0.f26598c.r());
                if (nH == null) {
                    nH = h(c2018d0.f26598c);
                }
                if (!nH.a() || this.f26608B.get() == c2018d0.f26597b) {
                    nH.D(c2018d0.f26596a);
                } else {
                    c2018d0.f26596a.a(f26603I);
                    nH.J();
                }
                return true;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                int i11 = message.arg1;
                com.google.android.gms.common.a aVar = (com.google.android.gms.common.a) message.obj;
                for (N n13 : this.f26609C.values()) {
                    if (n13.p() == i11) {
                        n10 = n13;
                        if (n10 != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                        } else if (aVar.i() == 13) {
                            n10.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f26620y.e(aVar.i()) + ": " + aVar.p()));
                        } else {
                            n10.e(g(n10.f26551v, aVar));
                        }
                        return true;
                    }
                }
                if (n10 != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                } else if (aVar.i() == 13) {
                    n10.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f26620y.e(aVar.i()) + ": " + aVar.p()));
                } else {
                    n10.e(g(n10.f26551v, aVar));
                }
                return true;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                if (this.f26619x.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C2015c.c((Application) this.f26619x.getApplicationContext());
                    ComponentCallbacks2C2015c.b().a(new I(this));
                    if (!ComponentCallbacks2C2015c.b().e(true)) {
                        this.f26615q = 300000L;
                    }
                }
                return true;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                h((L7.f) message.obj);
                return true;
            case 9:
                if (this.f26609C.containsKey(message.obj)) {
                    ((N) this.f26609C.get(message.obj)).I();
                }
                return true;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                Iterator it = this.f26612F.iterator();
                while (it.hasNext()) {
                    N n14 = (N) this.f26609C.remove((C2013b) it.next());
                    if (n14 != null) {
                        n14.J();
                    }
                }
                this.f26612F.clear();
                return true;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                if (this.f26609C.containsKey(message.obj)) {
                    ((N) this.f26609C.get(message.obj)).K();
                }
                return true;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                if (this.f26609C.containsKey(message.obj)) {
                    ((N) this.f26609C.get(message.obj)).b();
                }
                return true;
            case 14:
                A a10 = (A) message.obj;
                C2013b c2013bA = a10.a();
                if (this.f26609C.containsKey(c2013bA)) {
                    a10.b().c(Boolean.valueOf(((N) this.f26609C.get(c2013bA)).o(false)));
                } else {
                    a10.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                P p10 = (P) message.obj;
                if (this.f26609C.containsKey(p10.f26556a)) {
                    N.z((N) this.f26609C.get(p10.f26556a), p10);
                }
                return true;
            case 16:
                P p11 = (P) message.obj;
                if (this.f26609C.containsKey(p11.f26556a)) {
                    N.A((N) this.f26609C.get(p11.f26556a), p11);
                }
                return true;
            case 17:
                j();
                return true;
            case 18:
                C2012a0 c2012a0 = (C2012a0) message.obj;
                if (c2012a0.f26580c == 0) {
                    i().g(new C0864n(c2012a0.f26579b, Arrays.asList(c2012a0.f26578a)));
                } else {
                    C0864n c0864n = this.f26617v;
                    if (c0864n != null) {
                        List listP = c0864n.p();
                        if (c0864n.i() != c2012a0.f26579b || (listP != null && listP.size() >= c2012a0.f26581d)) {
                            this.f26613G.removeMessages(17);
                            j();
                        } else {
                            this.f26617v.r(c2012a0.f26578a);
                        }
                    }
                    if (this.f26617v == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c2012a0.f26578a);
                        this.f26617v = new C0864n(c2012a0.f26579b, arrayList);
                        Handler handler2 = this.f26613G;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c2012a0.f26580c);
                    }
                }
                return true;
            case 19:
                this.f26616u = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
    }

    public final int l() {
        return this.f26607A.getAndIncrement();
    }

    final N t(C2013b c2013b) {
        return (N) this.f26609C.get(c2013b);
    }

    public final AbstractC3022l w(L7.f fVar, AbstractC2032n abstractC2032n, AbstractC2039v abstractC2039v, Runnable runnable) {
        C3023m c3023m = new C3023m();
        k(c3023m, abstractC2032n.e(), fVar);
        this.f26613G.sendMessage(this.f26613G.obtainMessage(8, new C2018d0(new s0(new C2020e0(abstractC2032n, abstractC2039v, runnable), c3023m), this.f26608B.get(), fVar)));
        return c3023m.a();
    }

    public final AbstractC3022l x(L7.f fVar, C2028j.a aVar, int i10) {
        C3023m c3023m = new C3023m();
        k(c3023m, i10, fVar);
        this.f26613G.sendMessage(this.f26613G.obtainMessage(13, new C2018d0(new u0(aVar, c3023m), this.f26608B.get(), fVar)));
        return c3023m.a();
    }
}
