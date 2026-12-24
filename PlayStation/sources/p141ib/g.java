package p141ib;

import Ob.o;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p079eb.e;
import p079eb.i;

/* JADX INFO: compiled from: DelegateDisposer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f37088g = "f";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final IntentFilter f37089h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<e> f37091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f37093d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<c> f37095f = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f37094e = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: DelegateDisposer.java */
    class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f37096b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, e eVar) {
            super(str);
            this.f37096b = eVar;
        }

        @Override // p141ib.j
        public void a(Context context, Intent intent) {
            g.this.c(this.f37096b);
        }
    }

    /* JADX INFO: compiled from: DelegateDisposer.java */
    class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f37098b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, e eVar) {
            super(str);
            this.f37098b = eVar;
        }

        @Override // p141ib.j
        public void a(Context context, Intent intent) {
            if ("android.intent.action.PACKAGE_REMOVED".equals(intent.getAction())) {
                o.o(g.f37088g, "Ignore uninstall action. (%s)", this.f37098b.g());
            } else {
                g.this.d(this.f37098b, System.currentTimeMillis(), 200, 0);
            }
        }
    }

    /* JADX INFO: compiled from: DelegateDisposer.java */
    private static abstract class c extends j {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: DelegateDisposer.java */
    public interface d {
        void a();

        boolean b();
    }

    static {
        IntentFilter intentFilter = new IntentFilter();
        f37089h = intentFilter;
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
    }

    public g(Context context, List<e> list, int i10, d dVar) {
        this.f37090a = context;
        this.f37091b = new ArrayList(list);
        this.f37092c = i10;
        this.f37093d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(e eVar) {
        String str = f37088g;
        o.o(str, "delegateIdentifier=%s", eVar.g());
        if (!q()) {
            o.o(str, "The delegate instance is already invalidated. (%s)", eVar.g());
            return;
        }
        try {
            if (eVar.c(this.f37090a)) {
                return;
            }
            k();
        } catch (e | i unused) {
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final e eVar, final long j10, final int i10, final int i11) {
        String str = f37088g;
        o.o(str, "delegateIdentifier=%s", eVar.g());
        if (i11 >= 10) {
            o.i(str, "Timed out. elapsed=%d, delay=%d, count=%d", Long.valueOf(System.currentTimeMillis() - j10), Integer.valueOf(i10), Integer.valueOf(i11));
        } else {
            this.f37094e.postDelayed(new Runnable() { // from class: ib.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37083q.j(eVar, j10, i10, i11);
                }
            }, i10);
        }
    }

    private e g() {
        return this.f37091b.get(this.f37092c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void j(e eVar, long j10, int i10, int i11) {
        String str = f37088g;
        o.o(str, "elapsed=%d, delay=%d, count=%d", Long.valueOf(System.currentTimeMillis() - j10), Integer.valueOf(i10), Integer.valueOf(i11));
        if (!q()) {
            o.o(str, "The delegate instance is already invalidated. (curr=%s, target=%s)", g().g(), eVar.g());
            return;
        }
        try {
            if (eVar.c(this.f37090a)) {
                k();
            } else {
                o.o(str, "Keep current delegate. Higher priority SSO type is not available. (curr=%s, target=%s)", g().g(), eVar.g());
            }
        } catch (e unused) {
            o.o(f37088g, "Keep current delegate. Installed APK is insufficient capability. (curr=%s, target=%s)", g().g(), eVar.g());
        } catch (i e10) {
            if (i.a.NotActiveAuthenticator.equals(e10.a())) {
                d(eVar, j10, i10, i11 + 1);
            } else {
                o.o(f37088g, "Keep current delegate. Installed APK is certainly malformed. (curr=%s, target=%s)", g().g(), eVar.g());
            }
        }
    }

    private List<e> i() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f37092c; i10++) {
            arrayList.add(this.f37091b.get(i10));
        }
        return arrayList;
    }

    private void k() {
        o.o(f37088g, "Invalidate delegate instance. (%s)", g().g());
        this.f37093d.a();
    }

    private void l() {
        e eVarG = g();
        if (eVarG.b()) {
            String strC = eVarG.i().c();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            a aVar = new a(strC, eVarG);
            this.f37095f.add(aVar);
            this.f37090a.registerReceiver(aVar, f37089h);
            o.o(f37088g, "Package monitoring started. (%s)", eVarG.g());
        }
    }

    private void m() {
        for (e eVar : i()) {
            if (eVar.b()) {
                String strC = eVar.i().c();
                if (!TextUtils.isEmpty(strC)) {
                    b bVar = new b(strC, eVar);
                    this.f37095f.add(bVar);
                    this.f37090a.registerReceiver(bVar, f37089h);
                    o.o(f37088g, "Package monitoring started. (%s)", eVar.g());
                }
            }
        }
    }

    private synchronized void p() {
        Iterator<c> it = this.f37095f.iterator();
        while (it.hasNext()) {
            try {
                this.f37090a.unregisterReceiver(it.next());
            } catch (IllegalArgumentException unused) {
            }
        }
        this.f37095f.clear();
    }

    private boolean q() {
        return this.f37093d.b();
    }

    public void n() {
        o();
        l();
        m();
        o.o(f37088g, "Package monitoring started. (%s)", g().g());
    }

    public void o() {
        p();
        o.o(f37088g, "Package monitoring stopped. (%s)", g().g());
    }
}
