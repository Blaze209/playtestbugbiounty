package androidx.media3.session;

import T8.AbstractC1093y;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultMediaNotificationProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class C1563l implements C1495c3.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f19264h = T6.f18885a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f19266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NotificationManager f19269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f19270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19271g;

    /* JADX INFO: renamed from: androidx.media3.session.l$b */
    /* JADX INFO: compiled from: DefaultMediaNotificationProvider.java */
    private static class b {
        public static void a(NotificationManager notificationManager, String str, String str2) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, 2);
            if (p037c1.S.f22447a <= 27) {
                notificationChannel.setShowBadge(false);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.l$c */
    /* JADX INFO: compiled from: DefaultMediaNotificationProvider.java */
    private static class c {
        public static void a(androidx.core.app.m.e eVar) {
            eVar.x(1);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.l$d */
    /* JADX INFO: compiled from: DefaultMediaNotificationProvider.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f19272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f19273b = new e() { // from class: androidx.media3.session.m
            @Override // androidx.media3.session.C1563l.e
            public final int a(C1575m3 c1575m3) {
                return C1563l.d.g(c1575m3);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19274c = "default_channel_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19275d = C1563l.f19264h;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f19276e;

        public d(Context context) {
            this.f19272a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int g(C1575m3 c1575m3) {
            return 1001;
        }

        public C1563l f() {
            C1774a.h(!this.f19276e);
            C1563l c1563l = new C1563l(this);
            this.f19276e = true;
            return c1563l;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.l$e */
    /* JADX INFO: compiled from: DefaultMediaNotificationProvider.java */
    public interface e {
        int a(C1575m3 c1575m3);
    }

    /* JADX INFO: renamed from: androidx.media3.session.l$f */
    /* JADX INFO: compiled from: DefaultMediaNotificationProvider.java */
    private static class f implements com.google.common.util.concurrent.j<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.app.m.e f19278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C1495c3.b.a f19279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f19280d;

        public f(int i10, androidx.core.app.m.e eVar, C1495c3.b.a aVar) {
            this.f19277a = i10;
            this.f19278b = eVar;
            this.f19279c = aVar;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            if (this.f19280d) {
                return;
            }
            p037c1.r.i("NotificationProvider", C1563l.f(th));
        }

        public void b() {
            this.f19280d = true;
        }

        @Override // com.google.common.util.concurrent.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap) {
            if (this.f19280d) {
                return;
            }
            this.f19278b.C(bitmap);
            this.f19279c.a(new C1495c3(this.f19277a, this.f19278b.d()));
        }
    }

    private void e() {
        if (p037c1.S.f22447a < 26 || this.f19269e.getNotificationChannel(this.f19267c) != null) {
            return;
        }
        b.a(this.f19269e, this.f19267c, this.f19265a.getString(this.f19268d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(Throwable th) {
        return "Failed to load bitmap: " + th.getMessage();
    }

    private static long j(Z0.N n10) {
        if (p037c1.S.f22447a < 21 || !n10.k0() || n10.q() || n10.U0() || n10.m().f11943a != 1.0f) {
            return -9223372036854775807L;
        }
        return System.currentTimeMillis() - n10.c0();
    }

    @Override // androidx.media3.session.C1495c3.b
    public final C1495c3 a(C1575m3 c1575m3, AbstractC1093y<C1483b> abstractC1093y, C1495c3.a aVar, C1495c3.b.a aVar2) {
        e();
        AbstractC1093y.a aVar3 = new AbstractC1093y.a();
        for (int i10 = 0; i10 < abstractC1093y.size(); i10++) {
            C1483b c1483b = abstractC1093y.get(i10);
            W6 w10 = c1483b.f19070a;
            if (w10 != null && w10.f18956a == 0 && c1483b.f19077h) {
                aVar3.a(abstractC1093y.get(i10));
            }
        }
        Z0.N nI = c1575m3.i();
        androidx.core.app.m.e eVar = new androidx.core.app.m.e(this.f19265a, this.f19267c);
        int iA = this.f19266b.a(c1575m3);
        J6 j10 = new J6(c1575m3);
        j10.s(d(c1575m3, g(c1575m3, nI.u(), aVar3.k(), !p037c1.S.z1(nI, c1575m3.m())), eVar, aVar));
        if (nI.S0(18)) {
            Z0.G gG0 = nI.G0();
            eVar.s(i(gG0)).r(h(gG0));
            com.google.common.util.concurrent.q<Bitmap> qVarC = c1575m3.c().c(gG0);
            if (qVarC != null) {
                f fVar = this.f19270f;
                if (fVar != null) {
                    fVar.b();
                }
                if (qVarC.isDone()) {
                    try {
                        eVar.C((Bitmap) com.google.common.util.concurrent.k.b(qVarC));
                    } catch (CancellationException | ExecutionException e10) {
                        p037c1.r.i("NotificationProvider", f(e10));
                    }
                } else {
                    f fVar2 = new f(iA, eVar, aVar2);
                    this.f19270f = fVar2;
                    Handler handlerS = c1575m3.f().S();
                    Objects.requireNonNull(handlerS);
                    com.google.common.util.concurrent.k.a(qVarC, fVar2, new M0.a(handlerS));
                }
            }
        }
        if (nI.S0(3) || p037c1.S.f22447a < 21) {
            j10.r(aVar.a(c1575m3, 3L));
        }
        long j11 = j(nI);
        boolean z10 = j11 != -9223372036854775807L;
        if (!z10) {
            j11 = 0;
        }
        eVar.Y(j11).M(z10).V(z10);
        if (p037c1.S.f22447a >= 31) {
            c.a(eVar);
        }
        return new C1495c3(iA, eVar.q(c1575m3.k()).u(aVar.a(c1575m3, 3L)).H(true).N(this.f19271g).R(j10).X(1).G(false).z("media3_group_key").d());
    }

    @Override // androidx.media3.session.C1495c3.b
    public final boolean b(C1575m3 c1575m3, String str, Bundle bundle) {
        return false;
    }

    protected int[] d(C1575m3 c1575m3, AbstractC1093y<C1483b> abstractC1093y, androidx.core.app.m.e eVar, C1495c3.a aVar) {
        int[] iArr = new int[3];
        int[] iArr2 = new int[3];
        Arrays.fill(iArr, -1);
        Arrays.fill(iArr2, -1);
        int i10 = 0;
        for (int i11 = 0; i11 < abstractC1093y.size(); i11++) {
            C1483b c1483b = abstractC1093y.get(i11);
            if (c1483b.f19070a != null) {
                eVar.b(aVar.c(c1575m3, c1483b));
            } else {
                C1774a.h(c1483b.f19071b != -1);
                eVar.b(aVar.b(c1575m3, IconCompat.j(this.f19265a, c1483b.f19073d), c1483b.f19075f, c1483b.f19071b));
            }
            if (i10 != 3) {
                int i12 = c1483b.f19076g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                if (i12 < 0 || i12 >= 3) {
                    int i13 = c1483b.f19071b;
                    if (i13 == 7 || i13 == 6) {
                        iArr2[0] = i11;
                    } else if (i13 == 1) {
                        iArr2[1] = i11;
                    } else if (i13 == 9 || i13 == 8) {
                        iArr2[2] = i11;
                    }
                } else {
                    i10++;
                    iArr[i12] = i11;
                }
            }
        }
        if (i10 == 0) {
            int i14 = 0;
            for (int i15 = 0; i15 < 3; i15++) {
                int i16 = iArr2[i15];
                if (i16 != -1) {
                    iArr[i14] = i16;
                    i14++;
                }
            }
        }
        for (int i17 = 0; i17 < 3; i17++) {
            if (iArr[i17] == -1) {
                return Arrays.copyOf(iArr, i17);
            }
        }
        return iArr;
    }

    protected AbstractC1093y<C1483b> g(C1575m3 c1575m3, Z0.N.b bVar, AbstractC1093y<C1483b> abstractC1093y, boolean z10) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        if (bVar.d(7, 6)) {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            aVar.a(new C1483b.C0236b(57413).h(6).c(this.f19265a.getString(T6.f18906v)).e(bundle).a());
        }
        if (bVar.c(1)) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            if (z10) {
                aVar.a(new C1483b.C0236b(57396).h(1).e(bundle2).c(this.f19265a.getString(T6.f18903s)).a());
            } else {
                aVar.a(new C1483b.C0236b(57399).h(1).e(bundle2).c(this.f19265a.getString(T6.f18904t)).a());
            }
        }
        if (bVar.d(9, 8)) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            aVar.a(new C1483b.C0236b(57412).h(8).e(bundle3).c(this.f19265a.getString(T6.f18905u)).a());
        }
        for (int i10 = 0; i10 < abstractC1093y.size(); i10++) {
            C1483b c1483b = abstractC1093y.get(i10);
            W6 w10 = c1483b.f19070a;
            if (w10 != null && w10.f18956a == 0) {
                aVar.a(c1483b);
            }
        }
        return aVar.k();
    }

    protected CharSequence h(Z0.G g10) {
        return g10.f11859b;
    }

    protected CharSequence i(Z0.G g10) {
        return g10.f11858a;
    }

    public C1563l(Context context, e eVar, String str, int i10) {
        this.f19265a = context;
        this.f19266b = eVar;
        this.f19267c = str;
        this.f19268d = i10;
        this.f19269e = (NotificationManager) C1774a.j((NotificationManager) context.getSystemService("notification"));
        this.f19271g = P6.f18719w0;
    }

    private C1563l(d dVar) {
        this(dVar.f19272a, dVar.f19273b, dVar.f19274c, dVar.f19275d);
    }
}
