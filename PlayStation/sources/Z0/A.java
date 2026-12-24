package Z0;

import T8.AbstractC1093y;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: compiled from: MediaItem.java */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A f11665i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f11666j = p037c1.S.L0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f11667k = p037c1.S.L0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f11668l = p037c1.S.L0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f11669m = p037c1.S.L0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f11670n = p037c1.S.L0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11671o = p037c1.S.L0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f11673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final h f11674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f11675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f11676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f11677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final e f11678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f11679h;

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f11680c = p037c1.S.L0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f11681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f11682b;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f11683a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f11684b;

            public a(Uri uri) {
                this.f11683a = uri;
            }

            public b c() {
                return new b(this);
            }
        }

        public static b a(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f11680c);
            C1774a.f(uri);
            return new a(uri).c();
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f11680c, this.f11681a);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f11681a.equals(bVar.f11681a) && p037c1.S.f(this.f11682b, bVar.f11682b);
        }

        public int hashCode() {
            int iHashCode = this.f11681a.hashCode() * 31;
            Object obj = this.f11682b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        private b(a aVar) {
            this.f11681a = aVar.f11683a;
            this.f11682b = aVar.f11684b;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f11686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f11688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f11689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<T> f11690f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f11691g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private AbstractC1093y<k> f11692h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b f11693i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f11694j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f11695k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private G f11696l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private g.a f11697m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private i f11698n;

        public A a() {
            h hVar;
            C1774a.h(this.f11689e.f11740b == null || this.f11689e.f11739a != null);
            Uri uri = this.f11686b;
            if (uri != null) {
                hVar = new h(uri, this.f11687c, this.f11689e.f11739a != null ? this.f11689e.i() : null, this.f11693i, this.f11690f, this.f11691g, this.f11692h, this.f11694j, this.f11695k);
            } else {
                hVar = null;
            }
            String str = this.f11685a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarG = this.f11688d.g();
            g gVarF = this.f11697m.f();
            G g10 = this.f11696l;
            if (g10 == null) {
                g10 = G.f11814J;
            }
            return new A(str2, eVarG, hVar, gVarF, g10, this.f11698n);
        }

        public c b(g gVar) {
            this.f11697m = gVar.a();
            return this;
        }

        public c c(String str) {
            this.f11685a = (String) C1774a.f(str);
            return this;
        }

        public c d(G g10) {
            this.f11696l = g10;
            return this;
        }

        public c e(i iVar) {
            this.f11698n = iVar;
            return this;
        }

        public c f(List<T> list) {
            this.f11690f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public c g(List<k> list) {
            this.f11692h = AbstractC1093y.v(list);
            return this;
        }

        public c h(Object obj) {
            this.f11694j = obj;
            return this;
        }

        public c i(Uri uri) {
            this.f11686b = uri;
            return this;
        }

        public c j(String str) {
            return i(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f11688d = new d.a();
            this.f11689e = new f.a();
            this.f11690f = Collections.emptyList();
            this.f11692h = AbstractC1093y.z();
            this.f11697m = new g.a();
            this.f11698n = i.f11781d;
            this.f11695k = -9223372036854775807L;
        }

        private c(A a10) {
            f.a aVar;
            this();
            this.f11688d = a10.f11677f.a();
            this.f11685a = a10.f11672a;
            this.f11696l = a10.f11676e;
            this.f11697m = a10.f11675d.a();
            this.f11698n = a10.f11679h;
            h hVar = a10.f11673b;
            if (hVar != null) {
                this.f11691g = hVar.f11776f;
                this.f11687c = hVar.f11772b;
                this.f11686b = hVar.f11771a;
                this.f11690f = hVar.f11775e;
                this.f11692h = hVar.f11777g;
                this.f11694j = hVar.f11779i;
                f fVar = hVar.f11773c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f11689e = aVar;
                this.f11693i = hVar.f11774d;
                this.f11695k = hVar.f11780j;
            }
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f11699h = new a().f();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f11700i = p037c1.S.L0(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f11701j = p037c1.S.L0(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f11702k = p037c1.S.L0(2);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f11703l = p037c1.S.L0(3);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f11704m = p037c1.S.L0(4);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f11705n = p037c1.S.L0(5);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f11706o = p037c1.S.L0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f11709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f11710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f11711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f11712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f11713g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f11714a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f11715b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f11716c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f11717d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f11718e;

            public d f() {
                return new d(this);
            }

            @Deprecated
            public e g() {
                return new e(this);
            }

            public a h(long j10) {
                return i(p037c1.S.c1(j10));
            }

            public a i(long j10) {
                C1774a.a(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f11715b = j10;
                return this;
            }

            public a j(boolean z10) {
                this.f11717d = z10;
                return this;
            }

            public a k(boolean z10) {
                this.f11716c = z10;
                return this;
            }

            public a l(long j10) {
                return m(p037c1.S.c1(j10));
            }

            public a m(long j10) {
                C1774a.a(j10 >= 0);
                this.f11714a = j10;
                return this;
            }

            public a n(boolean z10) {
                this.f11718e = z10;
                return this;
            }

            public a() {
                this.f11715b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f11714a = dVar.f11708b;
                this.f11715b = dVar.f11710d;
                this.f11716c = dVar.f11711e;
                this.f11717d = dVar.f11712f;
                this.f11718e = dVar.f11713g;
            }
        }

        public static e b(Bundle bundle) {
            a aVar = new a();
            String str = f11700i;
            d dVar = f11699h;
            a aVarN = aVar.l(bundle.getLong(str, dVar.f11707a)).h(bundle.getLong(f11701j, dVar.f11709c)).k(bundle.getBoolean(f11702k, dVar.f11711e)).j(bundle.getBoolean(f11703l, dVar.f11712f)).n(bundle.getBoolean(f11704m, dVar.f11713g));
            long j10 = bundle.getLong(f11705n, dVar.f11708b);
            if (j10 != dVar.f11708b) {
                aVarN.m(j10);
            }
            long j11 = bundle.getLong(f11706o, dVar.f11710d);
            if (j11 != dVar.f11710d) {
                aVarN.i(j11);
            }
            return aVarN.g();
        }

        public a a() {
            return new a();
        }

        public Bundle c() {
            Bundle bundle = new Bundle();
            long j10 = this.f11707a;
            d dVar = f11699h;
            if (j10 != dVar.f11707a) {
                bundle.putLong(f11700i, j10);
            }
            long j11 = this.f11709c;
            if (j11 != dVar.f11709c) {
                bundle.putLong(f11701j, j11);
            }
            long j12 = this.f11708b;
            if (j12 != dVar.f11708b) {
                bundle.putLong(f11705n, j12);
            }
            long j13 = this.f11710d;
            if (j13 != dVar.f11710d) {
                bundle.putLong(f11706o, j13);
            }
            boolean z10 = this.f11711e;
            if (z10 != dVar.f11711e) {
                bundle.putBoolean(f11702k, z10);
            }
            boolean z11 = this.f11712f;
            if (z11 != dVar.f11712f) {
                bundle.putBoolean(f11703l, z11);
            }
            boolean z12 = this.f11713g;
            if (z12 != dVar.f11713g) {
                bundle.putBoolean(f11704m, z12);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f11708b == dVar.f11708b && this.f11710d == dVar.f11710d && this.f11711e == dVar.f11711e && this.f11712f == dVar.f11712f && this.f11713g == dVar.f11713g;
        }

        public int hashCode() {
            long j10 = this.f11708b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f11710d;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f11711e ? 1 : 0)) * 31) + (this.f11712f ? 1 : 0)) * 31) + (this.f11713g ? 1 : 0);
        }

        private d(a aVar) {
            this.f11707a = p037c1.S.M1(aVar.f11714a);
            this.f11709c = p037c1.S.M1(aVar.f11715b);
            this.f11708b = aVar.f11714a;
            this.f11710d = aVar.f11715b;
            this.f11711e = aVar.f11716c;
            this.f11712f = aVar.f11717d;
            this.f11713g = aVar.f11718e;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final e f11719p = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f11720l = p037c1.S.L0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f11721m = p037c1.S.L0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f11722n = p037c1.S.L0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f11723o = p037c1.S.L0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f11724p = p037c1.S.L0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f11725q = p037c1.S.L0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f11726r = p037c1.S.L0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f11727s = p037c1.S.L0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f11728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f11729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f11730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final T8.A<String, String> f11731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final T8.A<String, String> f11732e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f11733f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f11734g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f11735h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public final AbstractC1093y<Integer> f11736i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractC1093y<Integer> f11737j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f11738k;

        public static f c(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) C1774a.f(bundle.getString(f11720l)));
            Uri uri = (Uri) bundle.getParcelable(f11721m);
            T8.A<String, String> aB = C1777d.b(C1777d.e(bundle, f11722n, Bundle.EMPTY));
            boolean z10 = bundle.getBoolean(f11723o, false);
            boolean z11 = bundle.getBoolean(f11724p, false);
            boolean z12 = bundle.getBoolean(f11725q, false);
            AbstractC1093y abstractC1093yV = AbstractC1093y.v(C1777d.f(bundle, f11726r, new ArrayList()));
            return new a(uuidFromString).n(uri).m(aB).o(z10).j(z12).p(z11).k(abstractC1093yV).l(bundle.getByteArray(f11727s)).i();
        }

        public a b() {
            return new a();
        }

        public byte[] d() {
            byte[] bArr = this.f11738k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public Bundle e() {
            Bundle bundle = new Bundle();
            bundle.putString(f11720l, this.f11728a.toString());
            Uri uri = this.f11730c;
            if (uri != null) {
                bundle.putParcelable(f11721m, uri);
            }
            if (!this.f11732e.isEmpty()) {
                bundle.putBundle(f11722n, C1777d.g(this.f11732e));
            }
            boolean z10 = this.f11733f;
            if (z10) {
                bundle.putBoolean(f11723o, z10);
            }
            boolean z11 = this.f11734g;
            if (z11) {
                bundle.putBoolean(f11724p, z11);
            }
            boolean z12 = this.f11735h;
            if (z12) {
                bundle.putBoolean(f11725q, z12);
            }
            if (!this.f11737j.isEmpty()) {
                bundle.putIntegerArrayList(f11726r, new ArrayList<>(this.f11737j));
            }
            byte[] bArr = this.f11738k;
            if (bArr != null) {
                bundle.putByteArray(f11727s, bArr);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f11728a.equals(fVar.f11728a) && p037c1.S.f(this.f11730c, fVar.f11730c) && p037c1.S.f(this.f11732e, fVar.f11732e) && this.f11733f == fVar.f11733f && this.f11735h == fVar.f11735h && this.f11734g == fVar.f11734g && this.f11737j.equals(fVar.f11737j) && Arrays.equals(this.f11738k, fVar.f11738k);
        }

        public int hashCode() {
            int iHashCode = this.f11728a.hashCode() * 31;
            Uri uri = this.f11730c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f11732e.hashCode()) * 31) + (this.f11733f ? 1 : 0)) * 31) + (this.f11735h ? 1 : 0)) * 31) + (this.f11734g ? 1 : 0)) * 31) + this.f11737j.hashCode()) * 31) + Arrays.hashCode(this.f11738k);
        }

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f11739a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f11740b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private T8.A<String, String> f11741c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f11742d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f11743e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f11744f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private AbstractC1093y<Integer> f11745g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f11746h;

            public f i() {
                return new f(this);
            }

            public a j(boolean z10) {
                this.f11744f = z10;
                return this;
            }

            public a k(List<Integer> list) {
                this.f11745g = AbstractC1093y.v(list);
                return this;
            }

            public a l(byte[] bArr) {
                this.f11746h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            public a m(Map<String, String> map) {
                this.f11741c = T8.A.c(map);
                return this;
            }

            public a n(Uri uri) {
                this.f11740b = uri;
                return this;
            }

            public a o(boolean z10) {
                this.f11742d = z10;
                return this;
            }

            public a p(boolean z10) {
                this.f11743e = z10;
                return this;
            }

            public a(UUID uuid) {
                this();
                this.f11739a = uuid;
            }

            @Deprecated
            private a() {
                this.f11741c = T8.A.k();
                this.f11743e = true;
                this.f11745g = AbstractC1093y.z();
            }

            private a(f fVar) {
                this.f11739a = fVar.f11728a;
                this.f11740b = fVar.f11730c;
                this.f11741c = fVar.f11732e;
                this.f11742d = fVar.f11733f;
                this.f11743e = fVar.f11734g;
                this.f11744f = fVar.f11735h;
                this.f11745g = fVar.f11737j;
                this.f11746h = fVar.f11738k;
            }
        }

        private f(a aVar) {
            C1774a.h((aVar.f11744f && aVar.f11740b == null) ? false : true);
            UUID uuid = (UUID) C1774a.f(aVar.f11739a);
            this.f11728a = uuid;
            this.f11729b = uuid;
            this.f11730c = aVar.f11740b;
            this.f11731d = aVar.f11741c;
            this.f11732e = aVar.f11741c;
            this.f11733f = aVar.f11742d;
            this.f11735h = aVar.f11744f;
            this.f11734g = aVar.f11743e;
            this.f11736i = aVar.f11745g;
            this.f11737j = aVar.f11745g;
            this.f11738k = aVar.f11746h != null ? Arrays.copyOf(aVar.f11746h, aVar.f11746h.length) : null;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f11747f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f11748g = p037c1.S.L0(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f11749h = p037c1.S.L0(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f11750i = p037c1.S.L0(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f11751j = p037c1.S.L0(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f11752k = p037c1.S.L0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f11755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f11756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f11757e;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f11758a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f11759b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f11760c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f11761d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f11762e;

            public g f() {
                return new g(this);
            }

            public a g(long j10) {
                this.f11760c = j10;
                return this;
            }

            public a h(float f10) {
                this.f11762e = f10;
                return this;
            }

            public a i(long j10) {
                this.f11759b = j10;
                return this;
            }

            public a j(float f10) {
                this.f11761d = f10;
                return this;
            }

            public a k(long j10) {
                this.f11758a = j10;
                return this;
            }

            public a() {
                this.f11758a = -9223372036854775807L;
                this.f11759b = -9223372036854775807L;
                this.f11760c = -9223372036854775807L;
                this.f11761d = -3.4028235E38f;
                this.f11762e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f11758a = gVar.f11753a;
                this.f11759b = gVar.f11754b;
                this.f11760c = gVar.f11755c;
                this.f11761d = gVar.f11756d;
                this.f11762e = gVar.f11757e;
            }
        }

        public static g b(Bundle bundle) {
            a aVar = new a();
            String str = f11748g;
            g gVar = f11747f;
            return aVar.k(bundle.getLong(str, gVar.f11753a)).i(bundle.getLong(f11749h, gVar.f11754b)).g(bundle.getLong(f11750i, gVar.f11755c)).j(bundle.getFloat(f11751j, gVar.f11756d)).h(bundle.getFloat(f11752k, gVar.f11757e)).f();
        }

        public a a() {
            return new a();
        }

        public Bundle c() {
            Bundle bundle = new Bundle();
            long j10 = this.f11753a;
            g gVar = f11747f;
            if (j10 != gVar.f11753a) {
                bundle.putLong(f11748g, j10);
            }
            long j11 = this.f11754b;
            if (j11 != gVar.f11754b) {
                bundle.putLong(f11749h, j11);
            }
            long j12 = this.f11755c;
            if (j12 != gVar.f11755c) {
                bundle.putLong(f11750i, j12);
            }
            float f10 = this.f11756d;
            if (f10 != gVar.f11756d) {
                bundle.putFloat(f11751j, f10);
            }
            float f11 = this.f11757e;
            if (f11 != gVar.f11757e) {
                bundle.putFloat(f11752k, f11);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f11753a == gVar.f11753a && this.f11754b == gVar.f11754b && this.f11755c == gVar.f11755c && this.f11756d == gVar.f11756d && this.f11757e == gVar.f11757e;
        }

        public int hashCode() {
            long j10 = this.f11753a;
            long j11 = this.f11754b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f11755c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f11756d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f11757e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        private g(a aVar) {
            this(aVar.f11758a, aVar.f11759b, aVar.f11760c, aVar.f11761d, aVar.f11762e);
        }

        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f11753a = j10;
            this.f11754b = j11;
            this.f11755c = j12;
            this.f11756d = f10;
            this.f11757e = f11;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f11763k = p037c1.S.L0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f11764l = p037c1.S.L0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f11765m = p037c1.S.L0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f11766n = p037c1.S.L0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f11767o = p037c1.S.L0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f11768p = p037c1.S.L0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f11769q = p037c1.S.L0(6);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f11770r = p037c1.S.L0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f11771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f11773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f11774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<T> f11775e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f11776f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AbstractC1093y<k> f11777g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Deprecated
        public final List<j> f11778h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Object f11779i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f11780j;

        public static h a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f11765m);
            f fVarC = bundle2 == null ? null : f.c(bundle2);
            Bundle bundle3 = bundle.getBundle(f11766n);
            b bVarA = bundle3 != null ? b.a(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f11767o);
            AbstractC1093y abstractC1093yZ = parcelableArrayList == null ? AbstractC1093y.z() : C1777d.d(new S8.f() { // from class: Z0.B
                @Override // S8.f
                public final Object apply(Object obj) {
                    return T.p((Bundle) obj);
                }
            }, parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f11769q);
            return new h((Uri) C1774a.f((Uri) bundle.getParcelable(f11763k)), bundle.getString(f11764l), fVarC, bVarA, abstractC1093yZ, bundle.getString(f11768p), parcelableArrayList2 == null ? AbstractC1093y.z() : C1777d.d(new S8.f() { // from class: Z0.C
                @Override // S8.f
                public final Object apply(Object obj) {
                    return A.k.b((Bundle) obj);
                }
            }, parcelableArrayList2), null, bundle.getLong(f11770r, -9223372036854775807L));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f11763k, this.f11771a);
            String str = this.f11772b;
            if (str != null) {
                bundle.putString(f11764l, str);
            }
            f fVar = this.f11773c;
            if (fVar != null) {
                bundle.putBundle(f11765m, fVar.e());
            }
            b bVar = this.f11774d;
            if (bVar != null) {
                bundle.putBundle(f11766n, bVar.b());
            }
            if (!this.f11775e.isEmpty()) {
                bundle.putParcelableArrayList(f11767o, C1777d.h(this.f11775e, new S8.f() { // from class: Z0.D
                    @Override // S8.f
                    public final Object apply(Object obj) {
                        return ((T) obj).t();
                    }
                }));
            }
            String str2 = this.f11776f;
            if (str2 != null) {
                bundle.putString(f11768p, str2);
            }
            if (!this.f11777g.isEmpty()) {
                bundle.putParcelableArrayList(f11769q, C1777d.h(this.f11777g, new S8.f() { // from class: Z0.E
                    @Override // S8.f
                    public final Object apply(Object obj) {
                        return ((A.k) obj).c();
                    }
                }));
            }
            long j10 = this.f11780j;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f11770r, j10);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f11771a.equals(hVar.f11771a) && p037c1.S.f(this.f11772b, hVar.f11772b) && p037c1.S.f(this.f11773c, hVar.f11773c) && p037c1.S.f(this.f11774d, hVar.f11774d) && this.f11775e.equals(hVar.f11775e) && p037c1.S.f(this.f11776f, hVar.f11776f) && this.f11777g.equals(hVar.f11777g) && p037c1.S.f(this.f11779i, hVar.f11779i) && p037c1.S.f(Long.valueOf(this.f11780j), Long.valueOf(hVar.f11780j));
        }

        public int hashCode() {
            int iHashCode = this.f11771a.hashCode() * 31;
            String str = this.f11772b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f11773c;
            int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            b bVar = this.f11774d;
            int iHashCode4 = (((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f11775e.hashCode()) * 31;
            String str2 = this.f11776f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f11777g.hashCode()) * 31;
            Object obj = this.f11779i;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f11780j);
        }

        private h(Uri uri, String str, f fVar, b bVar, List<T> list, String str2, AbstractC1093y<k> abstractC1093y, Object obj, long j10) {
            this.f11771a = uri;
            this.f11772b = I.t(str);
            this.f11773c = fVar;
            this.f11774d = bVar;
            this.f11775e = list;
            this.f11776f = str2;
            this.f11777g = abstractC1093y;
            AbstractC1093y.a aVarS = AbstractC1093y.s();
            for (int i10 = 0; i10 < abstractC1093y.size(); i10++) {
                aVarS.a(abstractC1093y.get(i10).a().j());
            }
            this.f11778h = aVarS.k();
            this.f11779i = obj;
            this.f11780j = j10;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f11781d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f11782e = p037c1.S.L0(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f11783f = p037c1.S.L0(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f11784g = p037c1.S.L0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f11785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f11787c;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f11788a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f11789b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f11790c;

            public i d() {
                return new i(this);
            }

            public a e(Bundle bundle) {
                this.f11790c = bundle;
                return this;
            }

            public a f(Uri uri) {
                this.f11788a = uri;
                return this;
            }

            public a g(String str) {
                this.f11789b = str;
                return this;
            }
        }

        public static i a(Bundle bundle) {
            return new a().f((Uri) bundle.getParcelable(f11782e)).g(bundle.getString(f11783f)).e(bundle.getBundle(f11784g)).d();
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            Uri uri = this.f11785a;
            if (uri != null) {
                bundle.putParcelable(f11782e, uri);
            }
            String str = this.f11786b;
            if (str != null) {
                bundle.putString(f11783f, str);
            }
            Bundle bundle2 = this.f11787c;
            if (bundle2 != null) {
                bundle.putBundle(f11784g, bundle2);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (p037c1.S.f(this.f11785a, iVar.f11785a) && p037c1.S.f(this.f11786b, iVar.f11786b)) {
                if ((this.f11787c == null) == (iVar.f11787c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f11785a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f11786b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f11787c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f11785a = aVar.f11788a;
            this.f11786b = aVar.f11789b;
            this.f11787c = aVar.f11790c;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @Deprecated
    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f11791h = p037c1.S.L0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f11792i = p037c1.S.L0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f11793j = p037c1.S.L0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f11794k = p037c1.S.L0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f11795l = p037c1.S.L0(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f11796m = p037c1.S.L0(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f11797n = p037c1.S.L0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f11798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11801d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11802e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f11803f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f11804g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f11805a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f11806b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f11807c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f11808d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f11809e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f11810f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f11811g;

            /* JADX INFO: Access modifiers changed from: private */
            public j j() {
                return new j(this);
            }

            public k i() {
                return new k(this);
            }

            public a k(String str) {
                this.f11811g = str;
                return this;
            }

            public a l(String str) {
                this.f11810f = str;
                return this;
            }

            public a m(String str) {
                this.f11807c = str;
                return this;
            }

            public a n(String str) {
                this.f11806b = I.t(str);
                return this;
            }

            public a o(int i10) {
                this.f11809e = i10;
                return this;
            }

            public a p(int i10) {
                this.f11808d = i10;
                return this;
            }

            public a(Uri uri) {
                this.f11805a = uri;
            }

            private a(k kVar) {
                this.f11805a = kVar.f11798a;
                this.f11806b = kVar.f11799b;
                this.f11807c = kVar.f11800c;
                this.f11808d = kVar.f11801d;
                this.f11809e = kVar.f11802e;
                this.f11810f = kVar.f11803f;
                this.f11811g = kVar.f11804g;
            }
        }

        public static k b(Bundle bundle) {
            Uri uri = (Uri) C1774a.f((Uri) bundle.getParcelable(f11791h));
            String string = bundle.getString(f11792i);
            String string2 = bundle.getString(f11793j);
            int i10 = bundle.getInt(f11794k, 0);
            int i11 = bundle.getInt(f11795l, 0);
            String string3 = bundle.getString(f11796m);
            return new a(uri).n(string).m(string2).p(i10).o(i11).l(string3).k(bundle.getString(f11797n)).i();
        }

        public a a() {
            return new a();
        }

        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f11791h, this.f11798a);
            String str = this.f11799b;
            if (str != null) {
                bundle.putString(f11792i, str);
            }
            String str2 = this.f11800c;
            if (str2 != null) {
                bundle.putString(f11793j, str2);
            }
            int i10 = this.f11801d;
            if (i10 != 0) {
                bundle.putInt(f11794k, i10);
            }
            int i11 = this.f11802e;
            if (i11 != 0) {
                bundle.putInt(f11795l, i11);
            }
            String str3 = this.f11803f;
            if (str3 != null) {
                bundle.putString(f11796m, str3);
            }
            String str4 = this.f11804g;
            if (str4 != null) {
                bundle.putString(f11797n, str4);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f11798a.equals(kVar.f11798a) && p037c1.S.f(this.f11799b, kVar.f11799b) && p037c1.S.f(this.f11800c, kVar.f11800c) && this.f11801d == kVar.f11801d && this.f11802e == kVar.f11802e && p037c1.S.f(this.f11803f, kVar.f11803f) && p037c1.S.f(this.f11804g, kVar.f11804g);
        }

        public int hashCode() {
            int iHashCode = this.f11798a.hashCode() * 31;
            String str = this.f11799b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f11800c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f11801d) * 31) + this.f11802e) * 31;
            String str3 = this.f11803f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f11804g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f11798a = aVar.f11805a;
            this.f11799b = aVar.f11806b;
            this.f11800c = aVar.f11807c;
            this.f11801d = aVar.f11808d;
            this.f11802e = aVar.f11809e;
            this.f11803f = aVar.f11810f;
            this.f11804g = aVar.f11811g;
        }
    }

    public static A b(Bundle bundle) {
        String str = (String) C1774a.f(bundle.getString(f11666j, ""));
        Bundle bundle2 = bundle.getBundle(f11667k);
        g gVarB = bundle2 == null ? g.f11747f : g.b(bundle2);
        Bundle bundle3 = bundle.getBundle(f11668l);
        G gB = bundle3 == null ? G.f11814J : G.b(bundle3);
        Bundle bundle4 = bundle.getBundle(f11669m);
        e eVarB = bundle4 == null ? e.f11719p : d.b(bundle4);
        Bundle bundle5 = bundle.getBundle(f11670n);
        i iVarA = bundle5 == null ? i.f11781d : i.a(bundle5);
        Bundle bundle6 = bundle.getBundle(f11671o);
        return new A(str, eVarB, bundle6 == null ? null : h.a(bundle6), gVarB, gB, iVarA);
    }

    public static A c(Uri uri) {
        return new c().i(uri).a();
    }

    public static A d(String str) {
        return new c().j(str).a();
    }

    private Bundle f(boolean z10) {
        h hVar;
        Bundle bundle = new Bundle();
        if (!this.f11672a.equals("")) {
            bundle.putString(f11666j, this.f11672a);
        }
        if (!this.f11675d.equals(g.f11747f)) {
            bundle.putBundle(f11667k, this.f11675d.c());
        }
        if (!this.f11676e.equals(G.f11814J)) {
            bundle.putBundle(f11668l, this.f11676e.e());
        }
        if (!this.f11677f.equals(d.f11699h)) {
            bundle.putBundle(f11669m, this.f11677f.c());
        }
        if (!this.f11679h.equals(i.f11781d)) {
            bundle.putBundle(f11670n, this.f11679h.b());
        }
        if (z10 && (hVar = this.f11673b) != null) {
            bundle.putBundle(f11671o, hVar.b());
        }
        return bundle;
    }

    public c a() {
        return new c();
    }

    public Bundle e() {
        return f(false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return p037c1.S.f(this.f11672a, a10.f11672a) && this.f11677f.equals(a10.f11677f) && p037c1.S.f(this.f11673b, a10.f11673b) && p037c1.S.f(this.f11675d, a10.f11675d) && p037c1.S.f(this.f11676e, a10.f11676e) && p037c1.S.f(this.f11679h, a10.f11679h);
    }

    public Bundle g() {
        return f(true);
    }

    public int hashCode() {
        int iHashCode = this.f11672a.hashCode() * 31;
        h hVar = this.f11673b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f11675d.hashCode()) * 31) + this.f11677f.hashCode()) * 31) + this.f11676e.hashCode()) * 31) + this.f11679h.hashCode();
    }

    private A(String str, e eVar, h hVar, g gVar, G g10, i iVar) {
        this.f11672a = str;
        this.f11673b = hVar;
        this.f11674c = hVar;
        this.f11675d = gVar;
        this.f11676e = g10;
        this.f11677f = eVar;
        this.f11678g = eVar;
        this.f11679h = iVar;
    }
}
