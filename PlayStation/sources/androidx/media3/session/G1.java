package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1257a;
import Z0.C1259c;
import Z0.C1270n;
import Z0.C1280y;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.BundleListRetriever;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import p037c1.C1774a;
import p037c1.C1777d;
import p037c1.C1790q;
import p037c1.InterfaceC1778e;
import p037c1.InterfaceC1782i;

/* JADX INFO: compiled from: MediaControllerImplBase.java */
/* JADX INFO: loaded from: classes.dex */
class G1 implements C1658x.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private IMediaSession f18349A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f18350B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f18351C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private PlayerInfo f18352D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private PlayerInfo.c f18353E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Bundle f18354F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1658x f18355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final V6 f18356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final MediaControllerStub f18357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f18358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b7 f18359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f18360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final IBinder.DeathRecipient f18361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f18362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C1790q<Z0.N.d> f18363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f18364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p145j0.b<Integer> f18365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b7 f18366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e f18367m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18368n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PendingIntent f18370p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Z0.N.b f18374t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Z0.N.b f18375u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Z0.N.b f18376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Surface f18377w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SurfaceHolder f18378x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextureView f18379y;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private PlayerInfo f18369o = PlayerInfo.f18723F;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p037c1.E f18380z = p037c1.E.f22422c;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private X6 f18373s = X6.f18972b;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AbstractC1093y<C1483b> f18371q = AbstractC1093y.z();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AbstractC1093y<C1483b> f18372r = AbstractC1093y.z();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaControllerImplBase.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f18381a;

        public b(Looper looper) {
            this.f18381a = new Handler(looper, new Handler.Callback() { // from class: androidx.media3.session.H1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f18400q.c(message);
                }
            });
        }

        private void b() {
            try {
                G1.this.f18349A.k2(G1.this.f18357c);
            } catch (RemoteException unused) {
                p037c1.r.i("MCImplBase", "Error in sending flushCommandQueue");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c(Message message) {
            if (message.what == 1) {
                b();
            }
            return true;
        }

        public void d() {
            if (this.f18381a.hasMessages(1)) {
                b();
            }
            this.f18381a.removeCallbacksAndMessages(null);
        }

        public void e() {
            if (G1.this.f18349A == null || this.f18381a.hasMessages(1)) {
                return;
            }
            this.f18381a.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: compiled from: MediaControllerImplBase.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f18384b;

        public c(int i10, long j10) {
            this.f18383a = i10;
            this.f18384b = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaControllerImplBase.java */
    interface d {
        void a(IMediaSession iMediaSession, int i10);
    }

    /* JADX INFO: compiled from: MediaControllerImplBase.java */
    private class e implements ServiceConnection {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Bundle f18385q;

        public e(Bundle bundle) {
            this.f18385q = bundle;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            C1658x c1658xM3 = G1.this.m3();
            C1658x c1658xM4 = G1.this.m3();
            Objects.requireNonNull(c1658xM4);
            c1658xM3.n1(new RunnableC1660x1(c1658xM4));
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                try {
                    if (G1.this.f18359e.e().equals(componentName.getPackageName())) {
                        IMediaSessionService iMediaSessionServiceZ = IMediaSessionService.Stub.Z(iBinder);
                        if (iMediaSessionServiceZ != null) {
                            iMediaSessionServiceZ.g1(G1.this.f18357c, new C1531h(G1.this.k3().getPackageName(), Process.myPid(), this.f18385q).b());
                            return;
                        }
                        p037c1.r.d("MCImplBase", "Service interface is missing.");
                        C1658x c1658xM3 = G1.this.m3();
                        C1658x c1658xM4 = G1.this.m3();
                        Objects.requireNonNull(c1658xM4);
                        c1658xM3.n1(new RunnableC1660x1(c1658xM4));
                        return;
                    }
                    p037c1.r.d("MCImplBase", "Expected connection to " + G1.this.f18359e.e() + " but is connected to " + componentName);
                    C1658x c1658xM5 = G1.this.m3();
                    C1658x c1658xM6 = G1.this.m3();
                    Objects.requireNonNull(c1658xM6);
                    c1658xM5.n1(new RunnableC1660x1(c1658xM6));
                } catch (RemoteException unused) {
                    p037c1.r.i("MCImplBase", "Service " + componentName + " has died prematurely");
                    C1658x c1658xM7 = G1.this.m3();
                    C1658x c1658xM8 = G1.this.m3();
                    Objects.requireNonNull(c1658xM8);
                    c1658xM7.n1(new RunnableC1660x1(c1658xM8));
                }
            } catch (Throwable th) {
                C1658x c1658xM9 = G1.this.m3();
                C1658x c1658xM10 = G1.this.m3();
                Objects.requireNonNull(c1658xM10);
                c1658xM9.n1(new RunnableC1660x1(c1658xM10));
                throw th;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C1658x c1658xM3 = G1.this.m3();
            C1658x c1658xM4 = G1.this.m3();
            Objects.requireNonNull(c1658xM4);
            c1658xM3.n1(new RunnableC1660x1(c1658xM4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public G1(Context context, C1658x c1658x, b7 b7Var, Bundle bundle, Looper looper) {
        Z0.N.b bVar = Z0.N.b.f11946b;
        this.f18374t = bVar;
        this.f18375u = bVar;
        this.f18376v = a3(bVar, bVar);
        this.f18363i = new C1790q<>(looper, InterfaceC1778e.f22468a, new C1790q.b() { // from class: androidx.media3.session.B1
            @Override // p037c1.C1790q.b
            public final void a(Object obj, Z0.r rVar) {
                this.f18240a.L3((Z0.N.d) obj, rVar);
            }
        });
        this.f18355a = c1658x;
        C1774a.g(context, "context must not be null");
        C1774a.g(b7Var, "token must not be null");
        this.f18358d = context;
        this.f18356b = new V6();
        this.f18357c = new MediaControllerStub(this);
        this.f18365k = new p145j0.b<>();
        this.f18359e = b7Var;
        this.f18360f = bundle;
        this.f18361g = new IBinder.DeathRecipient() { // from class: androidx.media3.session.C1
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                this.f18257a.M3();
            }
        };
        this.f18362h = new f();
        this.f18354F = Bundle.EMPTY;
        this.f18367m = b7Var.g() != 0 ? new e(bundle) : null;
        this.f18364j = new b(looper);
        this.f18350B = -9223372036854775807L;
        this.f18351C = -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(IMediaSession iMediaSession, int i10) {
        iMediaSession.X3(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A4(IMediaSession iMediaSession, int i10) {
        iMediaSession.P1(this.f18357c, i10);
    }

    private static PlayerInfo A5(PlayerInfo playerInfo, int i10, int i11, boolean z10, long j10, long j11) {
        int iN3;
        int i12;
        int i13;
        PlayerInfo playerInfoC5;
        Z0.Y y10 = playerInfo.f18770j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i14 = 0; i14 < y10.t(); i14++) {
            if (i14 < i10 || i14 >= i11) {
                arrayList.add(y10.r(i14, new Z0.Y.d()));
            }
        }
        S5(y10, arrayList, arrayList2);
        Z0.Y yB3 = b3(arrayList, arrayList2);
        int iL3 = l3(playerInfo);
        int i15 = playerInfo.f18763c.f19019a.f11964f;
        Z0.Y.d dVar = new Z0.Y.d();
        boolean z11 = iL3 >= i10 && iL3 < i11;
        if (yB3.u()) {
            iN3 = 0;
            i12 = -1;
        } else if (z11) {
            int iX5 = X5(playerInfo.f18768h, playerInfo.f18769i, iL3, y10, i10, i11);
            if (iX5 == -1) {
                iX5 = yB3.e(playerInfo.f18769i);
            } else if (iX5 >= i11) {
                iX5 -= i11 - i10;
            }
            iN3 = yB3.r(iX5, dVar).f12040n;
            i12 = iX5;
        } else if (iL3 >= i11) {
            i12 = iL3 - (i11 - i10);
            iN3 = n3(y10, i15, i10, i11);
        } else {
            iN3 = i15;
            i12 = iL3;
        }
        if (!z11) {
            i13 = 4;
            playerInfoC5 = C5(playerInfo, yB3, i12, iN3, j10, j11, 4);
        } else if (i12 == -1) {
            playerInfoC5 = D5(playerInfo, yB3, Z6.f19007k, Z6.f19008l, 4);
            i13 = 4;
        } else if (z10) {
            i13 = 4;
            playerInfoC5 = C5(playerInfo, yB3, i12, iN3, j10, j11, 4);
        } else {
            i13 = 4;
            Z0.Y.d dVarR = yB3.r(i12, new Z0.Y.d());
            long jC = dVarR.c();
            long jE = dVarR.e();
            Z0.N.e eVar = new Z0.N.e(null, i12, dVarR.f12029c, null, iN3, jC, jC, -1, -1);
            playerInfoC5 = D5(playerInfo, yB3, eVar, new Z6(eVar, false, SystemClock.elapsedRealtime(), jE, jC, K6.c(jC, jE), 0L, -9223372036854775807L, jE, jC), 4);
        }
        int i16 = playerInfoC5.f18785y;
        return (i16 == 1 || i16 == i13 || i10 >= i11 || i11 != y10.t() || iL3 < i10) ? playerInfoC5 : playerInfoC5.l(i13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(int i10, Z0.N.d dVar) {
        dVar.V(i10, this.f18369o.f18779s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B4() {
        e eVar = this.f18367m;
        if (eVar != null) {
            this.f18358d.unbindService(eVar);
            this.f18367m = null;
        }
        this.f18357c.R4();
    }

    private PlayerInfo B5(PlayerInfo playerInfo, Z0.Y y10, c cVar) {
        int i10 = playerInfo.f18763c.f19019a.f11964f;
        int i11 = cVar.f18383a;
        Z0.Y.b bVar = new Z0.Y.b();
        y10.j(i10, bVar);
        Z0.Y.b bVar2 = new Z0.Y.b();
        y10.j(i11, bVar2);
        boolean z10 = i10 != i11;
        long j10 = cVar.f18384b;
        long jC1 = p037c1.S.c1(I0()) - bVar.q();
        if (!z10 && j10 == jC1) {
            return playerInfo;
        }
        C1774a.h(playerInfo.f18763c.f19019a.f11967i == -1);
        Z0.N.e eVar = new Z0.N.e(null, bVar.f12002c, playerInfo.f18763c.f19019a.f11962d, null, i10, p037c1.S.M1(bVar.f12004e + jC1), p037c1.S.M1(bVar.f12004e + jC1), -1, -1);
        y10.j(i11, bVar2);
        Z0.Y.d dVar = new Z0.Y.d();
        y10.r(bVar2.f12002c, dVar);
        Z0.N.e eVar2 = new Z0.N.e(null, bVar2.f12002c, dVar.f12029c, null, i11, p037c1.S.M1(bVar2.f12004e + j10), p037c1.S.M1(bVar2.f12004e + j10), -1, -1);
        PlayerInfo playerInfoO = playerInfo.o(eVar, eVar2, 1);
        if (z10 || j10 < jC1) {
            return playerInfoO.s(new Z6(eVar2, false, SystemClock.elapsedRealtime(), dVar.e(), p037c1.S.M1(bVar2.f12004e + j10), K6.c(p037c1.S.M1(bVar2.f12004e + j10), dVar.e()), 0L, -9223372036854775807L, -9223372036854775807L, p037c1.S.M1(bVar2.f12004e + j10)));
        }
        long jMax = Math.max(0L, p037c1.S.c1(playerInfoO.f18763c.f19025g) - (j10 - jC1));
        long j11 = j10 + jMax;
        return playerInfoO.s(new Z6(eVar2, false, SystemClock.elapsedRealtime(), dVar.e(), p037c1.S.M1(j11), K6.c(p037c1.S.M1(j11), dVar.e()), p037c1.S.M1(jMax), -9223372036854775807L, -9223372036854775807L, p037c1.S.M1(j11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.I3(this.f18357c, i11, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C4(int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.T3(this.f18357c, i11, i10);
    }

    private static PlayerInfo C5(PlayerInfo playerInfo, Z0.Y y10, int i10, int i11, long j10, long j11, int i12) {
        Z0.A a10 = y10.r(i10, new Z0.Y.d()).f12029c;
        Z0.N.e eVar = playerInfo.f18763c.f19019a;
        Z0.N.e eVar2 = new Z0.N.e(null, i10, a10, null, i11, j10, j11, eVar.f11967i, eVar.f11968j);
        boolean z10 = playerInfo.f18763c.f19020b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Z6 z11 = playerInfo.f18763c;
        return D5(playerInfo, y10, eVar2, new Z6(eVar2, z10, jElapsedRealtime, z11.f19022d, z11.f19023e, z11.f19024f, z11.f19025g, z11.f19026h, z11.f19027i, z11.f19028j), i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(int i10, Z0.N.d dVar) {
        dVar.V(i10, this.f18369o.f18779s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D4(int i10, int i11, IMediaSession iMediaSession, int i12) {
        iMediaSession.n2(this.f18357c, i12, i10, i11);
    }

    private static PlayerInfo D5(PlayerInfo playerInfo, Z0.Y y10, Z0.N.e eVar, Z6 z10, int i10) {
        return new PlayerInfo.b(playerInfo).B(y10).o(playerInfo.f18763c.f19019a).n(eVar).z(z10).h(i10).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(IMediaSession iMediaSession, int i10) {
        iMediaSession.A0(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E4(int i10, Z0.A a10, IMediaSession iMediaSession, int i11) {
        if (((b7) C1774a.f(this.f18366l)).d() >= 2) {
            iMediaSession.u4(this.f18357c, i11, i10, a10.g());
        } else {
            iMediaSession.y0(this.f18357c, i11, i10 + 1, a10.g());
            iMediaSession.T3(this.f18357c, i11, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E5(final int i10, final int i11) {
        if (this.f18380z.b() == i10 && this.f18380z.a() == i11) {
            return;
        }
        this.f18380z = new p037c1.E(i10, i11);
        this.f18363i.l(24, new C1790q.a() { // from class: androidx.media3.session.D1
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((Z0.N.d) obj).t0(i10, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(int i10, Z0.N.d dVar) {
        dVar.V(i10, this.f18369o.f18779s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F4(List list, int i10, int i11, IMediaSession iMediaSession, int i12) {
        BundleListRetriever bundleListRetriever = new BundleListRetriever(C1777d.i(list, new J()));
        if (((b7) C1774a.f(this.f18366l)).d() >= 2) {
            iMediaSession.p3(this.f18357c, i12, i10, i11, bundleListRetriever);
        } else {
            iMediaSession.x1(this.f18357c, i12, i11, bundleListRetriever);
            iMediaSession.n2(this.f18357c, i12, i10, i11);
        }
    }

    private void F5(int i10, int i11, int i12) {
        int i13;
        int i14;
        Z0.Y y10 = this.f18369o.f18770j;
        int iT = y10.t();
        int iMin = Math.min(i11, iT);
        int i15 = iMin - i10;
        int iMin2 = Math.min(i12, iT - i15);
        if (i10 >= iT || i10 == iMin || i10 == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < iT; i16++) {
            arrayList.add(y10.r(i16, new Z0.Y.d()));
        }
        p037c1.S.b1(arrayList, i10, iMin, iMin2);
        S5(y10, arrayList, arrayList2);
        Z0.Y yB3 = b3(arrayList, arrayList2);
        if (yB3.u()) {
            return;
        }
        int iN0 = n0();
        if (iN0 < i10 || iN0 >= iMin) {
            if (iMin > iN0 || iMin2 <= iN0) {
                i13 = (iMin <= iN0 || iMin2 > iN0) ? iN0 : i15 + iN0;
            } else {
                i14 = iN0 - i15;
            }
            Z0.Y.d dVar = new Z0.Y.d();
            f6(C5(this.f18369o, yB3, i13, yB3.r(i13, dVar).f12040n + (this.f18369o.f18763c.f19019a.f11964f - y10.r(iN0, dVar).f12040n), I0(), c0(), 5), 0, null, null, null);
        }
        i14 = (iN0 - i10) + iMin2;
        i13 = i14;
        Z0.Y.d dVar2 = new Z0.Y.d();
        f6(C5(this.f18369o, yB3, i13, yB3.r(i13, dVar2).f12040n + (this.f18369o.f18763c.f19019a.f11964f - y10.r(iN0, dVar2).f12040n), I0(), c0(), 5), 0, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.y3(this.f18357c, i11, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G4(IMediaSession iMediaSession, int i10) {
        iMediaSession.D3(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3(int i10, Z0.N.d dVar) {
        dVar.V(i10, this.f18369o.f18779s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H4(IMediaSession iMediaSession, int i10) {
        iMediaSession.k3(this.f18357c, i10);
    }

    private void H5(PlayerInfo playerInfo, final PlayerInfo playerInfo2, final Integer num, final Integer num2, final Integer num3, final Integer num4) {
        if (num != null) {
            this.f18363i.i(0, new C1790q.a() { // from class: androidx.media3.session.P
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.R3(playerInfo2, num, (Z0.N.d) obj);
                }
            });
        }
        if (num3 != null) {
            this.f18363i.i(11, new C1790q.a() { // from class: androidx.media3.session.c0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.S3(playerInfo2, num3, (Z0.N.d) obj);
                }
            });
        }
        final Z0.A aC = playerInfo2.C();
        if (num4 != null) {
            this.f18363i.i(1, new C1790q.a() { // from class: androidx.media3.session.l0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.T3(aC, num4, (Z0.N.d) obj);
                }
            });
        }
        Z0.L l10 = playerInfo.f18761a;
        final Z0.L l11 = playerInfo2.f18761a;
        if (l10 != l11 && (l10 == null || !l10.c(l11))) {
            this.f18363i.i(10, new C1790q.a() { // from class: androidx.media3.session.m0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).u0(l11);
                }
            });
            if (l11 != null) {
                this.f18363i.i(10, new C1790q.a() { // from class: androidx.media3.session.n0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).L(l11);
                    }
                });
            }
        }
        if (!playerInfo.f18759D.equals(playerInfo2.f18759D)) {
            this.f18363i.i(2, new C1790q.a() { // from class: androidx.media3.session.o0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.W3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18786z.equals(playerInfo2.f18786z)) {
            this.f18363i.i(14, new C1790q.a() { // from class: androidx.media3.session.p0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.X3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18783w != playerInfo2.f18783w) {
            this.f18363i.i(3, new C1790q.a() { // from class: androidx.media3.session.q0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.Y3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18785y != playerInfo2.f18785y) {
            this.f18363i.i(4, new C1790q.a() { // from class: androidx.media3.session.s0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.Z3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (num2 != null) {
            this.f18363i.i(5, new C1790q.a() { // from class: androidx.media3.session.t0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.a4(playerInfo2, num2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18784x != playerInfo2.f18784x) {
            this.f18363i.i(6, new C1790q.a() { // from class: androidx.media3.session.Q
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.b4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18782v != playerInfo2.f18782v) {
            this.f18363i.i(7, new C1790q.a() { // from class: androidx.media3.session.S
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.c4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18767g.equals(playerInfo2.f18767g)) {
            this.f18363i.i(12, new C1790q.a() { // from class: androidx.media3.session.T
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.d4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18768h != playerInfo2.f18768h) {
            this.f18363i.i(8, new C1790q.a() { // from class: androidx.media3.session.U
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.e4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18769i != playerInfo2.f18769i) {
            this.f18363i.i(9, new C1790q.a() { // from class: androidx.media3.session.W
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.f4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18773m.equals(playerInfo2.f18773m)) {
            this.f18363i.i(15, new C1790q.a() { // from class: androidx.media3.session.X
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.g4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18774n != playerInfo2.f18774n) {
            this.f18363i.i(22, new C1790q.a() { // from class: androidx.media3.session.Y
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.h4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18775o.equals(playerInfo2.f18775o)) {
            this.f18363i.i(20, new C1790q.a() { // from class: androidx.media3.session.Z
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.i4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18776p.f21783a.equals(playerInfo2.f18776p.f21783a)) {
            this.f18363i.i(27, new C1790q.a() { // from class: androidx.media3.session.a0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.j4(playerInfo2, (Z0.N.d) obj);
                }
            });
            this.f18363i.i(27, new C1790q.a() { // from class: androidx.media3.session.b0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.k4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18777q.equals(playerInfo2.f18777q)) {
            this.f18363i.i(29, new C1790q.a() { // from class: androidx.media3.session.d0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.l4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18778r != playerInfo2.f18778r || playerInfo.f18779s != playerInfo2.f18779s) {
            this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.e0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.m4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18772l.equals(playerInfo2.f18772l)) {
            this.f18363i.i(25, new C1790q.a() { // from class: androidx.media3.session.f0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.n4(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18756A != playerInfo2.f18756A) {
            this.f18363i.i(16, new C1790q.a() { // from class: androidx.media3.session.h0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.N3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18757B != playerInfo2.f18757B) {
            this.f18363i.i(17, new C1790q.a() { // from class: androidx.media3.session.i0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.O3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (playerInfo.f18758C != playerInfo2.f18758C) {
            this.f18363i.i(18, new C1790q.a() { // from class: androidx.media3.session.j0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.P3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        if (!playerInfo.f18760E.equals(playerInfo2.f18760E)) {
            this.f18363i.i(19, new C1790q.a() { // from class: androidx.media3.session.k0
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    G1.Q3(playerInfo2, (Z0.N.d) obj);
                }
            });
        }
        this.f18363i.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I4(long j10, IMediaSession iMediaSession, int i10) {
        iMediaSession.W3(this.f18357c, i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3(int i10, int i11, IMediaSession iMediaSession, int i12) {
        iMediaSession.l4(this.f18357c, i12, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J4(int i10, long j10, IMediaSession iMediaSession, int i11) {
        iMediaSession.P0(this.f18357c, i11, i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K3(int i10, int i11, int i12, IMediaSession iMediaSession, int i13) {
        iMediaSession.o1(this.f18357c, i13, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K4(IMediaSession iMediaSession, int i10) {
        iMediaSession.C3(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3(Z0.N.d dVar, Z0.r rVar) {
        dVar.e0(m3(), new Z0.N.c(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L4(int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.J0(this.f18357c, i11, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M3() {
        C1658x c1658xM3 = m3();
        C1658x c1658xM4 = m3();
        Objects.requireNonNull(c1658xM4);
        c1658xM3.n1(new RunnableC1660x1(c1658xM4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M4(IMediaSession iMediaSession, int i10) {
        iMediaSession.q2(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.Z(playerInfo.f18756A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N4(IMediaSession iMediaSession, int i10) {
        iMediaSession.U3(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.b0(playerInfo.f18757B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O4(IMediaSession iMediaSession, int i10) {
        iMediaSession.o3(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.m0(playerInfo.f18758C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P4(IMediaSession iMediaSession, int i10) {
        iMediaSession.o2(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.D(playerInfo.f18760E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void Q4(com.google.common.util.concurrent.q qVar, int i10) {
        a7 a7Var;
        try {
            a7Var = (a7) C1774a.g((a7) qVar.get(), "SessionResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            p037c1.r.j("MCImplBase", "Session operation failed", e);
            a7Var = new a7(-1);
        } catch (CancellationException e11) {
            p037c1.r.j("MCImplBase", "Session operation cancelled", e11);
            a7Var = new a7(1);
        } catch (ExecutionException e12) {
            e = e12;
            p037c1.r.j("MCImplBase", "Session operation failed", e);
            a7Var = new a7(-1);
        }
        a6(i10, a7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R3(PlayerInfo playerInfo, Integer num, Z0.N.d dVar) {
        dVar.j0(playerInfo.f18770j, num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R4(W6 w10, Bundle bundle, IMediaSession iMediaSession, int i10) {
        iMediaSession.p4(this.f18357c, i10, w10.b(), bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S3(PlayerInfo playerInfo, Integer num, Z0.N.d dVar) {
        dVar.G(playerInfo.f18764d, playerInfo.f18765e, num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S4(C1259c c1259c, boolean z10, IMediaSession iMediaSession, int i10) {
        iMediaSession.Z1(this.f18357c, i10, c1259c.c(), z10);
    }

    private static void S5(Z0.Y y10, List<Z0.Y.d> list, List<Z0.Y.b> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Z0.Y.d dVar = list.get(i10);
            int i11 = dVar.f12040n;
            int i12 = dVar.f12041o;
            if (i11 == -1 || i12 == -1) {
                dVar.f12040n = list2.size();
                dVar.f12041o = list2.size();
                list2.add(c3(i10));
            } else {
                dVar.f12040n = list2.size();
                dVar.f12041o = list2.size() + (i12 - i11);
                while (i11 <= i12) {
                    list2.add(r3(y10, i11, i10));
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T3(Z0.A a10, Integer num, Z0.N.d dVar) {
        dVar.P(a10, num.intValue());
    }

    private void T5(int i10, int i11) {
        int iT = this.f18369o.f18770j.t();
        int iMin = Math.min(i11, iT);
        if (i10 >= iT || i10 == iMin || iT == 0) {
            return;
        }
        boolean z10 = n0() >= i10 && n0() < iMin;
        PlayerInfo playerInfoA5 = A5(this.f18369o, i10, iMin, false, I0(), c0());
        int i12 = this.f18369o.f18763c.f19019a.f11961c;
        f6(playerInfoA5, 0, null, z10 ? 4 : null, i12 >= i10 && i12 < iMin ? 3 : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U4(boolean z10, IMediaSession iMediaSession, int i10) {
        iMediaSession.B0(this.f18357c, i10, z10);
    }

    private void U5(int i10, int i11, List<Z0.A> list) {
        int iT = this.f18369o.f18770j.t();
        if (i10 > iT) {
            return;
        }
        if (this.f18369o.f18770j.u()) {
            d6(list, -1, -9223372036854775807L, false);
            return;
        }
        int iMin = Math.min(i11, iT);
        PlayerInfo playerInfoA5 = A5(z5(this.f18369o, iMin, list, I0(), c0()), i10, iMin, true, I0(), c0());
        int i12 = this.f18369o.f18763c.f19019a.f11961c;
        boolean z10 = i12 >= i10 && i12 < iMin;
        f6(playerInfoA5, 0, null, z10 ? 4 : null, z10 ? 3 : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V4(boolean z10, Z0.N.d dVar) {
        dVar.V(this.f18369o.f18778r, z10);
    }

    private boolean V5() {
        int i10 = p037c1.S.f22447a >= 29 ? 4097 : 1;
        Intent intent = new Intent("androidx.media3.session.MediaSessionService");
        intent.setClassName(this.f18359e.e(), this.f18359e.f());
        if (this.f18358d.bindService(intent, this.f18367m, i10)) {
            return true;
        }
        p037c1.r.i("MCImplBase", "bind to " + this.f18359e + " failed");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.h0(playerInfo.f18759D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W4(boolean z10, int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.h4(this.f18357c, i11, z10, i10);
    }

    private boolean W5(Bundle bundle) {
        try {
            IMediaSession.Stub.Z((IBinder) C1774a.j(this.f18359e.a())).e3(this.f18357c, this.f18356b.c(), new C1531h(this.f18358d.getPackageName(), Process.myPid(), bundle).b());
            return true;
        } catch (RemoteException e10) {
            p037c1.r.j("MCImplBase", "Failed to call connection request.", e10);
            return false;
        }
    }

    private void X2(int i10, List<Z0.A> list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f18369o.f18770j.u()) {
            d6(list, -1, -9223372036854775807L, false);
        } else {
            f6(z5(this.f18369o, Math.min(i10, this.f18369o.f18770j.t()), list, I0(), c0()), 0, null, null, this.f18369o.f18770j.u() ? 3 : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.q0(playerInfo.f18786z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X4(boolean z10, Z0.N.d dVar) {
        dVar.V(this.f18369o.f18778r, z10);
    }

    private static int X5(int i10, boolean z10, int i11, Z0.Y y10, int i12, int i13) {
        int iT = y10.t();
        for (int i14 = 0; i14 < iT && (i11 = y10.i(i11, i10, z10)) != -1; i14++) {
            if (i11 < i12 || i11 >= i13) {
                return i11;
            }
        }
        return -1;
    }

    private void Y2() {
        TextureView textureView = this.f18379y;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.f18379y = null;
        }
        SurfaceHolder surfaceHolder = this.f18378x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f18362h);
            this.f18378x = null;
        }
        if (this.f18377w != null) {
            this.f18377w = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.K(playerInfo.f18783w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y4(int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.g2(this.f18357c, i11, i10);
    }

    private void Y5(int i10, long j10) {
        PlayerInfo playerInfoB5;
        G1 g10 = this;
        Z0.Y y10 = g10.f18369o.f18770j;
        if ((y10.u() || i10 < y10.t()) && !q()) {
            int i11 = b() == 1 ? 1 : 2;
            PlayerInfo playerInfo = g10.f18369o;
            PlayerInfo playerInfoL = playerInfo.l(i11, playerInfo.f18761a);
            c cVarP3 = g10.p3(y10, i10, j10);
            if (cVarP3 == null) {
                Z0.N.e eVar = new Z0.N.e(null, i10, null, null, i10, j10 == -9223372036854775807L ? 0L : j10, j10 == -9223372036854775807L ? 0L : j10, -1, -1);
                PlayerInfo playerInfo2 = g10.f18369o;
                Z0.Y y11 = playerInfo2.f18770j;
                boolean z10 = g10.f18369o.f18763c.f19020b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Z6 z11 = g10.f18369o.f18763c;
                playerInfoB5 = D5(playerInfo2, y11, eVar, new Z6(eVar, z10, jElapsedRealtime, z11.f19022d, j10 == -9223372036854775807L ? 0L : j10, 0, 0L, z11.f19026h, z11.f19027i, j10 == -9223372036854775807L ? 0L : j10), 1);
                g10 = this;
            } else {
                playerInfoB5 = g10.B5(playerInfoL, y10, cVarP3);
            }
            boolean z12 = (g10.f18369o.f18770j.u() || playerInfoB5.f18763c.f19019a.f11961c == g10.f18369o.f18763c.f19019a.f11961c) ? false : true;
            if (z12 || playerInfoB5.f18763c.f19019a.f11965g != g10.f18369o.f18763c.f19019a.f11965g) {
                f6(playerInfoB5, null, null, 1, z12 ? 2 : null);
            }
        }
    }

    private static int Z2(int i10) {
        if (i10 == 1) {
            return 0;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z3(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.O(playerInfo.f18785y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z4(int i10, Z0.N.d dVar) {
        dVar.V(i10, this.f18369o.f18779s);
    }

    private void Z5(long j10) {
        long jI0 = I0() + j10;
        long jV0 = v0();
        if (jV0 != -9223372036854775807L) {
            jI0 = Math.min(jI0, jV0);
        }
        Y5(n0(), Math.max(jI0, 0L));
    }

    private static Z0.N.b a3(Z0.N.b bVar, Z0.N.b bVar2) {
        Z0.N.b bVarF = K6.f(bVar, bVar2);
        return bVarF.c(32) ? bVarF : bVarF.b().a(32).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a4(PlayerInfo playerInfo, Integer num, Z0.N.d dVar) {
        dVar.n0(playerInfo.f18780t, num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a5(int i10, int i11, IMediaSession iMediaSession, int i12) {
        iMediaSession.z0(this.f18357c, i12, i10, i11);
    }

    private void a6(int i10, a7 a7Var) {
        IMediaSession iMediaSession = this.f18349A;
        if (iMediaSession == null) {
            return;
        }
        try {
            iMediaSession.k4(this.f18357c, i10, a7Var.b());
        } catch (RemoteException unused) {
            p037c1.r.i("MCImplBase", "Error in sending");
        }
    }

    private static Z0.Y b3(List<Z0.Y.d> list, List<Z0.Y.b> list2) {
        return new Z0.Y.c(new AbstractC1093y.a().j(list).k(), new AbstractC1093y.a().j(list2).k(), K6.d(list.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.C(playerInfo.f18784x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b5(int i10, Z0.N.d dVar) {
        dVar.V(i10, this.f18369o.f18779s);
    }

    private void b6(final int i10, final com.google.common.util.concurrent.q<a7> qVar) {
        qVar.d(new Runnable() { // from class: androidx.media3.session.A1
            @Override // java.lang.Runnable
            public final void run() {
                this.f18217q.Q4(qVar, i10);
            }
        }, com.google.common.util.concurrent.t.a());
    }

    private static Z0.Y.b c3(int i10) {
        return new Z0.Y.b().w(null, null, i10, -9223372036854775807L, 0L, C1257a.f12043g, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.w0(playerInfo.f18782v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c5(int i10) {
        this.f18365k.remove(Integer.valueOf(i10));
    }

    private static Z0.Y.d d3(Z0.A a10) {
        return new Z0.Y.d().h(0, a10, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.r(playerInfo.f18767g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d5(Z0.A a10, long j10, IMediaSession iMediaSession, int i10) {
        iMediaSession.L3(this.f18357c, i10, a10.g(), j10);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:62:0x0189  */
    private void d6(List<Z0.A> list, int i10, long j10, boolean z10) {
        boolean z11;
        c cVarP3;
        Z6 z12;
        Z0.N.e eVar;
        int i11;
        Integer num;
        Integer num2;
        long j11;
        long j12;
        long j13;
        long j14;
        int iE = i10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            arrayList.add(C1579n.c0(list.get(i12), i12));
            arrayList2.add(C1579n.G(i12));
        }
        Z0.Y yB3 = b3(arrayList, arrayList2);
        if (!yB3.u() && iE >= yB3.t()) {
            throw new C1280y(yB3, iE, j10);
        }
        long j15 = j10;
        if (!z10) {
            if (iE == -1) {
                Z0.N.e eVar2 = this.f18369o.f18763c.f19019a;
                int i13 = eVar2.f11961c;
                long j16 = eVar2.f11965g;
                if (yB3.u() || i13 < yB3.t()) {
                    z11 = false;
                    iE = i13;
                    j15 = j16;
                } else {
                    iE = yB3.e(this.f18369o.f18769i);
                    z11 = true;
                }
            } else {
                z11 = false;
            }
            cVarP3 = p3(yB3, iE, j15);
            if (cVarP3 == null) {
                if (j15 == -9223372036854775807L) {
                    j11 = 0;
                } else {
                    j11 = j15;
                }
                if (j15 == -9223372036854775807L) {
                    j12 = 0;
                } else {
                    j12 = j15;
                }
                eVar = new Z0.N.e(null, iE, null, null, iE, j11, j12, -1, -1);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (j15 == -9223372036854775807L) {
                    j13 = 0;
                } else {
                    j13 = j15;
                }
                if (j15 == -9223372036854775807L) {
                    j14 = 0;
                } else {
                    j14 = j15;
                }
                z12 = new Z6(eVar, false, jElapsedRealtime, -9223372036854775807L, j13, 0, 0L, -9223372036854775807L, -9223372036854775807L, j14);
            } else {
                Z0.N.e eVar3 = new Z0.N.e(null, iE, list.get(iE), null, cVarP3.f18383a, p037c1.S.M1(cVarP3.f18384b), p037c1.S.M1(cVarP3.f18384b), -1, -1);
                z12 = new Z6(eVar3, false, SystemClock.elapsedRealtime(), -9223372036854775807L, p037c1.S.M1(cVarP3.f18384b), 0, 0L, -9223372036854775807L, -9223372036854775807L, p037c1.S.M1(cVarP3.f18384b));
                eVar = eVar3;
            }
            PlayerInfo playerInfoD5 = D5(this.f18369o, yB3, eVar, z12, 4);
            i11 = playerInfoD5.f18785y;
            if (iE != -1 && i11 != 1) {
                if (!yB3.u() || z11) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
            }
            PlayerInfo playerInfoL = playerInfoD5.l(i11, this.f18369o.f18761a);
            if (this.f18369o.f18770j.u()) {
                num = null;
            } else {
                num = 4;
            }
            if (this.f18369o.f18770j.u() || !playerInfoL.f18770j.u()) {
                num2 = 3;
            } else {
                num2 = null;
            }
            f6(playerInfoL, 0, null, num, num2);
        }
        iE = yB3.e(this.f18369o.f18769i);
        z11 = false;
        j15 = -9223372036854775807L;
        cVarP3 = p3(yB3, iE, j15);
        if (cVarP3 == null) {
            if (j15 == -9223372036854775807L) {
                j11 = 0;
            } else {
                j11 = j15;
            }
            if (j15 == -9223372036854775807L) {
                j12 = 0;
            } else {
                j12 = j15;
            }
            eVar = new Z0.N.e(null, iE, null, null, iE, j11, j12, -1, -1);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (j15 == -9223372036854775807L) {
                j13 = 0;
            } else {
                j13 = j15;
            }
            if (j15 == -9223372036854775807L) {
                j14 = 0;
            } else {
                j14 = j15;
            }
            z12 = new Z6(eVar, false, jElapsedRealtime2, -9223372036854775807L, j13, 0, 0L, -9223372036854775807L, -9223372036854775807L, j14);
        } else {
            Z0.N.e eVar4 = new Z0.N.e(null, iE, list.get(iE), null, cVarP3.f18383a, p037c1.S.M1(cVarP3.f18384b), p037c1.S.M1(cVarP3.f18384b), -1, -1);
            z12 = new Z6(eVar4, false, SystemClock.elapsedRealtime(), -9223372036854775807L, p037c1.S.M1(cVarP3.f18384b), 0, 0L, -9223372036854775807L, -9223372036854775807L, p037c1.S.M1(cVarP3.f18384b));
            eVar = eVar4;
        }
        PlayerInfo playerInfoD6 = D5(this.f18369o, yB3, eVar, z12, 4);
        i11 = playerInfoD6.f18785y;
        if (iE != -1) {
            if (yB3.u()) {
                i11 = 4;
            } else {
                i11 = 4;
            }
        }
        PlayerInfo playerInfoL2 = playerInfoD6.l(i11, this.f18369o.f18761a);
        if (this.f18369o.f18770j.u()) {
            num = 4;
        } else {
            num = null;
        }
        if (this.f18369o.f18770j.u()) {
            num2 = 3;
        } else {
            num2 = 3;
        }
        f6(playerInfoL2, 0, null, num, num2);
    }

    private com.google.common.util.concurrent.q<a7> e3(IMediaSession iMediaSession, d dVar, boolean z10) {
        if (iMediaSession == null) {
            return com.google.common.util.concurrent.k.d(new a7(-4));
        }
        V6.a aVarA = this.f18356b.a(new a7(1));
        int iK = aVarA.K();
        if (z10) {
            this.f18365k.add(Integer.valueOf(iK));
        }
        try {
            dVar.a(iMediaSession, iK);
        } catch (RemoteException e10) {
            p037c1.r.j("MCImplBase", "Cannot connect to the service or the session is gone", e10);
            this.f18365k.remove(Integer.valueOf(iK));
            this.f18356b.e(iK, new a7(-100));
        }
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.p(playerInfo.f18768h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e5(Z0.A a10, boolean z10, IMediaSession iMediaSession, int i10) {
        iMediaSession.U2(this.f18357c, i10, a10.g(), z10);
    }

    private void e6(boolean z10, int i10) {
        int iT0 = t0();
        if (iT0 == 1) {
            iT0 = 0;
        }
        PlayerInfo playerInfo = this.f18369o;
        if (playerInfo.f18780t == z10 && playerInfo.f18784x == iT0) {
            return;
        }
        this.f18350B = K6.e(playerInfo, this.f18350B, this.f18351C, m3().h1());
        this.f18351C = SystemClock.elapsedRealtime();
        f6(this.f18369o.j(z10, i10, iT0), null, Integer.valueOf(i10), null, null);
    }

    private void f3(d dVar) {
        this.f18364j.e();
        e3(this.f18349A, dVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.T(playerInfo.f18769i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f5(List list, boolean z10, IMediaSession iMediaSession, int i10) {
        iMediaSession.l2(this.f18357c, i10, new BundleListRetriever(C1777d.i(list, new J())), z10);
    }

    private void f6(PlayerInfo playerInfo, Integer num, Integer num2, Integer num3, Integer num4) {
        PlayerInfo playerInfo2 = this.f18369o;
        this.f18369o = playerInfo;
        H5(playerInfo2, playerInfo, num, num2, num3, num4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g3(d dVar) {
        this.f18364j.e();
        com.google.common.util.concurrent.q<a7> qVarE3 = e3(this.f18349A, dVar, true);
        try {
            C1579n.g0(qVarE3, 3000L);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        } catch (TimeoutException e11) {
            if (qVarE3 instanceof V6.a) {
                int iK = ((V6.a) qVarE3).K();
                this.f18365k.remove(Integer.valueOf(iK));
                this.f18356b.e(iK, new a7(-1));
            }
            p037c1.r.j("MCImplBase", "Synchronous command takes too long on the session side.", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.N(playerInfo.f18773m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g5(List list, int i10, long j10, IMediaSession iMediaSession, int i11) {
        iMediaSession.r4(this.f18357c, i11, new BundleListRetriever(C1777d.i(list, new J())), i10, j10);
    }

    private void g6(Z6 z10) {
        if (this.f18365k.isEmpty()) {
            Z6 z11 = this.f18369o.f18763c;
            if (z11.f19021c >= z10.f19021c || !K6.b(z10, z11)) {
                return;
            }
            this.f18369o = this.f18369o.s(z10);
        }
    }

    private com.google.common.util.concurrent.q<a7> h3(W6 w10, d dVar) {
        return i3(0, w10, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.M(playerInfo.f18774n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h5(boolean z10, IMediaSession iMediaSession, int i10) {
        iMediaSession.s3(this.f18357c, i10, z10);
    }

    private com.google.common.util.concurrent.q<a7> i3(int i10, W6 w10, d dVar) {
        return e3(w10 != null ? u3(w10) : t3(i10), dVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.J(playerInfo.f18775o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i5(Z0.M m10, IMediaSession iMediaSession, int i10) {
        iMediaSession.m1(this.f18357c, i10, m10.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.u(playerInfo.f18776p.f21783a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.g(playerInfo.f18776p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k5(float f10, IMediaSession iMediaSession, int i10) {
        iMediaSession.s4(this.f18357c, i10, f10);
    }

    private static int l3(PlayerInfo playerInfo) {
        int i10 = playerInfo.f18763c.f19019a.f11961c;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.U(playerInfo.f18777q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.V(playerInfo.f18778r, playerInfo.f18779s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m5(Z0.G g10, IMediaSession iMediaSession, int i10) {
        iMediaSession.D1(this.f18357c, i10, g10.e());
    }

    private static int n3(Z0.Y y10, int i10, int i11, int i12) {
        if (i10 == -1) {
            return i10;
        }
        while (i11 < i12) {
            Z0.Y.d dVar = new Z0.Y.d();
            y10.r(i11, dVar);
            i10 -= (dVar.f12041o - dVar.f12040n) + 1;
            i11++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n4(PlayerInfo playerInfo, Z0.N.d dVar) {
        dVar.a(playerInfo.f18772l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o4(Z0.N.d dVar) {
        dVar.l0(this.f18376v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o5(int i10, IMediaSession iMediaSession, int i11) {
        iMediaSession.S0(this.f18357c, i11, i10);
    }

    private c p3(Z0.Y y10, int i10, long j10) {
        if (y10.u()) {
            return null;
        }
        Z0.Y.d dVar = new Z0.Y.d();
        Z0.Y.b bVar = new Z0.Y.b();
        if (i10 == -1 || i10 >= y10.t()) {
            i10 = y10.e(z0());
            j10 = y10.r(i10, dVar).c();
        }
        return q3(y10, dVar, bVar, i10, p037c1.S.c1(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p4(C1658x.c cVar) {
        cVar.d0(m3(), this.f18372r);
    }

    private static c q3(Z0.Y y10, Z0.Y.d dVar, Z0.Y.b bVar, int i10, long j10) {
        C1774a.c(i10, 0, y10.t());
        y10.r(i10, dVar);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.d();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f12040n;
        y10.j(i11, bVar);
        while (i11 < dVar.f12041o && bVar.f12004e != j10) {
            int i12 = i11 + 1;
            if (y10.j(i12, bVar).f12004e > j10) {
                break;
            }
            i11 = i12;
        }
        y10.j(i11, bVar);
        return new c(i11, j10 - bVar.f12004e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q4(Z0.N.d dVar) {
        dVar.l0(this.f18376v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q5(boolean z10, IMediaSession iMediaSession, int i10) {
        iMediaSession.L1(this.f18357c, i10, z10);
    }

    private static Z0.Y.b r3(Z0.Y y10, int i10, int i11) {
        Z0.Y.b bVar = new Z0.Y.b();
        y10.j(i10, bVar);
        bVar.f12002c = i11;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r4(X6 x10, C1658x.c cVar) {
        cVar.I(m3(), x10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s4(C1658x.c cVar) {
        cVar.d0(m3(), this.f18372r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s5(Z0.d0 d0Var, IMediaSession iMediaSession, int i10) {
        iMediaSession.z4(this.f18357c, i10, d0Var.H());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t4(W6 w10, Bundle bundle, int i10, C1658x.c cVar) {
        b6(i10, (com.google.common.util.concurrent.q) C1774a.g(cVar.W(m3(), w10, bundle), "ControllerCallback#onCustomCommand() must not return null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u4(Y6 y10, C1658x.c cVar) {
        cVar.s(m3(), y10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u5(Surface surface, IMediaSession iMediaSession, int i10) {
        iMediaSession.v1(this.f18357c, i10, surface);
    }

    private boolean v3(int i10) {
        if (this.f18376v.c(i10)) {
            return true;
        }
        p037c1.r.i("MCImplBase", "Controller isn't allowed to call command= " + i10);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v4(Bundle bundle, C1658x.c cVar) {
        cVar.i0(m3(), bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v5(float f10, IMediaSession iMediaSession, int i10) {
        iMediaSession.j4(this.f18357c, i10, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w4(boolean z10, int i10, C1658x.c cVar) {
        com.google.common.util.concurrent.q<a7> qVar = (com.google.common.util.concurrent.q) C1774a.g(cVar.f0(m3(), this.f18372r), "MediaController.Listener#onSetCustomLayout() must not return null");
        if (z10) {
            cVar.d0(m3(), this.f18372r);
        }
        b6(i10, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(List list, IMediaSession iMediaSession, int i10) {
        iMediaSession.r0(this.f18357c, i10, new BundleListRetriever(C1777d.i(list, new J())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x4(PendingIntent pendingIntent, C1658x.c cVar) {
        cVar.X(m3(), pendingIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x5(IMediaSession iMediaSession, int i10) {
        iMediaSession.W2(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(int i10, List list, IMediaSession iMediaSession, int i11) {
        iMediaSession.x1(this.f18357c, i11, i10, new BundleListRetriever(C1777d.i(list, new J())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y4(IMediaSession iMediaSession, int i10) {
        iMediaSession.E0(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(IMediaSession iMediaSession, int i10) {
        iMediaSession.e1(this.f18357c, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z4(IMediaSession iMediaSession, int i10) {
        iMediaSession.r3(this.f18357c, i10);
    }

    private static PlayerInfo z5(PlayerInfo playerInfo, int i10, List<Z0.A> list, long j10, long j11) {
        int size;
        int size2;
        Z0.Y y10 = playerInfo.f18770j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < y10.t(); i11++) {
            arrayList.add(y10.r(i11, new Z0.Y.d()));
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            arrayList.add(i12 + i10, d3(list.get(i12)));
        }
        S5(y10, arrayList, arrayList2);
        Z0.Y yB3 = b3(arrayList, arrayList2);
        if (playerInfo.f18770j.u()) {
            size = 0;
            size2 = 0;
        } else {
            size = playerInfo.f18763c.f19019a.f11961c;
            if (size >= i10) {
                size += list.size();
            }
            size2 = playerInfo.f18763c.f19019a.f11964f;
            if (size2 >= i10) {
                size2 += list.size();
            }
        }
        return C5(playerInfo, yB3, size, size2, j10, j11, 5);
    }

    @Override // androidx.media3.session.C1658x.d
    public int A() {
        return this.f18369o.f18763c.f19024f;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.d0 A0() {
        return this.f18369o.f18760E;
    }

    @Override // androidx.media3.session.C1658x.d
    public long B() {
        return this.f18369o.f18758C;
    }

    @Override // androidx.media3.session.C1658x.d
    public long B0() {
        return this.f18369o.f18763c.f19028j;
    }

    @Override // androidx.media3.session.C1658x.d
    public long C() {
        return this.f18369o.f18763c.f19027i;
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void C0(final int i10) {
        if (v3(25)) {
            f3(new d() { // from class: androidx.media3.session.o1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f19733a.Y4(i10, iMediaSession, i11);
                }
            });
            C1270n c1270nM = M();
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18778r == i10 || c1270nM.f12259b > i10) {
                return;
            }
            int i11 = c1270nM.f12260c;
            if (i11 == 0 || i10 <= i11) {
                this.f18369o = playerInfo.d(i10, playerInfo.f18779s);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.p1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f19743a.Z4(i10, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public int D() {
        return this.f18369o.f18763c.f19019a.f11964f;
    }

    @Override // androidx.media3.session.C1658x.d
    public void D0() {
        if (v3(9)) {
            f3(new d() { // from class: androidx.media3.session.r0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19776a.M4(iMediaSession, i10);
                }
            });
            Z0.Y yW0 = w0();
            if (yW0.u() || q()) {
                return;
            }
            if (i0()) {
                Y5(o3(), -9223372036854775807L);
                return;
            }
            Z0.Y.d dVarR = yW0.r(n0(), new Z0.Y.d());
            if (dVarR.f12035i && dVarR.g()) {
                Y5(n0(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.l0 E() {
        return this.f18369o.f18772l;
    }

    @Override // androidx.media3.session.C1658x.d
    public void E0() {
        if (v3(12)) {
            f3(new d() { // from class: androidx.media3.session.K
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18446a.H4(iMediaSession, i10);
                }
            });
            Z5(a0());
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void F(Z0.N.d dVar) {
        this.f18363i.c(dVar);
    }

    @Override // androidx.media3.session.C1658x.d
    public void F0() {
        if (v3(11)) {
            f3(new d() { // from class: androidx.media3.session.J0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18422a.G4(iMediaSession, i10);
                }
            });
            Z5(-J0());
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void G(final Z0.G g10) {
        if (v3(19)) {
            f3(new d() { // from class: androidx.media3.session.L
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18465a.m5(g10, iMediaSession, i10);
                }
            });
            if (this.f18369o.f18773m.equals(g10)) {
                return;
            }
            this.f18369o = this.f18369o.n(g10);
            this.f18363i.i(15, new C1790q.a() { // from class: androidx.media3.session.M
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).N(g10);
                }
            });
            this.f18363i.f();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.G G0() {
        return this.f18369o.f18786z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G5(Z6 z10) {
        if (g()) {
            g6(z10);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void H() {
        if (v3(6)) {
            f3(new d() { // from class: androidx.media3.session.g0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19186a.P4(iMediaSession, i10);
                }
            });
            if (s3() != -1) {
                Y5(s3(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void H0(final int i10, final Z0.A a10) {
        if (v3(20)) {
            C1774a.a(i10 >= 0);
            f3(new d() { // from class: androidx.media3.session.H
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18396a.E4(i10, a10, iMediaSession, i11);
                }
            });
            U5(i10, i10 + 1, AbstractC1093y.A(a10));
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public float I() {
        return this.f18369o.f18774n;
    }

    @Override // androidx.media3.session.C1658x.d
    public long I0() {
        long jE = K6.e(this.f18369o, this.f18350B, this.f18351C, m3().h1());
        this.f18350B = jE;
        return jE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I5(Z0.N.b bVar) {
        boolean z10;
        if (g() && !p037c1.S.f(this.f18375u, bVar)) {
            this.f18375u = bVar;
            Z0.N.b bVar2 = this.f18376v;
            Z0.N.b bVarA3 = a3(this.f18374t, bVar);
            this.f18376v = bVarA3;
            if (p037c1.S.f(bVarA3, bVar2)) {
                z10 = false;
            } else {
                AbstractC1093y<C1483b> abstractC1093y = this.f18372r;
                AbstractC1093y<C1483b> abstractC1093yB = C1483b.b(this.f18371q, this.f18373s, this.f18376v);
                this.f18372r = abstractC1093yB;
                z10 = !abstractC1093yB.equals(abstractC1093y);
                this.f18363i.l(13, new C1790q.a() { // from class: androidx.media3.session.g1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f19187a.o4((Z0.N.d) obj);
                    }
                });
            }
            if (z10) {
                m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.h1
                    @Override // p037c1.InterfaceC1782i
                    public final void accept(Object obj) {
                        this.f19211a.p4((C1658x.c) obj);
                    }
                });
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void J() {
        if (v3(4)) {
            f3(new d() { // from class: androidx.media3.session.N
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18552a.K4(iMediaSession, i10);
                }
            });
            Y5(n0(), -9223372036854775807L);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long J0() {
        return this.f18369o.f18756A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J5(final X6 x10, Z0.N.b bVar) {
        boolean z10;
        if (g()) {
            boolean zF = p037c1.S.f(this.f18374t, bVar);
            boolean zF2 = p037c1.S.f(this.f18373s, x10);
            if (zF && zF2) {
                return;
            }
            this.f18373s = x10;
            boolean z11 = false;
            if (zF) {
                z10 = false;
            } else {
                this.f18374t = bVar;
                Z0.N.b bVar2 = this.f18376v;
                Z0.N.b bVarA3 = a3(bVar, this.f18375u);
                this.f18376v = bVarA3;
                z10 = !p037c1.S.f(bVarA3, bVar2);
            }
            if (!zF2 || z10) {
                AbstractC1093y<C1483b> abstractC1093y = this.f18372r;
                AbstractC1093y<C1483b> abstractC1093yB = C1483b.b(this.f18371q, x10, this.f18376v);
                this.f18372r = abstractC1093yB;
                z11 = !abstractC1093yB.equals(abstractC1093y);
            }
            if (z10) {
                this.f18363i.l(13, new C1790q.a() { // from class: androidx.media3.session.d1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f19132a.q4((Z0.N.d) obj);
                    }
                });
            }
            if (!zF2) {
                m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.e1
                    @Override // p037c1.InterfaceC1782i
                    public final void accept(Object obj) {
                        this.f19145a.r4(x10, (C1658x.c) obj);
                    }
                });
            }
            if (z11) {
                m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.f1
                    @Override // p037c1.InterfaceC1782i
                    public final void accept(Object obj) {
                        this.f19163a.s4((C1658x.c) obj);
                    }
                });
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public C1259c K() {
        return this.f18369o.f18775o;
    }

    @Override // androidx.media3.session.C1658x.d
    public X6 K0() {
        return this.f18373s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K5(ConnectionState connectionState) {
        if (this.f18349A != null) {
            p037c1.r.d("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
            m3().release();
            return;
        }
        this.f18349A = connectionState.f18283c;
        this.f18370p = connectionState.f18284d;
        this.f18373s = connectionState.f18285e;
        Z0.N.b bVar = connectionState.f18286f;
        this.f18374t = bVar;
        Z0.N.b bVar2 = connectionState.f18287g;
        this.f18375u = bVar2;
        Z0.N.b bVarA3 = a3(bVar, bVar2);
        this.f18376v = bVarA3;
        AbstractC1093y<C1483b> abstractC1093y = connectionState.f18291k;
        this.f18371q = abstractC1093y;
        this.f18372r = C1483b.b(abstractC1093y, this.f18373s, bVarA3);
        this.f18369o = connectionState.f18290j;
        try {
            connectionState.f18283c.asBinder().linkToDeath(this.f18361g, 0);
            this.f18366l = new b7(this.f18359e.h(), 0, connectionState.f18281a, connectionState.f18282b, this.f18359e.e(), connectionState.f18283c, connectionState.f18288h);
            this.f18354F = connectionState.f18289i;
            m3().k1();
        } catch (RemoteException unused) {
            m3().release();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void L(final List<Z0.A> list, final boolean z10) {
        if (v3(20)) {
            f3(new d() { // from class: androidx.media3.session.E
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18312a.f5(list, z10, iMediaSession, i10);
                }
            });
            d6(list, -1, -9223372036854775807L, z10);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public com.google.common.util.concurrent.q<a7> L0(final W6 w10, final Bundle bundle) {
        return h3(w10, new d() { // from class: androidx.media3.session.y1
            @Override // androidx.media3.session.G1.d
            public final void a(IMediaSession iMediaSession, int i10) {
                this.f19894a.R4(w10, bundle, iMediaSession, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L5(final int i10, final W6 w10, final Bundle bundle) {
        if (g()) {
            m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.K0
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f18447a.t4(w10, bundle, i10, (C1658x.c) obj);
                }
            });
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public C1270n M() {
        return this.f18369o.f18777q;
    }

    @Override // androidx.media3.session.C1658x.d
    public AbstractC1093y<C1483b> M0() {
        return this.f18372r;
    }

    public void M5(int i10, final Y6 y10) {
        if (g()) {
            m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.c1
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19101a.u4(y10, (C1658x.c) obj);
                }
            });
        }
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void N() {
        if (v3(26)) {
            f3(new d() { // from class: androidx.media3.session.q1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19767a.A3(iMediaSession, i10);
                }
            });
            final int i10 = this.f18369o.f18778r - 1;
            if (i10 >= M().f12259b) {
                PlayerInfo playerInfo = this.f18369o;
                this.f18369o = playerInfo.d(i10, playerInfo.f18779s);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.r1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f19777a.B3(i10, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    public void N5(final Bundle bundle) {
        if (g()) {
            this.f18354F = bundle;
            m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.u0
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19813a.v4(bundle, (C1658x.c) obj);
                }
            });
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void O(final int i10, final int i11) {
        if (v3(33)) {
            f3(new d() { // from class: androidx.media3.session.v0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i12) {
                    this.f19826a.a5(i10, i11, iMediaSession, i12);
                }
            });
            C1270n c1270nM = M();
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18778r == i10 || c1270nM.f12259b > i10) {
                return;
            }
            int i12 = c1270nM.f12260c;
            if (i12 == 0 || i10 <= i12) {
                this.f18369o = playerInfo.d(i10, playerInfo.f18779s);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.w0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f19848a.b5(i10, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O5(PlayerInfo playerInfo, PlayerInfo.c cVar) {
        PlayerInfo.c cVar2;
        if (g()) {
            PlayerInfo playerInfo2 = this.f18352D;
            if (playerInfo2 != null && (cVar2 = this.f18353E) != null) {
                Pair<PlayerInfo, PlayerInfo.c> pairG = K6.g(playerInfo2, cVar2, playerInfo, cVar, this.f18376v);
                PlayerInfo playerInfo3 = (PlayerInfo) pairG.first;
                cVar = (PlayerInfo.c) pairG.second;
                playerInfo = playerInfo3;
            }
            this.f18352D = null;
            this.f18353E = null;
            if (!this.f18365k.isEmpty()) {
                this.f18352D = playerInfo;
                this.f18353E = cVar;
                return;
            }
            PlayerInfo playerInfo4 = this.f18369o;
            PlayerInfo playerInfo5 = (PlayerInfo) K6.g(playerInfo4, PlayerInfo.c.f18819c, playerInfo, cVar, this.f18376v).first;
            this.f18369o = playerInfo5;
            Integer numValueOf = (playerInfo4.f18764d.equals(playerInfo.f18764d) && playerInfo4.f18765e.equals(playerInfo.f18765e)) ? null : Integer.valueOf(playerInfo5.f18766f);
            Integer numValueOf2 = !p037c1.S.f(playerInfo4.C(), playerInfo5.C()) ? Integer.valueOf(playerInfo5.f18762b) : null;
            Integer numValueOf3 = !playerInfo4.f18770j.equals(playerInfo5.f18770j) ? Integer.valueOf(playerInfo5.f18771k) : null;
            int i10 = playerInfo4.f18781u;
            int i11 = playerInfo5.f18781u;
            H5(playerInfo4, playerInfo5, numValueOf3, (i10 == i11 && playerInfo4.f18780t == playerInfo5.f18780t) ? null : Integer.valueOf(i11), numValueOf, numValueOf2);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean P() {
        return s3() != -1;
    }

    public void P5() {
        this.f18363i.l(26, new p146j1.p());
    }

    @Override // androidx.media3.session.C1658x.d
    public void Q(final int i10) {
        if (v3(34)) {
            f3(new d() { // from class: androidx.media3.session.R0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18839a.G3(i10, iMediaSession, i11);
                }
            });
            final int i11 = this.f18369o.f18778r + 1;
            int i12 = M().f12260c;
            if (i12 == 0 || i11 <= i12) {
                PlayerInfo playerInfo = this.f18369o;
                this.f18369o = playerInfo.d(i11, playerInfo.f18779s);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.S0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f18855a.H3(i11, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q5(final int i10, List<C1483b> list) {
        if (g()) {
            AbstractC1093y<C1483b> abstractC1093y = this.f18372r;
            this.f18371q = AbstractC1093y.v(list);
            AbstractC1093y<C1483b> abstractC1093yB = C1483b.b(list, this.f18373s, this.f18376v);
            this.f18372r = abstractC1093yB;
            final boolean z10 = !Objects.equals(abstractC1093yB, abstractC1093y);
            m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.P0
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f18636a.w4(z10, i10, (C1658x.c) obj);
                }
            });
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public int R() {
        return this.f18369o.f18763c.f19019a.f11968j;
    }

    public void R5(int i10, final PendingIntent pendingIntent) {
        if (g()) {
            this.f18370p = pendingIntent;
            m3().l1(new InterfaceC1782i() { // from class: androidx.media3.session.I0
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f18411a.x4(pendingIntent, (C1658x.c) obj);
                }
            });
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void S(final int i10, final int i11, final List<Z0.A> list) {
        if (v3(20)) {
            C1774a.a(i10 >= 0 && i10 <= i11);
            f3(new d() { // from class: androidx.media3.session.C
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i12) {
                    this.f18251a.F4(list, i10, i11, iMediaSession, i12);
                }
            });
            U5(i10, i11, list);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void T(final int i10) {
        if (v3(20)) {
            C1774a.a(i10 >= 0);
            f3(new d() { // from class: androidx.media3.session.F0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18333a.C4(i10, iMediaSession, i11);
                }
            });
            T5(i10, i10 + 1);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void U(final int i10, final int i11) {
        if (v3(20)) {
            C1774a.a(i10 >= 0 && i11 >= i10);
            f3(new d() { // from class: androidx.media3.session.O
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i12) {
                    this.f18583a.D4(i10, i11, iMediaSession, i12);
                }
            });
            T5(i10, i11);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void V(final Z0.A a10, final long j10) {
        if (v3(31)) {
            f3(new d() { // from class: androidx.media3.session.E1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18316a.d5(a10, j10, iMediaSession, i10);
                }
            });
            d6(Collections.singletonList(a10), -1, j10, false);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void W() {
        if (v3(7)) {
            f3(new d() { // from class: androidx.media3.session.G0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18348a.O4(iMediaSession, i10);
                }
            });
            Z0.Y yW0 = w0();
            if (yW0.u() || q()) {
                return;
            }
            boolean zP = P();
            Z0.Y.d dVarR = yW0.r(n0(), new Z0.Y.d());
            if (dVarR.f12035i && dVarR.g()) {
                if (zP) {
                    Y5(s3(), -9223372036854775807L);
                }
            } else if (!zP || I0() > B()) {
                Y5(n0(), 0L);
            } else {
                Y5(s3(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void X(final List<Z0.A> list, final int i10, final long j10) {
        if (v3(20)) {
            f3(new d() { // from class: androidx.media3.session.D
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18293a.g5(list, i10, j10, iMediaSession, i11);
                }
            });
            d6(list, i10, j10, false);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void Y(final boolean z10) {
        if (v3(1)) {
            f3(new d() { // from class: androidx.media3.session.i1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19225a.h5(z10, iMediaSession, i10);
                }
            });
            e6(z10, 1);
        } else if (z10) {
            p037c1.r.i("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void Z(final int i10) {
        if (v3(10)) {
            C1774a.a(i10 >= 0);
            f3(new d() { // from class: androidx.media3.session.V
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18922a.L4(i10, iMediaSession, i11);
                }
            });
            Y5(i10, -9223372036854775807L);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void a() {
        if (v3(1)) {
            f3(new d() { // from class: androidx.media3.session.L0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18467a.y4(iMediaSession, i10);
                }
            });
            e6(false, 1);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long a0() {
        return this.f18369o.f18757B;
    }

    @Override // androidx.media3.session.C1658x.d
    public int b() {
        return this.f18369o.f18785y;
    }

    @Override // androidx.media3.session.C1658x.d
    public void b0(final Z0.A a10, final boolean z10) {
        if (v3(31)) {
            f3(new d() { // from class: androidx.media3.session.G
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18345a.e5(a10, z10, iMediaSession, i10);
                }
            });
            d6(Collections.singletonList(a10), -1, -9223372036854775807L, z10);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void c() {
        if (v3(2)) {
            f3(new d() { // from class: androidx.media3.session.W0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18944a.A4(iMediaSession, i10);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18785y == 1) {
                f6(playerInfo.l(playerInfo.f18770j.u() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long c0() {
        Z6 z10 = this.f18369o.f18763c;
        return !z10.f19020b ? I0() : z10.f19019a.f11966h;
    }

    <T> void c6(final int i10, T t10) {
        this.f18356b.e(i10, t10);
        m3().n1(new Runnable() { // from class: androidx.media3.session.B
            @Override // java.lang.Runnable
            public final void run() {
                this.f18234q.c5(i10);
            }
        });
    }

    @Override // androidx.media3.session.C1658x.d
    public void connect() {
        boolean zV5;
        if (this.f18359e.g() == 0) {
            this.f18367m = null;
            zV5 = W5(this.f18360f);
        } else {
            this.f18367m = new e(this.f18360f);
            zV5 = V5();
        }
        if (zV5) {
            return;
        }
        C1658x c1658xM3 = m3();
        C1658x c1658xM4 = m3();
        Objects.requireNonNull(c1658xM4);
        c1658xM3.n1(new RunnableC1660x1(c1658xM4));
    }

    @Override // androidx.media3.session.C1658x.d
    public void d(final float f10) {
        if (v3(13)) {
            f3(new d() { // from class: androidx.media3.session.x0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19875a.k5(f10, iMediaSession, i10);
                }
            });
            Z0.M m10 = this.f18369o.f18767g;
            if (m10.f11943a != f10) {
                final Z0.M mD = m10.d(f10);
                this.f18369o = this.f18369o.k(mD);
                this.f18363i.i(12, new C1790q.a() { // from class: androidx.media3.session.y0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).r(mD);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void d0(final int i10, final List<Z0.A> list) {
        if (v3(20)) {
            C1774a.a(i10 >= 0);
            f3(new d() { // from class: androidx.media3.session.F
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18330a.y3(i10, list, iMediaSession, i11);
                }
            });
            X2(i10, list);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void e() {
        if (!v3(1)) {
            p037c1.r.i("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            f3(new d() { // from class: androidx.media3.session.T0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18872a.z4(iMediaSession, i10);
                }
            });
            e6(true, 1);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long e0() {
        return this.f18369o.f18763c.f19023e;
    }

    @Override // androidx.media3.session.C1658x.d
    public void f(final int i10) {
        if (v3(15)) {
            f3(new d() { // from class: androidx.media3.session.l1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f19283a.o5(i10, iMediaSession, i11);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18768h != i10) {
                this.f18369o = playerInfo.p(i10);
                this.f18363i.i(8, new C1790q.a() { // from class: androidx.media3.session.m1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).p(i10);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void f0() {
        if (v3(8)) {
            f3(new d() { // from class: androidx.media3.session.n1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19684a.N4(iMediaSession, i10);
                }
            });
            if (o3() != -1) {
                Y5(o3(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean g() {
        return this.f18349A != null;
    }

    @Override // androidx.media3.session.C1658x.d
    public void g0(final int i10) {
        if (v3(34)) {
            f3(new d() { // from class: androidx.media3.session.N0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18553a.C3(i10, iMediaSession, i11);
                }
            });
            final int i11 = this.f18369o.f18778r - 1;
            if (i11 >= M().f12259b) {
                PlayerInfo playerInfo = this.f18369o;
                this.f18369o = playerInfo.d(i11, playerInfo.f18779s);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.Y0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f18977a.D3(i11, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public int h() {
        return this.f18369o.f18768h;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.h0 h0() {
        return this.f18369o.f18759D;
    }

    @Override // androidx.media3.session.C1658x.d
    public void i(final Z0.M m10) {
        if (v3(13)) {
            f3(new d() { // from class: androidx.media3.session.j1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19238a.i5(m10, iMediaSession, i10);
                }
            });
            if (this.f18369o.f18767g.equals(m10)) {
                return;
            }
            this.f18369o = this.f18369o.k(m10);
            this.f18363i.i(12, new C1790q.a() { // from class: androidx.media3.session.u1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).r(m10);
                }
            });
            this.f18363i.f();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean i0() {
        return o3() != -1;
    }

    @Override // androidx.media3.session.C1658x.d
    public void j(final long j10) {
        if (v3(5)) {
            f3(new d() { // from class: androidx.media3.session.F1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18335a.I4(j10, iMediaSession, i10);
                }
            });
            Y5(n0(), j10);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.G j0() {
        return this.f18369o.f18773m;
    }

    public b7 j3() {
        return this.f18366l;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.L k() {
        return this.f18369o.f18761a;
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean k0() {
        return this.f18369o.f18782v;
    }

    public Context k3() {
        return this.f18358d;
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean l() {
        return this.f18369o.f18783w;
    }

    @Override // androidx.media3.session.C1658x.d
    public p021b1.d l0() {
        return this.f18369o.f18776p;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.M m() {
        return this.f18369o.f18767g;
    }

    @Override // androidx.media3.session.C1658x.d
    public int m0() {
        return this.f18369o.f18763c.f19019a.f11967i;
    }

    C1658x m3() {
        return this.f18355a;
    }

    @Override // androidx.media3.session.C1658x.d
    public void n(final float f10) {
        if (v3(24)) {
            f3(new d() { // from class: androidx.media3.session.a1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19035a.v5(f10, iMediaSession, i10);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18774n != f10) {
                this.f18369o = playerInfo.z(f10);
                this.f18363i.i(22, new C1790q.a() { // from class: androidx.media3.session.b1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).M(f10);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public int n0() {
        return l3(this.f18369o);
    }

    @Override // androidx.media3.session.C1658x.d
    public int o() {
        return this.f18369o.f18778r;
    }

    @Override // androidx.media3.session.C1658x.d
    public void o0(final Z0.d0 d0Var) {
        if (v3(29)) {
            f3(new d() { // from class: androidx.media3.session.s1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19792a.s5(d0Var, iMediaSession, i10);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (d0Var != playerInfo.f18760E) {
                this.f18369o = playerInfo.x(d0Var);
                this.f18363i.i(19, new C1790q.a() { // from class: androidx.media3.session.t1
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).D(d0Var);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    public int o3() {
        if (this.f18369o.f18770j.u()) {
            return -1;
        }
        return this.f18369o.f18770j.i(n0(), Z2(this.f18369o.f18768h), this.f18369o.f18769i);
    }

    @Override // androidx.media3.session.C1658x.d
    public void p(final Surface surface) {
        if (v3(27)) {
            Y2();
            this.f18377w = surface;
            g3(new d() { // from class: androidx.media3.session.C0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18255a.u5(surface, iMediaSession, i10);
                }
            });
            int i10 = surface == null ? 0 : -1;
            E5(i10, i10);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void p0(final boolean z10) {
        if (v3(26)) {
            f3(new d() { // from class: androidx.media3.session.X0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18960a.U4(z10, iMediaSession, i10);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18779s != z10) {
                this.f18369o = playerInfo.d(playerInfo.f18778r, z10);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.Z0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f18996a.V4(z10, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean q() {
        return this.f18369o.f18763c.f19020b;
    }

    @Override // androidx.media3.session.C1658x.d
    public void q0(final int i10, final int i11) {
        if (v3(20)) {
            C1774a.a(i10 >= 0 && i11 >= 0);
            f3(new d() { // from class: androidx.media3.session.k1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i12) {
                    this.f19253a.J3(i10, i11, iMediaSession, i12);
                }
            });
            F5(i10, i10 + 1, i11);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long r() {
        return this.f18369o.f18763c.f19026h;
    }

    @Override // androidx.media3.session.C1658x.d
    public void r0(final int i10, final int i11, final int i12) {
        if (v3(20)) {
            C1774a.a(i10 >= 0 && i10 <= i11 && i12 >= 0);
            f3(new d() { // from class: androidx.media3.session.B0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i13) {
                    this.f18236a.K3(i10, i11, i12, iMediaSession, i13);
                }
            });
            F5(i10, i11, i12);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void release() {
        IMediaSession iMediaSession = this.f18349A;
        if (this.f18368n) {
            return;
        }
        this.f18368n = true;
        this.f18366l = null;
        this.f18364j.d();
        this.f18349A = null;
        if (iMediaSession != null) {
            int iC = this.f18356b.c();
            try {
                iMediaSession.asBinder().unlinkToDeath(this.f18361g, 0);
                iMediaSession.I1(this.f18357c, iC);
            } catch (RemoteException unused) {
            }
        }
        this.f18363i.j();
        this.f18356b.b(30000L, new Runnable() { // from class: androidx.media3.session.z1
            @Override // java.lang.Runnable
            public final void run() {
                this.f19905q.B4();
            }
        });
    }

    @Override // androidx.media3.session.C1658x.d
    public long s() {
        return this.f18369o.f18763c.f19025g;
    }

    @Override // androidx.media3.session.C1658x.d
    public void s0(Z0.N.d dVar) {
        this.f18363i.k(dVar);
    }

    public int s3() {
        if (this.f18369o.f18770j.u()) {
            return -1;
        }
        return this.f18369o.f18770j.p(n0(), Z2(this.f18369o.f18768h), this.f18369o.f18769i);
    }

    @Override // androidx.media3.session.C1658x.d
    public void stop() {
        if (v3(3)) {
            f3(new d() { // from class: androidx.media3.session.U0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18908a.x5(iMediaSession, i10);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            Z6 z10 = this.f18369o.f18763c;
            Z0.N.e eVar = z10.f19019a;
            boolean z11 = z10.f19020b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Z6 z12 = this.f18369o.f18763c;
            long j10 = z12.f19022d;
            long j11 = z12.f19019a.f11965g;
            int iC = K6.c(j11, j10);
            Z6 z13 = this.f18369o.f18763c;
            PlayerInfo playerInfoS = playerInfo.s(new Z6(eVar, z11, jElapsedRealtime, j10, j11, iC, 0L, z13.f19026h, z13.f19027i, z13.f19019a.f11965g));
            this.f18369o = playerInfoS;
            if (playerInfoS.f18785y != 1) {
                this.f18369o = playerInfoS.l(1, playerInfoS.f18761a);
                this.f18363i.i(4, new C1790q.a() { // from class: androidx.media3.session.V0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).O(1);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void t(final int i10, final long j10) {
        if (v3(10)) {
            C1774a.a(i10 >= 0);
            f3(new d() { // from class: androidx.media3.session.Q0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f18825a.J4(i10, j10, iMediaSession, i11);
                }
            });
            Y5(i10, j10);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public int t0() {
        return this.f18369o.f18784x;
    }

    IMediaSession t3(int i10) {
        C1774a.a(i10 != 0);
        if (this.f18373s.b(i10)) {
            return this.f18349A;
        }
        p037c1.r.i("MCImplBase", "Controller isn't allowed to call command, commandCode=" + i10);
        return null;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.N.b u() {
        return this.f18376v;
    }

    @Override // androidx.media3.session.C1658x.d
    public void u0(final List<Z0.A> list) {
        if (v3(20)) {
            f3(new d() { // from class: androidx.media3.session.I
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18409a.x3(list, iMediaSession, i10);
                }
            });
            X2(w0().t(), list);
        }
    }

    IMediaSession u3(W6 w10) {
        C1774a.a(w10.f18956a == 0);
        if (this.f18373s.c(w10)) {
            return this.f18349A;
        }
        p037c1.r.i("MCImplBase", "Controller isn't allowed to call custom session command:" + w10.f18957b);
        return null;
    }

    @Override // androidx.media3.session.C1658x.d
    public void v(final boolean z10, final int i10) {
        if (v3(34)) {
            f3(new d() { // from class: androidx.media3.session.z0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i11) {
                    this.f19902a.W4(z10, i10, iMediaSession, i11);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18779s != z10) {
                this.f18369o = playerInfo.d(playerInfo.f18778r, z10);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.A0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f18215a.X4(z10, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long v0() {
        return this.f18369o.f18763c.f19022d;
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean w() {
        return this.f18369o.f18780t;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.Y w0() {
        return this.f18369o.f18770j;
    }

    boolean w3() {
        return this.f18368n;
    }

    @Override // androidx.media3.session.C1658x.d
    public void x() {
        if (v3(20)) {
            f3(new d() { // from class: androidx.media3.session.H0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18399a.z3(iMediaSession, i10);
                }
            });
            T5(0, Integer.MAX_VALUE);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean x0() {
        return this.f18369o.f18779s;
    }

    @Override // androidx.media3.session.C1658x.d
    public void y(final boolean z10) {
        if (v3(14)) {
            f3(new d() { // from class: androidx.media3.session.D0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18297a.q5(z10, iMediaSession, i10);
                }
            });
            PlayerInfo playerInfo = this.f18369o;
            if (playerInfo.f18769i != z10) {
                this.f18369o = playerInfo.t(z10);
                this.f18363i.i(9, new C1790q.a() { // from class: androidx.media3.session.E0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).T(z10);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void y0() {
        if (v3(26)) {
            f3(new d() { // from class: androidx.media3.session.M0
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18518a.E3(iMediaSession, i10);
                }
            });
            final int i10 = this.f18369o.f18778r + 1;
            int i11 = M().f12260c;
            if (i11 == 0 || i10 <= i11) {
                PlayerInfo playerInfo = this.f18369o;
                this.f18369o = playerInfo.d(i10, playerInfo.f18779s);
                this.f18363i.i(30, new C1790q.a() { // from class: androidx.media3.session.O0
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f18586a.F3(i10, (Z0.N.d) obj);
                    }
                });
                this.f18363i.f();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void z(final C1259c c1259c, final boolean z10) {
        if (v3(35)) {
            f3(new d() { // from class: androidx.media3.session.v1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f19829a.S4(c1259c, z10, iMediaSession, i10);
                }
            });
            if (this.f18369o.f18775o.equals(c1259c)) {
                return;
            }
            this.f18369o = this.f18369o.a(c1259c);
            this.f18363i.i(20, new C1790q.a() { // from class: androidx.media3.session.w1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).J(c1259c);
                }
            });
            this.f18363i.f();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean z0() {
        return this.f18369o.f18769i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaControllerImplBase.java */
    class f implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(IMediaSession iMediaSession, int i10) {
            G1 g10 = G1.this;
            iMediaSession.v1(g10.f18357c, i10, g10.f18377w);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(IMediaSession iMediaSession, int i10) {
            iMediaSession.v1(G1.this.f18357c, i10, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(IMediaSession iMediaSession, int i10) {
            G1 g10 = G1.this;
            iMediaSession.v1(g10.f18357c, i10, g10.f18377w);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(IMediaSession iMediaSession, int i10) {
            iMediaSession.v1(G1.this.f18357c, i10, null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            if (G1.this.f18379y == null || G1.this.f18379y.getSurfaceTexture() != surfaceTexture) {
                return;
            }
            G1.this.f18377w = new Surface(surfaceTexture);
            G1.this.g3(new d() { // from class: androidx.media3.session.K1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i12) {
                    this.f18451a.e(iMediaSession, i12);
                }
            });
            G1.this.E5(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (G1.this.f18379y != null && G1.this.f18379y.getSurfaceTexture() == surfaceTexture) {
                G1.this.f18377w = null;
                G1.this.g3(new d() { // from class: androidx.media3.session.L1
                    @Override // androidx.media3.session.G1.d
                    public final void a(IMediaSession iMediaSession, int i10) {
                        this.f18468a.f(iMediaSession, i10);
                    }
                });
                G1.this.E5(0, 0);
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            if (G1.this.f18379y == null || G1.this.f18379y.getSurfaceTexture() != surfaceTexture) {
                return;
            }
            G1.this.E5(i10, i11);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            if (G1.this.f18378x != surfaceHolder) {
                return;
            }
            G1.this.E5(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (G1.this.f18378x != surfaceHolder) {
                return;
            }
            G1.this.f18377w = surfaceHolder.getSurface();
            G1.this.g3(new d() { // from class: androidx.media3.session.I1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18413a.g(iMediaSession, i10);
                }
            });
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            G1.this.E5(surfaceFrame.width(), surfaceFrame.height());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (G1.this.f18378x != surfaceHolder) {
                return;
            }
            G1.this.f18377w = null;
            G1.this.g3(new d() { // from class: androidx.media3.session.J1
                @Override // androidx.media3.session.G1.d
                public final void a(IMediaSession iMediaSession, int i10) {
                    this.f18423a.h(iMediaSession, i10);
                }
            });
            G1.this.E5(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
