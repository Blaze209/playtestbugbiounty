package com.google.android.gms.dynamite;

import M7.C0858h;
import M7.C0860j;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f26891h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f26892i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f26893j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f26894k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Boolean f26895l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static m f26900q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static n f26901r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26902a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ThreadLocal f26896m = new ThreadLocal();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadLocal f26897n = new com.google.android.gms.dynamite.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final b.a f26898o = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f26885b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f26886c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f26887d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f26888e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f26889f = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f26890g = new i();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f26899p = new j();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static class a extends Exception {
        /* synthetic */ a(String str, W7.f fVar) {
            super(str);
        }

        /* synthetic */ a(String str, Throwable th, W7.f fVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface b {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        public interface a {
            int a(Context context, String str, boolean z10);

            int b(Context context, String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        public static class C0325b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26903a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26904b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f26905c = 0;
        }

        C0325b a(Context context, String str, a aVar);
    }

    private DynamiteModule(Context context) {
        C0860j.l(context);
        this.f26902a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (C0858h.b(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    public static int b(Context context, String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0226: MOVE (r6 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]) (LINE:551), block:B:116:0x0226 */
    @ResultIgnorabilityUnspecified
    public static DynamiteModule d(Context context, b bVar, String str) throws Throwable {
        k kVar;
        int i10;
        DynamiteModule dynamiteModuleG;
        IObjectWrapper iObjectWrapperG4;
        DynamiteModule dynamiteModule;
        n nVar;
        boolean z10;
        IObjectWrapper iObjectWrapperO0;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new a("null application Context", null);
        }
        ThreadLocal threadLocal = f26896m;
        k kVar2 = (k) threadLocal.get();
        k kVar3 = new k(null);
        threadLocal.set(kVar3);
        ThreadLocal threadLocal2 = f26897n;
        Long l10 = (Long) threadLocal2.get();
        long jLongValue = l10.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            b.C0325b c0325bA = bVar.a(context, str, f26898o);
            Log.i("DynamiteModule", "Considering local module " + str + ":" + c0325bA.f26903a + " and remote module " + str + ":" + c0325bA.f26904b);
            int i11 = c0325bA.f26905c;
            if (i11 != 0) {
                if (i11 == -1) {
                    if (c0325bA.f26903a != 0) {
                        i11 = -1;
                    }
                }
                if (i11 != 1 || c0325bA.f26904b != 0) {
                    if (i11 == -1) {
                        dynamiteModuleG = g(applicationContext, str);
                        kVar2 = kVar2;
                    } else {
                        try {
                            if (i11 != 1) {
                                throw new a("VersionPolicy returned invalid code:" + i11, null);
                            }
                            try {
                                try {
                                    int i12 = c0325bA.f26904b;
                                    try {
                                        try {
                                            try {
                                                synchronized (DynamiteModule.class) {
                                                    try {
                                                        if (!j(context)) {
                                                            throw new a("Remote loading disabled", null);
                                                        }
                                                        Boolean bool = f26891h;
                                                        if (bool == null) {
                                                            throw new a("Failed to determine which loading route to use.", null);
                                                        }
                                                        if (bool.booleanValue()) {
                                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i12);
                                                            synchronized (DynamiteModule.class) {
                                                                try {
                                                                    nVar = f26901r;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    while (true) {
                                                                        try {
                                                                            throw th;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (nVar == null) {
                                                                throw new a("DynamiteLoaderV2 was not cached.", null);
                                                            }
                                                            k kVar4 = (k) threadLocal.get();
                                                            if (kVar4 == null || kVar4.f26906a == null) {
                                                                throw new a("No result cursor", null);
                                                            }
                                                            Context applicationContext2 = context.getApplicationContext();
                                                            Cursor cursor = kVar4.f26906a;
                                                            ObjectWrapper.E4(null);
                                                            synchronized (DynamiteModule.class) {
                                                                z10 = f26894k >= 2;
                                                            }
                                                            if (z10) {
                                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                                iObjectWrapperO0 = nVar.E4(ObjectWrapper.E4(applicationContext2), str, i12, ObjectWrapper.E4(cursor));
                                                            } else {
                                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                                iObjectWrapperO0 = nVar.o0(ObjectWrapper.E4(applicationContext2), str, i12, ObjectWrapper.E4(cursor));
                                                            }
                                                            Context context2 = (Context) ObjectWrapper.o0(iObjectWrapperO0);
                                                            if (context2 == null) {
                                                                throw new a("Failed to get module context", null);
                                                            }
                                                            dynamiteModule = new DynamiteModule(context2);
                                                        } else {
                                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i12);
                                                            m mVarK = k(context);
                                                            if (mVarK == null) {
                                                                throw new a("Failed to create IDynamiteLoader.", null);
                                                            }
                                                            int iO0 = mVarK.o0();
                                                            if (iO0 >= 3) {
                                                                k kVar5 = (k) threadLocal.get();
                                                                if (kVar5 == null) {
                                                                    throw new a("No cached result cursor holder", null);
                                                                }
                                                                iObjectWrapperG4 = mVarK.H4(ObjectWrapper.E4(context), str, i12, ObjectWrapper.E4(kVar5.f26906a));
                                                            } else if (iO0 == 2) {
                                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                                iObjectWrapperG4 = mVarK.I4(ObjectWrapper.E4(context), str, i12);
                                                            } else {
                                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                                iObjectWrapperG4 = mVarK.G4(ObjectWrapper.E4(context), str, i12);
                                                            }
                                                            Object objO0 = ObjectWrapper.o0(iObjectWrapperG4);
                                                            if (objO0 == null) {
                                                                throw new a("Failed to load remote module.", null);
                                                            }
                                                            dynamiteModule = new DynamiteModule((Context) objO0);
                                                        }
                                                        dynamiteModuleG = dynamiteModule;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        } catch (RemoteException e10) {
                                            e = e10;
                                            throw new a("Failed to load remote module.", e, null);
                                        } catch (a e11) {
                                            throw e11;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            T7.e.a(context, th);
                                            throw new a("Failed to load remote module.", th, null);
                                        }
                                    } catch (RemoteException e12) {
                                        e = e12;
                                        throw new a("Failed to load remote module.", e, null);
                                    } catch (a e13) {
                                        throw e13;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        T7.e.a(context, th);
                                        throw new a("Failed to load remote module.", th, null);
                                    }
                                } catch (a e14) {
                                    e = e14;
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());
                                    i10 = c0325bA.f26903a;
                                    if (i10 != 0 || bVar.a(context, str, new l(i10, 0)).f26905c != -1) {
                                        throw new a("Remote load failed. No local fallback found.", e, null);
                                    }
                                    dynamiteModuleG = g(applicationContext, str);
                                }
                            } catch (a e15) {
                                e = e15;
                                kVar2 = kVar2;
                                Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());
                                i10 = c0325bA.f26903a;
                                if (i10 != 0) {
                                }
                                throw new a("Remote load failed. No local fallback found.", e, null);
                            } catch (Throwable th7) {
                                th = th7;
                                if (jLongValue == 0) {
                                    f26897n.remove();
                                } else {
                                    f26897n.set(l10);
                                }
                                Cursor cursor2 = kVar3.f26906a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                f26896m.set(kVar2);
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            kVar2 = kVar;
                        }
                    }
                    if (jLongValue == 0) {
                        f26897n.remove();
                    } else {
                        f26897n.set(l10);
                    }
                    Cursor cursor3 = kVar3.f26906a;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    f26896m.set(kVar2);
                    return dynamiteModuleG;
                }
            }
            throw new a("No acceptable module " + str + " found. Local version is " + c0325bA.f26903a + " and remote version is " + c0325bA.f26904b + ".", null);
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:139:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:105:0x0177 A[Catch: all -> 0x00eb, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00eb, blocks: (B:3:0x0002, B:64:0x00e0, B:66:0x00e6, B:73:0x010a, B:101:0x0169, B:105:0x0177, B:123:0x01c9, B:124:0x01cc, B:118:0x01c1, B:71:0x00ef, B:126:0x01ce, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00dd, B:21:0x0049, B:45:0x00a0, B:48:0x00a3, B:55:0x00bb, B:63:0x00df, B:61:0x00c1), top: B:136:0x0002, inners: #5, #12 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00af A[Catch: all -> 0x0036, TryCatch #10 {, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b8, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:43:0x0097, B:44:0x009f, B:39:0x0072, B:41:0x0078, B:42:0x0089, B:47:0x00a2, B:50:0x00a5, B:51:0x00af, B:17:0x003e), top: B:142:0x0026, inners: #2 }] */
    public static int e(Context context, String str, boolean z10) {
        Throwable th;
        RemoteException e10;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f26891h;
                Cursor cursor2 = null;
                int iE4 = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    h(classLoader);
                                } catch (a unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!j(context)) {
                                    return 0;
                                }
                                if (f26893j) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (bool2.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iF = f(context, str, z10, true);
                                            String str2 = f26892i;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader classLoaderA = W7.d.a();
                                                if (classLoaderA == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        W7.b.a();
                                                        String str3 = f26892i;
                                                        C0860j.l(str3);
                                                        classLoaderA = W7.a.a(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = f26892i;
                                                        C0860j.l(str4);
                                                        classLoaderA = new com.google.android.gms.dynamite.a(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                h(classLoaderA);
                                                declaredField.set(null, classLoaderA);
                                                f26891h = bool2;
                                                return iF;
                                            }
                                            return iF;
                                        } catch (a unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                            }
                            f26891h = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e11) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e11.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z10, false);
                    } catch (a e12) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e12.getMessage());
                        return 0;
                    }
                }
                m mVarK = k(context);
                try {
                    if (mVarK != null) {
                        try {
                            int iO0 = mVarK.o0();
                            if (iO0 >= 3) {
                                k kVar = (k) f26896m.get();
                                if (kVar == null || (cursor = kVar.f26906a) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.o0(mVarK.J4(ObjectWrapper.E4(context), str, z10, ((Long) f26897n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i10 = cursor3.getInt(0);
                                                cursor2 = (i10 <= 0 || !i(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iE4 = i10;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e13) {
                                            e10 = e13;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e10.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iE4 = cursor.getInt(0);
                                }
                            } else if (iO0 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iE4 = mVarK.F4(ObjectWrapper.E4(context), str, z10);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iE4 = mVarK.E4(ObjectWrapper.E4(context), str, z10);
                            }
                        } catch (RemoteException e14) {
                            e10 = e14;
                        }
                    }
                    return iE4;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            T7.e.a(context, th4);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private static int f(Context context, String str, boolean z10, boolean z11) throws Throwable {
        Throwable th;
        Exception e10;
        ?? r10 = 0;
        ?? r11 = 0;
        ?? r12 = 0;
        ?? r13 = 0;
        try {
            try {
                boolean z12 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f26897n.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z13 = false;
                            int i10 = cursorQuery.getInt(0);
                            if (i10 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f26892i = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f26894k = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z12 = false;
                                            }
                                            f26893j = z12;
                                            z13 = z12;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (i(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z11 && z13) {
                                throw new a("forcing fallback to container DynamiteLoader impl", r12 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i10;
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        if (e10 instanceof a) {
                            throw e10;
                        }
                        throw new a("V2 version check failed: " + e10.getMessage(), e10, r11 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.", r13 == true ? 1 : 0);
            } catch (Throwable th3) {
                th = th3;
                r10 = context;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (Exception e12) {
            e10 = e12;
        } catch (Throwable th4) {
            th = th4;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    private static DynamiteModule g(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void h(ClassLoader classLoader) throws a {
        n nVar;
        W7.f fVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                nVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                nVar = iInterfaceQueryLocalInterface instanceof n ? (n) iInterfaceQueryLocalInterface : new n(iBinder);
            }
            f26901r = nVar;
        } catch (ClassNotFoundException e10) {
            e = e10;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (IllegalAccessException e11) {
            e = e11;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (InstantiationException e12) {
            e = e12;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (NoSuchMethodException e13) {
            e = e13;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (InvocationTargetException e14) {
            e = e14;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        }
    }

    private static boolean i(Cursor cursor) {
        k kVar = (k) f26896m.get();
        if (kVar == null || kVar.f26906a != null) {
            return false;
        }
        kVar.f26906a = cursor;
        return true;
    }

    private static boolean j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f26895l)) {
            return true;
        }
        boolean z10 = false;
        if (f26895l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (com.google.android.gms.common.e.f().h(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            f26895l = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f26893j = true;
            }
        }
        if (!z10) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z10;
    }

    private static m k(Context context) {
        m mVar;
        synchronized (DynamiteModule.class) {
            m mVar2 = f26900q;
            if (mVar2 != null) {
                return mVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    mVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder);
                }
                if (mVar != null) {
                    f26900q = mVar;
                    return mVar;
                }
            } catch (Exception e10) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e10.getMessage());
            }
            return null;
        }
    }

    public IBinder c(String str) throws a {
        try {
            return (IBinder) this.f26902a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new a("Failed to instantiate module class: ".concat(String.valueOf(str)), e10, null);
        }
    }
}
