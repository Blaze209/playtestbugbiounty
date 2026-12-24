package G1;

import p037c1.C1774a;

/* JADX INFO: compiled from: SeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public interface J {

    /* JADX INFO: compiled from: SeekMap.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f2723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f2724b;

        public a(K k10) {
            this(k10, k10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2723a.equals(aVar.f2723a) && this.f2724b.equals(aVar.f2724b);
        }

        public int hashCode() {
            return (this.f2723a.hashCode() * 31) + this.f2724b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            sb2.append(this.f2723a);
            if (this.f2723a.equals(this.f2724b)) {
                str = "";
            } else {
                str = ", " + this.f2724b;
            }
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public a(K k10, K k11) {
            this.f2723a = (K) C1774a.f(k10);
            this.f2724b = (K) C1774a.f(k11);
        }
    }

    /* JADX INFO: compiled from: SeekMap.java */
    public static class b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f2725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f2726b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // G1.J
        public boolean f() {
            return false;
        }

        @Override // G1.J
        public a j(long j10) {
            return this.f2726b;
        }

        @Override // G1.J
        public long l() {
            return this.f2725a;
        }

        public b(long j10, long j11) {
            this.f2725a = j10;
            this.f2726b = new a(j11 == 0 ? K.f2727c : new K(0L, j11));
        }
    }

    boolean f();

    a j(long j10);

    long l();
}
