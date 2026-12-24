package p341w1;

import Z0.C1276u;
import Z0.T;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p005a2.t;
import p037c1.C1774a;
import p037c1.K;
import p037c1.S;

/* JADX INFO: compiled from: SsManifest.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements p311u1.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0562a f47949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f47950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f47951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f47952h;

    /* JADX INFO: renamed from: w1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsManifest.java */
    public static class C0562a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f47953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f47954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t[] f47955c;

        public C0562a(UUID uuid, byte[] bArr, t[] tVarArr) {
            this.f47953a = uuid;
            this.f47954b = bArr;
            this.f47955c = tVarArr;
        }
    }

    public a(int i10, int i11, long j10, long j11, long j12, int i12, boolean z10, C0562a c0562a, b[] bVarArr) {
        this(i10, i11, j11 == 0 ? -9223372036854775807L : S.r1(j11, 1000000L, j10), j12 != 0 ? S.r1(j12, 1000000L, j10) : -9223372036854775807L, i12, z10, c0562a, bVarArr);
    }

    @Override // p311u1.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(List<T> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            T t10 = (T) arrayList.get(i10);
            b bVar2 = this.f47950f[t10.f11981u];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((C1276u[]) arrayList3.toArray(new C1276u[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f47965j[t10.f11982v]);
            i10++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((C1276u[]) arrayList3.toArray(new C1276u[0])));
        }
        return new a(this.f47945a, this.f47946b, this.f47951g, this.f47952h, this.f47947c, this.f47948d, this.f47949e, (b[]) arrayList2.toArray(new b[0]));
    }

    /* JADX INFO: compiled from: SsManifest.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f47956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f47957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f47958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f47959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f47960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f47961f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f47962g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f47963h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f47964i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C1276u[] f47965j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f47966k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f47967l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f47968m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final List<Long> f47969n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final long[] f47970o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long f47971p;

        public b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, C1276u[] c1276uArr, List<Long> list, long j11) {
            this(str, str2, i10, str3, j10, str4, i11, i12, i13, i14, str5, c1276uArr, list, S.s1(list, 1000000L, j10), S.r1(j11, 1000000L, j10));
        }

        public Uri a(int i10, int i11) {
            C1774a.h(this.f47965j != null);
            C1774a.h(this.f47969n != null);
            C1774a.h(i11 < this.f47969n.size());
            String string = Integer.toString(this.f47965j[i10].f12332i);
            String string2 = this.f47969n.get(i11).toString();
            return K.f(this.f47967l, this.f47968m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(C1276u[] c1276uArr) {
            return new b(this.f47967l, this.f47968m, this.f47956a, this.f47957b, this.f47958c, this.f47959d, this.f47960e, this.f47961f, this.f47962g, this.f47963h, this.f47964i, c1276uArr, this.f47969n, this.f47970o, this.f47971p);
        }

        public long c(int i10) {
            if (i10 == this.f47966k - 1) {
                return this.f47971p;
            }
            long[] jArr = this.f47970o;
            return jArr[i10 + 1] - jArr[i10];
        }

        public int d(long j10) {
            return S.k(this.f47970o, j10, true, true);
        }

        public long e(int i10) {
            return this.f47970o[i10];
        }

        private b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, C1276u[] c1276uArr, List<Long> list, long[] jArr, long j11) {
            this.f47967l = str;
            this.f47968m = str2;
            this.f47956a = i10;
            this.f47957b = str3;
            this.f47958c = j10;
            this.f47959d = str4;
            this.f47960e = i11;
            this.f47961f = i12;
            this.f47962g = i13;
            this.f47963h = i14;
            this.f47964i = str5;
            this.f47965j = c1276uArr;
            this.f47969n = list;
            this.f47970o = jArr;
            this.f47971p = j11;
            this.f47966k = list.size();
        }
    }

    private a(int i10, int i11, long j10, long j11, int i12, boolean z10, C0562a c0562a, b[] bVarArr) {
        this.f47945a = i10;
        this.f47946b = i11;
        this.f47951g = j10;
        this.f47952h = j11;
        this.f47947c = i12;
        this.f47948d = z10;
        this.f47949e = c0562a;
        this.f47950f = bVarArr;
    }
}
