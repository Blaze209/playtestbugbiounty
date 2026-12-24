package L9;

import M7.C0858h;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5632c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5633a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f5635c;

        public b a() {
            return new b(this.f5633a, this.f5634b, this.f5635c, null, null);
        }

        public a b(int i10, int... iArr) {
            this.f5633a = i10;
            if (iArr != null) {
                for (int i11 : iArr) {
                    this.f5633a = i11 | this.f5633a;
                }
            }
            return this;
        }
    }

    /* synthetic */ b(int i10, boolean z10, Executor executor, d dVar, e eVar) {
        this.f5630a = i10;
        this.f5631b = z10;
        this.f5632c = executor;
    }

    public final int a() {
        return this.f5630a;
    }

    public final d b() {
        return null;
    }

    public final Executor c() {
        return this.f5632c;
    }

    public final boolean d() {
        return this.f5631b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5630a == bVar.f5630a && this.f5631b == bVar.f5631b && C0858h.b(this.f5632c, bVar.f5632c) && C0858h.b(null, null);
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(this.f5630a), Boolean.valueOf(this.f5631b), this.f5632c, null);
    }
}
