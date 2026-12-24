package p108g8;

import java.io.Serializable;

/* JADX INFO: renamed from: g8.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2359b0 extends F implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Object f34912q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Object f34913u;

    C2359b0(Object obj, Object obj2) {
        this.f34912q = obj;
        this.f34913u = obj2;
    }

    @Override // p108g8.F, java.util.Map.Entry
    public final Object getKey() {
        return this.f34912q;
    }

    @Override // p108g8.F, java.util.Map.Entry
    public final Object getValue() {
        return this.f34913u;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
