package p317u7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p139i9.d;
import p272r7.l;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f47480e = new C0548a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f47482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f47483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f47484d;

    /* JADX INFO: renamed from: u7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C0548a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f47485a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f47486b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f47487c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f47488d = "";

        C0548a() {
        }

        public C0548a a(d dVar) {
            this.f47486b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f47485a, Collections.unmodifiableList(this.f47486b), this.f47487c, this.f47488d);
        }

        public C0548a c(String str) {
            this.f47488d = str;
            return this;
        }

        public C0548a d(b bVar) {
            this.f47487c = bVar;
            return this;
        }

        public C0548a e(f fVar) {
            this.f47485a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.f47481a = fVar;
        this.f47482b = list;
        this.f47483c = bVar;
        this.f47484d = str;
    }

    public static C0548a e() {
        return new C0548a();
    }

    @d(tag = 4)
    public String a() {
        return this.f47484d;
    }

    @d(tag = 3)
    public b b() {
        return this.f47483c;
    }

    @d(tag = 2)
    public List<d> c() {
        return this.f47482b;
    }

    @d(tag = 1)
    public f d() {
        return this.f47481a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
