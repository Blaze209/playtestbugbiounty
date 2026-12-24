package p221o1;

import C1.j;
import C1.k;
import T8.AbstractC1093y;
import T8.C;
import T8.a0;
import T8.e0;
import Z0.C1265i;
import Z0.C1271o;
import Z0.C1276u;
import Z0.I;
import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;
import p161k1.B1;

/* JADX INFO: renamed from: o1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultDrmSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public class C3047h implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f41566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A.c f41567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L f41568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f41569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f41570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f41571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f41572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f41573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k f41574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0467h f41575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f41576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<C3046g> f41577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set<f> f41578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<C3046g> f41579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f41580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private A f41581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C3046g f41582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C3046g f41583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f41584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f41585u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f41586v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f41587w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private B1 f41588x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile d f41589y;

    /* JADX INFO: renamed from: o1.h$b */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f41593d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f41590a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f41591b = C1265i.f12219d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A.c f41592c = I.f41518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f41594e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f41595f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private k f41596g = new j();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f41597h = 300000;

        public C3047h a(L l10) {
            return new C3047h(this.f41591b, this.f41592c, l10, this.f41590a, this.f41593d, this.f41594e, this.f41595f, this.f41596g, this.f41597h);
        }

        public b b(Map<String, String> map) {
            this.f41590a.clear();
            if (map != null) {
                this.f41590a.putAll(map);
            }
            return this;
        }

        public b c(k kVar) {
            this.f41596g = (k) C1774a.f(kVar);
            return this;
        }

        public b d(boolean z10) {
            this.f41593d = z10;
            return this;
        }

        public b e(boolean z10) {
            this.f41595f = z10;
            return this;
        }

        public b f(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                C1774a.a(z10);
            }
            this.f41594e = (int[]) iArr.clone();
            return this;
        }

        public b g(UUID uuid, A.c cVar) {
            this.f41591b = (UUID) C1774a.f(uuid);
            this.f41592c = (A.c) C1774a.f(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: o1.h$c */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    private class c implements A.b {
        private c() {
        }

        @Override // o1.A.b
        public void a(A a10, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((d) C1774a.f(C3047h.this.f41589y)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: o1.h$d */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    @SuppressLint({"HandlerLeak"})
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C3046g c3046g : C3047h.this.f41577m) {
                if (c3046g.u(bArr)) {
                    c3046g.C(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o1.h$e */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    public static final class e extends Exception {
        private e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1.h$f */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    class f implements u.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t.a f41600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC3052m f41601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f41602d;

        public f(t.a aVar) {
            this.f41600b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(C1276u c1276u) {
            if (C3047h.this.f41580p == 0 || this.f41602d) {
                return;
            }
            C3047h c3047h = C3047h.this;
            this.f41601c = c3047h.t((Looper) C1774a.f(c3047h.f41584t), this.f41600b, c1276u, false);
            C3047h.this.f41578n.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            if (this.f41602d) {
                return;
            }
            InterfaceC3052m interfaceC3052m = this.f41601c;
            if (interfaceC3052m != null) {
                interfaceC3052m.b(this.f41600b);
            }
            C3047h.this.f41578n.remove(this);
            this.f41602d = true;
        }

        public void e(final C1276u c1276u) {
            ((Handler) C1774a.f(C3047h.this.f41585u)).post(new Runnable() { // from class: o1.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f41608q.f(c1276u);
                }
            });
        }

        @Override // o1.u.b
        public void release() {
            S.l1((Handler) C1774a.f(C3047h.this.f41585u), new Runnable() { // from class: o1.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f41610q.g();
                }
            });
        }
    }

    /* JADX INFO: renamed from: o1.h$g */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    private class g implements C3046g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<C3046g> f41604a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C3046g f41605b;

        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p221o1.C3046g.a
        public void a(Exception exc, boolean z10) {
            this.f41605b = null;
            AbstractC1093y abstractC1093yV = AbstractC1093y.v(this.f41604a);
            this.f41604a.clear();
            e0 it = abstractC1093yV.iterator();
            while (it.hasNext()) {
                ((C3046g) it.next()).E(exc, z10);
            }
        }

        @Override // p221o1.C3046g.a
        public void b(C3046g c3046g) {
            this.f41604a.add(c3046g);
            if (this.f41605b != null) {
                return;
            }
            this.f41605b = c3046g;
            c3046g.I();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p221o1.C3046g.a
        public void c() {
            this.f41605b = null;
            AbstractC1093y abstractC1093yV = AbstractC1093y.v(this.f41604a);
            this.f41604a.clear();
            e0 it = abstractC1093yV.iterator();
            while (it.hasNext()) {
                ((C3046g) it.next()).D();
            }
        }

        public void d(C3046g c3046g) {
            this.f41604a.remove(c3046g);
            if (this.f41605b == c3046g) {
                this.f41605b = null;
                if (this.f41604a.isEmpty()) {
                    return;
                }
                C3046g next = this.f41604a.iterator().next();
                this.f41605b = next;
                next.I();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultDrmSessionManager.java */
    class C0467h implements C3046g.b {
        private C0467h() {
        }

        @Override // p221o1.C3046g.b
        public void a(C3046g c3046g, int i10) {
            if (C3047h.this.f41576l != -9223372036854775807L) {
                C3047h.this.f41579o.remove(c3046g);
                ((Handler) C1774a.f(C3047h.this.f41585u)).removeCallbacksAndMessages(c3046g);
            }
        }

        @Override // p221o1.C3046g.b
        public void b(final C3046g c3046g, int i10) {
            if (i10 == 1 && C3047h.this.f41580p > 0 && C3047h.this.f41576l != -9223372036854775807L) {
                C3047h.this.f41579o.add(c3046g);
                ((Handler) C1774a.f(C3047h.this.f41585u)).postAtTime(new Runnable() { // from class: o1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        c3046g.b(null);
                    }
                }, c3046g, SystemClock.uptimeMillis() + C3047h.this.f41576l);
            } else if (i10 == 0) {
                C3047h.this.f41577m.remove(c3046g);
                if (C3047h.this.f41582r == c3046g) {
                    C3047h.this.f41582r = null;
                }
                if (C3047h.this.f41583s == c3046g) {
                    C3047h.this.f41583s = null;
                }
                C3047h.this.f41573i.d(c3046g);
                if (C3047h.this.f41576l != -9223372036854775807L) {
                    ((Handler) C1774a.f(C3047h.this.f41585u)).removeCallbacksAndMessages(c3046g);
                    C3047h.this.f41579o.remove(c3046g);
                }
            }
            C3047h.this.C();
        }
    }

    private InterfaceC3052m A(int i10, boolean z10) {
        A a10 = (A) C1774a.f(this.f41581q);
        if ((a10.m() == 2 && B.f41512d) || S.Z0(this.f41571g, i10) == -1 || a10.m() == 1) {
            return null;
        }
        C3046g c3046g = this.f41582r;
        if (c3046g == null) {
            C3046g c3046gX = x(AbstractC1093y.z(), true, null, z10);
            this.f41577m.add(c3046gX);
            this.f41582r = c3046gX;
        } else {
            c3046g.g(null);
        }
        return this.f41582r;
    }

    private void B(Looper looper) {
        if (this.f41589y == null) {
            this.f41589y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.f41581q != null && this.f41580p == 0 && this.f41577m.isEmpty() && this.f41578n.isEmpty()) {
            ((A) C1774a.f(this.f41581q)).release();
            this.f41581q = null;
        }
    }

    private void D() {
        e0 it = C.u(this.f41579o).iterator();
        while (it.hasNext()) {
            ((InterfaceC3052m) it.next()).b(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void E() {
        e0 it = C.u(this.f41578n).iterator();
        while (it.hasNext()) {
            ((f) it.next()).release();
        }
    }

    private void G(InterfaceC3052m interfaceC3052m, t.a aVar) {
        interfaceC3052m.b(aVar);
        if (this.f41576l != -9223372036854775807L) {
            interfaceC3052m.b(null);
        }
    }

    private void H(boolean z10) {
        if (z10 && this.f41584t == null) {
            r.j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) C1774a.f(this.f41584t)).getThread()) {
            r.j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f41584t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public InterfaceC3052m t(Looper looper, t.a aVar, C1276u c1276u, boolean z10) {
        List<C1271o.b> listY;
        B(looper);
        C1271o c1271o = c1276u.f12341r;
        if (c1271o == null) {
            return A(I.k(c1276u.f12337n), z10);
        }
        C3046g c3046gX = null;
        Object[] objArr = 0;
        if (this.f41587w == null) {
            listY = y((C1271o) C1774a.f(c1271o), this.f41566b, false);
            if (listY.isEmpty()) {
                e eVar = new e(this.f41566b);
                r.e("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.l(eVar);
                }
                return new z(new InterfaceC3052m.a(eVar, 6003));
            }
        } else {
            listY = null;
        }
        if (this.f41570f) {
            for (C3046g c3046g : this.f41577m) {
                if (S.f(c3046g.f41533a, listY)) {
                    c3046gX = c3046g;
                    break;
                }
            }
        } else {
            c3046gX = this.f41583s;
        }
        if (c3046gX == null) {
            c3046gX = x(listY, false, aVar, z10);
            if (!this.f41570f) {
                this.f41583s = c3046gX;
            }
            this.f41577m.add(c3046gX);
        } else {
            c3046gX.g(aVar);
        }
        return c3046gX;
    }

    private static boolean u(InterfaceC3052m interfaceC3052m) {
        if (interfaceC3052m.getState() != 1) {
            return false;
        }
        Throwable cause = ((InterfaceC3052m.a) C1774a.f(interfaceC3052m.a())).getCause();
        return (cause instanceof ResourceBusyException) || x.c(cause);
    }

    private boolean v(C1271o c1271o) {
        if (this.f41587w != null) {
            return true;
        }
        if (y(c1271o, this.f41566b, true).isEmpty()) {
            if (c1271o.f12269w != 1 || !c1271o.i(0).g(C1265i.f12217b)) {
                return false;
            }
            r.i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f41566b);
        }
        String str = c1271o.f12268v;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return S.f22447a >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private C3046g w(List<C1271o.b> list, boolean z10, t.a aVar) {
        C1774a.f(this.f41581q);
        C3046g c3046g = new C3046g(this.f41566b, this.f41581q, this.f41573i, this.f41575k, list, this.f41586v, this.f41572h | z10, z10, this.f41587w, this.f41569e, this.f41568d, (Looper) C1774a.f(this.f41584t), this.f41574j, (B1) C1774a.f(this.f41588x));
        c3046g.g(aVar);
        if (this.f41576l != -9223372036854775807L) {
            c3046g.g(null);
        }
        return c3046g;
    }

    private C3046g x(List<C1271o.b> list, boolean z10, t.a aVar, boolean z11) {
        C3046g c3046gW = w(list, z10, aVar);
        if (u(c3046gW) && !this.f41579o.isEmpty()) {
            D();
            G(c3046gW, aVar);
            c3046gW = w(list, z10, aVar);
        }
        if (!u(c3046gW) || !z11 || this.f41578n.isEmpty()) {
            return c3046gW;
        }
        E();
        if (!this.f41579o.isEmpty()) {
            D();
        }
        G(c3046gW, aVar);
        return w(list, z10, aVar);
    }

    private static List<C1271o.b> y(C1271o c1271o, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(c1271o.f12269w);
        for (int i10 = 0; i10 < c1271o.f12269w; i10++) {
            C1271o.b bVarI = c1271o.i(i10);
            if ((bVarI.g(uuid) || (C1265i.f12218c.equals(uuid) && bVarI.g(C1265i.f12217b))) && (bVarI.f12274x != null || z10)) {
                arrayList.add(bVarI);
            }
        }
        return arrayList;
    }

    private synchronized void z(Looper looper) {
        try {
            Looper looper2 = this.f41584t;
            if (looper2 == null) {
                this.f41584t = looper;
                this.f41585u = new Handler(looper);
            } else {
                C1774a.h(looper2 == looper);
                C1774a.f(this.f41585u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void F(int i10, byte[] bArr) {
        C1774a.h(this.f41577m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            C1774a.f(bArr);
        }
        this.f41586v = i10;
        this.f41587w = bArr;
    }

    @Override // p221o1.u
    public void a(Looper looper, B1 b10) {
        z(looper);
        this.f41588x = b10;
    }

    @Override // p221o1.u
    public u.b b(t.a aVar, C1276u c1276u) {
        C1774a.h(this.f41580p > 0);
        C1774a.j(this.f41584t);
        f fVar = new f(aVar);
        fVar.e(c1276u);
        return fVar;
    }

    @Override // p221o1.u
    public final void c() {
        H(true);
        int i10 = this.f41580p;
        this.f41580p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f41581q == null) {
            A a10 = this.f41567c.a(this.f41566b);
            this.f41581q = a10;
            a10.i(new c());
        } else if (this.f41576l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f41577m.size(); i11++) {
                this.f41577m.get(i11).g(null);
            }
        }
    }

    @Override // p221o1.u
    public int d(C1276u c1276u) {
        H(false);
        int iM = ((A) C1774a.f(this.f41581q)).m();
        C1271o c1271o = c1276u.f12341r;
        if (c1271o != null) {
            if (v(c1271o)) {
                return iM;
            }
            return 1;
        }
        if (S.Z0(this.f41571g, I.k(c1276u.f12337n)) != -1) {
            return iM;
        }
        return 0;
    }

    @Override // p221o1.u
    public InterfaceC3052m e(t.a aVar, C1276u c1276u) {
        H(false);
        C1774a.h(this.f41580p > 0);
        C1774a.j(this.f41584t);
        return t(this.f41584t, aVar, c1276u, true);
    }

    @Override // p221o1.u
    public final void release() {
        H(true);
        int i10 = this.f41580p - 1;
        this.f41580p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f41576l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f41577m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C3046g) arrayList.get(i11)).b(null);
            }
        }
        E();
        C();
    }

    private C3047h(UUID uuid, A.c cVar, L l10, HashMap<String, String> map, boolean z10, int[] iArr, boolean z11, k kVar, long j10) {
        C1774a.f(uuid);
        C1774a.b(!C1265i.f12217b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f41566b = uuid;
        this.f41567c = cVar;
        this.f41568d = l10;
        this.f41569e = map;
        this.f41570f = z10;
        this.f41571g = iArr;
        this.f41572h = z11;
        this.f41574j = kVar;
        this.f41573i = new g();
        this.f41575k = new C0467h();
        this.f41586v = 0;
        this.f41577m = new ArrayList();
        this.f41578n = a0.h();
        this.f41579o = a0.h();
        this.f41576l = j10;
    }
}
