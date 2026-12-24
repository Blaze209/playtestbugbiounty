package p030ba;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: WebSocket.java */
/* JADX INFO: loaded from: classes2.dex */
public class P {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f22124A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private W f22125B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private W f22126C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private AbstractC1765z f22127D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f22128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f22129b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1755o f22131d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private X f22136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Z f22137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private G f22138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c0 f22139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<String, List<String>> f22140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<U> f22141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f22142o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22143p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22147t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22149v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22152y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22153z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f22135h = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22144q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22145r = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f22150w = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L f22130c = new L();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1759t f22132e = new C1759t(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C f22133f = new C(this, new C1745e());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final D f22134g = new D(this, new C1745e());

    /* JADX INFO: compiled from: WebSocket.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22154a;

        static {
            int[] iArr = new int[a0.values().length];
            f22154a = iArr;
            try {
                iArr[a0.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22154a[a0.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    P(V v10, boolean z10, String str, String str2, String str3, I i10) {
        this.f22128a = v10;
        this.f22129b = i10;
        this.f22131d = new C1755o(z10, str, str2, str3);
    }

    private void E() {
        l();
    }

    private void F() {
        this.f22133f.i();
        this.f22134g.i();
    }

    private X I(Socket socket) throws T {
        try {
            return new X(new BufferedInputStream(socket.getInputStream()));
        } catch (IOException e10) {
            throw new T(S.SOCKET_INPUT_STREAM_FAILURE, "Failed to get the input stream of the raw socket: " + e10.getMessage(), e10);
        }
    }

    private Z J(Socket socket) throws T {
        try {
            return new Z(new BufferedOutputStream(socket.getOutputStream()));
        } catch (IOException e10) {
            throw new T(S.SOCKET_OUTPUT_STREAM_FAILURE, "Failed to get the output stream from the raw socket: " + e10.getMessage(), e10);
        }
    }

    private Map<String, List<String>> K(X x10, String str) {
        return new C1756p(this).d(x10, str);
    }

    private Map<String, List<String>> R(Socket socket) throws T {
        X xI = I(socket);
        Z zJ = J(socket);
        String strN = n();
        V(zJ, strN);
        Map<String, List<String>> mapK = K(xI, strN);
        this.f22136i = xI;
        this.f22137j = zJ;
        return mapK;
    }

    private List<W> S(W w10) {
        return W.S(w10, this.f22148u, this.f22127D);
    }

    private void T() {
        G g10 = new G(this);
        c0 c0Var = new c0(this);
        synchronized (this.f22135h) {
            this.f22138k = g10;
            this.f22139l = c0Var;
        }
        g10.a();
        c0Var.a();
        g10.start();
        c0Var.start();
    }

    private void U(long j10) {
        G g10;
        c0 c0Var;
        synchronized (this.f22135h) {
            g10 = this.f22138k;
            c0Var = this.f22139l;
            this.f22138k = null;
            this.f22139l = null;
        }
        if (g10 != null) {
            g10.I(j10);
        }
        if (c0Var != null) {
            c0Var.n();
        }
    }

    private void V(Z z10, String str) throws T {
        this.f22131d.i(str);
        String strE = this.f22131d.e();
        List<String[]> listD = this.f22131d.d();
        String strC = C1755o.c(strE, listD);
        this.f22132e.u(strE, listD);
        try {
            z10.c(strC);
            z10.flush();
        } catch (IOException e10) {
            throw new T(S.OPENING_HAHDSHAKE_REQUEST_FAILURE, "Failed to send an opening handshake request to the server: " + e10.getMessage(), e10);
        }
    }

    private void d() {
        synchronized (this.f22150w) {
            try {
                if (this.f22149v) {
                    return;
                }
                this.f22149v = true;
                this.f22132e.g(this.f22140m);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void e() {
        a0 a0Var;
        synchronized (this.f22130c) {
            if (this.f22130c.c() != a0.CREATED) {
                throw new T(S.NOT_IN_CREATED_STATE, "The current state of the WebSocket is not CREATED.");
            }
            L l10 = this.f22130c;
            a0Var = a0.CONNECTING;
            l10.d(a0Var);
        }
        this.f22132e.v(a0Var);
    }

    private AbstractC1765z k() {
        List<U> list = this.f22141n;
        if (list == null) {
            return null;
        }
        for (U u10 : list) {
            if (u10 instanceof AbstractC1765z) {
                return (AbstractC1765z) u10;
            }
        }
        return null;
    }

    private void m() {
        C1751k c1751k = new C1751k(this);
        c1751k.a();
        c1751k.start();
    }

    private static String n() {
        byte[] bArr = new byte[16];
        C1760u.n(bArr);
        return C1742b.b(bArr);
    }

    private boolean z(a0 a0Var) {
        boolean z10;
        synchronized (this.f22130c) {
            z10 = this.f22130c.c() == a0Var;
        }
        return z10;
    }

    public boolean A() {
        return this.f22145r;
    }

    public boolean B() {
        return z(a0.OPEN);
    }

    void C(W w10) {
        synchronized (this.f22135h) {
            try {
                this.f22153z = true;
                this.f22125B = w10;
                if (this.f22124A) {
                    E();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void D() {
        boolean z10;
        synchronized (this.f22135h) {
            this.f22151x = true;
            z10 = this.f22152y;
        }
        d();
        if (z10) {
            F();
        }
    }

    void G(W w10) {
        synchronized (this.f22135h) {
            try {
                this.f22124A = true;
                this.f22126C = w10;
                if (this.f22153z) {
                    E();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void H() {
        boolean z10;
        synchronized (this.f22135h) {
            this.f22152y = true;
            z10 = this.f22151x;
        }
        d();
        if (z10) {
            F();
        }
    }

    public P L(W w10) {
        if (w10 == null) {
            return this;
        }
        synchronized (this.f22130c) {
            try {
                a0 a0VarC = this.f22130c.c();
                if (a0VarC != a0.OPEN && a0VarC != a0.CLOSING) {
                    return this;
                }
                c0 c0Var = this.f22139l;
                if (c0Var == null) {
                    return this;
                }
                List<W> listS = S(w10);
                if (listS == null) {
                    c0Var.m(w10);
                } else {
                    Iterator<W> it = listS.iterator();
                    while (it.hasNext()) {
                        c0Var.m(it.next());
                    }
                }
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public P M() {
        return L(W.k());
    }

    public P N(byte[] bArr) {
        return L(W.l(bArr));
    }

    public P O(String str) {
        return L(W.o(str));
    }

    void P(List<U> list) {
        this.f22141n = list;
    }

    void Q(String str) {
        this.f22142o = str;
    }

    public P a(String str, String str2) {
        this.f22131d.a(str, str2);
        return this;
    }

    public P b(Y y10) {
        this.f22132e.a(y10);
        return this;
    }

    public P c(String str) {
        this.f22131d.b(str);
        return this;
    }

    public P f() {
        e();
        try {
            this.f22140m = R(this.f22129b.b());
            this.f22127D = k();
            L l10 = this.f22130c;
            a0 a0Var = a0.OPEN;
            l10.d(a0Var);
            this.f22132e.v(a0Var);
            T();
            return this;
        } catch (T e10) {
            this.f22129b.a();
            L l11 = this.f22130c;
            a0 a0Var2 = a0.CLOSED;
            l11.d(a0Var2);
            this.f22132e.v(a0Var2);
            throw e10;
        }
    }

    protected void finalize() throws Throwable {
        if (z(a0.CREATED)) {
            l();
        }
        super.finalize();
    }

    public P g() {
        C1744d c1744d = new C1744d(this);
        C1759t c1759t = this.f22132e;
        if (c1759t != null) {
            c1759t.A(N.CONNECT_THREAD, c1744d);
        }
        c1744d.start();
        return this;
    }

    public P h() {
        return i(1000, null);
    }

    public P i(int i10, String str) {
        return j(i10, str, 10000L);
    }

    public P j(int i10, String str, long j10) {
        synchronized (this.f22130c) {
            try {
                int i11 = a.f22154a[this.f22130c.c().ordinal()];
                if (i11 == 1) {
                    m();
                    return this;
                }
                if (i11 != 2) {
                    return this;
                }
                this.f22130c.a(L.a.CLIENT);
                L(W.h(i10, str));
                this.f22132e.v(a0.CLOSING);
                if (j10 < 0) {
                    j10 = 10000;
                }
                U(j10);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void l() {
        a0 a0Var;
        this.f22133f.j();
        this.f22134g.j();
        Socket socketE = this.f22129b.e();
        if (socketE != null) {
            try {
                socketE.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.f22130c) {
            L l10 = this.f22130c;
            a0Var = a0.CLOSED;
            l10.d(a0Var);
        }
        this.f22132e.v(a0Var);
        this.f22132e.i(this.f22125B, this.f22126C, this.f22130c.b());
    }

    public int o() {
        return this.f22147t;
    }

    C1755o p() {
        return this.f22131d;
    }

    X q() {
        return this.f22136i;
    }

    C1759t r() {
        return this.f22132e;
    }

    Z s() {
        return this.f22137j;
    }

    AbstractC1765z t() {
        return this.f22127D;
    }

    public Socket u() {
        return this.f22129b.e();
    }

    L v() {
        return this.f22130c;
    }

    public boolean w() {
        return this.f22144q;
    }

    public boolean x() {
        return this.f22146s;
    }

    public boolean y() {
        return this.f22143p;
    }
}
