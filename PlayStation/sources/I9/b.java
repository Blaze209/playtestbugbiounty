package I9;

import M7.C0858h;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f3912c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Float f3913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f3914b;

    /* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Float f3915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f3916b;

        public b a() {
            return new b(this.f3915a, this.f3916b, null);
        }
    }

    /* synthetic */ b(Float f10, Executor executor, d dVar) {
        this.f3913a = f10;
        this.f3914b = executor;
    }

    public Float a() {
        return this.f3913a;
    }

    public Executor b() {
        return this.f3914b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C0858h.b(bVar.f3913a, this.f3913a) && C0858h.b(bVar.f3914b, this.f3914b);
    }

    public int hashCode() {
        return C0858h.c(this.f3913a, this.f3914b);
    }
}
