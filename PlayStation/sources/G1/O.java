package G1;

import Z0.C1276u;
import Z0.InterfaceC1267k;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface O {

    /* JADX INFO: compiled from: TrackOutput.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f2740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2742d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f2739a = i10;
            this.f2740b = bArr;
            this.f2741c = i11;
            this.f2742d = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2739a == aVar.f2739a && this.f2741c == aVar.f2741c && this.f2742d == aVar.f2742d && Arrays.equals(this.f2740b, aVar.f2740b);
        }

        public int hashCode() {
            return (((((this.f2739a * 31) + Arrays.hashCode(this.f2740b)) * 31) + this.f2741c) * 31) + this.f2742d;
        }
    }

    void a(long j10, int i10, int i11, int i12, a aVar);

    default void b(p037c1.C c10, int i10) {
        c(c10, i10, 0);
    }

    void c(p037c1.C c10, int i10, int i11);

    default int d(InterfaceC1267k interfaceC1267k, int i10, boolean z10) {
        return e(interfaceC1267k, i10, z10, 0);
    }

    int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11);

    void f(C1276u c1276u);
}
