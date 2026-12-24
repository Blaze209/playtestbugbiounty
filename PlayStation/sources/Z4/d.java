package Z4;

import K5.C0792t;
import K5.C0793u;
import K5.x;
import K5.y;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: Fresco.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f12729a = d.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f12730b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f12731c = false;

    private d() {
    }

    public static C0792t a() {
        return b().j();
    }

    public static x b() {
        return x.l();
    }

    public static boolean c() {
        return f12731c;
    }

    public static void d(Context context) {
        e(context, null, null);
    }

    public static void e(Context context, C0793u c0793u, b bVar) {
        f(context, c0793u, bVar, true);
    }

    public static void f(Context context, C0793u c0793u, b bVar, boolean z10) {
        if (V5.b.d()) {
            V5.b.a("Fresco#initialize");
        }
        if (f12731c) {
            M4.a.F(f12729a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            f12731c = true;
        }
        y.b(z10);
        if (!U6.a.c()) {
            if (V5.b.d()) {
                V5.b.a("Fresco.initialize->SoLoader.init");
            }
            try {
                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
            } catch (ClassNotFoundException unused) {
                U6.a.b(new U6.c());
            } catch (NoSuchMethodException unused2) {
                U6.a.b(new U6.c());
            } catch (IllegalAccessException unused3) {
                U6.a.b(new U6.c());
            } catch (InvocationTargetException unused4) {
                U6.a.b(new U6.c());
            } finally {
                if (V5.b.d()) {
                    V5.b.b();
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (c0793u == null) {
            x.s(applicationContext);
        } else {
            x.r(c0793u);
        }
        g(applicationContext, bVar);
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    private static void g(Context context, b bVar) {
        if (V5.b.d()) {
            V5.b.a("Fresco.initializeDrawee");
        }
        g gVar = new g(context, bVar);
        f12730b = gVar;
        p165k5.e.g(gVar);
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    public static f h() {
        return f12730b.get();
    }
}
