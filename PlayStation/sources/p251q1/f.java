package p251q1;

import T8.A;
import T8.AbstractC1093y;
import T8.D;
import Z0.C1271o;
import Z0.T;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsMediaPlaylist.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f44641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f44642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f44643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f44644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f44645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f44646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f44647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f44648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f44649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f44650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f44651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C1271o f44652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<d> f44653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List<b> f44654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Map<Uri, c> f44655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f44656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0495f f44657v;

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class b extends e {

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public final boolean f44658E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public final boolean f44659F;

        public b(String str, d dVar, long j10, int i10, long j11, C1271o c1271o, String str2, String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, dVar, j10, i10, j11, c1271o, str2, str3, j12, j13, z10);
            this.f44658E = z11;
            this.f44659F = z12;
        }

        public b d(long j10, int i10) {
            return new b(this.f44669q, this.f44670u, this.f44671v, i10, j10, this.f44674y, this.f44675z, this.f44665A, this.f44666B, this.f44667C, this.f44668D, this.f44658E, this.f44659F);
        }
    }

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f44660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f44661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f44662c;

        public c(Uri uri, long j10, int i10) {
            this.f44660a = uri;
            this.f44661b = j10;
            this.f44662c = i10;
        }
    }

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static class e implements Comparable<Long> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public final String f44665A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public final long f44666B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final long f44667C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public final boolean f44668D;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f44669q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final d f44670u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final long f44671v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final int f44672w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final long f44673x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final C1271o f44674y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final String f44675z;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l10) {
            if (this.f44673x > l10.longValue()) {
                return 1;
            }
            return this.f44673x < l10.longValue() ? -1 : 0;
        }

        private e(String str, d dVar, long j10, int i10, long j11, C1271o c1271o, String str2, String str3, long j12, long j13, boolean z10) {
            this.f44669q = str;
            this.f44670u = dVar;
            this.f44671v = j10;
            this.f44672w = i10;
            this.f44673x = j11;
            this.f44674y = c1271o;
            this.f44675z = str2;
            this.f44665A = str3;
            this.f44666B = j12;
            this.f44667C = j13;
            this.f44668D = z10;
        }
    }

    /* JADX INFO: renamed from: q1.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class C0495f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f44676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f44677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f44678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f44679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f44680e;

        public C0495f(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f44676a = j10;
            this.f44677b = z10;
            this.f44678c = j11;
            this.f44679d = j12;
            this.f44680e = z11;
        }
    }

    public f(int i10, String str, List<String> list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, C1271o c1271o, List<d> list2, List<b> list3, C0495f c0495f, Map<Uri, c> map) {
        super(str, list, z12);
        this.f44639d = i10;
        this.f44643h = j11;
        this.f44642g = z10;
        this.f44644i = z11;
        this.f44645j = i11;
        this.f44646k = j12;
        this.f44647l = i12;
        this.f44648m = j13;
        this.f44649n = j14;
        this.f44650o = z13;
        this.f44651p = z14;
        this.f44652q = c1271o;
        this.f44653r = AbstractC1093y.v(list2);
        this.f44654s = AbstractC1093y.v(list3);
        this.f44655t = A.c(map);
        if (!list3.isEmpty()) {
            b bVar = (b) D.d(list3);
            this.f44656u = bVar.f44673x + bVar.f44671v;
        } else if (list2.isEmpty()) {
            this.f44656u = 0L;
        } else {
            d dVar = (d) D.d(list2);
            this.f44656u = dVar.f44673x + dVar.f44671v;
        }
        this.f44640e = j10 != -9223372036854775807L ? j10 >= 0 ? Math.min(this.f44656u, j10) : Math.max(0L, this.f44656u + j10) : -9223372036854775807L;
        this.f44641f = j10 >= 0;
        this.f44657v = c0495f;
    }

    public f c(long j10, int i10) {
        return new f(this.f44639d, this.f44702a, this.f44703b, this.f44640e, this.f44642g, j10, true, i10, this.f44646k, this.f44647l, this.f44648m, this.f44649n, this.f44704c, this.f44650o, this.f44651p, this.f44652q, this.f44653r, this.f44654s, this.f44657v, this.f44655t);
    }

    public f d() {
        return this.f44650o ? this : new f(this.f44639d, this.f44702a, this.f44703b, this.f44640e, this.f44642g, this.f44643h, this.f44644i, this.f44645j, this.f44646k, this.f44647l, this.f44648m, this.f44649n, this.f44704c, true, this.f44651p, this.f44652q, this.f44653r, this.f44654s, this.f44657v, this.f44655t);
    }

    public long e() {
        return this.f44643h + this.f44656u;
    }

    public boolean f(f fVar) {
        if (fVar == null) {
            return true;
        }
        long j10 = this.f44646k;
        long j11 = fVar.f44646k;
        if (j10 > j11) {
            return true;
        }
        if (j10 < j11) {
            return false;
        }
        int size = this.f44653r.size() - fVar.f44653r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f44654s.size();
        int size3 = fVar.f44654s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f44650o && !fVar.f44650o;
        }
        return true;
    }

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class d extends e {

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public final String f44663E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public final List<b> f44664F;

        public d(String str, long j10, long j11, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, AbstractC1093y.z());
        }

        public d d(long j10, int i10) {
            ArrayList arrayList = new ArrayList();
            long j11 = j10;
            for (int i11 = 0; i11 < this.f44664F.size(); i11++) {
                b bVar = this.f44664F.get(i11);
                arrayList.add(bVar.d(j11, i10));
                j11 += bVar.f44671v;
            }
            return new d(this.f44669q, this.f44670u, this.f44663E, this.f44671v, i10, j10, this.f44674y, this.f44675z, this.f44665A, this.f44666B, this.f44667C, this.f44668D, arrayList);
        }

        public d(String str, d dVar, String str2, long j10, int i10, long j11, C1271o c1271o, String str3, String str4, long j12, long j13, boolean z10, List<b> list) {
            super(str, dVar, j10, i10, j11, c1271o, str3, str4, j12, j13, z10);
            this.f44663E = str2;
            this.f44664F = AbstractC1093y.v(list);
        }
    }

    @Override // p311u1.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(List<T> list) {
        return this;
    }
}
