package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class H0 implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L0 f34153b;

    H0(int i10, L0 l10) {
        this.f34152a = i10;
        this.f34153b = l10;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return M0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        M0 m10 = (M0) obj;
        return this.f34152a == m10.zza() && this.f34153b.equals(m10.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f34152a ^ 14552422) + (this.f34153b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f34152a + "intEncoding=" + this.f34153b + ')';
    }

    @Override // p108g8.M0
    public final int zza() {
        return this.f34152a;
    }

    @Override // p108g8.M0
    public final L0 zzb() {
        return this.f34153b;
    }
}
