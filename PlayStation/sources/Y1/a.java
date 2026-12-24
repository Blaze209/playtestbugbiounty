package Y1;

import G1.InterfaceC0716q;
import Z0.J;
import java.util.ArrayDeque;
import p037c1.C1774a;

/* JADX INFO: compiled from: DefaultEbmlReader.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f10931a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f10932b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f10933c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Y1.b f10934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f10937g;

    /* JADX INFO: compiled from: DefaultEbmlReader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f10939b;

        private b(int i10, long j10) {
            this.f10938a = i10;
            this.f10939b = j10;
        }
    }

    private long c(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.i();
        while (true) {
            interfaceC0716q.n(this.f10931a, 0, 4);
            int iC = g.c(this.f10931a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f10931a, iC, false);
                if (this.f10934d.c(iA)) {
                    interfaceC0716q.j(iC);
                    return iA;
                }
            }
            interfaceC0716q.j(1);
        }
    }

    private double d(InterfaceC0716q interfaceC0716q, int i10) {
        long jE = e(interfaceC0716q, i10);
        return i10 == 4 ? Float.intBitsToFloat((int) jE) : Double.longBitsToDouble(jE);
    }

    private long e(InterfaceC0716q interfaceC0716q, int i10) {
        interfaceC0716q.readFully(this.f10931a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f10931a[i11] & 255));
        }
        return j10;
    }

    private static String f(InterfaceC0716q interfaceC0716q, int i10) {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        interfaceC0716q.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // Y1.c
    public boolean a(InterfaceC0716q interfaceC0716q) throws J {
        C1774a.j(this.f10934d);
        while (true) {
            b bVarPeek = this.f10932b.peek();
            if (bVarPeek != null && interfaceC0716q.getPosition() >= bVarPeek.f10939b) {
                this.f10934d.a(this.f10932b.pop().f10938a);
                return true;
            }
            if (this.f10935e == 0) {
                long jD = this.f10933c.d(interfaceC0716q, true, false, 4);
                if (jD == -2) {
                    jD = c(interfaceC0716q);
                }
                if (jD == -1) {
                    return false;
                }
                this.f10936f = (int) jD;
                this.f10935e = 1;
            }
            if (this.f10935e == 1) {
                this.f10937g = this.f10933c.d(interfaceC0716q, false, true, 8);
                this.f10935e = 2;
            }
            int iB = this.f10934d.b(this.f10936f);
            if (iB != 0) {
                if (iB == 1) {
                    long position = interfaceC0716q.getPosition();
                    this.f10932b.push(new b(this.f10936f, this.f10937g + position));
                    this.f10934d.g(this.f10936f, position, this.f10937g);
                    this.f10935e = 0;
                    return true;
                }
                if (iB == 2) {
                    long j10 = this.f10937g;
                    if (j10 <= 8) {
                        this.f10934d.h(this.f10936f, e(interfaceC0716q, (int) j10));
                        this.f10935e = 0;
                        return true;
                    }
                    throw J.a("Invalid integer size: " + this.f10937g, null);
                }
                if (iB == 3) {
                    long j11 = this.f10937g;
                    if (j11 <= 2147483647L) {
                        this.f10934d.d(this.f10936f, f(interfaceC0716q, (int) j11));
                        this.f10935e = 0;
                        return true;
                    }
                    throw J.a("String element size: " + this.f10937g, null);
                }
                if (iB == 4) {
                    this.f10934d.f(this.f10936f, (int) this.f10937g, interfaceC0716q);
                    this.f10935e = 0;
                    return true;
                }
                if (iB != 5) {
                    throw J.a("Invalid element type " + iB, null);
                }
                long j12 = this.f10937g;
                if (j12 == 4 || j12 == 8) {
                    this.f10934d.e(this.f10936f, d(interfaceC0716q, (int) j12));
                    this.f10935e = 0;
                    return true;
                }
                throw J.a("Invalid float size: " + this.f10937g, null);
            }
            interfaceC0716q.j((int) this.f10937g);
            this.f10935e = 0;
        }
    }

    @Override // Y1.c
    public void b(Y1.b bVar) {
        this.f10934d = bVar;
    }

    @Override // Y1.c
    public void reset() {
        this.f10935e = 0;
        this.f10932b.clear();
        this.f10933c.e();
    }
}
