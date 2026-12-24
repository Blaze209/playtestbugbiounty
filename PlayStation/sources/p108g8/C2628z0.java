package p108g8;

import java.util.Objects;

/* JADX INFO: renamed from: g8.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2628z0 extends AbstractC2431h0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient Object[] f35297w;

    private C2628z0(Object obj, Object[] objArr, int i10) {
        this.f35297w = objArr;
    }

    static C2628z0 h(int i10, Object[] objArr, C2419g0 c2419g0) {
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[1];
        Objects.requireNonNull(obj2);
        J.b(obj, obj2);
        return new C2628z0(null, objArr, 1);
    }

    @Override // p108g8.AbstractC2431h0
    final AbstractC2347a0 a() {
        return new C2617y0(this.f35297w, 1, 1);
    }

    @Override // p108g8.AbstractC2431h0
    final AbstractC2442i0 d() {
        return new C2595w0(this, this.f35297w, 0, 1);
    }

    @Override // p108g8.AbstractC2431h0
    final AbstractC2442i0 e() {
        return new C2606x0(this, new C2617y0(this.f35297w, 0, 1));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // p108g8.AbstractC2431h0, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f35297w;
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                Objects.requireNonNull(obj2);
            } else {
                obj2 = null;
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return 1;
    }
}
