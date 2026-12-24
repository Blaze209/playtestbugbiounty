package p044c8;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class G extends C {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ H f22623v;

    G(H h10) {
        this.f22623v = h10;
    }

    @Override // p044c8.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return r().listIterator(0);
    }

    @Override // p044c8.D, p044c8.AbstractC1837w
    /* JADX INFO: renamed from: m */
    public final AbstractC1799c0 iterator() {
        return r().listIterator(0);
    }

    @Override // p044c8.D
    final A s() {
        return new F(this);
    }

    @Override // p044c8.C
    final B u() {
        return this.f22623v;
    }
}
