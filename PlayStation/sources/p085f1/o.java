package p085f1;

import Z0.F;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p037c1.C1774a;

/* JADX INFO: compiled from: DataSpec.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f32408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f32411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f32412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f32413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f32414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f32415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f32416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f32418k;

    /* JADX INFO: compiled from: DataSpec.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f32419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f32420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f32421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f32422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f32423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f32424f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f32425g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f32426h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f32427i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f32428j;

        public o a() {
            C1774a.k(this.f32419a, "The uri must be set.");
            return new o(this.f32419a, this.f32420b, this.f32421c, this.f32422d, this.f32423e, this.f32424f, this.f32425g, this.f32426h, this.f32427i, this.f32428j);
        }

        public b b(int i10) {
            this.f32427i = i10;
            return this;
        }

        public b c(byte[] bArr) {
            this.f32422d = bArr;
            return this;
        }

        public b d(int i10) {
            this.f32421c = i10;
            return this;
        }

        public b e(Map<String, String> map) {
            this.f32423e = map;
            return this;
        }

        public b f(String str) {
            this.f32426h = str;
            return this;
        }

        public b g(long j10) {
            this.f32425g = j10;
            return this;
        }

        public b h(long j10) {
            this.f32424f = j10;
            return this;
        }

        public b i(Uri uri) {
            this.f32419a = uri;
            return this;
        }

        public b j(String str) {
            this.f32419a = Uri.parse(str);
            return this;
        }

        public b k(long j10) {
            this.f32420b = j10;
            return this;
        }

        public b() {
            this.f32421c = 1;
            this.f32423e = Collections.emptyMap();
            this.f32425g = -1L;
        }

        private b(o oVar) {
            this.f32419a = oVar.f32408a;
            this.f32420b = oVar.f32409b;
            this.f32421c = oVar.f32410c;
            this.f32422d = oVar.f32411d;
            this.f32423e = oVar.f32412e;
            this.f32424f = oVar.f32414g;
            this.f32425g = oVar.f32415h;
            this.f32426h = oVar.f32416i;
            this.f32427i = oVar.f32417j;
            this.f32428j = oVar.f32418k;
        }
    }

    static {
        F.a("media3.datasource");
    }

    public static String c(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f32410c);
    }

    public boolean d(int i10) {
        return (this.f32417j & i10) == i10;
    }

    public o e(long j10) {
        long j11 = this.f32415h;
        return f(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public o f(long j10, long j11) {
        return (j10 == 0 && this.f32415h == j11) ? this : new o(this.f32408a, this.f32409b, this.f32410c, this.f32411d, this.f32412e, this.f32414g + j10, j11, this.f32416i, this.f32417j, this.f32418k);
    }

    public o g(Map<String, String> map) {
        HashMap map2 = new HashMap(this.f32412e);
        map2.putAll(map);
        return new o(this.f32408a, this.f32409b, this.f32410c, this.f32411d, map2, this.f32414g, this.f32415h, this.f32416i, this.f32417j, this.f32418k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f32408a + ", " + this.f32414g + ", " + this.f32415h + ", " + this.f32416i + ", " + this.f32417j + "]";
    }

    public o(Uri uri) {
        this(uri, 0L, -1L);
    }

    public o(Uri uri, long j10, long j11) {
        this(uri, j10, j11, null);
    }

    @Deprecated
    public o(Uri uri, long j10, long j11, String str) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j10, j11, str, 0, null);
    }

    private o(Uri uri, long j10, int i10, byte[] bArr, Map<String, String> map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        C1774a.a(j13 >= 0);
        C1774a.a(j11 >= 0);
        C1774a.a(j12 > 0 || j12 == -1);
        this.f32408a = (Uri) C1774a.f(uri);
        this.f32409b = j10;
        this.f32410c = i10;
        this.f32411d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f32412e = Collections.unmodifiableMap(new HashMap(map));
        this.f32414g = j11;
        this.f32413f = j13;
        this.f32415h = j12;
        this.f32416i = str;
        this.f32417j = i11;
        this.f32418k = obj;
    }
}
