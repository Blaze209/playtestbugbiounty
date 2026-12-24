package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AppCompatDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static c f13777q = new c(new d());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f13778u = -100;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static androidx.core.os.h f13779v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static androidx.core.os.h f13780w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Boolean f13781x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f13782y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final p145j0.b<WeakReference<f>> f13783z = new p145j0.b<>();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Object f13775A = new Object();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Object f13776B = new Object();

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class c implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f13784q = new Object();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final Queue<Runnable> f13785u = new ArrayDeque();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final Executor f13786v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Runnable f13787w;

        c(Executor executor) {
            this.f13786v = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Runnable runnable) {
            try {
                runnable.run();
            } finally {
                c();
            }
        }

        protected void c() {
            synchronized (this.f13784q) {
                try {
                    Runnable runnablePoll = this.f13785u.poll();
                    this.f13787w = runnablePoll;
                    if (runnablePoll != null) {
                        this.f13786v.execute(runnablePoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f13784q) {
                try {
                    this.f13785u.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f13788q.b(runnable);
                        }
                    });
                    if (this.f13787w == null) {
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    f() {
    }

    static void G(f fVar) {
        synchronized (f13775A) {
            H(fVar);
        }
    }

    private static void H(f fVar) {
        synchronized (f13775A) {
            try {
                Iterator<WeakReference<f>> it = f13783z.iterator();
                while (it.hasNext()) {
                    f fVar2 = it.next().get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void M(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f13778u != i10) {
            f13778u = i10;
            g();
        }
    }

    static void R(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m().e()) {
                    String strB = androidx.core.app.f.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void S(final Context context) {
        if (w(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f13782y) {
                    return;
                }
                f13777q.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.x(context);
                    }
                });
                return;
            }
            synchronized (f13776B) {
                try {
                    androidx.core.os.h hVar = f13779v;
                    if (hVar == null) {
                        if (f13780w == null) {
                            f13780w = androidx.core.os.h.b(androidx.core.app.f.b(context));
                        }
                        if (f13780w.e()) {
                        } else {
                            f13779v = f13780w;
                        }
                    } else if (!hVar.equals(f13780w)) {
                        androidx.core.os.h hVar2 = f13779v;
                        f13780w = hVar2;
                        androidx.core.app.f.a(context, hVar2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static void d(f fVar) {
        synchronized (f13775A) {
            H(fVar);
            f13783z.add(new WeakReference<>(fVar));
        }
    }

    private static void g() {
        synchronized (f13775A) {
            try {
                Iterator<WeakReference<f>> it = f13783z.iterator();
                while (it.hasNext()) {
                    f fVar = it.next().get();
                    if (fVar != null) {
                        fVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f j(Activity activity, androidx.appcompat.app.d dVar) {
        return new h(activity, dVar);
    }

    public static f k(Dialog dialog, androidx.appcompat.app.d dVar) {
        return new h(dialog, dVar);
    }

    public static androidx.core.os.h m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objQ = q();
            if (objQ != null) {
                return androidx.core.os.h.i(b.a(objQ));
            }
        } else {
            androidx.core.os.h hVar = f13779v;
            if (hVar != null) {
                return hVar;
            }
        }
        return androidx.core.os.h.d();
    }

    public static int o() {
        return f13778u;
    }

    static Object q() {
        Context contextN;
        Iterator<WeakReference<f>> it = f13783z.iterator();
        while (it.hasNext()) {
            f fVar = it.next().get();
            if (fVar != null && (contextN = fVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static androidx.core.os.h s() {
        return f13779v;
    }

    static boolean w(Context context) {
        if (f13781x == null) {
            try {
                Bundle bundle = r.a(context).metaData;
                if (bundle != null) {
                    f13781x = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f13781x = Boolean.FALSE;
            }
        }
        return f13781x.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(Context context) {
        R(context);
        f13782y = true;
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public abstract boolean I(int i10);

    public abstract void J(int i10);

    public abstract void K(View view);

    public abstract void L(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void O(Toolbar toolbar);

    public abstract void Q(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f();

    public Context i(Context context) {
        h(context);
        return context;
    }

    public abstract <T extends View> T l(int i10);

    public Context n() {
        return null;
    }

    public int p() {
        return -100;
    }

    public abstract MenuInflater r();

    public abstract androidx.appcompat.app.a t();

    public abstract void u();

    public abstract void v();

    public abstract void y(Configuration configuration);

    public abstract void z(Bundle bundle);

    public void N(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void P(int i10) {
    }

    @Deprecated
    public void h(Context context) {
    }
}
