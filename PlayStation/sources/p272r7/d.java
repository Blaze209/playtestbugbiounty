package p272r7;

import java.util.Arrays;
import p242p7.e;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f45660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f45661c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f45663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f45664c;

        b() {
        }

        @Override // r7.o.a
        public o a() {
            String str = "";
            if (this.f45662a == null) {
                str = " backendName";
            }
            if (this.f45664c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f45662a, this.f45663b, this.f45664c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // r7.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f45662a = str;
            return this;
        }

        @Override // r7.o.a
        public o.a c(byte[] bArr) {
            this.f45663b = bArr;
            return this;
        }

        @Override // r7.o.a
        public o.a d(e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f45664c = eVar;
            return this;
        }
    }

    @Override // p272r7.o
    public String b() {
        return this.f45659a;
    }

    @Override // p272r7.o
    public byte[] c() {
        return this.f45660b;
    }

    @Override // p272r7.o
    public e d() {
        return this.f45661c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f45659a.equals(oVar.b())) {
            if (Arrays.equals(this.f45660b, oVar instanceof d ? ((d) oVar).f45660b : oVar.c()) && this.f45661c.equals(oVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f45659a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f45660b)) * 1000003) ^ this.f45661c.hashCode();
    }

    private d(String str, byte[] bArr, e eVar) {
        this.f45659a = str;
        this.f45660b = bArr;
        this.f45661c = eVar;
    }
}
