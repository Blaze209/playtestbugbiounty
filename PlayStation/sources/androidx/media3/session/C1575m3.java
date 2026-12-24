package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p037c1.C1774a;
import p037c1.InterfaceC1776c;

/* JADX INFO: renamed from: androidx.media3.session.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaSession.java */
/* JADX INFO: loaded from: classes.dex */
public class C1575m3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f19634b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap<String, C1575m3> f19635c = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L3 f19636a;

    /* JADX INFO: renamed from: androidx.media3.session.m3$b */
    /* JADX INFO: compiled from: MediaSession.java */
    public static final class b extends c<C1575m3, b, d> {

        /* JADX INFO: renamed from: androidx.media3.session.m3$b$a */
        /* JADX INFO: compiled from: MediaSession.java */
        class a implements d {
            a() {
            }
        }

        public b(Context context, Z0.N n10) {
            super(context, n10, new a());
        }

        public C1575m3 d() {
            if (this.f19644h == null) {
                this.f19644h = new C1475a(new p085f1.k(this.f19637a));
            }
            return new C1575m3(this.f19637a, this.f19639c, this.f19638b, this.f19641e, this.f19646j, this.f19640d, this.f19642f, this.f19643g, (InterfaceC1776c) C1774a.f(this.f19644h), this.f19645i, this.f19647k, 0);
        }

        public b e(d dVar) {
            return (b) super.a(dVar);
        }

        public b f(List<C1483b> list) {
            return (b) super.b(list);
        }

        public b g(String str) {
            return (b) super.c(str);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$c */
    /* JADX INFO: compiled from: MediaSession.java */
    static abstract class c<SessionT extends C1575m3, BuilderT extends c<SessionT, BuilderT, CallbackT>, CallbackT extends d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f19637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Z0.N f19638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f19639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CallbackT f19640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        PendingIntent f19641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bundle f19642f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Bundle f19643g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        InterfaceC1776c f19644h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f19645i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        AbstractC1093y<C1483b> f19646j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f19647k;

        public c(Context context, Z0.N n10, CallbackT callbackt) {
            this.f19637a = (Context) C1774a.f(context);
            this.f19638b = (Z0.N) C1774a.f(n10);
            C1774a.a(n10.P0());
            this.f19639c = "";
            this.f19640d = callbackt;
            Bundle bundle = Bundle.EMPTY;
            this.f19642f = bundle;
            this.f19643g = bundle;
            this.f19646j = AbstractC1093y.z();
            this.f19645i = true;
            this.f19647k = true;
        }

        BuilderT a(CallbackT callbackt) {
            this.f19640d = (CallbackT) C1774a.f(callbackt);
            return this;
        }

        public BuilderT b(List<C1483b> list) {
            this.f19646j = AbstractC1093y.v(list);
            return this;
        }

        public BuilderT c(String str) {
            this.f19639c = (String) C1774a.f(str);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$e */
    /* JADX INFO: compiled from: MediaSession.java */
    public static final class e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final X6 f19648g = new X6.b().c().e();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final X6 f19649h = new X6.b().b().c().e();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Z0.N.b f19650i = new Z0.N.b.a().d().f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f19651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final X6 f19652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Z0.N.b f19653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC1093y<C1483b> f19654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f19655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final PendingIntent f19656f;

        /* JADX INFO: renamed from: androidx.media3.session.m3$e$a */
        /* JADX INFO: compiled from: MediaSession.java */
        public static class a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC1093y<C1483b> f19659c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f19660d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private PendingIntent f19661e;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Z0.N.b f19658b = e.f19650i;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private X6 f19657a = e.f19648g;

            public a(C1575m3 c1575m3) {
            }

            public e a() {
                return new e(true, this.f19657a, this.f19658b, this.f19659c, this.f19660d, this.f19661e);
            }

            public a b(Z0.N.b bVar) {
                this.f19658b = (Z0.N.b) C1774a.f(bVar);
                return this;
            }

            public a c(X6 x10) {
                this.f19657a = (X6) C1774a.f(x10);
                return this;
            }

            public a d(List<C1483b> list) {
                this.f19659c = list == null ? null : AbstractC1093y.v(list);
                return this;
            }
        }

        public static e a(X6 x10, Z0.N.b bVar) {
            return new e(true, x10, bVar, null, null, null);
        }

        public static e b() {
            return new e(false, X6.f18972b, Z0.N.b.f11946b, AbstractC1093y.z(), Bundle.EMPTY, null);
        }

        private e(boolean z10, X6 x10, Z0.N.b bVar, AbstractC1093y<C1483b> abstractC1093y, Bundle bundle, PendingIntent pendingIntent) {
            this.f19651a = z10;
            this.f19652b = x10;
            this.f19653c = bVar;
            this.f19654d = abstractC1093y;
            this.f19655e = bundle;
            this.f19656f = pendingIntent;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$g */
    /* JADX INFO: compiled from: MediaSession.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.session.legacy.m.e f19662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f19665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final f f19666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Bundle f19667f;

        g(androidx.media3.session.legacy.m.e eVar, int i10, int i11, boolean z10, f fVar, Bundle bundle) {
            this.f19662a = eVar;
            this.f19663b = i10;
            this.f19664c = i11;
            this.f19665d = z10;
            this.f19666e = fVar;
            this.f19667f = bundle;
        }

        static g a() {
            return new g(new androidx.media3.session.legacy.m.e("android.media.session.MediaController", -1, -1), 0, 0, false, null, Bundle.EMPTY);
        }

        public Bundle b() {
            return new Bundle(this.f19667f);
        }

        f c() {
            return this.f19666e;
        }

        public int d() {
            return this.f19663b;
        }

        public int e() {
            return this.f19664c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            g gVar = (g) obj;
            f fVar = this.f19666e;
            return (fVar == null && gVar.f19666e == null) ? this.f19662a.equals(gVar.f19662a) : p037c1.S.f(fVar, gVar.f19666e);
        }

        public String f() {
            return this.f19662a.a();
        }

        androidx.media3.session.legacy.m.e g() {
            return this.f19662a;
        }

        public boolean h() {
            return this.f19665d;
        }

        public int hashCode() {
            return S8.j.b(this.f19666e, this.f19662a);
        }

        public String toString() {
            return "ControllerInfo {pkg=" + this.f19662a.a() + ", uid=" + this.f19662a.c() + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$h */
    /* JADX INFO: compiled from: MediaSession.java */
    interface h {
        void a(C1575m3 c1575m3);

        boolean b(C1575m3 c1575m3);
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$i */
    /* JADX INFO: compiled from: MediaSession.java */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1093y<Z0.A> f19668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f19670c;

        public i(List<Z0.A> list, int i10, long j10) {
            this.f19668a = AbstractC1093y.v(list);
            this.f19669b = i10;
            this.f19670c = j10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return this.f19668a.equals(iVar.f19668a) && p037c1.S.f(Integer.valueOf(this.f19669b), Integer.valueOf(iVar.f19669b)) && p037c1.S.f(Long.valueOf(this.f19670c), Long.valueOf(iVar.f19670c));
        }

        public int hashCode() {
            return (((this.f19668a.hashCode() * 31) + this.f19669b) * 31) + W8.h.a(this.f19670c);
        }
    }

    C1575m3(Context context, String str, Z0.N n10, PendingIntent pendingIntent, AbstractC1093y<C1483b> abstractC1093y, d dVar, Bundle bundle, Bundle bundle2, InterfaceC1776c interfaceC1776c, boolean z10, boolean z11, int i10) {
        synchronized (f19634b) {
            HashMap<String, C1575m3> map = f19635c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            map.put(str, this);
        }
        this.f19636a = b(context, str, n10, pendingIntent, abstractC1093y, dVar, bundle, bundle2, interfaceC1776c, z10, z11, i10);
    }

    static C1575m3 j(Uri uri) {
        synchronized (f19634b) {
            try {
                for (C1575m3 c1575m3 : f19635c.values()) {
                    if (p037c1.S.f(c1575m3.o(), uri)) {
                        return c1575m3;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void a() {
        this.f19636a.K();
    }

    L3 b(Context context, String str, Z0.N n10, PendingIntent pendingIntent, AbstractC1093y<C1483b> abstractC1093y, d dVar, Bundle bundle, Bundle bundle2, InterfaceC1776c interfaceC1776c, boolean z10, boolean z11, int i10) {
        return new L3(this, context, str, n10, pendingIntent, abstractC1093y, dVar, bundle, bundle2, interfaceC1776c, z10, z11);
    }

    public final InterfaceC1776c c() {
        return this.f19636a.T();
    }

    public AbstractC1093y<C1483b> d() {
        return this.f19636a.V();
    }

    public final String e() {
        return this.f19636a.W();
    }

    L3 f() {
        return this.f19636a;
    }

    final IBinder g() {
        return this.f19636a.Y();
    }

    public g h() {
        return this.f19636a.Z();
    }

    public final Z0.N i() {
        return this.f19636a.a0().c1();
    }

    public final PendingIntent k() {
        return this.f19636a.b0();
    }

    final MediaSessionCompat l() {
        return this.f19636a.c0();
    }

    public final boolean m() {
        return this.f19636a.c1();
    }

    public final b7 n() {
        return this.f19636a.e0();
    }

    final Uri o() {
        return this.f19636a.f0();
    }

    final void p(IMediaController iMediaController, g gVar) {
        this.f19636a.L(iMediaController, gVar);
    }

    final boolean q() {
        return this.f19636a.l0();
    }

    public final void r() {
        try {
            synchronized (f19634b) {
                f19635c.remove(this.f19636a.W());
            }
            this.f19636a.W0();
        } catch (Exception unused) {
        }
    }

    final void s(h hVar) {
        this.f19636a.a1(hVar);
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$f */
    /* JADX INFO: compiled from: MediaSession.java */
    interface f {
        default void A(int i10) {
        }

        default void v(int i10) {
        }

        default void C(int i10, Z0.h0 h0Var) {
        }

        default void D(int i10, boolean z10) {
        }

        default void E(int i10, boolean z10) {
        }

        default void a(int i10, boolean z10) {
        }

        default void d(int i10, Z0.G g10) {
        }

        default void e(int i10, Z0.G g10) {
        }

        default void f(int i10, long j10) {
        }

        default void g(int i10, long j10) {
        }

        default void h(int i10, Z0.N.b bVar) {
        }

        default void i(int i10, int i11) {
        }

        default void k(int i10, Z0.L l10) {
        }

        default void l(int i10, Z0.l0 l0Var) {
        }

        default void m(int i10, C1603q<?> c1603q) {
        }

        default void n(int i10, C1259c c1259c) {
        }

        default void o(int i10, float f10) {
        }

        default void p(int i10, C1270n c1270n) {
        }

        default void r(int i10, int i11) {
        }

        default void w(int i10, Z0.M m10) {
        }

        default void x(int i10, a7 a7Var) {
        }

        default void y(int i10, Z0.d0 d0Var) {
        }

        default void B(int i10, Z0.A a10, int i11) {
        }

        default void c(int i10, Z0.Y y10, int i11) {
        }

        default void s(int i10, boolean z10, int i11) {
        }

        default void t(int i10, int i11, Z0.L l10) {
        }

        default void u(int i10, int i11, boolean z10) {
        }

        default void z(int i10, N6 n10, N6 n11) {
        }

        default void j(int i10, Z0.N.e eVar, Z0.N.e eVar2, int i11) {
        }

        default void q(int i10, Z6 z10, boolean z11, boolean z12, int i11) {
        }

        default void b(int i10, PlayerInfo playerInfo, Z0.N.b bVar, boolean z10, boolean z11, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.m3$d */
    /* JADX INFO: compiled from: MediaSession.java */
    public interface d {
        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ com.google.common.util.concurrent.q h(int i10, long j10, List list) {
            return com.google.common.util.concurrent.k.d(new i(list, i10, j10));
        }

        default com.google.common.util.concurrent.q<a7> a(C1575m3 c1575m3, g gVar, W6 w10, Bundle bundle) {
            return com.google.common.util.concurrent.k.d(new a7(-6));
        }

        default com.google.common.util.concurrent.q<List<Z0.A>> b(C1575m3 c1575m3, g gVar, List<Z0.A> list) {
            Iterator<Z0.A> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f11673b == null) {
                    return com.google.common.util.concurrent.k.c(new UnsupportedOperationException());
                }
            }
            return com.google.common.util.concurrent.k.d(list);
        }

        default com.google.common.util.concurrent.q<a7> d(C1575m3 c1575m3, g gVar, Z0.Q q10) {
            return com.google.common.util.concurrent.k.d(new a7(-6));
        }

        default com.google.common.util.concurrent.q<a7> f(C1575m3 c1575m3, g gVar, String str, Z0.Q q10) {
            return com.google.common.util.concurrent.k.d(new a7(-6));
        }

        @Deprecated
        default int i(C1575m3 c1575m3, g gVar, int i10) {
            return 0;
        }

        default boolean j(C1575m3 c1575m3, g gVar, Intent intent) {
            return false;
        }

        default com.google.common.util.concurrent.q<i> k(C1575m3 c1575m3, g gVar, List<Z0.A> list, final int i10, final long j10) {
            return p037c1.S.K1(b(c1575m3, gVar, list), new com.google.common.util.concurrent.e() { // from class: androidx.media3.session.n3
                @Override // com.google.common.util.concurrent.e
                public final com.google.common.util.concurrent.q apply(Object obj) {
                    return C1575m3.d.h(i10, j10, (List) obj);
                }
            });
        }

        default com.google.common.util.concurrent.q<i> m(C1575m3 c1575m3, g gVar) {
            return com.google.common.util.concurrent.k.c(new UnsupportedOperationException());
        }

        default e n(C1575m3 c1575m3, g gVar) {
            return new e.a(c1575m3).a();
        }

        default void c(C1575m3 c1575m3, g gVar) {
        }

        default void e(C1575m3 c1575m3, g gVar) {
        }

        default void l(C1575m3 c1575m3, g gVar, Z0.N.b bVar) {
        }
    }
}
