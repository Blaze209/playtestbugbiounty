package p161k1;

import S8.s;
import Z0.Y;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p037c1.C1774a;
import p037c1.S;
import p356x1.D;

/* JADX INFO: renamed from: k1.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2903x0 implements A1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s<String> f37970i = new s() { // from class: k1.w0
        @Override // S8.s
        public final Object get() {
            return C2903x0.m();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f37971j = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y.d f37972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y.b f37973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, a> f37974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s<String> f37975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A1.a f37976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Y f37977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f37978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f37979h;

    /* JADX INFO: renamed from: k1.x0$a */
    /* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f37980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f37981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f37982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private D.b f37983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f37984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f37985f;

        public a(String str, int i10, D.b bVar) {
            this.f37980a = str;
            this.f37981b = i10;
            this.f37982c = bVar == null ? -1L : bVar.f48799d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f37983d = bVar;
        }

        private int l(Y y10, Y y11, int i10) {
            if (i10 >= y10.t()) {
                if (i10 < y11.t()) {
                    return i10;
                }
                return -1;
            }
            y10.r(i10, C2903x0.this.f37972a);
            for (int i11 = C2903x0.this.f37972a.f12040n; i11 <= C2903x0.this.f37972a.f12041o; i11++) {
                int iF = y11.f(y10.q(i11));
                if (iF != -1) {
                    return y11.j(iF, C2903x0.this.f37973b).f12002c;
                }
            }
            return -1;
        }

        public boolean i(int i10, D.b bVar) {
            if (bVar == null) {
                return i10 == this.f37981b;
            }
            D.b bVar2 = this.f37983d;
            if (bVar2 == null) {
                return !bVar.b() && bVar.f48799d == this.f37982c;
            }
            return bVar.f48799d == bVar2.f48799d && bVar.f48797b == bVar2.f48797b && bVar.f48798c == bVar2.f48798c;
        }

        public boolean j(InterfaceC2858b.a aVar) {
            D.b bVar = aVar.f37850d;
            if (bVar == null) {
                return this.f37981b != aVar.f37849c;
            }
            long j10 = this.f37982c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f48799d > j10) {
                return true;
            }
            if (this.f37983d == null) {
                return false;
            }
            int iF = aVar.f37848b.f(bVar.f48796a);
            int iF2 = aVar.f37848b.f(this.f37983d.f48796a);
            D.b bVar2 = aVar.f37850d;
            if (bVar2.f48799d < this.f37983d.f48799d || iF < iF2) {
                return false;
            }
            if (iF > iF2) {
                return true;
            }
            if (!bVar2.b()) {
                int i10 = aVar.f37850d.f48800e;
                return i10 == -1 || i10 > this.f37983d.f48797b;
            }
            D.b bVar3 = aVar.f37850d;
            int i11 = bVar3.f48797b;
            int i12 = bVar3.f48798c;
            D.b bVar4 = this.f37983d;
            int i13 = bVar4.f48797b;
            if (i11 <= i13) {
                return i11 == i13 && i12 > bVar4.f48798c;
            }
            return true;
        }

        public void k(int i10, D.b bVar) {
            if (this.f37982c != -1 || i10 != this.f37981b || bVar == null || bVar.f48799d < C2903x0.this.n()) {
                return;
            }
            this.f37982c = bVar.f48799d;
        }

        public boolean m(Y y10, Y y11) {
            int iL = l(y10, y11, this.f37981b);
            this.f37981b = iL;
            if (iL == -1) {
                return false;
            }
            D.b bVar = this.f37983d;
            return bVar == null || y11.f(bVar.f48796a) != -1;
        }
    }

    public C2903x0() {
        this(f37970i);
    }

    private void l(a aVar) {
        if (aVar.f37982c != -1) {
            this.f37979h = aVar.f37982c;
        }
        this.f37978g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m() {
        byte[] bArr = new byte[12];
        f37971j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long n() {
        a aVar = this.f37974c.get(this.f37978g);
        return (aVar == null || aVar.f37982c == -1) ? this.f37979h + 1 : aVar.f37982c;
    }

    private a o(int i10, D.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f37974c.values()) {
            aVar2.k(i10, bVar);
            if (aVar2.i(i10, bVar)) {
                long j11 = aVar2.f37982c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) S.l(aVar)).f37983d != null && aVar2.f37983d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f37975d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f37974c.put(str, aVar3);
        return aVar3;
    }

    private void p(InterfaceC2858b.a aVar) {
        if (aVar.f37848b.u()) {
            String str = this.f37978g;
            if (str != null) {
                l((a) C1774a.f(this.f37974c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = this.f37974c.get(this.f37978g);
        a aVarO = o(aVar.f37849c, aVar.f37850d);
        this.f37978g = aVarO.f37980a;
        b(aVar);
        D.b bVar = aVar.f37850d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f37982c == aVar.f37850d.f48799d && aVar2.f37983d != null && aVar2.f37983d.f48797b == aVar.f37850d.f48797b && aVar2.f37983d.f48798c == aVar.f37850d.f48798c) {
            return;
        }
        D.b bVar2 = aVar.f37850d;
        this.f37976e.J(aVar, o(aVar.f37849c, new D.b(bVar2.f48796a, bVar2.f48799d)).f37980a, aVarO.f37980a);
    }

    @Override // p161k1.A1
    public synchronized String a() {
        return this.f37978g;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    @Override // p161k1.A1
    public synchronized void b(InterfaceC2858b.a aVar) {
        InterfaceC2858b.a aVar2;
        a aVar3;
        C1774a.f(this.f37976e);
        if (aVar.f37848b.u()) {
            return;
        }
        D.b bVar = aVar.f37850d;
        if (bVar != null) {
            if (bVar.f48799d < n()) {
                return;
            }
            a aVar4 = this.f37974c.get(this.f37978g);
            if (aVar4 != null && aVar4.f37982c == -1 && aVar4.f37981b != aVar.f37849c) {
                return;
            }
        }
        a aVarO = o(aVar.f37849c, aVar.f37850d);
        if (this.f37978g == null) {
            this.f37978g = aVarO.f37980a;
        }
        D.b bVar2 = aVar.f37850d;
        if (bVar2 != null && bVar2.b()) {
            D.b bVar3 = aVar.f37850d;
            D.b bVar4 = new D.b(bVar3.f48796a, bVar3.f48799d, bVar3.f48797b);
            a aVarO2 = o(aVar.f37849c, bVar4);
            if (!aVarO2.f37984e) {
                aVarO2.f37984e = true;
                aVar.f37848b.l(aVar.f37850d.f48796a, this.f37973b);
                this.f37976e.g0(new InterfaceC2858b.a(aVar.f37847a, aVar.f37848b, aVar.f37849c, bVar4, Math.max(0L, S.M1(this.f37973b.h(aVar.f37850d.f48797b)) + this.f37973b.p()), aVar.f37852f, aVar.f37853g, aVar.f37854h, aVar.f37855i, aVar.f37856j), aVarO2.f37980a);
            }
        }
        if (aVarO.f37984e) {
            aVar2 = aVar;
            aVar3 = aVarO;
        } else {
            aVar3 = aVarO;
            aVar3.f37984e = true;
            aVar2 = aVar;
            this.f37976e.g0(aVar2, aVar3.f37980a);
        }
        if (aVar3.f37980a.equals(this.f37978g) && !aVar3.f37985f) {
            aVar3.f37985f = true;
            this.f37976e.y0(aVar2, aVar3.f37980a);
        }
    }

    @Override // p161k1.A1
    public synchronized void c(InterfaceC2858b.a aVar) {
        A1.a aVar2;
        try {
            String str = this.f37978g;
            if (str != null) {
                l((a) C1774a.f(this.f37974c.get(str)));
            }
            Iterator<a> it = this.f37974c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.f37984e && (aVar2 = this.f37976e) != null) {
                    aVar2.f0(aVar, next.f37980a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p161k1.A1
    public synchronized void d(InterfaceC2858b.a aVar, int i10) {
        try {
            C1774a.f(this.f37976e);
            boolean z10 = i10 == 0;
            Iterator<a> it = this.f37974c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.j(aVar)) {
                    it.remove();
                    if (next.f37984e) {
                        boolean zEquals = next.f37980a.equals(this.f37978g);
                        boolean z11 = z10 && zEquals && next.f37985f;
                        if (zEquals) {
                            l(next);
                        }
                        this.f37976e.f0(aVar, next.f37980a, z11);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p161k1.A1
    public synchronized void e(InterfaceC2858b.a aVar) {
        try {
            C1774a.f(this.f37976e);
            Y y10 = this.f37977f;
            this.f37977f = aVar.f37848b;
            Iterator<a> it = this.f37974c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m(y10, this.f37977f) || next.j(aVar)) {
                    it.remove();
                    if (next.f37984e) {
                        if (next.f37980a.equals(this.f37978g)) {
                            l(next);
                        }
                        this.f37976e.f0(aVar, next.f37980a, false);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p161k1.A1
    public synchronized String f(Y y10, D.b bVar) {
        return o(y10.l(bVar.f48796a, this.f37973b).f12002c, bVar).f37980a;
    }

    @Override // p161k1.A1
    public void g(A1.a aVar) {
        this.f37976e = aVar;
    }

    public C2903x0(s<String> sVar) {
        this.f37975d = sVar;
        this.f37972a = new Y.d();
        this.f37973b = new Y.b();
        this.f37974c = new HashMap<>();
        this.f37977f = Y.f11991a;
        this.f37979h = -1L;
    }
}
