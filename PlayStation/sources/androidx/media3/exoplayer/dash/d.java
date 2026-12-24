package androidx.media3.exoplayer.dash;

import B1.z;
import C1.k;
import C1.m;
import G1.C0706g;
import T8.A;
import Z0.C1276u;
import Z0.I;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;
import p037c1.K;
import p037c1.S;
import p054d2.r;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.o;
import p085f1.y;
import p146j1.w;
import p161k1.B1;
import p191m1.h;
import p206n1.i;
import p206n1.j;
import p356x1.C3262b;
import p386z1.g;
import p386z1.l;
import p386z1.n;

/* JADX INFO: compiled from: DefaultDashChunkSource.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.media3.exoplayer.dash.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f17701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p191m1.b f17702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f17703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2176g f17705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f17707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f.c f17708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C1.e f17709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final b[] f17710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private z f17711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p206n1.c f17712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f17714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f17716p = -9223372036854775807L;

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    public static final class a implements androidx.media3.exoplayer.dash.a.InterfaceC0232a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2176g.a f17717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z1.f.a f17719c;

        public a(InterfaceC2176g.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0232a
        public C1276u c(C1276u c1276u) {
            return this.f17719c.c(c1276u);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0232a
        public androidx.media3.exoplayer.dash.a d(m mVar, p206n1.c cVar, p191m1.b bVar, int i10, int[] iArr, z zVar, int i11, long j10, boolean z10, List<C1276u> list, f.c cVar2, H h10, B1 b10, C1.e eVar) {
            InterfaceC2176g interfaceC2176gA = this.f17717a.a();
            if (h10 != null) {
                interfaceC2176gA.k(h10);
            }
            return new d(this.f17719c, mVar, cVar, bVar, i10, iArr, zVar, i11, interfaceC2176gA, j10, this.f17718b, z10, list, cVar2, b10, eVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0232a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a b(boolean z10) {
            this.f17719c.b(z10);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0232a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a a(r.a aVar) {
            this.f17719c.a(aVar);
            return this;
        }

        public a(InterfaceC2176g.a aVar, int i10) {
            this(p386z1.d.f50384C, aVar, i10);
        }

        public a(z1.f.a aVar, InterfaceC2176g.a aVar2, int i10) {
            this.f17719c = aVar;
            this.f17717a = aVar2;
            this.f17718b = i10;
        }
    }

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p386z1.f f17720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f17721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p206n1.b f17722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p191m1.f f17723d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f17724e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f17725f;

        b(long j10, j jVar, p206n1.b bVar, p386z1.f fVar, long j11, p191m1.f fVar2) {
            this.f17724e = j10;
            this.f17721b = jVar;
            this.f17722c = bVar;
            this.f17725f = j11;
            this.f17720a = fVar;
            this.f17723d = fVar2;
        }

        b b(long j10, j jVar) throws C3262b {
            long jF;
            p191m1.f fVarL = this.f17721b.l();
            p191m1.f fVarL2 = jVar.l();
            if (fVarL == null) {
                return new b(j10, jVar, this.f17722c, this.f17720a, this.f17725f, fVarL);
            }
            if (!fVarL.g()) {
                return new b(j10, jVar, this.f17722c, this.f17720a, this.f17725f, fVarL2);
            }
            long jI = fVarL.i(j10);
            if (jI == 0) {
                return new b(j10, jVar, this.f17722c, this.f17720a, this.f17725f, fVarL2);
            }
            C1774a.j(fVarL2);
            long jH = fVarL.h();
            long jA = fVarL.a(jH);
            long jF2 = jI + jH;
            long j11 = jF2 - 1;
            long jA2 = fVarL.a(j11) + fVarL.b(j11, j10);
            long jH2 = fVarL2.h();
            long jA3 = fVarL2.a(jH2);
            long j12 = this.f17725f;
            if (jA2 == jA3) {
                jF = j12 + (jF2 - jH2);
            } else {
                if (jA2 < jA3) {
                    throw new C3262b();
                }
                if (jA3 < jA) {
                    jF = j12 - (fVarL2.f(jA, j10) - jH);
                } else {
                    jF2 = fVarL.f(jA3, j10);
                    jF = j12 + (jF2 - jH2);
                }
            }
            return new b(j10, jVar, this.f17722c, this.f17720a, jF, fVarL2);
        }

        b c(p191m1.f fVar) {
            return new b(this.f17724e, this.f17721b, this.f17722c, this.f17720a, this.f17725f, fVar);
        }

        b d(p206n1.b bVar) {
            return new b(this.f17724e, this.f17721b, bVar, this.f17720a, this.f17725f, this.f17723d);
        }

        public long e(long j10) {
            return ((p191m1.f) C1774a.j(this.f17723d)).c(this.f17724e, j10) + this.f17725f;
        }

        public long f() {
            return ((p191m1.f) C1774a.j(this.f17723d)).h() + this.f17725f;
        }

        public long g(long j10) {
            return (e(j10) + ((p191m1.f) C1774a.j(this.f17723d)).j(this.f17724e, j10)) - 1;
        }

        public long h() {
            return ((p191m1.f) C1774a.j(this.f17723d)).i(this.f17724e);
        }

        public long i(long j10) {
            return k(j10) + ((p191m1.f) C1774a.j(this.f17723d)).b(j10 - this.f17725f, this.f17724e);
        }

        public long j(long j10) {
            return ((p191m1.f) C1774a.j(this.f17723d)).f(j10, this.f17724e) + this.f17725f;
        }

        public long k(long j10) {
            return ((p191m1.f) C1774a.j(this.f17723d)).a(j10 - this.f17725f);
        }

        public i l(long j10) {
            return ((p191m1.f) C1774a.j(this.f17723d)).e(j10 - this.f17725f);
        }

        public boolean m(long j10, long j11) {
            return ((p191m1.f) C1774a.j(this.f17723d)).g() || j11 == -9223372036854775807L || i(j10) <= j11;
        }
    }

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    protected static final class c extends p386z1.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f17726e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f17727f;

        public c(b bVar, long j10, long j11, long j12) {
            super(j10, j11);
            this.f17726e = bVar;
            this.f17727f = j12;
        }

        @Override // p386z1.n
        public long a() {
            c();
            return this.f17726e.k(d());
        }

        @Override // p386z1.n
        public long b() {
            c();
            return this.f17726e.i(d());
        }
    }

    public d(z1.f.a aVar, m mVar, p206n1.c cVar, p191m1.b bVar, int i10, int[] iArr, z zVar, int i11, InterfaceC2176g interfaceC2176g, long j10, int i12, boolean z10, List<C1276u> list, f.c cVar2, B1 b10, C1.e eVar) {
        this.f17701a = mVar;
        this.f17712l = cVar;
        this.f17702b = bVar;
        this.f17703c = iArr;
        this.f17711k = zVar;
        this.f17704d = i11;
        this.f17705e = interfaceC2176g;
        this.f17713m = i10;
        this.f17706f = j10;
        this.f17707g = i12;
        this.f17708h = cVar2;
        this.f17709i = eVar;
        long jG = cVar.g(i10);
        ArrayList<j> arrayListO = o();
        this.f17710j = new b[zVar.length()];
        int i13 = 0;
        while (i13 < this.f17710j.length) {
            j jVar = arrayListO.get(zVar.i(i13));
            p206n1.b bVarJ = bVar.j(jVar.f40565c);
            int i14 = i13;
            this.f17710j[i14] = new b(jG, jVar, bVarJ == null ? jVar.f40565c.get(0) : bVarJ, aVar.d(i11, jVar.f40564b, z10, list, cVar2, b10), 0L, jVar.l());
            i13 = i14 + 1;
        }
    }

    private k.a k(z zVar, List<p206n1.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = zVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (zVar.b(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        int iF = p191m1.b.f(list);
        return new k.a(iF, iF - this.f17702b.g(list), length, i10);
    }

    private long l(long j10, long j11) {
        if (!this.f17712l.f40517d || this.f17710j[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(n(j10), this.f17710j[0].i(this.f17710j[0].g(j10))) - j11);
    }

    private Pair<String, String> m(long j10, i iVar, b bVar) {
        long j11 = j10 + 1;
        if (j11 >= bVar.h()) {
            return null;
        }
        i iVarL = bVar.l(j11);
        String strA = K.a(iVar.b(bVar.f17722c.f40510a), iVarL.b(bVar.f17722c.f40510a));
        String str = iVarL.f40559a + "-";
        if (iVarL.f40560b != -1) {
            str = str + (iVarL.f40559a + iVarL.f40560b);
        }
        return new Pair<>(strA, str);
    }

    private long n(long j10) {
        p206n1.c cVar = this.f17712l;
        long j11 = cVar.f40514a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 - S.c1(j11 + cVar.d(this.f17713m).f40550b);
    }

    private ArrayList<j> o() {
        List<p206n1.a> list = this.f17712l.d(this.f17713m).f40551c;
        ArrayList<j> arrayList = new ArrayList<>();
        for (int i10 : this.f17703c) {
            arrayList.addAll(list.get(i10).f40506c);
        }
        return arrayList;
    }

    private long p(b bVar, p386z1.m mVar, long j10, long j11, long j12) {
        return mVar != null ? mVar.g() : S.t(bVar.j(j10), j11, j12);
    }

    private b s(int i10) {
        b bVar = this.f17710j[i10];
        p206n1.b bVarJ = this.f17702b.j(bVar.f17721b.f40565c);
        if (bVarJ == null || bVarJ.equals(bVar.f17722c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.f17710j[i10] = bVarD;
        return bVarD;
    }

    @Override // p386z1.i
    public void a() throws IOException {
        IOException iOException = this.f17714n;
        if (iOException != null) {
            throw iOException;
        }
        this.f17701a.a();
    }

    @Override // p386z1.i
    public long b(long j10, w wVar) {
        for (b bVar : this.f17710j) {
            if (bVar.f17723d != null) {
                long jH = bVar.h();
                if (jH != 0) {
                    long j11 = bVar.j(j10);
                    long jK = bVar.k(j11);
                    return wVar.a(j10, jK, (jK >= j10 || (jH != -1 && j11 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j11 + 1));
                }
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void c(z zVar) {
        this.f17711k = zVar;
    }

    @Override // p386z1.i
    public boolean d(p386z1.e eVar, boolean z10, k.c cVar, k kVar) {
        k.b bVarB;
        if (!z10) {
            return false;
        }
        f.c cVar2 = this.f17708h;
        if (cVar2 != null && cVar2.j(eVar)) {
            return true;
        }
        if (!this.f17712l.f40517d && (eVar instanceof p386z1.m)) {
            IOException iOException = cVar.f1222c;
            if ((iOException instanceof y) && ((y) iOException).f32477w == 404) {
                b bVar = this.f17710j[this.f17711k.d(eVar.f50407d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((p386z1.m) eVar).g() > (bVar.f() + jH) - 1) {
                        this.f17715o = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.f17710j[this.f17711k.d(eVar.f50407d)];
        p206n1.b bVarJ = this.f17702b.j(bVar2.f17721b.f40565c);
        if (bVarJ != null && !bVar2.f17722c.equals(bVarJ)) {
            return true;
        }
        k.a aVarK = k(this.f17711k, bVar2.f17721b.f40565c);
        if ((!aVarK.a(2) && !aVarK.a(1)) || (bVarB = kVar.b(aVarK, cVar)) == null || !aVarK.a(bVarB.f1218a)) {
            return false;
        }
        int i10 = bVarB.f1218a;
        if (i10 == 2) {
            z zVar = this.f17711k;
            return zVar.o(zVar.d(eVar.f50407d), bVarB.f1219b);
        }
        if (i10 != 1) {
            return false;
        }
        this.f17702b.e(bVar2.f17722c, bVarB.f1219b);
        return true;
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void e(p206n1.c cVar, int i10) {
        try {
            this.f17712l = cVar;
            this.f17713m = i10;
            long jG = cVar.g(i10);
            ArrayList<j> arrayListO = o();
            for (int i11 = 0; i11 < this.f17710j.length; i11++) {
                j jVar = arrayListO.get(this.f17711k.i(i11));
                b[] bVarArr = this.f17710j;
                bVarArr[i11] = bVarArr[i11].b(jG, jVar);
            }
        } catch (C3262b e10) {
            this.f17714n = e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Code duplicated, block: B:60:0x019d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01da  */
    @Override // p386z1.i
    public void f(X x10, long j10, List<? extends p386z1.m> list, g gVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        long jE;
        long jG;
        boolean z13;
        long jP;
        long jI;
        boolean z14;
        int i10;
        int i11;
        n[] nVarArr;
        long j11;
        long j12;
        if (this.f17714n != null) {
            return;
        }
        long j13 = x10.f17518a;
        long j14 = j10 - j13;
        long jC1 = S.c1(this.f17712l.f40514a) + S.c1(this.f17712l.d(this.f17713m).f40550b) + j10;
        f.c cVar = this.f17708h;
        if (cVar == null || !cVar.h(jC1)) {
            long jC2 = S.c1(S.n0(this.f17706f));
            long jN = n(jC2);
            p386z1.m mVar = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = this.f17711k.length();
            n[] nVarArr2 = new n[length];
            int i12 = 0;
            while (i12 < length) {
                b bVar = this.f17710j[i12];
                if (bVar.f17723d == null) {
                    nVarArr2[i12] = n.f50456a;
                    i10 = i12;
                    i11 = length;
                    nVarArr = nVarArr2;
                    j11 = j14;
                    j12 = jC2;
                } else {
                    long jE2 = bVar.e(jC2);
                    long jG2 = bVar.g(jC2);
                    i10 = i12;
                    i11 = length;
                    nVarArr = nVarArr2;
                    j11 = j14;
                    j12 = jC2;
                    long jP2 = p(bVar, mVar, j10, jE2, jG2);
                    if (jP2 < jE2) {
                        nVarArr[i10] = n.f50456a;
                    } else {
                        nVarArr[i10] = new c(s(i10), jP2, jG2, jN);
                    }
                }
                i12 = i10 + 1;
                jC2 = j12;
                length = i11;
                nVarArr2 = nVarArr;
                j14 = j11;
            }
            long j15 = j14;
            long j16 = jC2;
            this.f17711k.c(j13, j15, l(j16, j13), list, nVarArr2);
            int iF = this.f17711k.f();
            C1.f.C0018f c0018f = this.f17709i == null ? null : new C1.f.C0018f(this.f17709i, this.f17711k, Math.max(0L, j15), x10.f17519b, "d", this.f17712l.f40517d, x10.b(this.f17716p), list.isEmpty());
            this.f17716p = SystemClock.elapsedRealtime();
            b bVarS = s(iF);
            p386z1.f fVar = bVarS.f17720a;
            if (fVar != null) {
                j jVar = bVarS.f17721b;
                i iVarN = fVar.b() == null ? jVar.n() : null;
                i iVarM = bVarS.f17723d == null ? jVar.m() : null;
                if (iVarN != null || iVarM != null) {
                    gVar.f50413a = q(bVarS, this.f17705e, this.f17711k.m(), this.f17711k.n(), this.f17711k.q(), iVarN, iVarM, c0018f);
                    return;
                }
            }
            long j17 = bVarS.f17724e;
            p206n1.c cVar2 = this.f17712l;
            if (cVar2.f40517d) {
                z10 = true;
                if (this.f17713m == cVar2.e() - 1) {
                    z11 = true;
                }
                if (z11 || j17 != -9223372036854775807L) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                if (bVarS.h() == 0) {
                    gVar.f50414b = z12;
                    return;
                }
                jE = bVarS.e(j16);
                jG = bVarS.g(j16);
                if (z11) {
                    jI = bVarS.i(jG);
                    if (jI + (jI - bVarS.k(jG)) >= j17) {
                        z14 = z10;
                    } else {
                        z14 = false;
                    }
                    z12 &= z14;
                }
                z13 = z12;
                jP = p(bVarS, mVar, j10, jE, jG);
                if (jP < jE) {
                    this.f17714n = new C3262b();
                }
                if (jP <= jG || (this.f17715o && jP >= jG)) {
                    gVar.f50414b = z13;
                }
                if (z13 && bVarS.k(jP) >= j17) {
                    gVar.f50414b = true;
                    return;
                }
                int iMin = (int) Math.min(this.f17707g, (jG - jP) + 1);
                if (j17 != -9223372036854775807L) {
                    while (iMin > 1 && bVarS.k((((long) iMin) + jP) - 1) >= j17) {
                        iMin--;
                    }
                }
                gVar.f50413a = r(bVarS, this.f17705e, this.f17704d, this.f17711k.m(), this.f17711k.n(), this.f17711k.q(), jP, iMin, list.isEmpty() ? j10 : -9223372036854775807L, jN, c0018f);
                return;
            }
            z10 = true;
            z11 = false;
            if (z11) {
                z12 = z10;
            } else {
                z12 = z10;
            }
            if (bVarS.h() == 0) {
                gVar.f50414b = z12;
                return;
            }
            jE = bVarS.e(j16);
            jG = bVarS.g(j16);
            if (z11) {
                jI = bVarS.i(jG);
                if (jI + (jI - bVarS.k(jG)) >= j17) {
                    z14 = z10;
                } else {
                    z14 = false;
                }
                z12 &= z14;
            }
            z13 = z12;
            jP = p(bVarS, mVar, j10, jE, jG);
            if (jP < jE) {
                this.f17714n = new C3262b();
            } else {
                if (jP <= jG) {
                }
                gVar.f50414b = z13;
            }
        }
    }

    @Override // p386z1.i
    public void g(p386z1.e eVar) {
        C0706g c0706gD;
        if (eVar instanceof l) {
            int iD = this.f17711k.d(((l) eVar).f50407d);
            b bVar = this.f17710j[iD];
            if (bVar.f17723d == null && (c0706gD = ((p386z1.f) C1774a.j(bVar.f17720a)).d()) != null) {
                this.f17710j[iD] = bVar.c(new h(c0706gD, bVar.f17721b.f40566d));
            }
        }
        f.c cVar = this.f17708h;
        if (cVar != null) {
            cVar.i(eVar);
        }
    }

    @Override // p386z1.i
    public boolean i(long j10, p386z1.e eVar, List<? extends p386z1.m> list) {
        if (this.f17714n != null) {
            return false;
        }
        return this.f17711k.k(j10, eVar, list);
    }

    @Override // p386z1.i
    public int j(long j10, List<? extends p386z1.m> list) {
        return (this.f17714n != null || this.f17711k.length() < 2) ? list.size() : this.f17711k.j(j10, list);
    }

    protected p386z1.e q(b bVar, InterfaceC2176g interfaceC2176g, C1276u c1276u, int i10, Object obj, i iVar, i iVar2, C1.f.C0018f c0018f) {
        j jVar = bVar.f17721b;
        if (iVar != null) {
            i iVarA = iVar.a(iVar2, bVar.f17722c.f40510a);
            if (iVarA != null) {
                iVar = iVarA;
            }
        } else {
            iVar = (i) C1774a.f(iVar2);
        }
        o oVarA = p191m1.g.a(jVar, bVar.f17722c.f40510a, iVar, 0, A.k());
        if (c0018f != null) {
            oVarA = c0018f.g("i").a().a(oVarA);
        }
        return new l(interfaceC2176g, oVarA, c1276u, i10, obj, bVar.f17720a);
    }

    protected p386z1.e r(b bVar, InterfaceC2176g interfaceC2176g, int i10, C1276u c1276u, int i11, Object obj, long j10, int i12, long j11, long j12, C1.f.C0018f c0018f) {
        o oVarA;
        j jVar = bVar.f17721b;
        long jK = bVar.k(j10);
        i iVarL = bVar.l(j10);
        if (bVar.f17720a == null) {
            long jI = bVar.i(j10);
            o oVarA2 = p191m1.g.a(jVar, bVar.f17722c.f40510a, iVarL, bVar.m(j10, j12) ? 0 : 8, A.k());
            if (c0018f != null) {
                c0018f.d(jI - jK).g(C1.f.C0018f.c(this.f17711k));
                Pair<String, String> pairM = m(j10, iVarL, bVar);
                if (pairM != null) {
                    c0018f.e((String) pairM.first).f((String) pairM.second);
                }
                oVarA = c0018f.a().a(oVarA2);
            } else {
                oVarA = oVarA2;
            }
            return new p386z1.o(interfaceC2176g, oVarA, c1276u, i11, obj, jK, jI, j10, i10, c1276u);
        }
        int i13 = 1;
        int i14 = 1;
        while (i13 < i12) {
            i iVarA = iVarL.a(bVar.l(((long) i13) + j10), bVar.f17722c.f40510a);
            if (iVarA == null) {
                break;
            }
            i14++;
            i13++;
            iVarL = iVarA;
        }
        long j13 = (((long) i14) + j10) - 1;
        long jI2 = bVar.i(j13);
        long j14 = bVar.f17724e;
        long j15 = -9223372036854775807L;
        if (j14 != -9223372036854775807L && j14 <= jI2) {
            j15 = j14;
        }
        o oVarA3 = p191m1.g.a(jVar, bVar.f17722c.f40510a, iVarL, bVar.m(j13, j12) ? 0 : 8, A.k());
        if (c0018f != null) {
            c0018f.d(jI2 - jK).g(C1.f.C0018f.c(this.f17711k));
            Pair<String, String> pairM2 = m(j10, iVarL, bVar);
            if (pairM2 != null) {
                c0018f.e((String) pairM2.first).f((String) pairM2.second);
            }
            oVarA3 = c0018f.a().a(oVarA3);
        }
        o oVar = oVarA3;
        long j16 = -jVar.f40566d;
        if (I.p(c1276u.f12337n)) {
            j16 += jK;
        }
        return new p386z1.j(interfaceC2176g, oVar, c1276u, i11, obj, jK, jI2, j11, j15, j10, i14, j16, bVar.f17720a);
    }

    @Override // p386z1.i
    public void release() {
        for (b bVar : this.f17710j) {
            p386z1.f fVar = bVar.f17720a;
            if (fVar != null) {
                fVar.release();
            }
        }
    }
}
