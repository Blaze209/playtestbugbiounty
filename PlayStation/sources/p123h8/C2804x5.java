package p123h8;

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
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p213n8.AbstractC3022l;

/* JADX INFO: renamed from: h8.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2804x5 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static N5 f36606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final P5 f36607l = P5.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f36609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2756q5 f36610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f36611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC3022l f36612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC3022l f36613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f36614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f36616i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f36617j = new HashMap();

    public C2804x5(Context context, final n nVar, InterfaceC2756q5 interfaceC2756q5, String str) {
        this.f36608a = context.getPackageName();
        this.f36609b = C0722c.a(context);
        this.f36611d = nVar;
        this.f36610c = interfaceC2756q5;
        K5.a();
        this.f36614g = str;
        this.f36612e = C0726g.a().b(new Callable() { // from class: h8.u5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f36530a.a();
            }
        });
        C0726g c0726gA = C0726g.a();
        nVar.getClass();
        this.f36613f = c0726gA.b(new Callable() { // from class: h8.v5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        P5 p10 = f36607l;
        this.f36615h = p10.containsKey(str) ? DynamiteModule.b(context, (String) p10.get(str)) : -1;
    }

    private static synchronized N5 d() {
        try {
            N5 n10 = f36606k;
            if (n10 != null) {
                return n10;
            }
            h hVarA = e.a(Resources.getSystem().getConfiguration());
            C2735n5 c2735n5 = new C2735n5();
            for (int i10 = 0; i10 < hVarA.f(); i10++) {
                c2735n5.c(C0722c.b(hVarA.c(i10)));
            }
            N5 n5D = c2735n5.d();
            f36606k = n5D;
            return n5D;
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ String a() {
        return C0856f.a().b(this.f36614g);
    }

    final /* synthetic */ void b(InterfaceC2749p5 interfaceC2749p5, F3 f10, String str) {
        interfaceC2749p5.b(f10);
        String strL = interfaceC2749p5.l();
        K4 k10 = new K4();
        k10.b(this.f36608a);
        k10.c(this.f36609b);
        k10.h(d());
        k10.g(Boolean.TRUE);
        k10.l(strL);
        k10.j(str);
        k10.i(this.f36613f.o() ? (String) this.f36613f.k() : this.f36611d.a());
        k10.d(10);
        k10.k(Integer.valueOf(this.f36615h));
        interfaceC2749p5.a(k10);
        this.f36610c.a(interfaceC2749p5);
    }

    public final void c(H5 h10, final F3 f10) {
        EnumC2767s3 enumC2767s3;
        EnumC2809y3 enumC2809y3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f36616i.get(f10) != null && jElapsedRealtime - ((Long) this.f36616i.get(f10)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f36616i.put(f10, Long.valueOf(jElapsedRealtime));
        int i10 = h10.f35855a;
        int i11 = h10.f35856b;
        int i12 = h10.f35857c;
        int i13 = h10.f35858d;
        int i14 = h10.f35859e;
        long j10 = h10.f35860f;
        int i15 = h10.f35861g;
        C2802x3 c2802x3 = new C2802x3();
        if (i10 == -1) {
            enumC2767s3 = EnumC2767s3.BITMAP;
        } else if (i10 == 35) {
            enumC2767s3 = EnumC2767s3.YUV_420_888;
        } else if (i10 == 842094169) {
            enumC2767s3 = EnumC2767s3.YV12;
        } else if (i10 != 16) {
            enumC2767s3 = i10 != 17 ? EnumC2767s3.UNKNOWN_FORMAT : EnumC2767s3.NV21;
        } else {
            enumC2767s3 = EnumC2767s3.NV16;
        }
        c2802x3.d(enumC2767s3);
        if (i11 == 1) {
            enumC2809y3 = EnumC2809y3.BITMAP;
        } else if (i11 == 2) {
            enumC2809y3 = EnumC2809y3.BYTEARRAY;
        } else if (i11 != 3) {
            enumC2809y3 = i11 != 4 ? EnumC2809y3.ANDROID_MEDIA_IMAGE : EnumC2809y3.FILEPATH;
        } else {
            enumC2809y3 = EnumC2809y3.BYTEBUFFER;
        }
        c2802x3.f(enumC2809y3);
        c2802x3.c(Integer.valueOf(i12));
        c2802x3.e(Integer.valueOf(i13));
        c2802x3.g(Integer.valueOf(i14));
        c2802x3.b(Long.valueOf(j10));
        c2802x3.h(Integer.valueOf(i15));
        A3 a3J = c2802x3.j();
        G3 g10 = new G3();
        g10.d(a3J);
        final InterfaceC2749p5 interfaceC2749p5D = y5.d(g10);
        final String strB = this.f36612e.o() ? (String) this.f36612e.k() : C0856f.a().b(this.f36614g);
        C0726g.d().execute(new Runnable() { // from class: h8.w5
            @Override // java.lang.Runnable
            public final void run() {
                this.f36571q.b(interfaceC2749p5D, f10, strB);
            }
        });
    }
}
