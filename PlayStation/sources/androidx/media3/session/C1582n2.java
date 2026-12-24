package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.session.MediaController;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p037c1.C1774a;
import p037c1.C1790q;
import p037c1.InterfaceC1776c;
import p037c1.InterfaceC1778e;
import p037c1.InterfaceC1782i;

/* JADX INFO: renamed from: androidx.media3.session.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaControllerImplLegacy.java */
/* JADX INFO: loaded from: classes.dex */
class C1582n2 implements C1658x.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f19685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1658x f19686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b7 f19687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1790q<Z0.N.d> f19688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f19689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC1776c f19690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediaControllerCompat f19691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.media3.session.legacy.c f19692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f19695k = new e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e f19696l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f19697m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f19698n = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f19699o = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.session.n2$a */
    /* JADX INFO: compiled from: MediaControllerImplLegacy.java */
    class a extends ResultReceiver {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.x f19700q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Handler handler, com.google.common.util.concurrent.x xVar) {
            super(handler);
            this.f19700q = xVar;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i10, Bundle bundle) {
            com.google.common.util.concurrent.x xVar = this.f19700q;
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            xVar.E(new a7(i10, bundle));
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.n2$b */
    /* JADX INFO: compiled from: MediaControllerImplLegacy.java */
    private class b extends androidx.media3.session.legacy.c.C0243c {
        private b() {
        }

        @Override // androidx.media3.session.legacy.c.C0243c
        public void a() {
            androidx.media3.session.legacy.c cVarM1 = C1582n2.this.M1();
            if (cVarM1 != null) {
                C1582n2.this.E1(cVarM1.c());
            }
        }

        @Override // androidx.media3.session.legacy.c.C0243c
        public void b() {
            C1582n2.this.N1().release();
        }

        @Override // androidx.media3.session.legacy.c.C0243c
        public void c() {
            C1582n2.this.N1().release();
        }

        /* synthetic */ b(C1582n2 c1582n2, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.session.n2$c */
    /* JADX INFO: compiled from: MediaControllerImplLegacy.java */
    final class c extends MediaControllerCompat.Callback {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f19703d;

        public c(Looper looper) {
            this.f19703d = new Handler(looper, new Handler.Callback() { // from class: androidx.media3.session.p2
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f19745q.s(message);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean s(Message message) {
            if (message.what == 1) {
                C1582n2 c1582n2 = C1582n2.this;
                c1582n2.R1(false, c1582n2.f19696l);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(boolean z10, C1658x.c cVar) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z10);
            C1582n2.T1(cVar.W(C1582n2.this.N1(), new W6("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY), bundle));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(Bundle bundle, C1658x.c cVar) {
            cVar.i0(C1582n2.this.N1(), bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(String str, Bundle bundle, C1658x.c cVar) {
            C1658x c1658xN1 = C1582n2.this.N1();
            Bundle bundle2 = Bundle.EMPTY;
            W6 w10 = new W6(str, bundle2);
            if (bundle == null) {
                bundle = bundle2;
            }
            C1582n2.T1(cVar.W(c1658xN1, w10, bundle));
        }

        private void x() {
            if (this.f19703d.hasMessages(1)) {
                return;
            }
            this.f19703d.sendEmptyMessageDelayed(1, 500L);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void a(MediaControllerCompat.c cVar) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.c(cVar);
            x();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void b(final boolean z10) {
            C1582n2.this.N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.o2
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19735a.t(z10, (C1658x.c) obj);
                }
            });
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void c(final Bundle bundle) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19697m = new d(c1582n2.f19697m.f19705a, C1582n2.this.f19697m.f19706b, C1582n2.this.f19697m.f19707c, C1582n2.this.f19697m.f19708d, bundle, null);
            C1582n2.this.N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.q2
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19768a.u(bundle, (C1658x.c) obj);
                }
            });
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void d(androidx.media3.session.legacy.j jVar) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.b(jVar);
            x();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void e(androidx.media3.session.legacy.r rVar) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.d(C1582n2.G1(rVar));
            x();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void f(List<MediaSessionCompat.h> list) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.e(C1582n2.F1(list));
            x();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void g(CharSequence charSequence) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.f(charSequence);
            x();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void h(int i10) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.g(i10);
            x();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void i() {
            C1582n2.this.N1().release();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void j(final String str, final Bundle bundle) {
            if (str == null) {
                return;
            }
            C1582n2.this.N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.r2
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19779a.v(str, bundle, (C1658x.c) obj);
                }
            });
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void k() {
            if (!C1582n2.this.f19694j) {
                C1582n2.this.w2();
                return;
            }
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.a(C1582n2.G1(C1582n2.this.f19691g.j()), C1582n2.this.f19691g.n(), C1582n2.this.f19691g.o());
            b(C1582n2.this.f19691g.q());
            this.f19703d.removeMessages(1);
            C1582n2 c1582n3 = C1582n2.this;
            c1582n3.R1(false, c1582n3.f19696l);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void l(int i10) {
            C1582n2 c1582n2 = C1582n2.this;
            c1582n2.f19696l = c1582n2.f19696l.h(i10);
            x();
        }

        public void w() {
            this.f19703d.removeCallbacksAndMessages(null);
        }
    }

    public C1582n2(Context context, C1658x c1658x, b7 b7Var, Looper looper, InterfaceC1776c interfaceC1776c) {
        this.f19688d = new C1790q<>(looper, InterfaceC1778e.f22468a, new C1790q.b() { // from class: androidx.media3.session.g2
            @Override // p037c1.C1790q.b
            public final void a(Object obj, Z0.r rVar) {
                this.f19188a.a2((Z0.N.d) obj, rVar);
            }
        });
        this.f19685a = context;
        this.f19686b = c1658x;
        this.f19689e = new c(looper);
        this.f19687c = b7Var;
        this.f19690f = interfaceC1776c;
    }

    private static int A1(int i10, int i11, int i12) {
        return i10 < i11 ? i10 : i10 + i12;
    }

    private void A2(boolean z10, e eVar, final d dVar, final Integer num, final Integer num2) {
        e eVar2 = this.f19695k;
        final d dVar2 = this.f19697m;
        if (eVar2 != eVar) {
            this.f19695k = new e(eVar);
        }
        this.f19696l = this.f19695k;
        this.f19697m = dVar;
        if (z10) {
            N1().k1();
            if (dVar2.f19708d.equals(dVar.f19708d)) {
                return;
            }
            N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.j2
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19240a.r2(dVar, (C1658x.c) obj);
                }
            });
            return;
        }
        if (!dVar2.f19705a.f18770j.equals(dVar.f19705a.f18770j)) {
            this.f19688d.i(0, new C1790q.a() { // from class: androidx.media3.session.U1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.s2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (!p037c1.S.f(eVar2.f19715e, eVar.f19715e)) {
            this.f19688d.i(15, new C1790q.a() { // from class: androidx.media3.session.W1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.t2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (num != null) {
            this.f19688d.i(11, new C1790q.a() { // from class: androidx.media3.session.Y1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.u2(dVar2, dVar, num, (Z0.N.d) obj);
                }
            });
        }
        if (num2 != null) {
            this.f19688d.i(1, new C1790q.a() { // from class: androidx.media3.session.Z1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.v2(dVar, num2, (Z0.N.d) obj);
                }
            });
        }
        if (!K6.a(eVar2.f19712b, eVar.f19712b)) {
            final Z0.L lI = C1579n.I(eVar.f19712b);
            this.f19688d.i(10, new C1790q.a() { // from class: androidx.media3.session.a2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).u0(lI);
                }
            });
            if (lI != null) {
                this.f19688d.i(10, new C1790q.a() { // from class: androidx.media3.session.b2
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        ((Z0.N.d) obj).L(lI);
                    }
                });
            }
        }
        if (eVar2.f19713c != eVar.f19713c) {
            this.f19688d.i(14, new C1790q.a() { // from class: androidx.media3.session.c2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    this.f19103a.d2((Z0.N.d) obj);
                }
            });
        }
        if (dVar2.f19705a.f18785y != dVar.f19705a.f18785y) {
            this.f19688d.i(4, new C1790q.a() { // from class: androidx.media3.session.d2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.e2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (dVar2.f19705a.f18780t != dVar.f19705a.f18780t) {
            this.f19688d.i(5, new C1790q.a() { // from class: androidx.media3.session.e2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.f2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (dVar2.f19705a.f18782v != dVar.f19705a.f18782v) {
            this.f19688d.i(7, new C1790q.a() { // from class: androidx.media3.session.k2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.g2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (!dVar2.f19705a.f18767g.equals(dVar.f19705a.f18767g)) {
            this.f19688d.i(12, new C1790q.a() { // from class: androidx.media3.session.l2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.h2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (dVar2.f19705a.f18768h != dVar.f19705a.f18768h) {
            this.f19688d.i(8, new C1790q.a() { // from class: androidx.media3.session.m2
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.i2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (dVar2.f19705a.f18769i != dVar.f19705a.f18769i) {
            this.f19688d.i(9, new C1790q.a() { // from class: androidx.media3.session.N1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.j2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (!dVar2.f19705a.f18775o.equals(dVar.f19705a.f18775o)) {
            this.f19688d.i(20, new C1790q.a() { // from class: androidx.media3.session.O1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.k2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (!dVar2.f19705a.f18777q.equals(dVar.f19705a.f18777q)) {
            this.f19688d.i(29, new C1790q.a() { // from class: androidx.media3.session.P1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.l2(dVar, (Z0.N.d) obj);
                }
            });
        }
        PlayerInfo playerInfo = dVar2.f19705a;
        int i10 = playerInfo.f18778r;
        PlayerInfo playerInfo2 = dVar.f19705a;
        if (i10 != playerInfo2.f18778r || playerInfo.f18779s != playerInfo2.f18779s) {
            this.f19688d.i(30, new C1790q.a() { // from class: androidx.media3.session.Q1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.m2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (!dVar2.f19707c.equals(dVar.f19707c)) {
            this.f19688d.i(13, new C1790q.a() { // from class: androidx.media3.session.R1
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    C1582n2.n2(dVar, (Z0.N.d) obj);
                }
            });
        }
        if (!dVar2.f19706b.equals(dVar.f19706b)) {
            N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.S1
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f18857a.o2(dVar, (C1658x.c) obj);
                }
            });
        }
        if (!dVar2.f19708d.equals(dVar.f19708d)) {
            N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.T1
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f18873a.p2(dVar, (C1658x.c) obj);
                }
            });
        }
        if (dVar.f19710f != null) {
            N1().l1(new InterfaceC1782i() { // from class: androidx.media3.session.V1
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f18924a.q2(dVar, (C1658x.c) obj);
                }
            });
        }
        this.f19688d.f();
    }

    private static int B1(int i10, int i11, int i12) {
        int i13 = i12 - i11;
        if (i10 < i11) {
            return i10;
        }
        if (i10 < i12) {
            return -1;
        }
        return i10 - i13;
    }

    private void B2(d dVar, Integer num, Integer num2) {
        A2(false, this.f19695k, dVar, num, num2);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0015  */
    private static Pair<Integer, Integer> C1(e eVar, d dVar, e eVar2, d dVar2, long j10) {
        Integer num;
        boolean zU = dVar.f19705a.f18770j.u();
        boolean zU2 = dVar2.f19705a.f18770j.u();
        Integer num2 = null;
        if (zU && zU2) {
            num = null;
        } else if (!zU || zU2) {
            Z0.A a10 = (Z0.A) C1774a.j(dVar.f19705a.C());
            if (!((O6) dVar2.f19705a.f18770j).x(a10)) {
                num2 = 4;
                num = 3;
            } else if (a10.equals(dVar2.f19705a.C())) {
                long jH = C1579n.h(eVar.f19712b, eVar.f19713c, j10);
                long jH2 = C1579n.h(eVar2.f19712b, eVar2.f19713c, j10);
                if (jH2 == 0 && dVar2.f19705a.f18768h == 1) {
                    num2 = 0;
                    num = 0;
                } else if (Math.abs(jH - jH2) > 100) {
                    num2 = 5;
                    num = null;
                } else {
                    num = null;
                }
            } else {
                num2 = 0;
                num = 1;
            }
        } else {
            num2 = 0;
            num = 3;
        }
        return Pair.create(num2, num);
    }

    private void D1() {
        N1().n1(new Runnable() { // from class: androidx.media3.session.i2
            @Override // java.lang.Runnable
            public final void run() {
                this.f19227q.X1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E1(final MediaSessionCompat.j jVar) {
        N1().n1(new Runnable() { // from class: androidx.media3.session.X1
            @Override // java.lang.Runnable
            public final void run() {
                this.f18962q.Y1(jVar);
            }
        });
        N1().f19864e.post(new Runnable() { // from class: androidx.media3.session.f2
            @Override // java.lang.Runnable
            public final void run() {
                this.f19164q.Z1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<MediaSessionCompat.h> F1(List<MediaSessionCompat.h> list) {
        return list == null ? Collections.emptyList() : K6.h(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static androidx.media3.session.legacy.r G1(androidx.media3.session.legacy.r rVar) {
        if (rVar == null) {
            return null;
        }
        if (rVar.x() > 0.0f) {
            return rVar;
        }
        p037c1.r.i("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        return new androidx.media3.session.legacy.r.d(rVar).h(rVar.A(), rVar.z(), 1.0f, rVar.w()).b();
    }

    private static d H1(O6 o10, Z0.G g10, int i10, Z0.G g11, int i11, boolean z10, X6 x10, Z0.N.b bVar, AbstractC1093y<C1483b> abstractC1093y, Bundle bundle, Z0.L l10, Y6 y10, long j10, long j11, long j12, int i12, long j13, boolean z11, Z0.M m10, C1259c c1259c, boolean z12, int i13, boolean z13, C1270n c1270n, int i14, boolean z14, long j14, long j15, long j16) {
        Z6 z15 = new Z6(I1(i10, o10.G(i10), j11, z11), z11, SystemClock.elapsedRealtime(), j10, j12, i12, j13, -9223372036854775807L, j10, j12);
        Z0.N.e eVar = Z6.f19007k;
        return new d(new PlayerInfo(l10, 0, z15, eVar, eVar, 0, m10, i11, z10, Z0.l0.f12243e, o10, 0, g11, 1.0f, c1259c, p021b1.d.f21780c, c1270n, i14, z14, z12, 1, 0, i13, z13, false, g10, j14, j15, j16, Z0.h0.f12204b, Z0.d0.f12102C), x10, bVar, abstractC1093y, bundle, y10);
    }

    private static Z0.N.e I1(int i10, Z0.A a10, long j10, boolean z10) {
        return new Z0.N.e(null, i10, a10, null, i10, j10, j10, z10 ? 0 : -1, z10 ? 0 : -1);
    }

    private static Z6 J1(Z0.N.e eVar, boolean z10, long j10, long j11, int i10, long j12) {
        return new Z6(eVar, z10, SystemClock.elapsedRealtime(), j10, j11, i10, j12, -9223372036854775807L, j10, j11);
    }

    private static int K1(List<MediaSessionCompat.h> list, long j10) {
        if (list != null && j10 != -1) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10).g() == j10) {
                    return i10;
                }
            }
        }
        return -1;
    }

    private static long L1(androidx.media3.session.legacy.r rVar) {
        if (rVar == null) {
            return -1L;
        }
        return rVar.c();
    }

    private static Bundle O1(Bundle bundle) {
        return bundle == null ? Bundle.EMPTY : bundle;
    }

    private static String P1(MediaControllerCompat mediaControllerCompat) {
        MediaController.PlaybackInfo playbackInfo;
        if (p037c1.S.f22447a >= 30 && (playbackInfo = ((MediaController) mediaControllerCompat.f()).getPlaybackInfo()) != null) {
            return playbackInfo.getVolumeControlId();
        }
        return null;
    }

    private void Q1(List<com.google.common.util.concurrent.q<Bitmap>> list, List<Z0.A> list2, int i10) {
        Bitmap bitmap;
        for (int i11 = 0; i11 < list.size(); i11++) {
            com.google.common.util.concurrent.q<Bitmap> qVar = list.get(i11);
            if (qVar != null) {
                try {
                    bitmap = (Bitmap) com.google.common.util.concurrent.k.b(qVar);
                } catch (CancellationException | ExecutionException e10) {
                    p037c1.r.c("MCImplLegacy", "Failed to get bitmap", e10);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            this.f19691g.a(C1579n.u(list2.get(i11), bitmap), i10 + i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1(boolean z10, e eVar) {
        if (this.f19693i || !this.f19694j) {
            return;
        }
        d dVarZ1 = z1(z10, this.f19695k, this.f19697m, eVar, this.f19691g.h(), this.f19691g.e(), this.f19691g.r(), this.f19691g.m(), N1().h1(), P1(this.f19691g), this.f19685a);
        Pair<Integer, Integer> pairC1 = C1(this.f19695k, this.f19697m, eVar, dVarZ1, N1().h1());
        A2(z10, eVar, dVarZ1, (Integer) pairC1.first, (Integer) pairC1.second);
    }

    private boolean S1() {
        return !this.f19697m.f19705a.f18770j.u();
    }

    private void U1() {
        Z0.Y.d dVar = new Z0.Y.d();
        C1774a.h(V1() && S1());
        PlayerInfo playerInfo = this.f19697m.f19705a;
        O6 o10 = (O6) playerInfo.f18770j;
        int i10 = playerInfo.f18763c.f19019a.f11961c;
        Z0.A a10 = o10.r(i10, dVar).f12029c;
        if (o10.H(i10) == -1) {
            Z0.A.i iVar = a10.f11679h;
            if (iVar.f11785a != null) {
                if (this.f19697m.f19705a.f18780t) {
                    MediaControllerCompat.d dVarP = this.f19691g.p();
                    Z0.A.i iVar2 = a10.f11679h;
                    dVarP.f(iVar2.f11785a, O1(iVar2.f11787c));
                } else {
                    MediaControllerCompat.d dVarP2 = this.f19691g.p();
                    Z0.A.i iVar3 = a10.f11679h;
                    dVarP2.j(iVar3.f11785a, O1(iVar3.f11787c));
                }
            } else if (iVar.f11786b != null) {
                if (this.f19697m.f19705a.f18780t) {
                    MediaControllerCompat.d dVarP3 = this.f19691g.p();
                    Z0.A.i iVar4 = a10.f11679h;
                    dVarP3.e(iVar4.f11786b, O1(iVar4.f11787c));
                } else {
                    MediaControllerCompat.d dVarP4 = this.f19691g.p();
                    Z0.A.i iVar5 = a10.f11679h;
                    dVarP4.i(iVar5.f11786b, O1(iVar5.f11787c));
                }
            } else if (this.f19697m.f19705a.f18780t) {
                this.f19691g.p().d(a10.f11672a, O1(a10.f11679h.f11787c));
            } else {
                this.f19691g.p().h(a10.f11672a, O1(a10.f11679h.f11787c));
            }
        } else if (this.f19697m.f19705a.f18780t) {
            this.f19691g.p().c();
        } else {
            this.f19691g.p().g();
        }
        if (this.f19697m.f19705a.f18763c.f19019a.f11965g != 0) {
            this.f19691g.p().l(this.f19697m.f19705a.f18763c.f19019a.f11965g);
        }
        if (u().c(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < o10.t(); i11++) {
                if (i11 != i10 && o10.H(i11) == -1) {
                    arrayList.add(o10.r(i11, dVar).f12029c);
                }
            }
            y1(arrayList, 0);
        }
    }

    private boolean V1() {
        return this.f19697m.f19705a.f18785y != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(AtomicInteger atomicInteger, List list, List list2, int i10) {
        if (atomicInteger.incrementAndGet() == list.size()) {
            Q1(list2, list, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1() {
        androidx.media3.session.legacy.c cVar = new androidx.media3.session.legacy.c(this.f19685a, this.f19687c.b(), new b(this, null), null);
        this.f19692h = cVar;
        cVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y1(MediaSessionCompat.j jVar) {
        MediaControllerCompat mediaControllerCompat = new MediaControllerCompat(this.f19685a, jVar);
        this.f19691g = mediaControllerCompat;
        mediaControllerCompat.s(this.f19689e, N1().f19864e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1() {
        if (this.f19691g.r()) {
            return;
        }
        w2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a2(Z0.N.d dVar, Z0.r rVar) {
        dVar.e0(N1(), new Z0.N.c(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(Z0.N.d dVar) {
        dVar.q0(this.f19697m.f19705a.f18786z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e2(d dVar, Z0.N.d dVar2) {
        dVar2.O(dVar.f19705a.f18785y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f2(d dVar, Z0.N.d dVar2) {
        dVar2.n0(dVar.f19705a.f18780t, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g2(d dVar, Z0.N.d dVar2) {
        dVar2.w0(dVar.f19705a.f18782v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h2(d dVar, Z0.N.d dVar2) {
        dVar2.r(dVar.f19705a.f18767g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i2(d dVar, Z0.N.d dVar2) {
        dVar2.p(dVar.f19705a.f18768h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j2(d dVar, Z0.N.d dVar2) {
        dVar2.T(dVar.f19705a.f18769i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k2(d dVar, Z0.N.d dVar2) {
        dVar2.J(dVar.f19705a.f18775o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l2(d dVar, Z0.N.d dVar2) {
        dVar2.U(dVar.f19705a.f18777q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m2(d dVar, Z0.N.d dVar2) {
        PlayerInfo playerInfo = dVar.f19705a;
        dVar2.V(playerInfo.f18778r, playerInfo.f18779s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n2(d dVar, Z0.N.d dVar2) {
        dVar2.l0(dVar.f19707c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2(d dVar, C1658x.c cVar) {
        cVar.I(N1(), dVar.f19706b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p2(d dVar, C1658x.c cVar) {
        T1(cVar.f0(N1(), dVar.f19708d));
        cVar.d0(N1(), dVar.f19708d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(d dVar, C1658x.c cVar) {
        cVar.s(N1(), dVar.f19710f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(d dVar, C1658x.c cVar) {
        T1(cVar.f0(N1(), dVar.f19708d));
        cVar.d0(N1(), dVar.f19708d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s2(d dVar, Z0.N.d dVar2) {
        PlayerInfo playerInfo = dVar.f19705a;
        dVar2.j0(playerInfo.f18770j, playerInfo.f18771k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t2(d dVar, Z0.N.d dVar2) {
        dVar2.N(dVar.f19705a.f18773m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u2(d dVar, d dVar2, Integer num, Z0.N.d dVar3) {
        dVar3.G(dVar.f19705a.f18763c.f19019a, dVar2.f19705a.f18763c.f19019a, num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v2(d dVar, Integer num, Z0.N.d dVar2) {
        dVar2.P(dVar.f19705a.C(), num.intValue());
    }

    private void x2(int i10, long j10) {
        Integer num;
        Integer num2;
        int i11;
        long j11;
        long j12;
        long j13;
        int i12 = i10;
        long j14 = j10;
        C1774a.a(i12 >= 0);
        int iN0 = n0();
        Z0.Y y10 = this.f19697m.f19705a.f18770j;
        if ((y10.u() || i12 < y10.t()) && !q()) {
            if (i12 != iN0) {
                long jH = ((O6) this.f19697m.f19705a.f18770j).H(i12);
                if (jH != -1) {
                    this.f19691g.p().s(jH);
                    num = 2;
                } else {
                    p037c1.r.i("MCImplLegacy", "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=" + i12);
                    i12 = iN0;
                    num = null;
                }
            } else {
                i12 = iN0;
                num = null;
            }
            long jI0 = I0();
            if (j14 == -9223372036854775807L) {
                j14 = jI0;
                num2 = null;
            } else {
                this.f19691g.p().l(j14);
                num2 = 1;
            }
            if (num == null) {
                long jE0 = e0();
                long jV0 = v0();
                long jMax = j14 < jI0 ? j14 : Math.max(j14, jE0);
                j11 = jMax;
                i11 = jV0 == -9223372036854775807L ? 0 : (int) ((100 * jMax) / jV0);
                j12 = jMax - j14;
                j13 = jV0;
            } else {
                i11 = 0;
                j11 = 0;
                j12 = 0;
                j13 = -9223372036854775807L;
            }
            PlayerInfo playerInfoS = this.f19697m.f19705a.s(J1(I1(i12, !y10.u() ? y10.r(i12, new Z0.Y.d()).f12029c : null, j14, false), false, j13, j11, i11, j12));
            if (playerInfoS.f18785y != 1) {
                playerInfoS = playerInfoS.l(2, null);
            }
            d dVar = this.f19697m;
            B2(new d(playerInfoS, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), num2, num);
        }
    }

    private void y1(final List<Z0.A> list, final int i10) {
        final ArrayList arrayList = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Runnable runnable = new Runnable() { // from class: androidx.media3.session.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f19212q.W1(atomicInteger, list, arrayList, i10);
            }
        };
        for (int i11 = 0; i11 < list.size(); i11++) {
            byte[] bArr = list.get(i11).f11676e.f11868k;
            if (bArr == null) {
                arrayList.add(null);
                runnable.run();
            } else {
                com.google.common.util.concurrent.q<Bitmap> qVarB = this.f19690f.b(bArr);
                arrayList.add(qVarB);
                Handler handler = N1().f19864e;
                Objects.requireNonNull(handler);
                qVarB.d(runnable, new M0.a(handler));
            }
        }
    }

    private static d z1(boolean z10, e eVar, d dVar, e eVar2, String str, long j10, boolean z11, int i10, long j11, String str2, Context context) {
        int iK1;
        Z0.G gB;
        Z0.G g10;
        X6 x6W;
        AbstractC1093y<C1483b> abstractC1093yI;
        int iL;
        List<MediaSessionCompat.h> list = eVar.f19714d;
        List<MediaSessionCompat.h> list2 = eVar2.f19714d;
        boolean z12 = list != list2;
        O6 o6F = z12 ? O6.F(list2) : ((O6) dVar.f19705a.f18770j).y();
        boolean z13 = eVar.f19713c != eVar2.f19713c || z10;
        long jL1 = L1(eVar.f19712b);
        long jL2 = L1(eVar2.f19712b);
        boolean z14 = jL1 != jL2 || z10;
        long jL = C1579n.l(eVar2.f19713c);
        if (z13 || z14 || z12) {
            iK1 = K1(eVar2.f19714d, jL2);
            androidx.media3.session.legacy.j jVar = eVar2.f19713c;
            boolean z15 = jVar != null;
            if (z15 && z13) {
                gB = C1579n.D(jVar, i10);
            } else if (z15 || !z14) {
                gB = dVar.f19705a.f18786z;
            } else {
                gB = iK1 == -1 ? Z0.G.f11814J : C1579n.B(eVar2.f19714d.get(iK1).c(), i10);
            }
            if (iK1 == -1 && z13) {
                if (z15) {
                    p037c1.r.i("MCImplLegacy", "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                    o6F = o6F.A(C1579n.x(eVar2.f19713c, i10), jL);
                    iK1 = o6F.t() - 1;
                } else {
                    o6F = o6F.z();
                    iK1 = 0;
                }
            } else if (iK1 != -1) {
                o6F = o6F.z();
                if (z15) {
                    o6F = o6F.C(iK1, C1579n.z(((Z0.A) C1774a.f(o6F.G(iK1))).f11672a, eVar2.f19713c, i10), jL);
                }
            } else {
                iK1 = 0;
            }
            g10 = gB;
        } else {
            PlayerInfo playerInfo = dVar.f19705a;
            iK1 = playerInfo.f18763c.f19019a.f11961c;
            g10 = playerInfo.f18786z;
        }
        int i11 = iK1;
        O6 o10 = o6F;
        CharSequence charSequence = eVar.f19715e;
        CharSequence charSequence2 = eVar2.f19715e;
        Z0.G gE = charSequence == charSequence2 ? dVar.f19705a.f18773m : C1579n.E(charSequence2);
        int iU = C1579n.U(eVar2.f19716f);
        boolean zA0 = C1579n.a0(eVar2.f19717g);
        androidx.media3.session.legacy.r rVar = eVar.f19712b;
        androidx.media3.session.legacy.r rVar2 = eVar2.f19712b;
        if (rVar != rVar2) {
            x6W = C1579n.W(rVar2, z11);
            abstractC1093yI = C1579n.i(eVar2.f19712b);
        } else {
            x6W = dVar.f19706b;
            abstractC1093yI = dVar.f19708d;
        }
        X6 x10 = x6W;
        AbstractC1093y<C1483b> abstractC1093y = abstractC1093yI;
        MediaControllerCompat.c cVar = eVar2.f19711a;
        Z0.N.b bVarP = C1579n.P(eVar2.f19712b, cVar != null ? cVar.e() : 0, j10, z11);
        Z0.L lI = C1579n.I(eVar2.f19712b);
        Y6 y6Y = C1579n.Y(eVar2.f19712b, context);
        long jH = C1579n.h(eVar2.f19712b, eVar2.f19713c, j11);
        long jF = C1579n.f(eVar2.f19712b, eVar2.f19713c, j11);
        int iE = C1579n.e(eVar2.f19712b, eVar2.f19713c, j11);
        long jB0 = C1579n.b0(eVar2.f19712b, eVar2.f19713c, j11);
        boolean zQ = C1579n.q(eVar2.f19713c);
        Z0.M mK = C1579n.K(eVar2.f19712b);
        C1259c c1259cB = C1579n.b(eVar2.f19711a);
        boolean zH = C1579n.H(eVar2.f19712b);
        try {
            iL = C1579n.L(eVar2.f19712b, eVar2.f19713c, j11);
        } catch (C1579n.b unused) {
            p037c1.r.d("MCImplLegacy", String.format("Received invalid playback state %s from package %s. Keeping the previous state.", Integer.valueOf(eVar2.f19712b.A()), str));
            iL = dVar.f19705a.f18785y;
        }
        int i12 = iL;
        boolean zP = C1579n.p(eVar2.f19712b);
        C1270n c1270nJ = C1579n.j(eVar2.f19711a, str2);
        int iK = C1579n.k(eVar2.f19711a);
        boolean zO = C1579n.o(eVar2.f19711a);
        PlayerInfo playerInfo2 = dVar.f19705a;
        return H1(o10, g10, i11, gE, iU, zA0, x10, bVarP, abstractC1093y, eVar2.f19718h, lI, y6Y, jL, jH, jF, iE, jB0, zQ, mK, c1259cB, zH, i12, zP, c1270nJ, iK, zO, playerInfo2.f18756A, playerInfo2.f18757B, playerInfo2.f18758C);
    }

    @Override // androidx.media3.session.C1658x.d
    public int A() {
        return this.f19697m.f19705a.f18763c.f19024f;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.d0 A0() {
        return Z0.d0.f12102C;
    }

    @Override // androidx.media3.session.C1658x.d
    public long B() {
        return this.f19697m.f19705a.f18758C;
    }

    @Override // androidx.media3.session.C1658x.d
    public long B0() {
        return e0();
    }

    @Override // androidx.media3.session.C1658x.d
    public long C() {
        return v0();
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void C0(int i10) {
        O(i10, 1);
    }

    @Override // androidx.media3.session.C1658x.d
    public int D() {
        return n0();
    }

    @Override // androidx.media3.session.C1658x.d
    public void D0() {
        this.f19691g.p().q();
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.l0 E() {
        p037c1.r.i("MCImplLegacy", "Session doesn't support getting VideoSize");
        return Z0.l0.f12243e;
    }

    @Override // androidx.media3.session.C1658x.d
    public void E0() {
        this.f19691g.p().a();
    }

    @Override // androidx.media3.session.C1658x.d
    public void F(Z0.N.d dVar) {
        this.f19688d.c(dVar);
    }

    @Override // androidx.media3.session.C1658x.d
    public void F0() {
        this.f19691g.p().k();
    }

    @Override // androidx.media3.session.C1658x.d
    public void G(Z0.G g10) {
        p037c1.r.i("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.G G0() {
        Z0.A aC = this.f19697m.f19705a.C();
        return aC == null ? Z0.G.f11814J : aC.f11676e;
    }

    @Override // androidx.media3.session.C1658x.d
    public void H() {
        this.f19691g.p().r();
    }

    @Override // androidx.media3.session.C1658x.d
    public void H0(int i10, Z0.A a10) {
        S(i10, i10 + 1, AbstractC1093y.A(a10));
    }

    @Override // androidx.media3.session.C1658x.d
    public float I() {
        return 1.0f;
    }

    @Override // androidx.media3.session.C1658x.d
    public long I0() {
        long jE = K6.e(this.f19697m.f19705a, this.f19698n, this.f19699o, N1().h1());
        this.f19698n = jE;
        return jE;
    }

    @Override // androidx.media3.session.C1658x.d
    public void J() {
        x2(n0(), 0L);
    }

    @Override // androidx.media3.session.C1658x.d
    public long J0() {
        return this.f19697m.f19705a.f18756A;
    }

    @Override // androidx.media3.session.C1658x.d
    public C1259c K() {
        return this.f19697m.f19705a.f18775o;
    }

    @Override // androidx.media3.session.C1658x.d
    public X6 K0() {
        return this.f19697m.f19706b;
    }

    @Override // androidx.media3.session.C1658x.d
    public void L(List<Z0.A> list, boolean z10) {
        z2(list);
    }

    @Override // androidx.media3.session.C1658x.d
    public com.google.common.util.concurrent.q<a7> L0(W6 w10, Bundle bundle) {
        if (this.f19697m.f19706b.c(w10)) {
            this.f19691g.p().m(w10.f18957b, bundle);
            return com.google.common.util.concurrent.k.d(new a7(0));
        }
        com.google.common.util.concurrent.x xVarI = com.google.common.util.concurrent.x.I();
        this.f19691g.u(w10.f18957b, bundle, new a(N1().f19864e, xVarI));
        return xVarI;
    }

    @Override // androidx.media3.session.C1658x.d
    public C1270n M() {
        return this.f19697m.f19705a.f18777q;
    }

    @Override // androidx.media3.session.C1658x.d
    public AbstractC1093y<C1483b> M0() {
        return this.f19697m.f19708d;
    }

    public androidx.media3.session.legacy.c M1() {
        return this.f19692h;
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void N() {
        g0(1);
    }

    C1658x N1() {
        return this.f19686b;
    }

    @Override // androidx.media3.session.C1658x.d
    public void O(int i10, int i11) {
        C1270n c1270nM = M();
        int i12 = c1270nM.f12259b;
        int i13 = c1270nM.f12260c;
        if (i12 <= i10 && (i13 == 0 || i10 <= i13)) {
            PlayerInfo playerInfoD = this.f19697m.f19705a.d(i10, x0());
            d dVar = this.f19697m;
            B2(new d(playerInfoD, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.v(i10, i11);
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean P() {
        return this.f19694j;
    }

    @Override // androidx.media3.session.C1658x.d
    public void Q(int i10) {
        int iO = o();
        int i11 = M().f12260c;
        if (i11 == 0 || iO + 1 <= i11) {
            PlayerInfo playerInfoD = this.f19697m.f19705a.d(iO + 1, x0());
            d dVar = this.f19697m;
            B2(new d(playerInfoD, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.b(1, i10);
    }

    @Override // androidx.media3.session.C1658x.d
    public int R() {
        return -1;
    }

    @Override // androidx.media3.session.C1658x.d
    public void S(int i10, int i11, List<Z0.A> list) {
        C1774a.a(i10 >= 0 && i10 <= i11);
        int iT = ((O6) this.f19697m.f19705a.f18770j).t();
        if (i10 > iT) {
            return;
        }
        int iMin = Math.min(i11, iT);
        d0(iMin, list);
        U(i10, iMin);
    }

    @Override // androidx.media3.session.C1658x.d
    public void T(int i10) {
        U(i10, i10 + 1);
    }

    @Override // androidx.media3.session.C1658x.d
    public void U(int i10, int i11) {
        C1774a.a(i10 >= 0 && i11 >= i10);
        int iT = w0().t();
        int iMin = Math.min(i11, iT);
        if (i10 >= iT || i10 == iMin) {
            return;
        }
        O6 o6E = ((O6) this.f19697m.f19705a.f18770j).E(i10, iMin);
        int iB1 = B1(n0(), i10, iMin);
        if (iB1 == -1) {
            iB1 = p037c1.S.s(i10, 0, o6E.t() - 1);
            p037c1.r.i("MCImplLegacy", "Currently playing item is removed. Assumes item at " + iB1 + " is the new current item");
        }
        PlayerInfo playerInfoV = this.f19697m.f19705a.v(o6E, iB1, 0);
        d dVar = this.f19697m;
        B2(new d(playerInfoV, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        if (V1()) {
            while (i10 < iMin && i10 < this.f19695k.f19714d.size()) {
                this.f19691g.t(this.f19695k.f19714d.get(i10).c());
                i10++;
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void V(Z0.A a10, long j10) {
        X(AbstractC1093y.A(a10), 0, j10);
    }

    @Override // androidx.media3.session.C1658x.d
    public void W() {
        this.f19691g.p().r();
    }

    @Override // androidx.media3.session.C1658x.d
    public void X(List<Z0.A> list, int i10, long j10) {
        if (list.isEmpty()) {
            x();
            return;
        }
        PlayerInfo playerInfoW = this.f19697m.f19705a.w(O6.f18627g.D(0, list), J1(I1(i10, list.get(i10), j10 == -9223372036854775807L ? 0L : j10, false), false, -9223372036854775807L, 0L, 0, 0L), 0);
        d dVar = this.f19697m;
        B2(new d(playerInfoW, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        if (V1()) {
            U1();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void Y(boolean z10) {
        PlayerInfo playerInfo = this.f19697m.f19705a;
        if (playerInfo.f18780t == z10) {
            return;
        }
        this.f19698n = K6.e(playerInfo, this.f19698n, this.f19699o, N1().h1());
        this.f19699o = SystemClock.elapsedRealtime();
        PlayerInfo playerInfoJ = this.f19697m.f19705a.j(z10, 1, 0);
        d dVar = this.f19697m;
        B2(new d(playerInfoJ, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        if (V1() && S1()) {
            if (z10) {
                this.f19691g.p().c();
            } else {
                this.f19691g.p().b();
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void Z(int i10) {
        x2(i10, 0L);
    }

    @Override // androidx.media3.session.C1658x.d
    public void a() {
        Y(false);
    }

    @Override // androidx.media3.session.C1658x.d
    public long a0() {
        return this.f19697m.f19705a.f18757B;
    }

    @Override // androidx.media3.session.C1658x.d
    public int b() {
        return this.f19697m.f19705a.f18785y;
    }

    @Override // androidx.media3.session.C1658x.d
    public void b0(Z0.A a10, boolean z10) {
        y2(a10);
    }

    @Override // androidx.media3.session.C1658x.d
    public void c() {
        PlayerInfo playerInfo = this.f19697m.f19705a;
        if (playerInfo.f18785y != 1) {
            return;
        }
        PlayerInfo playerInfoL = playerInfo.l(playerInfo.f18770j.u() ? 4 : 2, null);
        d dVar = this.f19697m;
        B2(new d(playerInfoL, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        if (S1()) {
            U1();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public long c0() {
        return I0();
    }

    @Override // androidx.media3.session.C1658x.d
    public void connect() {
        if (this.f19687c.g() == 0) {
            E1((MediaSessionCompat.j) C1774a.j(this.f19687c.a()));
        } else {
            D1();
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void d(float f10) {
        if (f10 != m().f11943a) {
            PlayerInfo playerInfoK = this.f19697m.f19705a.k(new Z0.M(f10));
            d dVar = this.f19697m;
            B2(new d(playerInfoK, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.p().n(f10);
    }

    @Override // androidx.media3.session.C1658x.d
    public void d0(int i10, List<Z0.A> list) {
        C1774a.a(i10 >= 0);
        if (list.isEmpty()) {
            return;
        }
        O6 o10 = (O6) this.f19697m.f19705a.f18770j;
        if (o10.u()) {
            z2(list);
            return;
        }
        int iMin = Math.min(i10, w0().t());
        PlayerInfo playerInfoV = this.f19697m.f19705a.v(o10.D(iMin, list), A1(n0(), iMin, list.size()), 0);
        d dVar = this.f19697m;
        B2(new d(playerInfoV, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        if (V1()) {
            y1(list, iMin);
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void e() {
        Y(true);
    }

    @Override // androidx.media3.session.C1658x.d
    public long e0() {
        return this.f19697m.f19705a.f18763c.f19023e;
    }

    @Override // androidx.media3.session.C1658x.d
    public void f(int i10) {
        if (i10 != h()) {
            PlayerInfo playerInfoP = this.f19697m.f19705a.p(i10);
            d dVar = this.f19697m;
            B2(new d(playerInfoP, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.p().o(C1579n.M(i10));
    }

    @Override // androidx.media3.session.C1658x.d
    public void f0() {
        this.f19691g.p().q();
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean g() {
        return this.f19694j;
    }

    @Override // androidx.media3.session.C1658x.d
    public void g0(int i10) {
        int iO = o() - 1;
        if (iO >= M().f12259b) {
            PlayerInfo playerInfoD = this.f19697m.f19705a.d(iO, x0());
            d dVar = this.f19697m;
            B2(new d(playerInfoD, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.b(-1, i10);
    }

    @Override // androidx.media3.session.C1658x.d
    public int h() {
        return this.f19697m.f19705a.f18768h;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.h0 h0() {
        return Z0.h0.f12204b;
    }

    @Override // androidx.media3.session.C1658x.d
    public void i(Z0.M m10) {
        if (!m10.equals(m())) {
            PlayerInfo playerInfoK = this.f19697m.f19705a.k(m10);
            d dVar = this.f19697m;
            B2(new d(playerInfoK, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.p().n(m10.f11943a);
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean i0() {
        return this.f19694j;
    }

    @Override // androidx.media3.session.C1658x.d
    public void j(long j10) {
        x2(n0(), j10);
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.G j0() {
        return this.f19697m.f19705a.f18773m;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.L k() {
        return this.f19697m.f19705a.f18761a;
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean k0() {
        return this.f19697m.f19705a.f18782v;
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean l() {
        return false;
    }

    @Override // androidx.media3.session.C1658x.d
    public p021b1.d l0() {
        p037c1.r.i("MCImplLegacy", "Session doesn't support getting Cue");
        return p021b1.d.f21780c;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.M m() {
        return this.f19697m.f19705a.f18767g;
    }

    @Override // androidx.media3.session.C1658x.d
    public int m0() {
        return -1;
    }

    @Override // androidx.media3.session.C1658x.d
    public void n(float f10) {
        p037c1.r.i("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // androidx.media3.session.C1658x.d
    public int n0() {
        return this.f19697m.f19705a.f18763c.f19019a.f11961c;
    }

    @Override // androidx.media3.session.C1658x.d
    public int o() {
        PlayerInfo playerInfo = this.f19697m.f19705a;
        if (playerInfo.f18777q.f12258a == 1) {
            return playerInfo.f18778r;
        }
        MediaControllerCompat mediaControllerCompat = this.f19691g;
        if (mediaControllerCompat != null) {
            return C1579n.k(mediaControllerCompat.i());
        }
        return 0;
    }

    @Override // androidx.media3.session.C1658x.d
    public void p(Surface surface) {
        p037c1.r.i("MCImplLegacy", "Session doesn't support setting Surface");
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void p0(boolean z10) {
        v(z10, 1);
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean q() {
        return this.f19697m.f19705a.f18763c.f19020b;
    }

    @Override // androidx.media3.session.C1658x.d
    public void q0(int i10, int i11) {
        r0(i10, i10 + 1, i11);
    }

    @Override // androidx.media3.session.C1658x.d
    public long r() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.session.C1658x.d
    public void r0(int i10, int i11, int i12) {
        C1774a.a(i10 >= 0 && i10 <= i11 && i12 >= 0);
        O6 o10 = (O6) this.f19697m.f19705a.f18770j;
        int iT = o10.t();
        int iMin = Math.min(i11, iT);
        int i13 = iMin - i10;
        int i14 = iT - i13;
        int i15 = i14 - 1;
        int iMin2 = Math.min(i12, i14);
        if (i10 >= iT || i10 == iMin || i10 == iMin2) {
            return;
        }
        int iB1 = B1(n0(), i10, iMin);
        if (iB1 == -1) {
            iB1 = p037c1.S.s(i10, 0, i15);
            p037c1.r.i("MCImplLegacy", "Currently playing item will be removed and added back to mimic move. Assumes item at " + iB1 + " would be the new current item");
        }
        PlayerInfo playerInfoV = this.f19697m.f19705a.v(o10.B(i10, iMin, iMin2), A1(iB1, iMin2, i13), 0);
        d dVar = this.f19697m;
        B2(new d(playerInfoV, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        if (V1()) {
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < i13; i16++) {
                arrayList.add(this.f19695k.f19714d.get(i10));
                this.f19691g.t(this.f19695k.f19714d.get(i10).c());
            }
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                this.f19691g.a(((MediaSessionCompat.h) arrayList.get(i17)).c(), i17 + iMin2);
            }
        }
    }

    @Override // androidx.media3.session.C1658x.d
    public void release() {
        if (this.f19693i) {
            return;
        }
        this.f19693i = true;
        androidx.media3.session.legacy.c cVar = this.f19692h;
        if (cVar != null) {
            cVar.b();
            this.f19692h = null;
        }
        MediaControllerCompat mediaControllerCompat = this.f19691g;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.w(this.f19689e);
            this.f19689e.w();
            this.f19691g = null;
        }
        this.f19694j = false;
        this.f19688d.j();
    }

    @Override // androidx.media3.session.C1658x.d
    public long s() {
        return this.f19697m.f19705a.f18763c.f19025g;
    }

    @Override // androidx.media3.session.C1658x.d
    public void s0(Z0.N.d dVar) {
        this.f19688d.k(dVar);
    }

    @Override // androidx.media3.session.C1658x.d
    public void stop() {
        PlayerInfo playerInfo = this.f19697m.f19705a;
        if (playerInfo.f18785y == 1) {
            return;
        }
        Z6 z10 = playerInfo.f18763c;
        Z0.N.e eVar = z10.f19019a;
        long j10 = z10.f19022d;
        long j11 = eVar.f11965g;
        PlayerInfo playerInfoS = playerInfo.s(J1(eVar, false, j10, j11, K6.c(j11, j10), 0L));
        PlayerInfo playerInfo2 = this.f19697m.f19705a;
        if (playerInfo2.f18785y != 1) {
            playerInfoS = playerInfoS.l(1, playerInfo2.f18761a);
        }
        d dVar = this.f19697m;
        B2(new d(playerInfoS, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        this.f19691g.p().t();
    }

    @Override // androidx.media3.session.C1658x.d
    public void t(int i10, long j10) {
        x2(i10, j10);
    }

    @Override // androidx.media3.session.C1658x.d
    public int t0() {
        return 0;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.N.b u() {
        return this.f19697m.f19707c;
    }

    @Override // androidx.media3.session.C1658x.d
    public void u0(List<Z0.A> list) {
        d0(Integer.MAX_VALUE, list);
    }

    @Override // androidx.media3.session.C1658x.d
    public void v(boolean z10, int i10) {
        if (p037c1.S.f22447a < 23) {
            p037c1.r.i("MCImplLegacy", "Session doesn't support setting mute state at API level less than 23");
            return;
        }
        if (z10 != x0()) {
            PlayerInfo playerInfoD = this.f19697m.f19705a.d(o(), z10);
            d dVar = this.f19697m;
            B2(new d(playerInfoD, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.b(z10 ? -100 : 100, i10);
    }

    @Override // androidx.media3.session.C1658x.d
    public long v0() {
        return this.f19697m.f19705a.f18763c.f19022d;
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean w() {
        return this.f19697m.f19705a.f18780t;
    }

    @Override // androidx.media3.session.C1658x.d
    public Z0.Y w0() {
        return this.f19697m.f19705a.f18770j;
    }

    void w2() {
        if (this.f19693i || this.f19694j) {
            return;
        }
        this.f19694j = true;
        R1(true, new e(this.f19691g.i(), G1(this.f19691g.j()), this.f19691g.g(), F1(this.f19691g.k()), this.f19691g.l(), this.f19691g.n(), this.f19691g.o(), this.f19691g.d()));
    }

    @Override // androidx.media3.session.C1658x.d
    public void x() {
        U(0, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean x0() {
        PlayerInfo playerInfo = this.f19697m.f19705a;
        if (playerInfo.f18777q.f12258a == 1) {
            return playerInfo.f18779s;
        }
        MediaControllerCompat mediaControllerCompat = this.f19691g;
        return mediaControllerCompat != null && C1579n.o(mediaControllerCompat.i());
    }

    @Override // androidx.media3.session.C1658x.d
    public void y(boolean z10) {
        if (z10 != z0()) {
            PlayerInfo playerInfoT = this.f19697m.f19705a.t(z10);
            d dVar = this.f19697m;
            B2(new d(playerInfoT, dVar.f19706b, dVar.f19707c, dVar.f19708d, dVar.f19709e, null), null, null);
        }
        this.f19691g.p().p(C1579n.N(z10));
    }

    @Override // androidx.media3.session.C1658x.d
    @Deprecated
    public void y0() {
        Q(1);
    }

    public void y2(Z0.A a10) {
        V(a10, -9223372036854775807L);
    }

    @Override // androidx.media3.session.C1658x.d
    public void z(C1259c c1259c, boolean z10) {
        p037c1.r.i("MCImplLegacy", "Legacy session doesn't support setting audio attributes remotely");
    }

    @Override // androidx.media3.session.C1658x.d
    public boolean z0() {
        return this.f19697m.f19705a.f18769i;
    }

    public void z2(List<Z0.A> list) {
        X(list, 0, -9223372036854775807L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.session.n2$d */
    /* JADX INFO: compiled from: MediaControllerImplLegacy.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PlayerInfo f19705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final X6 f19706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Z0.N.b f19707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC1093y<C1483b> f19708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f19709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Y6 f19710f;

        public d() {
            this.f19705a = PlayerInfo.f18723F.u(O6.f18627g);
            this.f19706b = X6.f18972b;
            this.f19707c = Z0.N.b.f11946b;
            this.f19708d = AbstractC1093y.z();
            this.f19709e = Bundle.EMPTY;
            this.f19710f = null;
        }

        public d(PlayerInfo playerInfo, X6 x10, Z0.N.b bVar, AbstractC1093y<C1483b> abstractC1093y, Bundle bundle, Y6 y10) {
            this.f19705a = playerInfo;
            this.f19706b = x10;
            this.f19707c = bVar;
            this.f19708d = abstractC1093y;
            this.f19709e = bundle == null ? Bundle.EMPTY : bundle;
            this.f19710f = y10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.n2$e */
    /* JADX INFO: compiled from: MediaControllerImplLegacy.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaControllerCompat.c f19711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.session.legacy.r f19712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.session.legacy.j f19713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<MediaSessionCompat.h> f19714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CharSequence f19715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f19716f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f19717g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Bundle f19718h;

        public e() {
            this.f19711a = null;
            this.f19712b = null;
            this.f19713c = null;
            this.f19714d = Collections.emptyList();
            this.f19715e = null;
            this.f19716f = 0;
            this.f19717g = 0;
            this.f19718h = Bundle.EMPTY;
        }

        public e a(androidx.media3.session.legacy.r rVar, int i10, int i11) {
            return new e(this.f19711a, rVar, this.f19713c, this.f19714d, this.f19715e, i10, i11, this.f19718h);
        }

        public e b(androidx.media3.session.legacy.j jVar) {
            return new e(this.f19711a, this.f19712b, jVar, this.f19714d, this.f19715e, this.f19716f, this.f19717g, this.f19718h);
        }

        public e c(MediaControllerCompat.c cVar) {
            return new e(cVar, this.f19712b, this.f19713c, this.f19714d, this.f19715e, this.f19716f, this.f19717g, this.f19718h);
        }

        public e d(androidx.media3.session.legacy.r rVar) {
            return new e(this.f19711a, rVar, this.f19713c, this.f19714d, this.f19715e, this.f19716f, this.f19717g, this.f19718h);
        }

        public e e(List<MediaSessionCompat.h> list) {
            return new e(this.f19711a, this.f19712b, this.f19713c, list, this.f19715e, this.f19716f, this.f19717g, this.f19718h);
        }

        public e f(CharSequence charSequence) {
            return new e(this.f19711a, this.f19712b, this.f19713c, this.f19714d, charSequence, this.f19716f, this.f19717g, this.f19718h);
        }

        public e g(int i10) {
            return new e(this.f19711a, this.f19712b, this.f19713c, this.f19714d, this.f19715e, i10, this.f19717g, this.f19718h);
        }

        public e h(int i10) {
            return new e(this.f19711a, this.f19712b, this.f19713c, this.f19714d, this.f19715e, this.f19716f, i10, this.f19718h);
        }

        public e(MediaControllerCompat.c cVar, androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.j jVar, List<MediaSessionCompat.h> list, CharSequence charSequence, int i10, int i11, Bundle bundle) {
            this.f19711a = cVar;
            this.f19712b = rVar;
            this.f19713c = jVar;
            this.f19714d = (List) C1774a.f(list);
            this.f19715e = charSequence;
            this.f19716f = i10;
            this.f19717g = i11;
            this.f19718h = bundle == null ? Bundle.EMPTY : bundle;
        }

        public e(e eVar) {
            this.f19711a = eVar.f19711a;
            this.f19712b = eVar.f19712b;
            this.f19713c = eVar.f19713c;
            this.f19714d = eVar.f19714d;
            this.f19715e = eVar.f19715e;
            this.f19716f = eVar.f19716f;
            this.f19717g = eVar.f19717g;
            this.f19718h = eVar.f19718h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void T1(Future<T> future) {
    }

    @Override // androidx.media3.session.C1658x.d
    public void o0(Z0.d0 d0Var) {
    }
}
