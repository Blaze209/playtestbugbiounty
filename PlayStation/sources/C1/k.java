package C1;

import java.io.IOException;
import p037c1.C1774a;
import p356x1.B;
import p356x1.C3284y;

/* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1216c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1217d;

        public a(int i10, int i11, int i12, int i13) {
            this.f1214a = i10;
            this.f1215b = i11;
            this.f1216c = i12;
            this.f1217d = i13;
        }

        public boolean a(int i10) {
            if (i10 == 1) {
                if (this.f1214a - this.f1215b <= 1) {
                    return false;
                }
            } else if (this.f1216c - this.f1217d <= 1) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1219b;

        public b(int i10, long j10) {
            C1774a.a(j10 >= 0);
            this.f1218a = i10;
            this.f1219b = j10;
        }
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3284y f1220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final B f1221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f1222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1223d;

        public c(C3284y c3284y, B b10, IOException iOException, int i10) {
            this.f1220a = c3284y;
            this.f1221b = b10;
            this.f1222c = iOException;
            this.f1223d = i10;
        }
    }

    long a(c cVar);

    b b(a aVar, c cVar);

    int d(int i10);

    default void c(long j10) {
    }
}
