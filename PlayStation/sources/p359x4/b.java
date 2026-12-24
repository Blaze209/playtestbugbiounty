package p359x4;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DomainPinningPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final URL f49487g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<d> f49490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Date f49491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f49492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<URL> f49493f;

    /* JADX INFO: compiled from: DomainPinningPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f49494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f49495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<String> f49496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f49497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f49498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Set<String> f49499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Boolean f49500g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private a f49501h = null;

        public b a() {
            a aVar = this.f49501h;
            if (aVar != null) {
                if (this.f49495b == null) {
                    this.f49495b = aVar.g();
                }
                if (this.f49496c == null) {
                    this.f49496c = this.f49501h.c();
                }
                if (this.f49497d == null) {
                    this.f49497d = this.f49501h.b();
                }
                if (this.f49498e == null) {
                    this.f49498e = this.f49501h.f();
                }
                if (this.f49499f == null) {
                    this.f49499f = this.f49501h.d();
                }
                if (this.f49500g == null) {
                    this.f49500g = this.f49501h.e();
                }
            }
            if (this.f49496c == null) {
                return null;
            }
            return new b(this.f49494a, this.f49495b, this.f49496c, this.f49498e, this.f49497d, this.f49499f, this.f49500g);
        }

        Date b() {
            return this.f49497d;
        }

        Set<String> c() {
            return this.f49496c;
        }

        Set<String> d() {
            return this.f49499f;
        }

        Boolean e() {
            return this.f49500g;
        }

        Boolean f() {
            return this.f49498e;
        }

        Boolean g() {
            return this.f49495b;
        }

        public a h(Date date) {
            this.f49497d = date;
            return this;
        }

        public a i(String str) {
            this.f49494a = str;
            return this;
        }

        public a j(a aVar) {
            for (a aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f49501h) {
                if (aVar2 == this) {
                    throw new IllegalArgumentException("Loops are not allowed in Builder parents");
                }
            }
            this.f49501h = aVar;
            return this;
        }

        public a k(Set<String> set) {
            this.f49496c = set;
            return this;
        }

        public a l(Set<String> set) {
            this.f49499f = set;
            return this;
        }

        public a m(Boolean bool) {
            this.f49500g = bool;
            return this;
        }

        public a n(Boolean bool) {
            this.f49498e = bool;
            return this;
        }

        public a o(Boolean bool) {
            this.f49495b = bool;
            return this;
        }
    }

    static {
        try {
            f49487g = new URL("https://overmind.datatheorem.com/trustkit/report");
        } catch (MalformedURLException unused) {
            throw new IllegalStateException("Bad DEFAULT_REPORTING_URL");
        }
    }

    b(String str, Boolean bool, Set<String> set, Boolean bool2, Date date, Set<String> set2, Boolean bool3) {
        if (!c.c().f(str)) {
            throw new p359x4.a("Tried to pin an invalid domain: " + str);
        }
        String strTrim = str.trim();
        this.f49488a = strTrim;
        set = set == null ? new HashSet<>() : set;
        if (bool2 == null) {
            this.f49492e = false;
        } else {
            this.f49492e = bool2.booleanValue();
        }
        if (bool == null) {
            this.f49489b = false;
        } else {
            this.f49489b = bool.booleanValue();
        }
        if (set.isEmpty() && this.f49492e) {
            throw new p359x4.a("An empty pin-set was supplied for domain " + strTrim + " with the enforcePinning set to true. An empty pin-set disables pinning and can't be use with enforcePinning set to true.");
        }
        if (set.size() < 2 && this.f49492e) {
            throw new p359x4.a("Less than two pins were supplied for domain " + strTrim + ". This might brick your App; please review the Getting Started guide in ./docs/getting-started.md");
        }
        this.f49490c = new HashSet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            this.f49490c.add(new d(it.next()));
        }
        this.f49493f = new HashSet();
        if (set2 != null) {
            Iterator<String> it2 = set2.iterator();
            while (it2.hasNext()) {
                this.f49493f.add(new URL(it2.next()));
            }
        }
        if (bool3 == null || !bool3.booleanValue()) {
            this.f49493f.add(f49487g);
        }
        this.f49491d = date;
    }

    public String a() {
        return this.f49488a;
    }

    public Set<d> b() {
        return this.f49490c;
    }

    public Set<URL> c() {
        return this.f49493f;
    }

    public boolean d() {
        return this.f49492e;
    }

    public boolean e() {
        return this.f49489b;
    }

    public String toString() {
        return "DomainPinningPolicy{hostname = " + this.f49488a + "\nknownPins = " + Arrays.toString(this.f49490c.toArray()) + "\nshouldEnforcePinning = " + this.f49492e + "\nreportUris = " + this.f49493f + "\nshouldIncludeSubdomains = " + this.f49489b + "\n}";
    }
}
