package p139i9;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: AtProtobuf.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f37033b = d.a.DEFAULT;

    /* JADX INFO: renamed from: i9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtProtobuf.java */
    private static final class C0419a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f37035b;

        C0419a(int i10, d.a aVar) {
            this.f37034a = i10;
            this.f37035b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f37034a == dVar.tag() && this.f37035b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f37034a) + (this.f37035b.hashCode() ^ 2041407134);
        }

        @Override // p139i9.d
        public d.a intEncoding() {
            return this.f37035b;
        }

        @Override // p139i9.d
        public int tag() {
            return this.f37034a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f37034a + "intEncoding=" + this.f37035b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0419a(this.f37032a, this.f37033b);
    }

    public a c(int i10) {
        this.f37032a = i10;
        return this;
    }
}
