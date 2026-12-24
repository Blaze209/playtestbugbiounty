package p192m2;

import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.u;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.I;
import p037c1.S;
import p054d2.r;
import p054d2.t;

/* JADX INFO: compiled from: TsExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0715p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    public static final u f39837v = new u() { // from class: m2.I
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return J.y();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f39840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<I> f39841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C f39842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f39843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final K.c f39844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r.a f39845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray<K> f39846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SparseBooleanArray f39847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SparseBooleanArray f39848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H f39849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private G f39850m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private G1.r f39851n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f39853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f39855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private K f39856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f39857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f39858u;

    public J(int i10, r.a aVar) {
        this(1, i10, aVar, new I(0L), new C2982j(0), 112800);
    }

    private void A() {
        this.f39847j.clear();
        this.f39846i.clear();
        SparseArray<K> sparseArrayB = this.f39844g.b();
        int size = sparseArrayB.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f39846i.put(sparseArrayB.keyAt(i10), sparseArrayB.valueAt(i10));
        }
        this.f39846i.put(0, new E(new a()));
        this.f39856s = null;
    }

    private boolean B(int i10) {
        return this.f39838a == 2 || this.f39853p || !this.f39848k.get(i10, false);
    }

    static /* synthetic */ int m(J j10) {
        int i10 = j10.f39852o;
        j10.f39852o = i10 + 1;
        return i10;
    }

    private boolean w(InterfaceC0716q interfaceC0716q) {
        byte[] bArrE = this.f39842e.e();
        if (9400 - this.f39842e.f() < 188) {
            int iA = this.f39842e.a();
            if (iA > 0) {
                System.arraycopy(bArrE, this.f39842e.f(), bArrE, 0, iA);
            }
            this.f39842e.S(bArrE, iA);
        }
        while (this.f39842e.a() < 188) {
            int iG = this.f39842e.g();
            int i10 = interfaceC0716q.read(bArrE, iG, 9400 - iG);
            if (i10 == -1) {
                return false;
            }
            this.f39842e.T(iG + i10);
        }
        return true;
    }

    private int x() throws Z0.J {
        int iF = this.f39842e.f();
        int iG = this.f39842e.g();
        int iA = L.a(this.f39842e.e(), iF, iG);
        this.f39842e.U(iA);
        int i10 = iA + 188;
        if (i10 > iG) {
            int i11 = this.f39857t + (iA - iF);
            this.f39857t = i11;
            if (this.f39838a == 2 && i11 > 376) {
                throw Z0.J.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f39857t = 0;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] y() {
        return new InterfaceC0715p[]{new J(1, r.a.f30803a)};
    }

    private void z(long j10) {
        if (this.f39854q) {
            return;
        }
        this.f39854q = true;
        if (this.f39849l.b() == -9223372036854775807L) {
            this.f39851n.o(new G1.J.b(this.f39849l.b()));
            return;
        }
        G g10 = new G(this.f39849l.c(), this.f39849l.b(), j10, this.f39858u, this.f39840c);
        this.f39850m = g10;
        this.f39851n.o(g10.b());
    }

    @Override // G1.InterfaceC0715p
    public void b(G1.r rVar) {
        if ((this.f39839b & 1) == 0) {
            rVar = new t(rVar, this.f39845h);
        }
        this.f39851n = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        G g10;
        C1774a.h(this.f39838a != 2);
        int size = this.f39841d.size();
        for (int i10 = 0; i10 < size; i10++) {
            I i11 = this.f39841d.get(i10);
            boolean z10 = i11.f() == -9223372036854775807L;
            if (!z10) {
                long jD = i11.d();
                z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
            }
            if (z10) {
                i11.i(j11);
            }
        }
        if (j11 != 0 && (g10 = this.f39850m) != null) {
            g10.h(j11);
        }
        this.f39842e.Q(0);
        this.f39843f.clear();
        for (int i12 = 0; i12 < this.f39846i.size(); i12++) {
            this.f39846i.valueAt(i12).c();
        }
        this.f39857t = 0;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, G1.I i10) throws Z0.J {
        long length = interfaceC0716q.getLength();
        boolean z10 = this.f39838a == 2;
        if (this.f39853p) {
            if (length != -1 && !z10 && !this.f39849l.d()) {
                return this.f39849l.e(interfaceC0716q, i10, this.f39858u);
            }
            z(length);
            if (this.f39855r) {
                this.f39855r = false;
                c(0L, 0L);
                if (interfaceC0716q.getPosition() != 0) {
                    i10.f2722a = 0L;
                    return 1;
                }
            }
            G g10 = this.f39850m;
            if (g10 != null && g10.d()) {
                return this.f39850m.c(interfaceC0716q, i10);
            }
        }
        if (!w(interfaceC0716q)) {
            for (int i11 = 0; i11 < this.f39846i.size(); i11++) {
                K kValueAt = this.f39846i.valueAt(i11);
                if (kValueAt instanceof y) {
                    y yVar = (y) kValueAt;
                    if (yVar.d(z10)) {
                        yVar.b(new C(), 1);
                    }
                }
            }
            return -1;
        }
        int iX = x();
        int iG = this.f39842e.g();
        if (iX > iG) {
            return 0;
        }
        int iQ = this.f39842e.q();
        if ((8388608 & iQ) != 0) {
            this.f39842e.U(iX);
            return 0;
        }
        int i12 = (4194304 & iQ) != 0 ? 1 : 0;
        int i13 = (2096896 & iQ) >> 8;
        boolean z11 = (iQ & 32) != 0;
        K k10 = (iQ & 16) != 0 ? this.f39846i.get(i13) : null;
        if (k10 == null) {
            this.f39842e.U(iX);
            return 0;
        }
        if (this.f39838a != 2) {
            int i14 = iQ & 15;
            int i15 = this.f39843f.get(i13, i14 - 1);
            this.f39843f.put(i13, i14);
            if (i15 == i14) {
                this.f39842e.U(iX);
                return 0;
            }
            if (i14 != ((i15 + 1) & 15)) {
                k10.c();
            }
        }
        if (z11) {
            int iH = this.f39842e.H();
            i12 |= (this.f39842e.H() & 64) != 0 ? 2 : 0;
            this.f39842e.V(iH - 1);
        }
        boolean z12 = this.f39853p;
        if (B(i13)) {
            this.f39842e.T(iX);
            k10.b(this.f39842e, i12);
            this.f39842e.T(iG);
        }
        if (this.f39838a != 2 && !z12 && this.f39853p && length != -1) {
            this.f39855r = true;
        }
        this.f39842e.U(iX);
        return 0;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        byte[] bArrE = this.f39842e.e();
        interfaceC0716q.n(bArrE, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC0716q.j(i10);
                    return true;
                }
                if (bArrE[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public J(int i10, int i11, r.a aVar, I i12, K.c cVar, int i13) {
        this.f39844g = (K.c) C1774a.f(cVar);
        this.f39840c = i13;
        this.f39838a = i10;
        this.f39839b = i11;
        this.f39845h = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f39841d = Collections.singletonList(i12);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f39841d = arrayList;
            arrayList.add(i12);
        }
        this.f39842e = new C(new byte[9400], 0);
        this.f39847j = new SparseBooleanArray();
        this.f39848k = new SparseBooleanArray();
        this.f39846i = new SparseArray<>();
        this.f39843f = new SparseIntArray();
        this.f39849l = new H(i13);
        this.f39851n = G1.r.f2891a;
        this.f39858u = -1;
        A();
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B f39859a = new B(new byte[4]);

        public a() {
        }

        @Override // p192m2.D
        public void b(C c10) {
            if (c10.H() == 0 && (c10.H() & 128) != 0) {
                c10.V(6);
                int iA = c10.a() / 4;
                for (int i10 = 0; i10 < iA; i10++) {
                    c10.k(this.f39859a, 4);
                    int iH = this.f39859a.h(16);
                    this.f39859a.r(3);
                    if (iH == 0) {
                        this.f39859a.r(13);
                    } else {
                        int iH2 = this.f39859a.h(13);
                        if (J.this.f39846i.get(iH2) == null) {
                            J.this.f39846i.put(iH2, new E(J.this.new b(iH2)));
                            J.m(J.this);
                        }
                    }
                }
                if (J.this.f39838a != 2) {
                    J.this.f39846i.remove(0);
                }
            }
        }

        @Override // p192m2.D
        public void a(I i10, G1.r rVar, K.d dVar) {
        }
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class b implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B f39861a = new B(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<K> f39862b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f39863c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f39864d;

        public b(int i10) {
            this.f39864d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        private K.b c(C c10, int i10) {
            int i11;
            int iF = c10.f();
            int i12 = iF + i10;
            int i13 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iH = 0;
            while (c10.f() < i12) {
                int iH2 = c10.H();
                int iF2 = c10.f() + c10.H();
                if (iF2 > i12) {
                    break;
                }
                if (iH2 == 5) {
                    long J10 = c10.J();
                    if (J10 == 1094921523) {
                        i13 = 129;
                    } else if (J10 == 1161904947) {
                        i13 = 135;
                    } else if (J10 == 1094921524) {
                        i13 = 172;
                    } else if (J10 == 1212503619) {
                        i13 = 36;
                    }
                } else if (iH2 == 106) {
                    i13 = 129;
                } else if (iH2 == 122) {
                    i13 = 135;
                } else if (iH2 == 127) {
                    int iH3 = c10.H();
                    if (iH3 == 21) {
                        i13 = 172;
                    } else if (iH3 == 14) {
                        i13 = 136;
                    } else if (iH3 == 33) {
                        i13 = 139;
                    }
                } else {
                    if (iH2 == 123) {
                        i11 = 138;
                    } else if (iH2 == 10) {
                        String strTrim = c10.E(3).trim();
                        iH = c10.H();
                        str = strTrim;
                    } else if (iH2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (c10.f() < iF2) {
                            String strTrim2 = c10.E(3).trim();
                            int iH4 = c10.H();
                            byte[] bArr = new byte[4];
                            c10.l(bArr, 0, 4);
                            arrayList2.add(new K.a(strTrim2, iH4, bArr));
                        }
                        arrayList = arrayList2;
                        i13 = 89;
                    } else if (iH2 == 111) {
                        i11 = 257;
                    }
                    i13 = i11;
                }
                c10.V(iF2 - c10.f());
            }
            c10.U(i12);
            return new K.b(i13, str, iH, arrayList, Arrays.copyOfRange(c10.e(), iF, i12));
        }

        @Override // p192m2.D
        public void b(C c10) {
            I i10;
            if (c10.H() != 2) {
                return;
            }
            if (J.this.f39838a == 1 || J.this.f39838a == 2 || J.this.f39852o == 1) {
                i10 = (I) J.this.f39841d.get(0);
            } else {
                i10 = new I(((I) J.this.f39841d.get(0)).d());
                J.this.f39841d.add(i10);
            }
            if ((c10.H() & 128) == 0) {
                return;
            }
            c10.V(1);
            int iN = c10.N();
            int i11 = 3;
            c10.V(3);
            c10.k(this.f39861a, 2);
            this.f39861a.r(3);
            int i12 = 13;
            J.this.f39858u = this.f39861a.h(13);
            c10.k(this.f39861a, 2);
            int i13 = 4;
            this.f39861a.r(4);
            c10.V(this.f39861a.h(12));
            if (J.this.f39838a == 2 && J.this.f39856s == null) {
                K.b bVar = new K.b(21, null, 0, null, S.f22452f);
                J j10 = J.this;
                j10.f39856s = j10.f39844g.a(21, bVar);
                if (J.this.f39856s != null) {
                    J.this.f39856s.a(i10, J.this.f39851n, new K.d(iN, 21, 8192));
                }
            }
            this.f39862b.clear();
            this.f39863c.clear();
            int iA = c10.a();
            while (iA > 0) {
                c10.k(this.f39861a, 5);
                int iH = this.f39861a.h(8);
                this.f39861a.r(i11);
                int iH2 = this.f39861a.h(i12);
                this.f39861a.r(i13);
                int iH3 = this.f39861a.h(12);
                K.b bVarC = c(c10, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.f39869a;
                }
                iA -= iH3 + 5;
                int i14 = J.this.f39838a == 2 ? iH : iH2;
                if (!J.this.f39847j.get(i14)) {
                    K kA = (J.this.f39838a == 2 && iH == 21) ? J.this.f39856s : J.this.f39844g.a(iH, bVarC);
                    if (J.this.f39838a != 2 || iH2 < this.f39863c.get(i14, 8192)) {
                        this.f39863c.put(i14, iH2);
                        this.f39862b.put(i14, kA);
                    }
                }
                i11 = 3;
                i13 = 4;
                i12 = 13;
            }
            int size = this.f39863c.size();
            for (int i15 = 0; i15 < size; i15++) {
                int iKeyAt = this.f39863c.keyAt(i15);
                int iValueAt = this.f39863c.valueAt(i15);
                J.this.f39847j.put(iKeyAt, true);
                J.this.f39848k.put(iValueAt, true);
                K kValueAt = this.f39862b.valueAt(i15);
                if (kValueAt != null) {
                    if (kValueAt != J.this.f39856s) {
                        kValueAt.a(i10, J.this.f39851n, new K.d(iN, iKeyAt, 8192));
                    }
                    J.this.f39846i.put(iValueAt, kValueAt);
                }
            }
            if (J.this.f39838a == 2) {
                if (J.this.f39853p) {
                    return;
                }
                J.this.f39851n.g();
                J.this.f39852o = 0;
                J.this.f39853p = true;
                return;
            }
            J.this.f39846i.remove(this.f39864d);
            J j11 = J.this;
            j11.f39852o = j11.f39838a == 1 ? 0 : J.this.f39852o - 1;
            if (J.this.f39852o == 0) {
                J.this.f39851n.g();
                J.this.f39853p = true;
            }
        }

        @Override // p192m2.D
        public void a(I i10, G1.r rVar, K.d dVar) {
        }
    }
}
