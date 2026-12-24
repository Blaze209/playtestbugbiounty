package p108g8;

import java.util.Objects;

/* JADX INFO: renamed from: g8.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2617y0 extends AbstractC2407f0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient Object[] f35290w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f35291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final transient int f35292y = 1;

    C2617y0(Object[] objArr, int i10, int i11) {
        this.f35290w = objArr;
        this.f35291x = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2529q.a(i10, this.f35292y, "index");
        Object obj = this.f35290w[i10 + i10 + this.f35291x];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35292y;
    }
}
