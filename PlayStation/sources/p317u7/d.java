package p317u7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f47506c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f47508b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f47509a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f47510b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f47509a, Collections.unmodifiableList(this.f47510b));
        }

        public a b(List<c> list) {
            this.f47510b = list;
            return this;
        }

        public a c(String str) {
            this.f47509a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f47507a = str;
        this.f47508b = list;
    }

    public static a c() {
        return new a();
    }

    @p139i9.d(tag = 2)
    public List<c> a() {
        return this.f47508b;
    }

    @p139i9.d(tag = 1)
    public String b() {
        return this.f47507a;
    }
}
