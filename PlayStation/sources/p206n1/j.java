package p206n1;

import T8.AbstractC1093y;
import Z0.C1276u;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import p037c1.C1774a;
import p191m1.f;

/* JADX INFO: compiled from: Representation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1276u f40564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1093y<p206n1.b> f40565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f40566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<e> f40567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<e> f40568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<e> f40569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f40570h;

    /* JADX INFO: compiled from: Representation.java */
    public static class c extends j {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Uri f40572i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f40573j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f40574k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final i f40575l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final m f40576m;

        public c(long j10, C1276u c1276u, List<p206n1.b> list, k.e eVar, List<e> list2, List<e> list3, List<e> list4, String str, long j11) {
            super(j10, c1276u, list, eVar, list2, list3, list4);
            this.f40572i = Uri.parse(list.get(0).f40510a);
            i iVarC = eVar.c();
            this.f40575l = iVarC;
            this.f40574k = str;
            this.f40573j = j11;
            this.f40576m = iVarC != null ? null : new m(new i(null, 0L, j11));
        }

        @Override // p206n1.j
        public String k() {
            return this.f40574k;
        }

        @Override // p206n1.j
        public f l() {
            return this.f40576m;
        }

        @Override // p206n1.j
        public i m() {
            return this.f40575l;
        }
    }

    public static j o(long j10, C1276u c1276u, List<p206n1.b> list, k kVar, List<e> list2, List<e> list3, List<e> list4, String str) {
        if (kVar instanceof k.e) {
            return new c(j10, c1276u, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j10, c1276u, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String k();

    public abstract f l();

    public abstract i m();

    public i n() {
        return this.f40570h;
    }

    private j(long j10, C1276u c1276u, List<p206n1.b> list, k kVar, List<e> list2, List<e> list3, List<e> list4) {
        C1774a.a(!list.isEmpty());
        this.f40563a = j10;
        this.f40564b = c1276u;
        this.f40565c = AbstractC1093y.v(list);
        this.f40567e = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f40568f = list3;
        this.f40569g = list4;
        this.f40570h = kVar.a(this);
        this.f40566d = kVar.b();
    }

    /* JADX INFO: compiled from: Representation.java */
    public static class b extends j implements f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final k.a f40571i;

        public b(long j10, C1276u c1276u, List<p206n1.b> list, k.a aVar, List<e> list2, List<e> list3, List<e> list4) {
            super(j10, c1276u, list, aVar, list2, list3, list4);
            this.f40571i = aVar;
        }

        @Override // p191m1.f
        public long a(long j10) {
            return this.f40571i.j(j10);
        }

        @Override // p191m1.f
        public long b(long j10, long j11) {
            return this.f40571i.h(j10, j11);
        }

        @Override // p191m1.f
        public long c(long j10, long j11) {
            return this.f40571i.d(j10, j11);
        }

        @Override // p191m1.f
        public long d(long j10, long j11) {
            return this.f40571i.f(j10, j11);
        }

        @Override // p191m1.f
        public i e(long j10) {
            return this.f40571i.k(this, j10);
        }

        @Override // p191m1.f
        public long f(long j10, long j11) {
            return this.f40571i.i(j10, j11);
        }

        @Override // p191m1.f
        public boolean g() {
            return this.f40571i.l();
        }

        @Override // p191m1.f
        public long h() {
            return this.f40571i.e();
        }

        @Override // p191m1.f
        public long i(long j10) {
            return this.f40571i.g(j10);
        }

        @Override // p191m1.f
        public long j(long j10, long j11) {
            return this.f40571i.c(j10, j11);
        }

        @Override // p206n1.j
        public String k() {
            return null;
        }

        @Override // p206n1.j
        public i m() {
            return null;
        }

        @Override // p206n1.j
        public f l() {
            return this;
        }
    }
}
