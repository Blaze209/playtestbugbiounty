package p108g8;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: g8.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2595w0 extends AbstractC2442i0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient AbstractC2431h0 f35260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient Object[] f35261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f35262x = 1;

    C2595w0(AbstractC2431h0 abstractC2431h0, Object[] objArr, int i10, int i11) {
        this.f35260v = abstractC2431h0;
        this.f35261w = objArr;
    }

    @Override // p108g8.AbstractC2347a0
    final int b(Object[] objArr, int i10) {
        return o().b(objArr, i10);
    }

    @Override // p108g8.AbstractC2347a0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f35260v.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p108g8.AbstractC2347a0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return o().listIterator(0);
    }

    @Override // p108g8.AbstractC2347a0
    /* JADX INFO: renamed from: m */
    public final D0 iterator() {
        return o().listIterator(0);
    }

    @Override // p108g8.AbstractC2442i0
    final AbstractC2407f0 p() {
        return new C2584v0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f35262x;
    }
}
