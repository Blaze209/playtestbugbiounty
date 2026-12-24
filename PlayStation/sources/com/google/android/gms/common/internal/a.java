package com.google.android.gms.common.internal;

import M7.C0853c;
import M7.C0860j;
import M7.C0861k;
import M7.O;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T extends IInterface> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Context f26726A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Looper f26727B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final com.google.android.gms.common.internal.d f26728C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final com.google.android.gms.common.e f26729D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final Handler f26730E;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private IGmsServiceBroker f26733H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected c f26734I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private IInterface f26735J;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private n f26737L;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final InterfaceC0324a f26739N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final b f26740O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final int f26741P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final String f26742Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private volatile String f26743R;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f26748q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f26749u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f26750v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f26751w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f26752x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    w f26754z;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final com.google.android.gms.common.c[] f26725X = new com.google.android.gms.common.c[0];

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final String[] f26724W = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f26753y = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Object f26731F = new Object();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Object f26732G = new Object();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final ArrayList f26736K = new ArrayList();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f26738M = 1;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private com.google.android.gms.common.a f26744S = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f26745T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private volatile q f26746U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    protected AtomicInteger f26747V = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface InterfaceC0324a {
        void Z(int i10);

        void o0(Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface b {
        void h0(com.google.android.gms.common.a aVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface c {
        void a(com.google.android.gms.common.a aVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    protected class d implements c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.a.c
        public final void a(com.google.android.gms.common.a aVar) {
            if (aVar.t()) {
                a aVar2 = a.this;
                aVar2.i(null, aVar2.B());
            } else if (a.this.f26740O != null) {
                a.this.f26740O.h0(aVar);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface e {
        void a();
    }

    protected a(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, com.google.android.gms.common.e eVar, int i10, InterfaceC0324a interfaceC0324a, b bVar, String str) {
        C0860j.m(context, "Context must not be null");
        this.f26726A = context;
        C0860j.m(looper, "Looper must not be null");
        this.f26727B = looper;
        C0860j.m(dVar, "Supervisor must not be null");
        this.f26728C = dVar;
        C0860j.m(eVar, "API availability must not be null");
        this.f26729D = eVar;
        this.f26730E = new l(this, looper);
        this.f26741P = i10;
        this.f26739N = interfaceC0324a;
        this.f26740O = bVar;
        this.f26742Q = str;
    }

    static /* bridge */ /* synthetic */ void a0(a aVar, q qVar) {
        aVar.f26746U = qVar;
        if (aVar.Q()) {
            C0853c c0853c = qVar.f26803w;
            C0861k.b().c(c0853c == null ? null : c0853c.w());
        }
    }

    static /* bridge */ /* synthetic */ void b0(a aVar, int i10) {
        int i11;
        int i12;
        synchronized (aVar.f26731F) {
            i11 = aVar.f26738M;
        }
        if (i11 == 3) {
            aVar.f26745T = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = aVar.f26730E;
        handler.sendMessage(handler.obtainMessage(i12, aVar.f26747V.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean e0(a aVar, int i10, int i11, IInterface iInterface) {
        synchronized (aVar.f26731F) {
            try {
                if (aVar.f26738M != i10) {
                    return false;
                }
                aVar.g0(i11, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean f0(a aVar) {
        if (aVar.f26745T || TextUtils.isEmpty(aVar.D()) || TextUtils.isEmpty(aVar.A())) {
            return false;
        }
        try {
            Class.forName(aVar.D());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(int i10, IInterface iInterface) {
        w wVar;
        C0860j.a((i10 == 4) == (iInterface != null));
        synchronized (this.f26731F) {
            try {
                this.f26738M = i10;
                this.f26735J = iInterface;
                if (i10 == 1) {
                    n nVar = this.f26737L;
                    if (nVar != null) {
                        com.google.android.gms.common.internal.d dVar = this.f26728C;
                        String strB = this.f26754z.b();
                        C0860j.l(strB);
                        dVar.e(strB, this.f26754z.a(), 4225, nVar, V(), this.f26754z.c());
                        this.f26737L = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    n nVar2 = this.f26737L;
                    if (nVar2 != null && (wVar = this.f26754z) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + wVar.b() + " on " + wVar.a());
                        com.google.android.gms.common.internal.d dVar2 = this.f26728C;
                        String strB2 = this.f26754z.b();
                        C0860j.l(strB2);
                        dVar2.e(strB2, this.f26754z.a(), 4225, nVar2, V(), this.f26754z.c());
                        this.f26747V.incrementAndGet();
                    }
                    n nVar3 = new n(this, this.f26747V.get());
                    this.f26737L = nVar3;
                    w wVar2 = (this.f26738M != 3 || A() == null) ? new w(F(), E(), false, 4225, H()) : new w(x().getPackageName(), A(), true, 4225, false);
                    this.f26754z = wVar2;
                    if (wVar2.c() && p() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f26754z.b())));
                    }
                    com.google.android.gms.common.internal.d dVar3 = this.f26728C;
                    String strB3 = this.f26754z.b();
                    C0860j.l(strB3);
                    if (!dVar3.f(new O(strB3, this.f26754z.a(), 4225, this.f26754z.c()), nVar3, V(), v())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f26754z.b() + " on " + this.f26754z.a());
                        c0(16, null, this.f26747V.get());
                    }
                } else if (i10 == 4) {
                    C0860j.l(iInterface);
                    J(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected String A() {
        return null;
    }

    protected Set<Scope> B() {
        return Collections.emptySet();
    }

    public final T C() {
        T t10;
        synchronized (this.f26731F) {
            try {
                if (this.f26738M == 5) {
                    throw new DeadObjectException();
                }
                d();
                t10 = (T) this.f26735J;
                C0860j.m(t10, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    protected abstract String D();

    protected abstract String E();

    protected String F() {
        return "com.google.android.gms";
    }

    public C0853c G() {
        q qVar = this.f26746U;
        if (qVar == null) {
            return null;
        }
        return qVar.f26803w;
    }

    protected boolean H() {
        return p() >= 211700000;
    }

    public boolean I() {
        return this.f26746U != null;
    }

    protected void J(T t10) {
        this.f26750v = System.currentTimeMillis();
    }

    protected void K(com.google.android.gms.common.a aVar) {
        this.f26751w = aVar.i();
        this.f26752x = System.currentTimeMillis();
    }

    protected void L(int i10) {
        this.f26748q = i10;
        this.f26749u = System.currentTimeMillis();
    }

    protected void M(int i10, IBinder iBinder, Bundle bundle, int i11) {
        this.f26730E.sendMessage(this.f26730E.obtainMessage(1, i11, -1, new o(this, i10, iBinder, bundle)));
    }

    public boolean N() {
        return false;
    }

    public void O(String str) {
        this.f26743R = str;
    }

    public void P(int i10) {
        this.f26730E.sendMessage(this.f26730E.obtainMessage(6, this.f26747V.get(), i10));
    }

    public boolean Q() {
        return false;
    }

    protected final String V() {
        String str = this.f26742Q;
        return str == null ? this.f26726A.getClass().getName() : str;
    }

    public void a() {
        this.f26747V.incrementAndGet();
        synchronized (this.f26736K) {
            try {
                int size = this.f26736K.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m) this.f26736K.get(i10)).d();
                }
                this.f26736K.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f26732G) {
            this.f26733H = null;
        }
        g0(1, null);
    }

    protected final void c0(int i10, Bundle bundle, int i11) {
        this.f26730E.sendMessage(this.f26730E.obtainMessage(7, i11, -1, new p(this, i10, null)));
    }

    protected final void d() {
        if (!g()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract T e(IBinder iBinder);

    protected boolean f() {
        return false;
    }

    public boolean g() {
        boolean z10;
        synchronized (this.f26731F) {
            z10 = this.f26738M == 4;
        }
        return z10;
    }

    public void i(IAccountAccessor iAccountAccessor, Set<Scope> set) {
        Bundle bundleZ = z();
        String str = this.f26743R;
        int i10 = com.google.android.gms.common.e.f26713a;
        Scope[] scopeArr = com.google.android.gms.common.internal.b.f26756H;
        Bundle bundle = new Bundle();
        int i11 = this.f26741P;
        com.google.android.gms.common.c[] cVarArr = com.google.android.gms.common.internal.b.f26757I;
        com.google.android.gms.common.internal.b bVar = new com.google.android.gms.common.internal.b(6, i11, i10, null, null, scopeArr, bundle, null, cVarArr, cVarArr, true, 0, false, str);
        bVar.f26768w = this.f26726A.getPackageName();
        bVar.f26771z = bundleZ;
        if (set != null) {
            bVar.f26770y = (Scope[]) set.toArray(new Scope[0]);
        }
        if (s()) {
            Account accountT = t();
            if (accountT == null) {
                accountT = new Account("<<default account>>", "com.google");
            }
            bVar.f26758A = accountT;
            if (iAccountAccessor != null) {
                bVar.f26769x = iAccountAccessor.asBinder();
            }
        } else if (N()) {
            bVar.f26758A = t();
        }
        bVar.f26759B = f26725X;
        bVar.f26760C = u();
        if (Q()) {
            bVar.f26763F = true;
        }
        try {
            synchronized (this.f26732G) {
                try {
                    IGmsServiceBroker iGmsServiceBroker = this.f26733H;
                    if (iGmsServiceBroker != null) {
                        iGmsServiceBroker.M3(new zzd(this, this.f26747V.get()), bVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            P(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            M(8, null, null, this.f26747V.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            M(8, null, null, this.f26747V.get());
        }
    }

    public void j(String str) {
        this.f26753y = str;
        a();
    }

    public boolean k() {
        boolean z10;
        synchronized (this.f26731F) {
            int i10 = this.f26738M;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public String l() {
        w wVar;
        if (!g() || (wVar = this.f26754z) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return wVar.a();
    }

    public void m(c cVar) {
        C0860j.m(cVar, "Connection progress callbacks cannot be null.");
        this.f26734I = cVar;
        g0(2, null);
    }

    public void n(e eVar) {
        eVar.a();
    }

    public boolean o() {
        return true;
    }

    public int p() {
        return com.google.android.gms.common.e.f26713a;
    }

    public final com.google.android.gms.common.c[] q() {
        q qVar = this.f26746U;
        if (qVar == null) {
            return null;
        }
        return qVar.f26801u;
    }

    public String r() {
        return this.f26753y;
    }

    public boolean s() {
        return false;
    }

    public Account t() {
        return null;
    }

    public com.google.android.gms.common.c[] u() {
        return f26725X;
    }

    protected Executor v() {
        return null;
    }

    public Bundle w() {
        return null;
    }

    public final Context x() {
        return this.f26726A;
    }

    public int y() {
        return this.f26741P;
    }

    protected Bundle z() {
        return new Bundle();
    }
}
