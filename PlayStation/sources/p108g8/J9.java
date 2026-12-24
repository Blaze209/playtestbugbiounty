package p108g8;

import G9.C0722c;
import G9.C0726g;
import G9.n;
import M7.C0856f;
import O9.j;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.e;
import androidx.core.os.h;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class J9 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AbstractC2407f0 f34307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AbstractC2431h0 f34308l = AbstractC2431h0.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2637z9 f34311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f34312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC3022l f34313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC3022l f34314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f34315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f34316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f34317i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f34318j = new HashMap();

    public J9(Context context, final n nVar, InterfaceC2637z9 interfaceC2637z9, String str) {
        this.f34309a = context.getPackageName();
        this.f34310b = C0722c.a(context);
        this.f34312d = nVar;
        this.f34311c = interfaceC2637z9;
        W9.a();
        this.f34315g = str;
        this.f34313e = C0726g.a().b(new Callable() { // from class: g8.F9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f34138a.b();
            }
        });
        C0726g c0726gA = C0726g.a();
        Objects.requireNonNull(nVar);
        this.f34314f = c0726gA.b(new Callable() { // from class: g8.G9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        AbstractC2431h0 abstractC2431h0 = f34308l;
        this.f34316h = abstractC2431h0.containsKey(str) ? DynamiteModule.b(context, (String) abstractC2431h0.get(str)) : -1;
    }

    static long a(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    private static synchronized AbstractC2407f0 i() {
        try {
            AbstractC2407f0 abstractC2407f0 = f34307k;
            if (abstractC2407f0 != null) {
                return abstractC2407f0;
            }
            h hVarA = e.a(Resources.getSystem().getConfiguration());
            C2371c0 c2371c0 = new C2371c0();
            for (int i10 = 0; i10 < hVarA.f(); i10++) {
                c2371c0.e(C0722c.b(hVarA.c(i10)));
            }
            AbstractC2407f0 abstractC2407f0G = c2371c0.g();
            f34307k = abstractC2407f0G;
            return abstractC2407f0G;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final String j() {
        if (this.f34313e.o()) {
            return (String) this.f34313e.k();
        }
        return C0856f.a().b(this.f34315g);
    }

    private final boolean k(V6 v10, long j10, long j11) {
        return this.f34317i.get(v10) == null || j10 - ((Long) this.f34317i.get(v10)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    final /* synthetic */ String b() {
        return C0856f.a().b(this.f34315g);
    }

    final /* synthetic */ void c(InterfaceC2626y9 interfaceC2626y9, V6 v10, String str) {
        interfaceC2626y9.b(v10);
        String strK = interfaceC2626y9.k();
        U8 u10 = new U8();
        u10.b(this.f34309a);
        u10.c(this.f34310b);
        u10.h(i());
        u10.g(Boolean.TRUE);
        u10.l(strK);
        u10.j(str);
        u10.i(this.f34314f.o() ? (String) this.f34314f.k() : this.f34312d.a());
        u10.d(10);
        u10.k(Integer.valueOf(this.f34316h));
        interfaceC2626y9.c(u10);
        this.f34311c.a(interfaceC2626y9);
    }

    public final void d(InterfaceC2626y9 interfaceC2626y9, V6 v10) {
        e(interfaceC2626y9, v10, j());
    }

    public final void e(final InterfaceC2626y9 interfaceC2626y9, final V6 v10, final String str) {
        C0726g.d().execute(new Runnable() { // from class: g8.D9
            @Override // java.lang.Runnable
            public final void run() {
                this.f34116q.c(interfaceC2626y9, v10, str);
            }
        });
    }

    public final void f(I9 i10, V6 v10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(v10, jElapsedRealtime, 30L)) {
            this.f34317i.put(v10, Long.valueOf(jElapsedRealtime));
            e(i10.zza(), v10, j());
        }
    }

    final /* synthetic */ void g(V6 v10, j jVar) {
        InterfaceC2464k0 interfaceC2464k0 = (InterfaceC2464k0) this.f34318j.get(v10);
        if (interfaceC2464k0 != null) {
            for (Object obj : interfaceC2464k0.J()) {
                ArrayList arrayList = new ArrayList(interfaceC2464k0.b(obj));
                Collections.sort(arrayList);
                C2568t6 c2568t6 = new C2568t6();
                Iterator it = arrayList.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                c2568t6.a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                c2568t6.c(Long.valueOf(a(arrayList, 100.0d)));
                c2568t6.f(Long.valueOf(a(arrayList, 75.0d)));
                c2568t6.d(Long.valueOf(a(arrayList, 50.0d)));
                c2568t6.b(Long.valueOf(a(arrayList, 25.0d)));
                c2568t6.e(Long.valueOf(a(arrayList, 0.0d)));
                e(jVar.a(obj, arrayList.size(), c2568t6.g()), v10, j());
            }
            this.f34318j.remove(v10);
        }
    }

    final /* synthetic */ void h(final V6 v10, Object obj, long j10, final j jVar) {
        if (!this.f34318j.containsKey(v10)) {
            this.f34318j.put(v10, H.n());
        }
        ((InterfaceC2464k0) this.f34318j.get(v10)).a(obj, Long.valueOf(j10));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(v10, jElapsedRealtime, 30L)) {
            this.f34317i.put(v10, Long.valueOf(jElapsedRealtime));
            C0726g.d().execute(new Runnable() { // from class: g8.E9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34126q.g(v10, jVar);
                }
            });
        }
    }
}
