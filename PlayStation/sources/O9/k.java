package O9;

import G9.AbstractC0725f;
import G9.C0726g;
import G9.C0728i;
import M7.C0860j;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import p108g8.A6;
import p108g8.C2360b1;
import p108g8.C2371c0;
import p108g8.C2449i7;
import p108g8.C2590v6;
import p108g8.C2634z6;
import p108g8.G6;
import p108g8.I9;
import p108g8.InterfaceC2626y9;
import p108g8.J9;
import p108g8.L9;
import p108g8.M9;
import p108g8.T6;
import p108g8.U6;
import p108g8.V6;
import p108g8.W6;
import p108g8.Y0;
import p108g8.Z0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends AbstractC0725f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Q9.d f6645j = Q9.d.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static boolean f6646k = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L9.b f6647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f6648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J9 f6649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L9 f6650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Q9.a f6651h = new Q9.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6652i;

    public k(C0728i c0728i, L9.b bVar, l lVar, J9 j10) {
        C0860j.m(c0728i, "MlKitContext can not be null");
        C0860j.m(bVar, "BarcodeScannerOptions can not be null");
        this.f6647d = bVar;
        this.f6648e = lVar;
        this.f6649f = j10;
        this.f6650g = L9.a(c0728i.b());
    }

    private final void n(final U6 u10, long j10, final P9.a aVar, List list) {
        final C2371c0 c2371c0 = new C2371c0();
        final C2371c0 c2371c1 = new C2371c0();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                M9.a aVar2 = (M9.a) it.next();
                c2371c0.e(b.a(aVar2.c()));
                c2371c1.e(b.b(aVar2.e()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f6649f.f(new I9() { // from class: O9.i
            @Override // p108g8.I9
            public final InterfaceC2626y9 zza() {
                return this.f6638a.k(jElapsedRealtime, u10, c2371c0, c2371c1, aVar);
            }
        }, V6.ON_DEVICE_BARCODE_DETECT);
        Z0 z10 = new Z0();
        z10.e(u10);
        z10.f(Boolean.valueOf(f6646k));
        z10.g(b.c(this.f6647d));
        z10.c(c2371c0.g());
        z10.d(c2371c1.g());
        final C2360b1 c2360b1H = z10.h();
        final j jVar = new j(this);
        final J9 j11 = this.f6649f;
        final V6 v10 = V6.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        C0726g.d().execute(new Runnable() { // from class: g8.H9
            @Override // java.lang.Runnable
            public final void run() {
                j11.h(v10, c2360b1H, jElapsedRealtime, jVar);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f6650g.c(true != this.f6652i ? 24301 : 24302, u10.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // G9.AbstractC0730k
    public final synchronized void c() {
        this.f6652i = this.f6648e.l();
    }

    @Override // G9.AbstractC0730k
    public final synchronized void e() {
        try {
            this.f6648e.zzb();
            f6646k = true;
            W6 w10 = new W6();
            T6 t10 = this.f6652i ? T6.TYPE_THICK : T6.TYPE_THIN;
            J9 j10 = this.f6649f;
            w10.e(t10);
            C2449i7 c2449i7 = new C2449i7();
            c2449i7.i(b.c(this.f6647d));
            w10.g(c2449i7.j());
            j10.d(M9.d(w10), V6.ON_DEVICE_BARCODE_CLOSE);
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ InterfaceC2626y9 k(long j10, U6 u10, C2371c0 c2371c0, C2371c0 c2371c1, P9.a aVar) {
        A6 a10;
        C2449i7 c2449i7 = new C2449i7();
        G6 g10 = new G6();
        g10.c(Long.valueOf(j10));
        g10.d(u10);
        g10.e(Boolean.valueOf(f6646k));
        Boolean bool = Boolean.TRUE;
        g10.a(bool);
        g10.b(bool);
        c2449i7.h(g10.f());
        c2449i7.i(b.c(this.f6647d));
        c2449i7.e(c2371c0.g());
        c2449i7.f(c2371c1.g());
        int iE = aVar.e();
        int iC = f6645j.c(aVar);
        C2634z6 c2634z6 = new C2634z6();
        if (iE == -1) {
            a10 = A6.BITMAP;
        } else if (iE == 35) {
            a10 = A6.YUV_420_888;
        } else if (iE == 842094169) {
            a10 = A6.YV12;
        } else if (iE != 16) {
            a10 = iE != 17 ? A6.UNKNOWN_FORMAT : A6.NV21;
        } else {
            a10 = A6.NV16;
        }
        c2634z6.a(a10);
        c2634z6.b(Integer.valueOf(iC));
        c2449i7.g(c2634z6.d());
        W6 w10 = new W6();
        w10.e(this.f6652i ? T6.TYPE_THICK : T6.TYPE_THIN);
        w10.g(c2449i7.j());
        return M9.d(w10);
    }

    final /* synthetic */ InterfaceC2626y9 l(C2360b1 c2360b1, int i10, C2590v6 c2590v6) {
        W6 w10 = new W6();
        w10.e(this.f6652i ? T6.TYPE_THICK : T6.TYPE_THIN);
        Y0 y10 = new Y0();
        y10.a(Integer.valueOf(i10));
        y10.c(c2360b1);
        y10.b(c2590v6);
        w10.d(y10.e());
        return M9.d(w10);
    }

    @Override // G9.AbstractC0725f
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final synchronized List j(P9.a aVar) {
        List listA;
        Q9.a aVar2 = this.f6651h;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        aVar2.a(aVar);
        try {
            listA = this.f6648e.a(aVar);
            n(U6.NO_ERROR, jElapsedRealtime, aVar, listA);
            f6646k = false;
        } catch (C9.a e10) {
            n(e10.a() == 14 ? U6.MODEL_NOT_DOWNLOADED : U6.UNKNOWN_ERROR, jElapsedRealtime, aVar, null);
            throw e10;
        }
        return listA;
    }
}
