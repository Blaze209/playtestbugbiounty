package p070e2;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p037c1.C1774a;
import p037c1.S;
import p054d2.j;
import p054d2.k;
import p054d2.o;
import p054d2.p;
import p131i1.g;

/* JADX INFO: compiled from: CeaDecoder.java */
/* JADX INFO: loaded from: classes.dex */
abstract class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f31884a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<p> f31885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue<b> f31886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f31887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f31888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f31889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f31890g;

    /* JADX INFO: compiled from: CeaDecoder.java */
    private static final class b extends o implements Comparable<b> {

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private long f31891D;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (m() != bVar.m()) {
                return m() ? 1 : -1;
            }
            long j10 = this.f36817y - bVar.f36817y;
            if (j10 == 0) {
                j10 = this.f31891D - bVar.f31891D;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CeaDecoder.java */
    static final class c extends p {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private g.a<c> f31892z;

        public c(g.a<c> aVar) {
            this.f31892z = aVar;
        }

        @Override // p131i1.g
        public final void t() {
            this.f31892z.a(this);
        }
    }

    public e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f31884a.add(new b());
        }
        this.f31885b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f31885b.add(new c(new g.a() { // from class: e2.d
                @Override // i1.g.a
                public final void a(g gVar) {
                    this.f31883a.p((e.c) gVar);
                }
            }));
        }
        this.f31886c = new PriorityQueue<>();
        this.f31890g = -9223372036854775807L;
    }

    private void o(b bVar) {
        bVar.j();
        this.f31884a.add(bVar);
    }

    @Override // p131i1.d
    public final void c(long j10) {
        this.f31890g = j10;
    }

    @Override // p054d2.k
    public void d(long j10) {
        this.f31888e = j10;
    }

    @Override // p131i1.d
    public void flush() {
        this.f31889f = 0L;
        this.f31888e = 0L;
        while (!this.f31886c.isEmpty()) {
            o((b) S.l(this.f31886c.poll()));
        }
        b bVar = this.f31887d;
        if (bVar != null) {
            o(bVar);
            this.f31887d = null;
        }
    }

    protected abstract j g();

    protected abstract void h(o oVar);

    @Override // p131i1.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public o e() {
        C1774a.h(this.f31887d == null);
        if (this.f31884a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f31884a.pollFirst();
        this.f31887d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // p131i1.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public p a() {
        if (this.f31885b.isEmpty()) {
            return null;
        }
        while (!this.f31886c.isEmpty() && ((b) S.l(this.f31886c.peek())).f36817y <= this.f31888e) {
            b bVar = (b) S.l(this.f31886c.poll());
            if (bVar.m()) {
                p pVar = (p) S.l(this.f31885b.pollFirst());
                pVar.h(4);
                o(bVar);
                return pVar;
            }
            h(bVar);
            if (m()) {
                j jVarG = g();
                p pVar2 = (p) S.l(this.f31885b.pollFirst());
                pVar2.u(bVar.f36817y, jVarG, Long.MAX_VALUE);
                o(bVar);
                return pVar2;
            }
            o(bVar);
        }
        return null;
    }

    protected final p k() {
        return this.f31885b.pollFirst();
    }

    protected final long l() {
        return this.f31888e;
    }

    protected abstract boolean m();

    @Override // p131i1.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void f(o oVar) {
        C1774a.a(oVar == this.f31887d);
        b bVar = (b) oVar;
        long j10 = this.f31890g;
        if (j10 == -9223372036854775807L || bVar.f36817y >= j10) {
            long j11 = this.f31889f;
            this.f31889f = 1 + j11;
            bVar.f31891D = j11;
            this.f31886c.add(bVar);
        } else {
            o(bVar);
        }
        this.f31887d = null;
    }

    protected void p(p pVar) {
        pVar.j();
        this.f31885b.add(pVar);
    }

    @Override // p131i1.d
    public void release() {
    }
}
