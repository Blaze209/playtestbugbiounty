package p317u7;

import p139i9.d;

/* JADX INFO: compiled from: GlobalMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f47489b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f47490a;

    /* JADX INFO: compiled from: GlobalMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f47491a = null;

        a() {
        }

        public b a() {
            return new b(this.f47491a);
        }

        public a b(e eVar) {
            this.f47491a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f47490a = eVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public e a() {
        return this.f47490a;
    }
}
