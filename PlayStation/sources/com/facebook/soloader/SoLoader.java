package com.facebook.soloader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public class SoLoader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static x f26118b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f26129m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f26119c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Context f26120d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile E[] f26121e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f26122f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static W6.i f26123g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f26124h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<String, Object> f26125i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Set<String> f26126j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, Object> f26127k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f26128l = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f26130n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static l f26131o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f26117a = true;

    public static final class a extends UnsatisfiedLinkError {
        a(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.j()) + " error: " + str);
            initCause(th);
        }
    }

    private static int A() {
        f26119c.writeLock().lock();
        try {
            int i10 = f26129m;
            int i11 = (i10 & 2) != 0 ? 1 : 0;
            if ((i10 & 256) != 0) {
                i11 |= 4;
            }
            if ((i10 & 128) == 0) {
                i11 |= 8;
            }
            return i11;
        } finally {
            f26119c.writeLock().unlock();
        }
    }

    private static int B(int i10) {
        return (i10 & 2048) != 0 ? 1 : 0;
    }

    @SuppressLint({"CatchGeneralException"})
    private static W6.h C(String str, UnsatisfiedLinkError unsatisfiedLinkError, W6.h hVar) {
        p.g("SoLoader", "Running a recovery step for " + str + " due to " + unsatisfiedLinkError.toString());
        ReentrantReadWriteLock reentrantReadWriteLock = f26119c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (hVar == null) {
                try {
                    hVar = j();
                    if (hVar == null) {
                        p.g("SoLoader", "No recovery strategy");
                        throw unsatisfiedLinkError;
                    }
                } catch (v e10) {
                    p.c("SoLoader", "Base APK not found during recovery", e10);
                    throw e10;
                } catch (Exception e11) {
                    p.c("SoLoader", "Got an exception during recovery, will throw the initial error instead", e11);
                    throw unsatisfiedLinkError;
                }
            }
            if (D(unsatisfiedLinkError, hVar)) {
                f26122f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
                return hVar;
            }
            reentrantReadWriteLock.writeLock().unlock();
            p.g("SoLoader", "Failed to recover");
            throw unsatisfiedLinkError;
        } catch (Throwable th) {
            f26119c.writeLock().unlock();
            throw th;
        }
    }

    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock"})
    private static boolean D(UnsatisfiedLinkError unsatisfiedLinkError, W6.h hVar) {
        V6.b.h(hVar);
        try {
            boolean zA = hVar.a(unsatisfiedLinkError, f26121e);
            V6.b.g(null);
            return zA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                V6.b.g(th);
                throw th2;
            }
        }
    }

    private static void a(ArrayList<E> arrayList, int i10) {
        C2004a c2004a = new C2004a(f26120d, i10);
        p.a("SoLoader", "Adding application source: " + c2004a.toString());
        arrayList.add(0, c2004a);
    }

    @SuppressLint({"CatchGeneralException"})
    private static void b(Context context, ArrayList<E> arrayList, boolean z10) {
        if ((f26129m & 8) != 0) {
            return;
        }
        arrayList.add(0, new C2006c(context, "lib-main", !z10));
    }

    private static void c(Context context, ArrayList<E> arrayList) {
        C2007d c2007d = new C2007d(context);
        p.a("SoLoader", "validating/adding directApk source: " + c2007d.toString());
        if (c2007d.o()) {
            arrayList.add(0, c2007d);
        }
    }

    private static void d(ArrayList<E> arrayList) {
        String str = SysUtil.k() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = str2 + ":" + str;
        }
        for (String str3 : new HashSet(Arrays.asList(str.split(":")))) {
            p.a("SoLoader", "adding system library source: " + str3);
            arrayList.add(new C2009f(new File(str3), 2));
        }
    }

    private static void e(Context context, ArrayList<E> arrayList) {
        F f10 = new F();
        p.a("SoLoader", "adding systemLoadWrapper source: " + f10);
        arrayList.add(0, f10);
    }

    private static void f() {
        if (!r()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    private static void g(String str, String str2, int i10, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        ReentrantReadWriteLock reentrantReadWriteLock = f26119c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f26121e == null) {
                p.b("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z10 = true;
            } else {
                z10 = false;
            }
            if (f26117a) {
                if (str2 != null) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (E e10 : f26121e) {
                            if (x(e10, str, i10, threadPolicy)) {
                                f26119c.readLock().unlock();
                                if (f26117a) {
                                    if (str2 != null) {
                                        Api18TraceUtils.b();
                                    }
                                    Api18TraceUtils.b();
                                }
                                if (z10) {
                                    StrictMode.setThreadPolicy(threadPolicy);
                                    return;
                                }
                                return;
                            }
                        }
                        throw B.b(str, f26120d, f26121e);
                    } catch (IOException e11) {
                        C c10 = new C(str, e11.toString());
                        c10.initCause(e11);
                        throw c10;
                    }
                } catch (Throwable th) {
                    f26119c.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                if (f26117a) {
                    if (str2 != null) {
                        Api18TraceUtils.b();
                    }
                    Api18TraceUtils.b();
                }
                if (z10) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            f26119c.readLock().unlock();
            throw th3;
        }
    }

    private static int h(Context context) {
        int i10 = f26130n;
        if (i10 != 0) {
            return i10;
        }
        int i11 = 1;
        if (context == null) {
            p.a("SoLoader", "context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i12 = applicationInfo.flags;
        if ((i12 & 1) != 0) {
            i11 = (i12 & 128) != 0 ? 3 : 2;
        }
        p.a("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i11);
        return i11;
    }

    private static int i() {
        int i10 = f26130n;
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    public static void init(Context context, int i10) {
        k(context, i10, null);
    }

    private static synchronized W6.h j() {
        W6.i iVar;
        iVar = f26123g;
        return iVar == null ? null : iVar.get();
    }

    public static void k(Context context, int i10, x xVar) {
        if (r()) {
            p.g("SoLoader", "SoLoader already initialized");
            return;
        }
        p.g("SoLoader", "Initializing SoLoader: " + i10);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean zO = o(context);
            f26128l = zO;
            if (zO) {
                int iH = h(context);
                f26130n = iH;
                if ((i10 & 128) == 0 && SysUtil.l(context, iH)) {
                    i10 |= 8;
                }
                p(context, xVar, i10);
                q(context, i10);
                p.f("SoLoader", "Init SoLoader delegate");
                U6.a.b(new u());
            } else {
                n();
                p.f("SoLoader", "Init System Loader delegate");
                U6.a.b(new U6.c());
            }
            p.g("SoLoader", "SoLoader initialized: " + i10);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    public static void l(Context context, l lVar) {
        synchronized (SoLoader.class) {
            f26131o = lVar;
        }
        init(context, 0);
    }

    public static void m(Context context, boolean z10) {
        try {
            k(context, z10 ? 1 : 0, null);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void n() {
        if (f26121e != null) {
            return;
        }
        f26119c.writeLock().lock();
        try {
            if (f26121e != null) {
                return;
            }
            f26121e = new E[0];
        } finally {
            f26119c.writeLock().unlock();
        }
    }

    private static boolean o(Context context) {
        String packageName;
        if (f26131o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            packageName = context.getPackageName();
            try {
                bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            } catch (Exception e10) {
                e = e10;
                p.h("SoLoader", "Unexpected issue with package manager (" + packageName + ")", e);
            }
        } catch (Exception e11) {
            e = e11;
            packageName = null;
        }
        return bundle == null || bundle.getBoolean("com.facebook.soloader.enabled", true);
    }

    private static synchronized void p(Context context, x xVar, int i10) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    p.g("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                } else {
                    context = applicationContext;
                }
                f26120d = context;
                f26123g = new W6.f(context, B(i10));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (xVar != null || f26118b == null) {
            if (xVar != null) {
                f26118b = xVar;
            } else {
                f26118b = new o(new y());
            }
        }
    }

    private static void q(Context context, int i10) {
        if (f26121e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f26119c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f26121e != null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            f26129m = i10;
            ArrayList arrayList = new ArrayList();
            boolean z10 = true;
            boolean z11 = (i10 & 512) != 0;
            boolean z12 = (i10 & 1024) != 0;
            if (z11) {
                e(context, arrayList);
            } else if (z12) {
                d(arrayList);
                arrayList.add(0, new C2008e("base"));
            } else {
                d(arrayList);
                if (context != null) {
                    if ((i10 & 1) != 0) {
                        a(arrayList, i());
                        p.a("SoLoader", "Adding exo package source: lib-main");
                        arrayList.add(0, new k(context, "lib-main"));
                    } else {
                        if (SysUtil.l(context, f26130n)) {
                            c(context, arrayList);
                        }
                        a(arrayList, i());
                        if ((i10 & 4096) == 0) {
                            z10 = false;
                        }
                        b(context, arrayList, z10);
                    }
                }
            }
            E[] eArr = (E[]) arrayList.toArray(new E[arrayList.size()]);
            int iA = A();
            int length = eArr.length;
            while (true) {
                int i11 = length - 1;
                if (length <= 0) {
                    f26121e = eArr;
                    f26122f.getAndIncrement();
                    p.d("SoLoader", "init finish: " + f26121e.length + " SO sources prepared");
                    f26119c.writeLock().unlock();
                    return;
                }
                p.d("SoLoader", "Preparing SO source: " + eArr[i11]);
                boolean z13 = f26117a;
                if (z13) {
                    Api18TraceUtils.a("SoLoader", "_", eArr[i11].getClass().getSimpleName());
                }
                eArr[i11].e(iA);
                if (z13) {
                    Api18TraceUtils.b();
                }
                length = i11;
            }
        } catch (Throwable th) {
            f26119c.writeLock().unlock();
            throw th;
        }
    }

    public static boolean r() {
        if (f26121e != null) {
            return true;
        }
        f26119c.readLock().lock();
        try {
            return f26121e != null;
        } finally {
            f26119c.readLock().unlock();
        }
    }

    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock"})
    static void s(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        V6.b.d(str, i10);
        try {
            V6.b.c(null, w(str, null, null, i10 | 1, threadPolicy));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                V6.b.c(th, false);
                throw th2;
            }
        }
    }

    public static boolean t(String str) {
        return f26128l ? u(str, 0) : U6.a.d(str);
    }

    public static boolean u(String str, int i10) {
        Boolean boolZ = z(str);
        if (boolZ != null) {
            return boolZ.booleanValue();
        }
        if (!f26128l) {
            return U6.a.d(str);
        }
        if (f26130n != 2) {
        }
        return y(str, i10);
    }

    private static boolean v(String str, String str2, String str3, int i10, StrictMode.ThreadPolicy threadPolicy) {
        W6.h hVarC = null;
        while (true) {
            try {
                return w(str, str2, str3, i10, threadPolicy);
            } catch (UnsatisfiedLinkError e10) {
                hVarC = C(str, e10, hVarC);
            }
        }
    }

    private static boolean w(String str, String str2, String str3, int i10, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        Object obj;
        Object obj2;
        if (!TextUtils.isEmpty(str2) && f26126j.contains(str2)) {
            return false;
        }
        Set<String> set = f26124h;
        if (set.contains(str) && str3 == null) {
            return false;
        }
        synchronized (SoLoader.class) {
            try {
                if (!set.contains(str)) {
                    z10 = false;
                } else {
                    if (str3 == null) {
                        return false;
                    }
                    z10 = true;
                }
                Map<String, Object> map = f26125i;
                if (map.containsKey(str)) {
                    obj = map.get(str);
                } else {
                    Object obj3 = new Object();
                    map.put(str, obj3);
                    obj = obj3;
                }
                Map<String, Object> map2 = f26127k;
                if (map2.containsKey(str2)) {
                    obj2 = map2.get(str2);
                } else {
                    Object obj4 = new Object();
                    map2.put(str2, obj4);
                    obj2 = obj4;
                }
                ReentrantReadWriteLock reentrantReadWriteLock = f26119c;
                reentrantReadWriteLock.readLock().lock();
                try {
                    synchronized (obj) {
                        if (!z10) {
                            if (set.contains(str)) {
                                if (str3 == null) {
                                    reentrantReadWriteLock.readLock().unlock();
                                    return false;
                                }
                                z10 = true;
                            }
                            if (!z10) {
                                try {
                                    p.a("SoLoader", "About to load: " + str);
                                    g(str, str2, i10, threadPolicy);
                                    p.a("SoLoader", "Loaded: " + str);
                                    set.add(str);
                                } catch (UnsatisfiedLinkError e10) {
                                    String message = e10.getMessage();
                                    if (message == null || !message.contains("unexpected e_machine:")) {
                                        throw e10;
                                    }
                                    throw new a(e10, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                }
                            }
                        }
                        synchronized (obj2) {
                            if ((i10 & 16) == 0 && str3 != null) {
                                try {
                                    if (TextUtils.isEmpty(str2) || !f26126j.contains(str2)) {
                                        boolean z11 = f26117a;
                                        if (z11 && f26131o == null) {
                                            Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                        }
                                        try {
                                            try {
                                                p.a("SoLoader", "About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                                l lVar = f26131o;
                                                if (lVar != null) {
                                                    lVar.a(str2);
                                                } else {
                                                    r.a(str2);
                                                }
                                                f26126j.add(str2);
                                                if (z11 && f26131o == null) {
                                                    Api18TraceUtils.b();
                                                }
                                            } catch (Throwable th) {
                                                if (f26117a && f26131o == null) {
                                                    Api18TraceUtils.b();
                                                }
                                                throw th;
                                            }
                                        } catch (UnsatisfiedLinkError e11) {
                                            throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e11);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        return !z10;
                    }
                } catch (Throwable th3) {
                    f26119c.readLock().unlock();
                    throw th3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock", "MissingSoLoaderLibrary"})
    private static boolean x(E e10, String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        V6.b.l(e10);
        try {
            boolean z10 = e10.d(str, i10, threadPolicy) != 0;
            V6.b.k(null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                V6.b.k(th);
                throw th2;
            }
        }
    }

    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock"})
    private static boolean y(String str, int i10) {
        l lVar = f26131o;
        String strB = lVar != null ? lVar.b(str) : r.b(str);
        String str2 = strB != null ? strB : str;
        V6.b.f(str, strB, i10);
        try {
            boolean zV = v(System.mapLibraryName(str2), str, strB, i10, null);
            V6.b.e(null, zV);
            return zV;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                V6.b.e(th, false);
                throw th2;
            }
        }
    }

    private static Boolean z(String str) {
        Boolean boolValueOf;
        if (f26121e != null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f26119c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f26121e == null) {
                if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    synchronized (SoLoader.class) {
                        try {
                            boolean zContains = f26124h.contains(str);
                            boolean z10 = !zContains;
                            if (!zContains) {
                                System.loadLibrary(str);
                            }
                            boolValueOf = Boolean.valueOf(z10);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return boolValueOf;
                }
                f();
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th2) {
            f26119c.readLock().unlock();
            throw th2;
        }
    }
}
