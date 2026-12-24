package p092f8;

/* JADX INFO: renamed from: f8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2227i implements InterfaceC2257n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC2251m f33255b;

    C2227i(int i10, EnumC2251m enumC2251m) {
        this.f33254a = i10;
        this.f33255b = enumC2251m;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC2257n.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC2257n)) {
            return false;
        }
        InterfaceC2257n interfaceC2257n = (InterfaceC2257n) obj;
        return this.f33254a == interfaceC2257n.zza() && this.f33255b.equals(interfaceC2257n.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f33254a ^ 14552422) + (this.f33255b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f33254a + "intEncoding=" + this.f33255b + ')';
    }

    @Override // p092f8.InterfaceC2257n
    public final int zza() {
        return this.f33254a;
    }

    @Override // p092f8.InterfaceC2257n
    public final EnumC2251m zzb() {
        return this.f33255b;
    }
}
