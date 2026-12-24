package p358x3;

import B3.b;
import B3.c;
import H3.e;
import H3.f;
import H3.g;
import H3.h;
import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: x3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes.dex */
public class C3290e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f49387a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f49388b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f49389c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f49390d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static f f49392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static e f49393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile h f49394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile g f49395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ThreadLocal<K3.f> f49396j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static EnumC3286a f49391e = EnumC3286a.AUTOMATIC;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static b f49397k = new c();

    public static void b(String str) {
        if (f49388b) {
            g().a(str);
        }
    }

    public static float c(String str) {
        if (f49388b) {
            return g().b(str);
        }
        return 0.0f;
    }

    public static EnumC3286a d() {
        return f49391e;
    }

    public static boolean e() {
        return f49390d;
    }

    public static b f() {
        return f49397k;
    }

    private static K3.f g() {
        K3.f fVar = f49396j.get();
        if (fVar != null) {
            return fVar;
        }
        K3.f fVar2 = new K3.f();
        f49396j.set(fVar2);
        return fVar2;
    }

    public static boolean h() {
        return f49388b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ File i(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static g j(Context context) {
        if (!f49389c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        g gVar = f49395i;
        if (gVar == null) {
            synchronized (g.class) {
                try {
                    gVar = f49395i;
                    if (gVar == null) {
                        e eVar = f49393g;
                        if (eVar == null) {
                            eVar = new e() { // from class: x3.d
                                @Override // H3.e
                                public final File a() {
                                    return C3290e.i(applicationContext);
                                }
                            };
                        }
                        gVar = new g(eVar);
                        f49395i = gVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gVar;
    }

    public static h k(Context context) {
        h hVar = f49394h;
        if (hVar == null) {
            synchronized (h.class) {
                try {
                    hVar = f49394h;
                    if (hVar == null) {
                        g gVarJ = j(context);
                        f bVar = f49392f;
                        if (bVar == null) {
                            bVar = new H3.b();
                        }
                        hVar = new h(gVarJ, bVar);
                        f49394h = hVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return hVar;
    }
}
