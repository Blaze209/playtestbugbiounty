package p354x;

import A.G;
import A.H;
import A.L;
import A.P;
import A.Q0;
import A.R0;
import A.S0;
import A.U;
import A.V;
import A.r1;
import D.f;
import F.n;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.concurrent.futures.c;
import androidx.core.os.g;
import com.google.common.util.concurrent.q;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: x.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraX.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3259y {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f48681o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final SparseArray<Integer> f48682p = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final P f48683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f48684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3260z f48685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f48686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f48687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HandlerThread f48688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private H f48689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private G f48690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r1 f48691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u0 f48692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q<Void> f48693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f48694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q<Void> f48695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f48696n;

    /* JADX INFO: renamed from: x.y$a */
    /* JADX INFO: compiled from: CameraX.java */
    private enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public C3259y(Context context, C3260z.b bVar) {
        this(context, bVar, new S0());
    }

    private static void f(Integer num) {
        synchronized (f48681o) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray<Integer> sparseArray = f48682p;
                int iIntValue = sparseArray.get(num.intValue()).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                y();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static C3260z.b j(Context context) {
        ComponentCallbacks2 componentCallbacks2B = f.b(context);
        if (componentCallbacks2B instanceof C3260z.b) {
            return (C3260z.b) componentCallbacks2B;
        }
        try {
            Context contextA = f.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (C3260z.b) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            C3236g0.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e11) {
            e = e11;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e12) {
            e = e12;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e15) {
            e = e15;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            C3236g0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    private static void m(Integer num) {
        synchronized (f48681o) {
            try {
                if (num == null) {
                    return;
                }
                p340w0.f.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f48682p;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                y();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(final Executor executor, final long j10, final int i10, final Context context, final c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: x.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f48649q.q(context, executor, i10, aVar, j10);
            }
        });
    }

    private q<Void> o(final Context context) {
        q<Void> qVarA;
        synchronized (this.f48684b) {
            p340w0.f.j(this.f48694l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f48694l = a.INITIALIZING;
            qVarA = c.a(new c.InterfaceC0194c() { // from class: x.t
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f48647a.r(context, aVar);
                }
            });
        }
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(Executor executor, long j10, int i10, Context context, c.a aVar) {
        n(executor, j10, i10 + 1, context, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x0112 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0120 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0128 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x012c A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0159 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x015d A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0162 A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #4 {all -> 0x006d, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0040, B:9:0x005a, B:11:0x0064, B:20:0x0076, B:22:0x0085, B:23:0x0088, B:25:0x0093, B:26:0x009f, B:27:0x00a0, B:28:0x00ac, B:29:0x00ad, B:30:0x00b9, B:31:0x00ba, B:35:0x00d3, B:36:0x0112, B:37:0x0114, B:40:0x011a, B:42:0x0120, B:43:0x0128, B:45:0x012c, B:46:0x0159, B:48:0x015d, B:49:0x0162, B:54:0x016f, B:38:0x0115, B:39:0x0119), top: B:59:0x0014, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x012c, please report this as an issue */
    public /* synthetic */ void q(Context context, final Executor executor, final int i10, final c.a aVar, final long j10) {
        u0.c cVarE;
        C2.a.c("CX:initAndRetryRecursively");
        final Context contextA = f.a(context);
        try {
            try {
                H.a aVarD0 = this.f48685c.d0(null);
                if (aVarD0 == null) {
                    throw new C3234f0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                U uA = U.a(this.f48686d, this.f48687e);
                C3252q c3252qB0 = this.f48685c.b0(null);
                this.f48689g = aVarD0.a(contextA, uA, c3252qB0, this.f48685c.e0());
                G.a aVarG0 = this.f48685c.g0(null);
                if (aVarG0 == null) {
                    throw new C3234f0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                this.f48690h = aVarG0.a(contextA, this.f48689g.c(), this.f48689g.a());
                r1.c cVarJ0 = this.f48685c.j0(null);
                if (cVarJ0 == null) {
                    throw new C3234f0(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                this.f48691i = cVarJ0.a(contextA);
                if (executor instanceof ExecutorC3247m) {
                    ((ExecutorC3247m) executor).d(this.f48689g);
                }
                this.f48683a.e(this.f48689g);
                V.a(contextA, this.f48683a, c3252qB0);
                if (i10 > 1) {
                    x(null);
                }
                u();
                aVar.c(null);
                C2.a.f();
            } catch (Throwable th) {
                C2.a.f();
                throw th;
            }
        } catch (V.b e10) {
            e = e10;
            L l10 = new L(j10, i10, e);
            cVarE = this.f48692j.e(l10);
            x(l10);
            if (cVarE.d() || i10 >= Integer.MAX_VALUE) {
                synchronized (this.f48684b) {
                    this.f48694l = a.INITIALIZING_ERROR;
                }
                if (cVarE.c()) {
                    u();
                    aVar.c(null);
                } else if (e instanceof V.b) {
                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((V.b) e).a();
                    C3236g0.d("CameraX", str, e);
                    aVar.f(new C3234f0(new C3253s(3, str)));
                } else if (e instanceof C3234f0) {
                    aVar.f(e);
                } else {
                    aVar.f(new C3234f0(e));
                }
            } else {
                C3236g0.m("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e);
                g.b(this.f48687e, new Runnable() { // from class: x.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48673q.p(executor, j10, i10, contextA, aVar);
                    }
                }, "retry_token", cVarE.b());
            }
        } catch (RuntimeException e11) {
            e = e11;
            L l11 = new L(j10, i10, e);
            cVarE = this.f48692j.e(l11);
            x(l11);
            if (cVarE.d()) {
                synchronized (this.f48684b) {
                    this.f48694l = a.INITIALIZING_ERROR;
                    if (cVarE.c()) {
                        u();
                        aVar.c(null);
                    } else if (e instanceof V.b) {
                        String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((V.b) e).a();
                        C3236g0.d("CameraX", str2, e);
                        aVar.f(new C3234f0(new C3253s(3, str2)));
                    } else if (e instanceof C3234f0) {
                        aVar.f(e);
                    } else {
                        aVar.f(new C3234f0(e));
                    }
                }
            } else {
                synchronized (this.f48684b) {
                    this.f48694l = a.INITIALIZING_ERROR;
                    if (cVarE.c()) {
                        u();
                        aVar.c(null);
                    } else if (e instanceof V.b) {
                        String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((V.b) e).a();
                        C3236g0.d("CameraX", str3, e);
                        aVar.f(new C3234f0(new C3253s(3, str3)));
                    } else if (e instanceof C3234f0) {
                        aVar.f(e);
                    } else {
                        aVar.f(new C3234f0(e));
                    }
                }
            }
        } catch (C3234f0 e12) {
            e = e12;
            L l12 = new L(j10, i10, e);
            cVarE = this.f48692j.e(l12);
            x(l12);
            if (cVarE.d()) {
                synchronized (this.f48684b) {
                    this.f48694l = a.INITIALIZING_ERROR;
                    if (cVarE.c()) {
                        u();
                        aVar.c(null);
                    } else if (e instanceof V.b) {
                        String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((V.b) e).a();
                        C3236g0.d("CameraX", str4, e);
                        aVar.f(new C3234f0(new C3253s(3, str4)));
                    } else if (e instanceof C3234f0) {
                        aVar.f(e);
                    } else {
                        aVar.f(new C3234f0(e));
                    }
                }
            } else {
                synchronized (this.f48684b) {
                    this.f48694l = a.INITIALIZING_ERROR;
                    if (cVarE.c()) {
                        u();
                        aVar.c(null);
                    } else if (e instanceof V.b) {
                        String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((V.b) e).a();
                        C3236g0.d("CameraX", str5, e);
                        aVar.f(new C3234f0(new C3253s(3, str5)));
                    } else if (e instanceof C3234f0) {
                        aVar.f(e);
                    } else {
                        aVar.f(new C3234f0(e));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(Context context, c.a aVar) {
        n(this.f48686d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(c.a aVar) {
        if (this.f48688f != null) {
            Executor executor = this.f48686d;
            if (executor instanceof ExecutorC3247m) {
                ((ExecutorC3247m) executor).c();
            }
            this.f48688f.quit();
        }
        aVar.c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object t(final c.a aVar) {
        this.f48683a.c().d(new Runnable() { // from class: x.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f48670q.s(aVar);
            }
        }, this.f48686d);
        return "CameraX shutdownInternal";
    }

    private void u() {
        synchronized (this.f48684b) {
            this.f48694l = a.INITIALIZED;
        }
    }

    private q<Void> w() {
        synchronized (this.f48684b) {
            try {
                this.f48687e.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.f48694l.ordinal();
                if (iOrdinal == 0) {
                    this.f48694l = a.SHUTDOWN;
                    return n.p(null);
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.f48694l = a.SHUTDOWN;
                    f(this.f48696n);
                    this.f48695m = c.a(new c.InterfaceC0194c() { // from class: x.v
                        @Override // androidx.concurrent.futures.c.InterfaceC0194c
                        public final Object a(c.a aVar) {
                            return this.f48667a.t(aVar);
                        }
                    });
                }
                return this.f48695m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void x(u0.b bVar) {
        if (C2.a.h()) {
            C2.a.j("CX:CameraProvider-RetryStatus", bVar != null ? bVar.a() : -1);
        }
    }

    private static void y() {
        SparseArray<Integer> sparseArray = f48682p;
        if (sparseArray.size() == 0) {
            C3236g0.i();
            return;
        }
        if (sparseArray.get(3) != null) {
            C3236g0.j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            C3236g0.j(4);
        } else if (sparseArray.get(5) != null) {
            C3236g0.j(5);
        } else if (sparseArray.get(6) != null) {
            C3236g0.j(6);
        }
    }

    private static void z(Context context, Q0 q10, p189m.a<Context, Q0> aVar) {
        if (q10 != null) {
            C3236g0.a("CameraX", "QuirkSettings from CameraXConfig: " + q10);
        } else {
            q10 = aVar.apply(context);
            C3236g0.a("CameraX", "QuirkSettings from app metadata: " + q10);
        }
        if (q10 == null) {
            q10 = R0.f66b;
            C3236g0.a("CameraX", "QuirkSettings by default: " + q10);
        }
        R0.b().d(q10);
    }

    public G g() {
        G g10 = this.f48690h;
        if (g10 != null) {
            return g10;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public H h() {
        H h10 = this.f48689g;
        if (h10 != null) {
            return h10;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public P i() {
        return this.f48683a;
    }

    public r1 k() {
        r1 r1Var = this.f48691i;
        if (r1Var != null) {
            return r1Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public q<Void> l() {
        return this.f48693k;
    }

    public q<Void> v() {
        return w();
    }

    C3259y(Context context, C3260z.b bVar, p189m.a<Context, Q0> aVar) {
        this.f48683a = new P();
        this.f48684b = new Object();
        this.f48694l = a.UNINITIALIZED;
        this.f48695m = n.p(null);
        if (bVar != null) {
            this.f48685c = bVar.getCameraXConfig();
        } else {
            C3260z.b bVarJ = j(context);
            if (bVarJ == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.f48685c = bVarJ.getCameraXConfig();
        }
        z(context, this.f48685c.h0(), aVar);
        Executor executorC0 = this.f48685c.c0(null);
        Handler handlerI0 = this.f48685c.i0(null);
        this.f48686d = executorC0 == null ? new ExecutorC3247m() : executorC0;
        if (handlerI0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f48688f = handlerThread;
            handlerThread.start();
            this.f48687e = g.a(handlerThread.getLooper());
        } else {
            this.f48688f = null;
            this.f48687e = handlerI0;
        }
        Integer num = (Integer) this.f48685c.h(C3260z.f48708Q, null);
        this.f48696n = num;
        m(num);
        this.f48692j = new u0.a(this.f48685c.f0()).a();
        this.f48693k = o(context);
    }
}
