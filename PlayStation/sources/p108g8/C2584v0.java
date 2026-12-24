package p108g8;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: g8.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2584v0 extends AbstractC2407f0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ C2595w0 f35221w;

    C2584v0(C2595w0 c2595w0) {
        this.f35221w = c2595w0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C2529q.a(i10, this.f35221w.f35262x, "index");
        int i11 = i10 + i10;
        Object obj = this.f35221w.f35261w[i11];
        Objects.requireNonNull(obj);
        Object obj2 = this.f35221w.f35261w[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35221w.f35262x;
    }
}
