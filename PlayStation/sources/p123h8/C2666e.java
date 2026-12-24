package p123h8;

/* JADX INFO: renamed from: h8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2666e implements InterfaceC2701j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC2694i f36150b;

    C2666e(int i10, EnumC2694i enumC2694i) {
        this.f36149a = i10;
        this.f36150b = enumC2694i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC2701j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC2701j)) {
            return false;
        }
        InterfaceC2701j interfaceC2701j = (InterfaceC2701j) obj;
        return this.f36149a == interfaceC2701j.zza() && this.f36150b.equals(interfaceC2701j.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f36149a ^ 14552422) + (this.f36150b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f36149a + "intEncoding=" + this.f36150b + ')';
    }

    @Override // p123h8.InterfaceC2701j
    public final int zza() {
        return this.f36149a;
    }

    @Override // p123h8.InterfaceC2701j
    public final EnumC2694i zzb() {
        return this.f36150b;
    }
}
