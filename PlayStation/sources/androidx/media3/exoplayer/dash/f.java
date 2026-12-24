package androidx.media3.exoplayer.dash;

import G1.O;
import Z0.C1276u;
import Z0.H;
import Z0.InterfaceC1267k;
import Z0.J;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p037c1.C;
import p037c1.S;
import p146j1.r;
import p356x1.a0;

/* JADX INFO: compiled from: PlayerEmsgHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f17736A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f17737B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f17738C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1.b f17739q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f17740u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p206n1.c f17744y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f17745z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final TreeMap<Long, Long> f17743x = new TreeMap<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Handler f17742w = S.E(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final R1.b f17741v = new R1.b();

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f17746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f17747b;

        public a(long j10, long j11) {
            this.f17746a = j10;
            this.f17747b = j11;
        }
    }

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public interface b {
        void a();

        void b(long j10);
    }

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public final class c implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f17748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f17749b = new r();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final P1.b f17750c = new P1.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f17751d = -9223372036854775807L;

        c(C1.b bVar) {
            this.f17748a = a0.l(bVar);
        }

        private P1.b g() {
            this.f17750c.j();
            if (this.f17748a.T(this.f17749b, this.f17750c, 0, false) != -4) {
                return null;
            }
            this.f17750c.v();
            return this.f17750c;
        }

        private void k(long j10, long j11) {
            f.this.f17742w.sendMessage(f.this.f17742w.obtainMessage(1, new a(j10, j11)));
        }

        private void l() {
            while (this.f17748a.L(false)) {
                P1.b bVarG = g();
                if (bVarG != null) {
                    long j10 = bVarG.f36817y;
                    H hA = f.this.f17741v.a(bVarG);
                    if (hA != null) {
                        R1.a aVar = (R1.a) hA.g(0);
                        if (f.h(aVar.f7654q, aVar.f7655u)) {
                            m(j10, aVar);
                        }
                    }
                }
            }
            this.f17748a.s();
        }

        private void m(long j10, R1.a aVar) {
            long jF = f.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            k(j10, jF);
        }

        @Override // G1.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            this.f17748a.a(j10, i10, i11, i12, aVar);
            l();
        }

        @Override // G1.O
        public void c(C c10, int i10, int i11) {
            this.f17748a.b(c10, i10);
        }

        @Override // G1.O
        public int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11) {
            return this.f17748a.d(interfaceC1267k, i10, z10);
        }

        @Override // G1.O
        public void f(C1276u c1276u) {
            this.f17748a.f(c1276u);
        }

        public boolean h(long j10) {
            return f.this.j(j10);
        }

        public void i(p386z1.e eVar) {
            long j10 = this.f17751d;
            if (j10 == -9223372036854775807L || eVar.f50411h > j10) {
                this.f17751d = eVar.f50411h;
            }
            f.this.m(eVar);
        }

        public boolean j(p386z1.e eVar) {
            long j10 = this.f17751d;
            return f.this.n(j10 != -9223372036854775807L && j10 < eVar.f50410g);
        }

        public void n() {
            this.f17748a.U();
        }
    }

    public f(p206n1.c cVar, b bVar, C1.b bVar2) {
        this.f17744y = cVar;
        this.f17740u = bVar;
        this.f17739q = bVar2;
    }

    private Map.Entry<Long, Long> e(long j10) {
        return this.f17743x.ceilingEntry(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(R1.a aVar) {
        try {
            return S.j1(S.L(aVar.f7658x));
        } catch (J unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j10, long j11) {
        Long l10 = this.f17743x.get(Long.valueOf(j11));
        if (l10 == null) {
            this.f17743x.put(Long.valueOf(j11), Long.valueOf(j10));
        } else if (l10.longValue() > j10) {
            this.f17743x.put(Long.valueOf(j11), Long.valueOf(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    private void i() {
        if (this.f17736A) {
            this.f17737B = true;
            this.f17736A = false;
            this.f17740u.a();
        }
    }

    private void l() {
        this.f17740u.b(this.f17745z);
    }

    private void p() {
        Iterator<Map.Entry<Long, Long>> it = this.f17743x.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f17744y.f40521h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f17738C) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f17746a, aVar.f17747b);
        return true;
    }

    boolean j(long j10) {
        p206n1.c cVar = this.f17744y;
        boolean z10 = false;
        if (!cVar.f40517d) {
            return false;
        }
        if (this.f17737B) {
            return true;
        }
        Map.Entry<Long, Long> entryE = e(cVar.f40521h);
        if (entryE != null && entryE.getValue().longValue() < j10) {
            this.f17745z = entryE.getKey().longValue();
            l();
            z10 = true;
        }
        if (z10) {
            i();
        }
        return z10;
    }

    public c k() {
        return new c(this.f17739q);
    }

    void m(p386z1.e eVar) {
        this.f17736A = true;
    }

    boolean n(boolean z10) {
        if (!this.f17744y.f40517d) {
            return false;
        }
        if (this.f17737B) {
            return true;
        }
        if (!z10) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.f17738C = true;
        this.f17742w.removeCallbacksAndMessages(null);
    }

    public void q(p206n1.c cVar) {
        this.f17737B = false;
        this.f17745z = -9223372036854775807L;
        this.f17744y = cVar;
        p();
    }
}
