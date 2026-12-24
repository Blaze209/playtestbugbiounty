package p287s7;

import java.util.Arrays;
import p272r7.i;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<i> f46174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f46175b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<i> f46176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f46177b;

        b() {
        }

        @Override // s7.f.a
        public f a() {
            String str = "";
            if (this.f46176a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f46176a, this.f46177b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // s7.f.a
        public f.a b(Iterable<i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f46176a = iterable;
            return this;
        }

        @Override // s7.f.a
        public f.a c(byte[] bArr) {
            this.f46177b = bArr;
            return this;
        }
    }

    @Override // p287s7.f
    public Iterable<i> b() {
        return this.f46174a;
    }

    @Override // p287s7.f
    public byte[] c() {
        return this.f46175b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f46174a.equals(fVar.b())) {
            if (Arrays.equals(this.f46175b, fVar instanceof a ? ((a) fVar).f46175b : fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f46174a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f46175b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f46174a + ", extras=" + Arrays.toString(this.f46175b) + "}";
    }

    private a(Iterable<i> iterable, byte[] bArr) {
        this.f46174a = iterable;
        this.f46175b = bArr;
    }
}
