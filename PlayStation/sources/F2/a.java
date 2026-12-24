package F2;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: ApiFeature.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements F2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<a> f2249c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2251b;

    /* JADX INFO: renamed from: F2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiFeature.java */
    private static class C0034a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Set<String> f2252a = new HashSet(Arrays.asList(r.d().a()));
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class e extends a {
        e(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // F2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.f2250a = str;
        this.f2251b = str2;
        f2249c.add(this);
    }

    public static Set<a> e() {
        return Collections.unmodifiableSet(f2249c);
    }

    @Override // F2.g
    public boolean a() {
        return c() || d();
    }

    @Override // F2.g
    public String b() {
        return this.f2250a;
    }

    public abstract boolean c();

    public boolean d() {
        return Ce.a.b(C0034a.f2252a, this.f2251b);
    }
}
