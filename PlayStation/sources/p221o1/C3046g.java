package p221o1;

import C1.k;
import Z0.C1265i;
import Z0.C1271o;
import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p037c1.C1774a;
import p037c1.C1783j;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p037c1.r;
import p161k1.B1;
import p356x1.B;
import p356x1.C3284y;

/* JADX INFO: renamed from: o1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultDrmSession.java */
/* JADX INFO: loaded from: classes.dex */
class C3046g implements InterfaceC3052m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<C1271o.b> f41533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f41534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f41535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f41536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f41537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f41538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f41539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, String> f41540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C1783j<t.a> f41541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k f41542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B1 f41543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final L f41544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final UUID f41545m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Looper f41546n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f41547o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f41548p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f41549q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HandlerThread f41550r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f41551s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p131i1.b f41552t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private InterfaceC3052m.a f41553u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f41554v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f41555w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private A.a f41556x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private A.d f41557y;

    /* JADX INFO: renamed from: o1.g$a */
    /* JADX INFO: compiled from: DefaultDrmSession.java */
    public interface a {
        void a(Exception exc, boolean z10);

        void b(C3046g c3046g);

        void c();
    }

    /* JADX INFO: renamed from: o1.g$b */
    /* JADX INFO: compiled from: DefaultDrmSession.java */
    public interface b {
        void a(C3046g c3046g, int i10);

        void b(C3046g c3046g, int i10);
    }

    /* JADX INFO: renamed from: o1.g$c */
    /* JADX INFO: compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f41558a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, M m10) {
            d dVar = (d) message.obj;
            if (!dVar.f41561b) {
                return false;
            }
            int i10 = dVar.f41564e + 1;
            dVar.f41564e = i10;
            if (i10 > C3046g.this.f41542j.d(3)) {
                return false;
            }
            long jA = C3046g.this.f41542j.a(new k.c(new C3284y(dVar.f41560a, m10.f41526q, m10.f41527u, m10.f41528v, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f41562c, m10.f41529w), new B(3), m10.getCause() instanceof IOException ? (IOException) m10.getCause() : new f(m10.getCause()), dVar.f41564e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f41558a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C3284y.a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f41558a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    objB = C3046g.this.f41544l.b(C3046g.this.f41545m, (A.d) dVar.f41563d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    objB = C3046g.this.f41544l.a(C3046g.this.f41545m, (A.a) dVar.f41563d);
                }
            } catch (M e10) {
                boolean zA = a(message, e10);
                objB = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                r.j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objB = e11;
            }
            C3046g.this.f41542j.c(dVar.f41560a);
            synchronized (this) {
                try {
                    if (!this.f41558a) {
                        C3046g.this.f41547o.obtainMessage(message.what, Pair.create(dVar.f41563d, objB)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o1.g$d */
    /* JADX INFO: compiled from: DefaultDrmSession.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f41560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f41561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f41562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f41563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41564e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f41560a = j10;
            this.f41561b = z10;
            this.f41562c = j11;
            this.f41563d = obj;
        }
    }

    /* JADX INFO: renamed from: o1.g$e */
    /* JADX INFO: compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 1) {
                C3046g.this.F(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                C3046g.this.z(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: o1.g$f */
    /* JADX INFO: compiled from: DefaultDrmSession.java */
    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public C3046g(UUID uuid, A a10, a aVar, b bVar, List<C1271o.b> list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap<String, String> map, L l10, Looper looper, k kVar, B1 b10) {
        if (i10 == 1 || i10 == 3) {
            C1774a.f(bArr);
        }
        this.f41545m = uuid;
        this.f41535c = aVar;
        this.f41536d = bVar;
        this.f41534b = a10;
        this.f41537e = i10;
        this.f41538f = z10;
        this.f41539g = z11;
        if (bArr != null) {
            this.f41555w = bArr;
            this.f41533a = null;
        } else {
            this.f41533a = Collections.unmodifiableList((List) C1774a.f(list));
        }
        this.f41540h = map;
        this.f41544l = l10;
        this.f41541i = new C1783j<>();
        this.f41542j = kVar;
        this.f41543k = b10;
        this.f41548p = 2;
        this.f41546n = looper;
        this.f41547o = new e(looper);
    }

    private void A(Throwable th, boolean z10) {
        if ((th instanceof NotProvisionedException) || x.b(th)) {
            this.f41535c.b(this);
        } else {
            y(th, z10 ? 1 : 2);
        }
    }

    private void B() {
        if (this.f41537e == 0 && this.f41548p == 4) {
            S.l(this.f41554v);
            s(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(Object obj, Object obj2) {
        if (obj == this.f41557y) {
            if (this.f41548p == 2 || v()) {
                this.f41557y = null;
                if (obj2 instanceof Exception) {
                    this.f41535c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f41534b.k((byte[]) obj2);
                    this.f41535c.c();
                } catch (Exception e10) {
                    this.f41535c.a(e10, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    private boolean G() {
        if (v()) {
            return true;
        }
        try {
            byte[] bArrE = this.f41534b.e();
            this.f41554v = bArrE;
            this.f41534b.c(bArrE, this.f41543k);
            this.f41552t = this.f41534b.d(this.f41554v);
            final int i10 = 3;
            this.f41548p = 3;
            r(new InterfaceC1782i() { // from class: o1.b
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    ((t.a) obj).k(i10);
                }
            });
            C1774a.f(this.f41554v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f41535c.b(this);
            return false;
        } catch (Exception e10) {
            e = e10;
            if (x.b(e)) {
                this.f41535c.b(this);
                return false;
            }
            y(e, 1);
            return false;
        } catch (NoSuchMethodError e11) {
            e = e11;
            if (x.b(e)) {
                this.f41535c.b(this);
                return false;
            }
            y(e, 1);
            return false;
        }
    }

    private void H(byte[] bArr, int i10, boolean z10) {
        try {
            this.f41556x = this.f41534b.l(bArr, this.f41533a, i10, this.f41540h);
            ((c) S.l(this.f41551s)).b(2, C1774a.f(this.f41556x), z10);
        } catch (Exception | NoSuchMethodError e10) {
            A(e10, true);
        }
    }

    private boolean J() {
        try {
            this.f41534b.g(this.f41554v, this.f41555w);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            y(e10, 1);
            return false;
        }
    }

    private void K() {
        if (Thread.currentThread() != this.f41546n.getThread()) {
            r.j("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f41546n.getThread().getName(), new IllegalStateException());
        }
    }

    private void r(InterfaceC1782i<t.a> interfaceC1782i) {
        Iterator<t.a> it = this.f41541i.d().iterator();
        while (it.hasNext()) {
            interfaceC1782i.accept(it.next());
        }
    }

    private void s(boolean z10) {
        if (this.f41539g) {
            return;
        }
        byte[] bArr = (byte[]) S.l(this.f41554v);
        int i10 = this.f41537e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f41555w == null || J()) {
                    H(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            C1774a.f(this.f41555w);
            C1774a.f(this.f41554v);
            H(this.f41555w, 3, z10);
            return;
        }
        if (this.f41555w == null) {
            H(bArr, 1, z10);
            return;
        }
        if (this.f41548p == 4 || J()) {
            long jT = t();
            if (this.f41537e != 0 || jT > 60) {
                if (jT <= 0) {
                    y(new K(), 2);
                    return;
                } else {
                    this.f41548p = 4;
                    r(new InterfaceC1782i() { // from class: o1.f
                        @Override // p037c1.InterfaceC1782i
                        public final void accept(Object obj) {
                            ((t.a) obj).j();
                        }
                    });
                    return;
                }
            }
            r.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jT);
            H(bArr, 2, z10);
        }
    }

    private long t() {
        if (!C1265i.f12219d.equals(this.f41545m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C1774a.f(O.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean v() {
        int i10 = this.f41548p;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(Throwable th, t.a aVar) {
        aVar.l((Exception) th);
    }

    private void y(final Throwable th, int i10) {
        this.f41553u = new InterfaceC3052m.a(th, x.a(th, i10));
        r.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            r(new InterfaceC1782i() { // from class: o1.e
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    C3046g.w(th, (t.a) obj);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!x.c(th) && !x.b(th)) {
                throw ((Error) th);
            }
        }
        if (this.f41548p != 4) {
            this.f41548p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(Object obj, Object obj2) {
        if (obj == this.f41556x && v()) {
            this.f41556x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                A((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f41537e == 3) {
                    this.f41534b.j((byte[]) S.l(this.f41555w), bArr);
                    r(new InterfaceC1782i() { // from class: o1.c
                        @Override // p037c1.InterfaceC1782i
                        public final void accept(Object obj3) {
                            ((t.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrJ = this.f41534b.j(this.f41554v, bArr);
                int i10 = this.f41537e;
                if ((i10 == 2 || (i10 == 0 && this.f41555w != null)) && bArrJ != null && bArrJ.length != 0) {
                    this.f41555w = bArrJ;
                }
                this.f41548p = 4;
                r(new InterfaceC1782i() { // from class: o1.d
                    @Override // p037c1.InterfaceC1782i
                    public final void accept(Object obj3) {
                        ((t.a) obj3).h();
                    }
                });
            } catch (Exception e10) {
                e = e10;
                A(e, true);
            } catch (NoSuchMethodError e11) {
                e = e11;
                A(e, true);
            }
        }
    }

    void C(int i10) {
        if (i10 != 2) {
            return;
        }
        B();
    }

    void D() {
        if (G()) {
            s(true);
        }
    }

    void E(Exception exc, boolean z10) {
        y(exc, z10 ? 1 : 3);
    }

    void I() {
        this.f41557y = this.f41534b.b();
        ((c) S.l(this.f41551s)).b(1, C1774a.f(this.f41557y), true);
    }

    @Override // p221o1.InterfaceC3052m
    public final InterfaceC3052m.a a() {
        K();
        if (this.f41548p == 1) {
            return this.f41553u;
        }
        return null;
    }

    @Override // p221o1.InterfaceC3052m
    public void b(t.a aVar) {
        K();
        int i10 = this.f41549q;
        if (i10 <= 0) {
            r.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f41549q = i11;
        if (i11 == 0) {
            this.f41548p = 0;
            ((e) S.l(this.f41547o)).removeCallbacksAndMessages(null);
            ((c) S.l(this.f41551s)).c();
            this.f41551s = null;
            ((HandlerThread) S.l(this.f41550r)).quit();
            this.f41550r = null;
            this.f41552t = null;
            this.f41553u = null;
            this.f41556x = null;
            this.f41557y = null;
            byte[] bArr = this.f41554v;
            if (bArr != null) {
                this.f41534b.h(bArr);
                this.f41554v = null;
            }
        }
        if (aVar != null) {
            this.f41541i.f(aVar);
            if (this.f41541i.c(aVar) == 0) {
                aVar.m();
            }
        }
        this.f41536d.b(this, this.f41549q);
    }

    @Override // p221o1.InterfaceC3052m
    public final UUID c() {
        K();
        return this.f41545m;
    }

    @Override // p221o1.InterfaceC3052m
    public boolean d() {
        K();
        return this.f41538f;
    }

    @Override // p221o1.InterfaceC3052m
    public Map<String, String> f() {
        K();
        byte[] bArr = this.f41554v;
        if (bArr == null) {
            return null;
        }
        return this.f41534b.a(bArr);
    }

    @Override // p221o1.InterfaceC3052m
    public void g(t.a aVar) {
        K();
        if (this.f41549q < 0) {
            r.d("DefaultDrmSession", "Session reference count less than zero: " + this.f41549q);
            this.f41549q = 0;
        }
        if (aVar != null) {
            this.f41541i.b(aVar);
        }
        int i10 = this.f41549q + 1;
        this.f41549q = i10;
        if (i10 == 1) {
            C1774a.h(this.f41548p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f41550r = handlerThread;
            handlerThread.start();
            this.f41551s = new c(this.f41550r.getLooper());
            if (G()) {
                s(true);
            }
        } else if (aVar != null && v() && this.f41541i.c(aVar) == 1) {
            aVar.k(this.f41548p);
        }
        this.f41536d.a(this, this.f41549q);
    }

    @Override // p221o1.InterfaceC3052m
    public final int getState() {
        K();
        return this.f41548p;
    }

    @Override // p221o1.InterfaceC3052m
    public boolean h(String str) {
        K();
        return this.f41534b.f((byte[]) C1774a.j(this.f41554v), str);
    }

    @Override // p221o1.InterfaceC3052m
    public final p131i1.b i() {
        K();
        return this.f41552t;
    }

    public boolean u(byte[] bArr) {
        K();
        return Arrays.equals(this.f41554v, bArr);
    }
}
