package androidx.media3.session;

import T8.AbstractC1093y;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: QueueTimeline.java */
/* JADX INFO: loaded from: classes.dex */
final class O6 extends Z0.Y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O6 f18627g = new O6(AbstractC1093y.z(), null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f18628h = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC1093y<a> f18629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f18630f;

    /* JADX INFO: compiled from: QueueTimeline.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z0.A f18631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f18632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18633c;

        public a(Z0.A a10, long j10, long j11) {
            this.f18631a = a10;
            this.f18632b = j10;
            this.f18633c = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18632b == aVar.f18632b && this.f18631a.equals(aVar.f18631a) && this.f18633c == aVar.f18633c;
        }

        public int hashCode() {
            long j10 = this.f18632b;
            int iHashCode = (((217 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f18631a.hashCode()) * 31;
            long j11 = this.f18633c;
            return iHashCode + ((int) (j11 ^ (j11 >>> 32)));
        }
    }

    private O6(AbstractC1093y<a> abstractC1093y, a aVar) {
        this.f18629e = abstractC1093y;
        this.f18630f = aVar;
    }

    public static O6 F(List<MediaSessionCompat.h> list) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            MediaSessionCompat.h hVar = list.get(i10);
            aVar.a(new a(C1579n.y(hVar), hVar.g(), -9223372036854775807L));
        }
        return new O6(aVar.k(), null);
    }

    private a I(int i10) {
        a aVar;
        return (i10 != this.f18629e.size() || (aVar = this.f18630f) == null) ? this.f18629e.get(i10) : aVar;
    }

    public O6 A(Z0.A a10, long j10) {
        return new O6(this.f18629e, new a(a10, -1L, j10));
    }

    public O6 B(int i10, int i11, int i12) {
        ArrayList arrayList = new ArrayList(this.f18629e);
        p037c1.S.b1(arrayList, i10, i11, i12);
        return new O6(AbstractC1093y.v(arrayList), this.f18630f);
    }

    public O6 C(int i10, Z0.A a10, long j10) {
        C1774a.a(i10 < this.f18629e.size() || (i10 == this.f18629e.size() && this.f18630f != null));
        if (i10 == this.f18629e.size()) {
            return new O6(this.f18629e, new a(a10, -1L, j10));
        }
        long j11 = this.f18629e.get(i10).f18632b;
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        aVar.j(this.f18629e.subList(0, i10));
        aVar.a(new a(a10, j11, j10));
        AbstractC1093y<a> abstractC1093y = this.f18629e;
        aVar.j(abstractC1093y.subList(i10 + 1, abstractC1093y.size()));
        return new O6(aVar.k(), this.f18630f);
    }

    public O6 D(int i10, List<Z0.A> list) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        aVar.j(this.f18629e.subList(0, i10));
        for (int i11 = 0; i11 < list.size(); i11++) {
            aVar.a(new a(list.get(i11), -1L, -9223372036854775807L));
        }
        AbstractC1093y<a> abstractC1093y = this.f18629e;
        aVar.j(abstractC1093y.subList(i10, abstractC1093y.size()));
        return new O6(aVar.k(), this.f18630f);
    }

    public O6 E(int i10, int i11) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        aVar.j(this.f18629e.subList(0, i10));
        AbstractC1093y<a> abstractC1093y = this.f18629e;
        aVar.j(abstractC1093y.subList(i11, abstractC1093y.size()));
        return new O6(aVar.k(), this.f18630f);
    }

    public Z0.A G(int i10) {
        if (i10 >= t()) {
            return null;
        }
        return I(i10).f18631a;
    }

    public long H(int i10) {
        if (i10 < 0 || i10 >= this.f18629e.size()) {
            return -1L;
        }
        return this.f18629e.get(i10).f18632b;
    }

    @Override // Z0.Y
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O6)) {
            return false;
        }
        O6 o10 = (O6) obj;
        return S8.j.a(this.f18629e, o10.f18629e) && S8.j.a(this.f18630f, o10.f18630f);
    }

    @Override // Z0.Y
    public int f(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // Z0.Y
    public int hashCode() {
        return S8.j.b(this.f18629e, this.f18630f);
    }

    @Override // Z0.Y
    public Z0.Y.b k(int i10, Z0.Y.b bVar, boolean z10) {
        a aVarI = I(i10);
        bVar.v(Long.valueOf(aVarI.f18632b), null, i10, p037c1.S.c1(aVarI.f18633c), 0L);
        return bVar;
    }

    @Override // Z0.Y
    public int m() {
        return t();
    }

    @Override // Z0.Y
    public Object q(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // Z0.Y
    public Z0.Y.d s(int i10, Z0.Y.d dVar, long j10) {
        a aVarI = I(i10);
        dVar.h(f18628h, aVarI.f18631a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, p037c1.S.c1(aVarI.f18633c), i10, i10, 0L);
        return dVar;
    }

    @Override // Z0.Y
    public int t() {
        return this.f18629e.size() + (this.f18630f == null ? 0 : 1);
    }

    public boolean x(Z0.A a10) {
        a aVar = this.f18630f;
        if (aVar != null && a10.equals(aVar.f18631a)) {
            return true;
        }
        for (int i10 = 0; i10 < this.f18629e.size(); i10++) {
            if (a10.equals(this.f18629e.get(i10).f18631a)) {
                return true;
            }
        }
        return false;
    }

    public O6 y() {
        return new O6(this.f18629e, this.f18630f);
    }

    public O6 z() {
        return new O6(this.f18629e, null);
    }
}
