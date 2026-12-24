package androidx.media3.exoplayer.hls;

import B1.AbstractC0687c;
import B1.z;
import T8.AbstractC1093y;
import T8.D;
import Z0.C1276u;
import Z0.I;
import Z0.a0;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p037c1.C1774a;
import p037c1.K;
import p037c1.S;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.o;
import p146j1.w;
import p161k1.B1;
import p356x1.C3262b;
import p386z1.m;
import p386z1.n;

/* JADX INFO: compiled from: HlsChunkSource.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p236p1.e f17858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2176g f17859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2176g f17860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p236p1.j f17861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f17862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1276u[] f17863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p251q1.k f17864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a0 f17865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<C1276u> f17866i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B1 f17868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C1.e f17869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f17870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17871n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private IOException f17873p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f17874q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private z f17876s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f17878u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f17879v = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.b f17867j = new androidx.media3.exoplayer.hls.b(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f17872o = S.f22452f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f17877t = -9223372036854775807L;

    /* JADX INFO: compiled from: HlsChunkSource.java */
    private static final class a extends p386z1.k {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f17880l;

        public a(InterfaceC2176g interfaceC2176g, o oVar, C1276u c1276u, int i10, Object obj, byte[] bArr) {
            super(interfaceC2176g, oVar, 3, c1276u, i10, obj, bArr);
        }

        @Override // p386z1.k
        protected void g(byte[] bArr, int i10) {
            this.f17880l = Arrays.copyOf(bArr, i10);
        }

        public byte[] j() {
            return this.f17880l;
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p386z1.e f17881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f17882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f17883c;

        public b() {
            a();
        }

        public void a() {
            this.f17881a = null;
            this.f17882b = false;
            this.f17883c = null;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HlsChunkSource.java */
    static final class C0233c extends p386z1.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<q1.f.e> f17884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f17885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f17886g;

        public C0233c(String str, long j10, List<q1.f.e> list) {
            super(0L, list.size() - 1);
            this.f17886g = str;
            this.f17885f = j10;
            this.f17884e = list;
        }

        @Override // p386z1.n
        public long a() {
            c();
            return this.f17885f + this.f17884e.get((int) d()).f44673x;
        }

        @Override // p386z1.n
        public long b() {
            c();
            q1.f.e eVar = this.f17884e.get((int) d());
            return this.f17885f + eVar.f44673x + eVar.f44671v;
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    private static final class d extends AbstractC0687c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f17887h;

        public d(a0 a0Var, int[] iArr) {
            super(a0Var, iArr);
            this.f17887h = d(a0Var.c(iArr[0]));
        }

        @Override // B1.z
        public void c(long j10, long j11, long j12, List<? extends m> list, n[] nVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (b(this.f17887h, jElapsedRealtime)) {
                for (int i10 = this.f762b - 1; i10 >= 0; i10--) {
                    if (!b(i10, jElapsedRealtime)) {
                        this.f17887h = i10;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // B1.z
        public int f() {
            return this.f17887h;
        }

        @Override // B1.z
        public int n() {
            return 0;
        }

        @Override // B1.z
        public Object q() {
            return null;
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q1.f.e f17888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f17889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f17891d;

        public e(q1.f.e eVar, long j10, int i10) {
            this.f17888a = eVar;
            this.f17889b = j10;
            this.f17890c = i10;
            this.f17891d = (eVar instanceof q1.f.b) && ((q1.f.b) eVar).f44659F;
        }
    }

    public c(p236p1.e eVar, p251q1.k kVar, Uri[] uriArr, C1276u[] c1276uArr, p236p1.d dVar, H h10, p236p1.j jVar, long j10, List<C1276u> list, B1 b10, C1.e eVar2) {
        this.f17858a = eVar;
        this.f17864g = kVar;
        this.f17862e = uriArr;
        this.f17863f = c1276uArr;
        this.f17861d = jVar;
        this.f17870m = j10;
        this.f17866i = list;
        this.f17868k = b10;
        this.f17869l = eVar2;
        InterfaceC2176g interfaceC2176gA = dVar.a(1);
        this.f17859b = interfaceC2176gA;
        if (h10 != null) {
            interfaceC2176gA.k(h10);
        }
        this.f17860c = dVar.a(3);
        this.f17865h = new a0(c1276uArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((c1276uArr[i10].f12329f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        this.f17876s = new d(this.f17865h, W8.f.m(arrayList));
    }

    private void b() {
        this.f17864g.b(this.f17862e[this.f17876s.l()]);
    }

    private static Uri e(p251q1.f fVar, q1.f.e eVar) {
        String str;
        if (eVar == null || (str = eVar.f44675z) == null) {
            return null;
        }
        return K.f(fVar.f44702a, str);
    }

    private boolean f() {
        C1276u c1276uC = this.f17865h.c(this.f17876s.f());
        return (I.c(c1276uC.f12333j) == null || I.n(c1276uC.f12333j) == null) ? false : true;
    }

    private Pair<Long, Integer> h(androidx.media3.exoplayer.hls.e eVar, boolean z10, p251q1.f fVar, long j10, long j11) {
        int i10 = -1;
        if (eVar != null && !z10) {
            if (!eVar.h()) {
                return new Pair<>(Long.valueOf(eVar.f50455j), Integer.valueOf(eVar.f17912o));
            }
            Long lValueOf = Long.valueOf(eVar.f17912o == -1 ? eVar.g() : eVar.f50455j);
            int i11 = eVar.f17912o;
            return new Pair<>(lValueOf, Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j12 = fVar.f44656u + j10;
        if (eVar != null && !this.f17875r) {
            j11 = eVar.f50410g;
        }
        if (!fVar.f44650o && j11 >= j12) {
            return new Pair<>(Long.valueOf(fVar.f44646k + ((long) fVar.f44653r.size())), -1);
        }
        long j13 = j11 - j10;
        int i12 = S.i(fVar.f44653r, Long.valueOf(j13), true, !this.f17864g.e() || eVar == null);
        long j14 = ((long) i12) + fVar.f44646k;
        if (i12 >= 0) {
            q1.f.d dVar = fVar.f44653r.get(i12);
            List<q1.f.b> list = j13 < dVar.f44673x + dVar.f44671v ? dVar.f44664F : fVar.f44654s;
            for (int i13 = 0; i13 < list.size(); i13++) {
                q1.f.b bVar = list.get(i13);
                if (j13 < bVar.f44673x + bVar.f44671v) {
                    if (!bVar.f44658E) {
                        break;
                    }
                    j14 += list == fVar.f44654s ? 1L : 0L;
                    i10 = i13;
                    break;
                }
            }
        }
        return new Pair<>(Long.valueOf(j14), Integer.valueOf(i10));
    }

    private static e i(p251q1.f fVar, long j10, int i10) {
        int i11 = (int) (j10 - fVar.f44646k);
        if (i11 == fVar.f44653r.size()) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < fVar.f44654s.size()) {
                return new e(fVar.f44654s.get(i10), j10, i10);
            }
            return null;
        }
        q1.f.d dVar = fVar.f44653r.get(i11);
        if (i10 == -1) {
            return new e(dVar, j10, -1);
        }
        if (i10 < dVar.f44664F.size()) {
            return new e(dVar.f44664F.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < fVar.f44653r.size()) {
            return new e(fVar.f44653r.get(i12), j10 + 1, -1);
        }
        if (fVar.f44654s.isEmpty()) {
            return null;
        }
        return new e(fVar.f44654s.get(0), j10 + 1, 0);
    }

    static List<q1.f.e> k(p251q1.f fVar, long j10, int i10) {
        int i11 = (int) (j10 - fVar.f44646k);
        if (i11 < 0 || fVar.f44653r.size() < i11) {
            return AbstractC1093y.z();
        }
        ArrayList arrayList = new ArrayList();
        if (i11 < fVar.f44653r.size()) {
            if (i10 != -1) {
                q1.f.d dVar = fVar.f44653r.get(i11);
                if (i10 == 0) {
                    arrayList.add(dVar);
                } else if (i10 < dVar.f44664F.size()) {
                    List<q1.f.b> list = dVar.f44664F;
                    arrayList.addAll(list.subList(i10, list.size()));
                }
                i11++;
            }
            List<q1.f.d> list2 = fVar.f44653r;
            arrayList.addAll(list2.subList(i11, list2.size()));
            i10 = 0;
        }
        if (fVar.f44649n != -9223372036854775807L) {
            int i12 = i10 != -1 ? i10 : 0;
            if (i12 < fVar.f44654s.size()) {
                List<q1.f.b> list3 = fVar.f44654s;
                arrayList.addAll(list3.subList(i12, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private p386z1.e o(Uri uri, int i10, boolean z10, C1.f.C0018f c0018f) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.f17867j.c(uri);
        if (bArrC != null) {
            this.f17867j.b(uri, bArrC);
            return null;
        }
        o oVarA = new o.b().i(uri).b(1).a();
        if (c0018f != null) {
            if (z10) {
                c0018f.g("i");
            }
            oVarA = c0018f.a().a(oVarA);
        }
        return new a(this.f17860c, oVarA, this.f17863f[i10], this.f17876s.n(), this.f17876s.q(), this.f17872o);
    }

    private long v(long j10) {
        long j11 = this.f17877t;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    private void z(p251q1.f fVar) {
        this.f17877t = fVar.f44650o ? -9223372036854775807L : fVar.e() - this.f17864g.d();
    }

    public n[] a(androidx.media3.exoplayer.hls.e eVar, long j10) {
        int i10;
        int iD = eVar == null ? -1 : this.f17865h.d(eVar.f50407d);
        int length = this.f17876s.length();
        n[] nVarArr = new n[length];
        boolean z10 = false;
        int i11 = 0;
        while (i11 < length) {
            int i12 = this.f17876s.i(i11);
            Uri uri = this.f17862e[i12];
            if (this.f17864g.a(uri)) {
                p251q1.f fVarM = this.f17864g.m(uri, z10);
                C1774a.f(fVarM);
                long jD = fVarM.f44643h - this.f17864g.d();
                i10 = i11;
                Pair<Long, Integer> pairH = h(eVar, i12 != iD ? true : z10, fVarM, jD, j10);
                nVarArr[i10] = new C0233c(fVarM.f44702a, jD, k(fVarM, ((Long) pairH.first).longValue(), ((Integer) pairH.second).intValue()));
            } else {
                nVarArr[i11] = n.f50456a;
                i10 = i11;
            }
            i11 = i10 + 1;
            z10 = false;
        }
        return nVarArr;
    }

    public long c(long j10, w wVar) {
        int iF = this.f17876s.f();
        Uri[] uriArr = this.f17862e;
        p251q1.f fVarM = (iF >= uriArr.length || iF == -1) ? null : this.f17864g.m(uriArr[this.f17876s.l()], true);
        if (fVarM == null || fVarM.f44653r.isEmpty() || !fVarM.f44704c) {
            return j10;
        }
        long jD = fVarM.f44643h - this.f17864g.d();
        long j11 = j10 - jD;
        int i10 = S.i(fVarM.f44653r, Long.valueOf(j11), true, true);
        long j12 = fVarM.f44653r.get(i10).f44673x;
        return wVar.a(j11, j12, i10 != fVarM.f44653r.size() - 1 ? fVarM.f44653r.get(i10 + 1).f44673x : j12) + jD;
    }

    public int d(androidx.media3.exoplayer.hls.e eVar) {
        if (eVar.f17912o == -1) {
            return 1;
        }
        p251q1.f fVar = (p251q1.f) C1774a.f(this.f17864g.m(this.f17862e[this.f17865h.d(eVar.f50407d)], false));
        int i10 = (int) (eVar.f50455j - fVar.f44646k);
        if (i10 < 0) {
            return 1;
        }
        List<q1.f.b> list = i10 < fVar.f44653r.size() ? fVar.f44653r.get(i10).f44664F : fVar.f44654s;
        if (eVar.f17912o >= list.size()) {
            return 2;
        }
        q1.f.b bVar = list.get(eVar.f17912o);
        if (bVar.f44659F) {
            return 0;
        }
        return S.f(Uri.parse(K.e(fVar.f44702a, bVar.f44669q)), eVar.f50405b.f32408a) ? 1 : 2;
    }

    public void g(X x10, long j10, List<androidx.media3.exoplayer.hls.e> list, boolean z10, b bVar) {
        p251q1.f fVar;
        int i10;
        long jD;
        Uri uri;
        C1.f.C0018f c0018fG;
        androidx.media3.exoplayer.hls.e eVar = list.isEmpty() ? null : (androidx.media3.exoplayer.hls.e) D.d(list);
        int iD = eVar == null ? -1 : this.f17865h.d(eVar.f50407d);
        long j11 = x10.f17518a;
        long jMax = j10 - j11;
        long jV = v(j11);
        if (eVar != null && !this.f17875r) {
            long jD2 = eVar.d();
            jMax = Math.max(0L, jMax - jD2);
            if (jV != -9223372036854775807L) {
                jV = Math.max(0L, jV - jD2);
            }
        }
        long j12 = jV;
        long j13 = jMax;
        this.f17876s.c(j11, j13, j12, list, a(eVar, j10));
        int iL = this.f17876s.l();
        boolean z11 = iD != iL;
        Uri uri2 = this.f17862e[iL];
        if (!this.f17864g.a(uri2)) {
            bVar.f17883c = uri2;
            this.f17878u &= uri2.equals(this.f17874q);
            this.f17874q = uri2;
            return;
        }
        p251q1.f fVarM = this.f17864g.m(uri2, true);
        C1774a.f(fVarM);
        this.f17875r = fVarM.f44704c;
        z(fVarM);
        long jD3 = fVarM.f44643h - this.f17864g.d();
        int i11 = iD;
        Pair<Long, Integer> pairH = h(eVar, z11, fVarM, jD3, j10);
        long jLongValue = ((Long) pairH.first).longValue();
        int iIntValue = ((Integer) pairH.second).intValue();
        if (jLongValue >= fVarM.f44646k || eVar == null || !z11) {
            fVar = fVarM;
            i10 = iL;
            jD = jD3;
            uri = uri2;
        } else {
            Uri uri3 = this.f17862e[i11];
            p251q1.f fVarM2 = this.f17864g.m(uri3, true);
            C1774a.f(fVarM2);
            jD = fVarM2.f44643h - this.f17864g.d();
            Pair<Long, Integer> pairH2 = h(eVar, false, fVarM2, jD, j10);
            jLongValue = ((Long) pairH2.first).longValue();
            iIntValue = ((Integer) pairH2.second).intValue();
            i10 = i11;
            uri = uri3;
            fVar = fVarM2;
        }
        if (i10 != i11 && i11 != -1) {
            this.f17864g.b(this.f17862e[i11]);
        }
        if (jLongValue < fVar.f44646k) {
            this.f17873p = new C3262b();
            return;
        }
        e eVarI = i(fVar, jLongValue, iIntValue);
        if (eVarI == null) {
            if (!fVar.f44650o) {
                bVar.f17883c = uri;
                this.f17878u &= uri.equals(this.f17874q);
                this.f17874q = uri;
                return;
            } else {
                if (z10 || fVar.f44653r.isEmpty()) {
                    bVar.f17882b = true;
                    return;
                }
                eVarI = new e((q1.f.e) D.d(fVar.f44653r), (fVar.f44646k + ((long) fVar.f44653r.size())) - 1, -1);
            }
        }
        this.f17878u = false;
        this.f17874q = null;
        if (this.f17869l != null) {
            c0018fG = new C1.f.C0018f(this.f17869l, this.f17876s, Math.max(0L, j13), x10.f17519b, "h", !fVar.f44650o, x10.b(this.f17879v), list.isEmpty()).g(f() ? "av" : C1.f.C0018f.c(this.f17876s));
            int i12 = eVarI.f17890c;
            e eVarI2 = i(fVar, i12 == -1 ? eVarI.f17889b + 1 : eVarI.f17889b, i12 == -1 ? -1 : i12 + 1);
            if (eVarI2 != null) {
                c0018fG.e(K.a(K.f(fVar.f44702a, eVarI.f17888a.f44669q), K.f(fVar.f44702a, eVarI2.f17888a.f44669q)));
                String string = eVarI2.f17888a.f44666B + "-";
                if (eVarI2.f17888a.f44667C != -1) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    q1.f.e eVar2 = eVarI2.f17888a;
                    sb2.append(eVar2.f44666B + eVar2.f44667C);
                    string = sb2.toString();
                }
                c0018fG.f(string);
            }
        } else {
            c0018fG = null;
        }
        this.f17879v = SystemClock.elapsedRealtime();
        Uri uriE = e(fVar, eVarI.f17888a.f44670u);
        p386z1.e eVarO = o(uriE, i10, true, c0018fG);
        bVar.f17881a = eVarO;
        if (eVarO != null) {
            return;
        }
        Uri uriE2 = e(fVar, eVarI.f17888a);
        p386z1.e eVarO2 = o(uriE2, i10, false, c0018fG);
        bVar.f17881a = eVarO2;
        if (eVarO2 != null) {
            return;
        }
        boolean zW = androidx.media3.exoplayer.hls.e.w(eVar, uri, fVar, eVarI, jD);
        if (zW && eVarI.f17891d) {
            return;
        }
        bVar.f17881a = androidx.media3.exoplayer.hls.e.j(this.f17858a, this.f17859b, this.f17863f[i10], jD, fVar, eVarI, uri, this.f17866i, this.f17876s.n(), this.f17876s.q(), this.f17871n, this.f17861d, this.f17870m, eVar, this.f17867j.a(uriE2), this.f17867j.a(uriE), zW, this.f17868k, c0018fG);
    }

    public int j(long j10, List<? extends m> list) {
        return (this.f17873p != null || this.f17876s.length() < 2) ? list.size() : this.f17876s.j(j10, list);
    }

    public a0 l() {
        return this.f17865h;
    }

    public z m() {
        return this.f17876s;
    }

    public boolean n() {
        return this.f17875r;
    }

    public boolean p(p386z1.e eVar, long j10) {
        z zVar = this.f17876s;
        return zVar.o(zVar.t(this.f17865h.d(eVar.f50407d)), j10);
    }

    public void q() throws IOException {
        IOException iOException = this.f17873p;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f17874q;
        if (uri == null || !this.f17878u) {
            return;
        }
        this.f17864g.c(uri);
    }

    public boolean r(Uri uri) {
        return S.v(this.f17862e, uri);
    }

    public void s(p386z1.e eVar) {
        if (eVar instanceof a) {
            a aVar = (a) eVar;
            this.f17872o = aVar.h();
            this.f17867j.b(aVar.f50405b.f32408a, (byte[]) C1774a.f(aVar.j()));
        }
    }

    public boolean t(Uri uri, long j10) {
        int iT;
        int i10 = 0;
        while (true) {
            Uri[] uriArr = this.f17862e;
            if (i10 >= uriArr.length) {
                i10 = -1;
                break;
            }
            if (uriArr[i10].equals(uri)) {
                break;
            }
            i10++;
        }
        if (i10 == -1 || (iT = this.f17876s.t(i10)) == -1) {
            return true;
        }
        this.f17878u |= uri.equals(this.f17874q);
        return j10 == -9223372036854775807L || (this.f17876s.o(iT, j10) && this.f17864g.h(uri, j10));
    }

    public void u() {
        b();
        this.f17873p = null;
    }

    public void w(boolean z10) {
        this.f17871n = z10;
    }

    public void x(z zVar) {
        b();
        this.f17876s = zVar;
    }

    public boolean y(long j10, p386z1.e eVar, List<? extends m> list) {
        if (this.f17873p != null) {
            return false;
        }
        return this.f17876s.k(j10, eVar, list);
    }
}
