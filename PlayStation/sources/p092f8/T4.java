package p092f8;

import G9.C0722c;
import G9.C0726g;
import G9.n;
import M7.C0856f;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.e;
import androidx.core.os.h;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.nl.languageid.internal.c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class T4 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static o5 f32758k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final q5 f32759l = q5.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S4 f32762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f32763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC3022l f32764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC3022l f32765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f32766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f32767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f32768i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f32769j = new HashMap();

    public T4(Context context, final n nVar, S4 s10, String str) {
        this.f32760a = context.getPackageName();
        this.f32761b = C0722c.a(context);
        this.f32763d = nVar;
        this.f32762c = s10;
        f5.a();
        this.f32766g = str;
        this.f32764e = C0726g.a().b(new Callable() { // from class: f8.P4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f32718a.a();
            }
        });
        C0726g c0726gA = C0726g.a();
        nVar.getClass();
        this.f32765f = c0726gA.b(new Callable() { // from class: f8.Q4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        q5 q5Var = f32759l;
        this.f32767h = q5Var.containsKey(str) ? DynamiteModule.b(context, (String) q5Var.get(str)) : -1;
    }

    private static synchronized o5 f() {
        try {
            o5 o5Var = f32758k;
            if (o5Var != null) {
                return o5Var;
            }
            h hVarA = e.a(Resources.getSystem().getConfiguration());
            l5 l5Var = new l5();
            for (int i10 = 0; i10 < hVarA.f(); i10++) {
                l5Var.c(C0722c.b(hVarA.c(i10)));
            }
            o5 o5VarD = l5Var.d();
            f32758k = o5VarD;
            return o5VarD;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final String g() {
        return this.f32764e.o() ? (String) this.f32764e.k() : C0856f.a().b(this.f32766g);
    }

    final /* synthetic */ String a() {
        return C0856f.a().b(this.f32766g);
    }

    final /* synthetic */ void b(L4 l10, EnumC2225h3 enumC2225h3, String str) {
        l10.c(enumC2225h3);
        String strK = l10.k();
        C2256m4 c2256m4 = new C2256m4();
        c2256m4.b(this.f32760a);
        c2256m4.c(this.f32761b);
        c2256m4.h(f());
        c2256m4.g(Boolean.TRUE);
        c2256m4.l(strK);
        c2256m4.j(str);
        c2256m4.i(this.f32765f.o() ? (String) this.f32765f.k() : this.f32763d.a());
        c2256m4.d(10);
        c2256m4.k(Integer.valueOf(this.f32767h));
        l10.b(c2256m4);
        this.f32762c.a(l10);
    }

    public final void c(L4 l10, EnumC2225h3 enumC2225h3) {
        d(l10, enumC2225h3, g());
    }

    public final void d(final L4 l10, final EnumC2225h3 enumC2225h3, final String str) {
        C0726g.d().execute(new Runnable() { // from class: f8.R4
            @Override // java.lang.Runnable
            public final void run() {
                this.f32737q.b(l10, enumC2225h3, str);
            }
        });
    }

    public final void e(c cVar, EnumC2225h3 enumC2225h3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f32768i.get(enumC2225h3) != null && jElapsedRealtime - ((Long) this.f32768i.get(enumC2225h3)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f32768i.put(enumC2225h3, Long.valueOf(jElapsedRealtime));
        d(cVar.a(), enumC2225h3, g());
    }
}
