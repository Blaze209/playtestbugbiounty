package Y8;

import M7.C0858h;
import M7.C0860j;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C2015c;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p029b9.C1738c;
import p029b9.n;
import p029b9.w;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f11317k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Map<String, e> f11318l = new p145j0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f11321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f11322d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w<p289s9.a> f11325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p199m9.b<p169k9.f> f11326h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f11323e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f11324f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<a> f11327i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<f> f11328j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    private static class b implements ComponentCallbacks2C2015c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<b> f11329a = new AtomicReference<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (T7.l.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f11329a.get() == null) {
                    b bVar = new b();
                    if (p068e0.i.a(f11329a, null, bVar)) {
                        ComponentCallbacks2C2015c.c(application);
                        ComponentCallbacks2C2015c.b().a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C2015c.a
        public void a(boolean z10) {
            synchronized (e.f11317k) {
                try {
                    for (e eVar : new ArrayList(e.f11318l.values())) {
                        if (eVar.f11323e.get()) {
                            eVar.B(z10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(24)
    private static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference<c> f11330b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f11331a;

        public c(Context context) {
            this.f11331a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f11330b.get() == null) {
                c cVar = new c(context);
                if (p068e0.i.a(f11330b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f11331a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (e.f11317k) {
                try {
                    Iterator<e> it = e.f11318l.values().iterator();
                    while (it.hasNext()) {
                        it.next().s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected e(final Context context, String str, l lVar) {
        this.f11319a = (Context) C0860j.l(context);
        this.f11320b = C0860j.f(str);
        this.f11321c = (l) C0860j.l(lVar);
        m mVarB = FirebaseInitProvider.b();
        p349w9.c.b("Firebase");
        p349w9.c.b("ComponentDiscovery");
        List<p199m9.b<ComponentRegistrar>> listB = p029b9.f.c(context, ComponentDiscoveryService.class).b();
        p349w9.c.a();
        p349w9.c.b("Runtime");
        n.b bVarG = n.k(p045c9.k.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(C1738c.s(context, Context.class, new Class[0])).b(C1738c.s(this, e.class, new Class[0])).b(C1738c.s(lVar, l.class, new Class[0])).g(new p349w9.b());
        if (androidx.core.os.m.a(context) && FirebaseInitProvider.c()) {
            bVarG.b(C1738c.s(mVarB, m.class, new Class[0]));
        }
        n nVarE = bVarG.e();
        this.f11322d = nVarE;
        p349w9.c.a();
        this.f11325g = new w<>(new p199m9.b() { // from class: Y8.c
            @Override // p199m9.b
            public final Object get() {
                return this.f11314a.y(context);
            }
        });
        this.f11326h = nVarE.d(p169k9.f.class);
        g(new a() { // from class: Y8.d
            @Override // Y8.e.a
            public final void a(boolean z10) {
                this.f11316a.z(z10);
            }
        });
        p349w9.c.a();
    }

    private static String A(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(boolean z10) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.f11327i.iterator();
        while (it.hasNext()) {
            it.next().a(z10);
        }
    }

    private void C() {
        Iterator<f> it = this.f11328j.iterator();
        while (it.hasNext()) {
            it.next().a(this.f11320b, this.f11321c);
        }
    }

    private void h() {
        C0860j.p(!this.f11324f.get(), "FirebaseApp was deleted");
    }

    private static List<String> k() {
        ArrayList arrayList = new ArrayList();
        synchronized (f11317k) {
            try {
                Iterator<e> it = f11318l.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().p());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List<e> m(Context context) {
        ArrayList arrayList;
        synchronized (f11317k) {
            arrayList = new ArrayList(f11318l.values());
        }
        return arrayList;
    }

    public static e n() {
        e eVar;
        synchronized (f11317k) {
            try {
                eVar = f11318l.get("[DEFAULT]");
                if (eVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + T7.m.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                eVar.f11326h.get().l();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static e o(String str) {
        e eVar;
        String str2;
        synchronized (f11317k) {
            try {
                eVar = f11318l.get(A(str));
                if (eVar == null) {
                    List<String> listK = k();
                    if (listK.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", listK);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                eVar.f11326h.get().l();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (!androidx.core.os.m.a(this.f11319a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + p());
            c.b(this.f11319a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + p());
        this.f11322d.n(x());
        this.f11326h.get().l();
    }

    public static e t(Context context) {
        synchronized (f11317k) {
            try {
                if (f11318l.containsKey("[DEFAULT]")) {
                    return n();
                }
                l lVarA = l.a(context);
                if (lVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return u(context, lVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static e u(Context context, l lVar) {
        return v(context, lVar, "[DEFAULT]");
    }

    public static e v(Context context, l lVar, String str) {
        e eVar;
        b.c(context);
        String strA = A(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f11317k) {
            Map<String, e> map = f11318l;
            C0860j.p(!map.containsKey(strA), "FirebaseApp name " + strA + " already exists!");
            C0860j.m(context, "Application context cannot be null.");
            eVar = new e(context, strA, lVar);
            map.put(strA, eVar);
        }
        eVar.s();
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p289s9.a y(Context context) {
        return new p289s9.a(context, r(), (p154j9.c) this.f11322d.a(p154j9.c.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(boolean z10) {
        if (z10) {
            return;
        }
        this.f11326h.get().l();
    }

    public void D(boolean z10) {
        h();
        if (this.f11323e.compareAndSet(!z10, z10)) {
            boolean zD = ComponentCallbacks2C2015c.b().d();
            if (z10 && zD) {
                B(true);
            } else {
                if (z10 || !zD) {
                    return;
                }
                B(false);
            }
        }
    }

    public void E(Boolean bool) {
        h();
        this.f11325g.get().e(bool);
    }

    @Deprecated
    public void F(boolean z10) {
        E(Boolean.valueOf(z10));
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f11320b.equals(((e) obj).p());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.f11323e.get() && ComponentCallbacks2C2015c.b().d()) {
            aVar.a(true);
        }
        this.f11327i.add(aVar);
    }

    public int hashCode() {
        return this.f11320b.hashCode();
    }

    public void i() {
        if (this.f11324f.compareAndSet(false, true)) {
            synchronized (f11317k) {
                f11318l.remove(this.f11320b);
            }
            C();
        }
    }

    public <T> T j(Class<T> cls) {
        h();
        return (T) this.f11322d.a(cls);
    }

    public Context l() {
        h();
        return this.f11319a;
    }

    public String p() {
        h();
        return this.f11320b;
    }

    public l q() {
        h();
        return this.f11321c;
    }

    public String r() {
        return T7.c.c(p().getBytes(Charset.defaultCharset())) + "+" + T7.c.c(q().c().getBytes(Charset.defaultCharset()));
    }

    public String toString() {
        return C0858h.d(this).a("name", this.f11320b).a("options", this.f11321c).toString();
    }

    public boolean w() {
        h();
        return this.f11325g.get().b();
    }

    public boolean x() {
        return "[DEFAULT]".equals(p());
    }
}
