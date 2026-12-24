package p198m8;

import M7.C0860j;
import T7.d;
import T7.f;
import T7.n;
import T7.p;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p138i8.b;
import p138i8.h;
import p138i8.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f40250r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f40251s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f40252t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f40253u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f40254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f40255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future<?> f40257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f40258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<f> f40259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f40260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b f40262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f40263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkSource f40264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f40265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f40266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f40267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, d> f40268o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicInteger f40269p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f40270q;

    public a(Context context, int i10, String str) {
        String packageName = context.getPackageName();
        this.f40254a = new Object();
        this.f40256c = 0;
        this.f40259f = new HashSet();
        this.f40260g = true;
        this.f40263j = f.a();
        this.f40268o = new HashMap();
        this.f40269p = new AtomicInteger(0);
        C0860j.m(context, "WakeLock: context must not be null");
        C0860j.g(str, "WakeLock: wakeLockName must not be empty");
        this.f40267n = context.getApplicationContext();
        this.f40266m = str;
        this.f40262i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f40265l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f40265l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new i(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i10, str);
        this.f40255b = wakeLockNewWakeLock;
        if (p.c(context)) {
            WorkSource workSourceB = p.b(context, n.b(packageName) ? context.getPackageName() : packageName);
            this.f40264k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f40251s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f40252t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f40251s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f40251s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f40270q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f40254a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f40265l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f40256c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f40260g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f40259f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f40259f);
        this.f40259f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    private final void h(int i10) {
        synchronized (this.f40254a) {
            try {
                if (b()) {
                    if (this.f40260g) {
                        int i11 = this.f40256c - 1;
                        this.f40256c = i11;
                        if (i11 > 0) {
                            return;
                        }
                    } else {
                        this.f40256c = 0;
                    }
                    g();
                    Iterator<d> it = this.f40268o.values().iterator();
                    while (it.hasNext()) {
                        it.next().f40272a = 0;
                    }
                    this.f40268o.clear();
                    Future<?> future = this.f40257d;
                    if (future != null) {
                        future.cancel(false);
                        this.f40257d = null;
                        this.f40258e = 0L;
                    }
                    this.f40261h = 0;
                    if (this.f40255b.isHeld()) {
                        try {
                            try {
                                this.f40255b.release();
                                if (this.f40262i != null) {
                                    this.f40262i = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f40265l).concat(" failed to release!"), e10);
                                if (this.f40262i != null) {
                                    this.f40262i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f40262i != null) {
                                this.f40262i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f40265l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
            Log.wtf("WakeLock", e10.toString());
        }
    }

    public void a(long j10) {
        this.f40269p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f40250r), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f40254a) {
            try {
                if (!b()) {
                    this.f40262i = b.b(false, null);
                    this.f40255b.acquire();
                    this.f40263j.b();
                }
                this.f40256c++;
                this.f40261h++;
                f(null);
                d dVar = this.f40268o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f40268o.put(null, dVar);
                }
                dVar.f40272a++;
                long jB = this.f40263j.b();
                long j11 = Long.MAX_VALUE - jB > jMax ? jB + jMax : Long.MAX_VALUE;
                if (j11 > this.f40258e) {
                    this.f40258e = j11;
                    Future<?> future = this.f40257d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f40257d = this.f40270q.schedule(new Runnable() { // from class: m8.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f40271q);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z10;
        synchronized (this.f40254a) {
            z10 = this.f40256c > 0;
        }
        return z10;
    }

    public void c() {
        if (this.f40269p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f40265l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f40254a) {
            try {
                f(null);
                if (this.f40268o.containsKey(null)) {
                    d dVar = this.f40268o.get(null);
                    if (dVar != null) {
                        int i10 = dVar.f40272a - 1;
                        dVar.f40272a = i10;
                        if (i10 == 0) {
                            this.f40268o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f40265l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z10) {
        synchronized (this.f40254a) {
            this.f40260g = z10;
        }
    }
}
