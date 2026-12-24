package p356x1;

import T8.AbstractC1093y;
import androidx.media3.exoplayer.X;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: renamed from: x1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositeSequenceableLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3269i implements c0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1093y<a> f49099q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f49100u;

    /* JADX INFO: renamed from: x1.i$a */
    /* JADX INFO: compiled from: CompositeSequenceableLoader.java */
    private static final class a implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c0 f49101q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final AbstractC1093y<Integer> f49102u;

        public a(c0 c0Var, List<Integer> list) {
            this.f49101q = c0Var;
            this.f49102u = AbstractC1093y.v(list);
        }

        public AbstractC1093y<Integer> a() {
            return this.f49102u;
        }

        @Override // p356x1.c0
        public boolean c(X x10) {
            return this.f49101q.c(x10);
        }

        @Override // p356x1.c0
        public long d() {
            return this.f49101q.d();
        }

        @Override // p356x1.c0
        public long f() {
            return this.f49101q.f();
        }

        @Override // p356x1.c0
        public void h(long j10) {
            this.f49101q.h(j10);
        }

        @Override // p356x1.c0
        public boolean l() {
            return this.f49101q.l();
        }
    }

    public C3269i(List<? extends c0> list, List<List<Integer>> list2) {
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        C1774a.a(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(new a(list.get(i10), list2.get(i10)));
        }
        this.f49099q = aVarS.k();
        this.f49100u = -9223372036854775807L;
    }

    @Override // p356x1.c0
    public boolean c(X x10) {
        boolean zC;
        boolean z10 = false;
        do {
            long jD = d();
            if (jD == Long.MIN_VALUE) {
                break;
            }
            zC = false;
            for (int i10 = 0; i10 < this.f49099q.size(); i10++) {
                long jD2 = this.f49099q.get(i10).d();
                boolean z11 = jD2 != Long.MIN_VALUE && jD2 <= x10.f17518a;
                if (jD2 == jD || z11) {
                    zC |= this.f49099q.get(i10).c(x10);
                }
            }
            z10 |= zC;
        } while (zC);
        return z10;
    }

    @Override // p356x1.c0
    public long d() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f49099q.size(); i10++) {
            long jD = this.f49099q.get(i10).d();
            if (jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p356x1.c0
    public long f() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f49099q.size(); i10++) {
            a aVar = this.f49099q.get(i10);
            long jF = aVar.f();
            if ((aVar.a().contains(1) || aVar.a().contains(2) || aVar.a().contains(4)) && jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
            if (jF != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jF);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f49100u = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f49100u;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // p356x1.c0
    public void h(long j10) {
        for (int i10 = 0; i10 < this.f49099q.size(); i10++) {
            this.f49099q.get(i10).h(j10);
        }
    }

    @Override // p356x1.c0
    public boolean l() {
        for (int i10 = 0; i10 < this.f49099q.size(); i10++) {
            if (this.f49099q.get(i10).l()) {
                return true;
            }
        }
        return false;
    }
}
