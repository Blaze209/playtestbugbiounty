package p044c8;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class F extends A {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ G f22616w;

    F(G g10) {
        this.f22616w = g10;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return new AbstractMap.SimpleImmutableEntry(this.f22616w.f22623v.f22627v.f22658x.get(i10), this.f22616w.f22623v.f22628w.get(i10));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22616w.f22623v.size();
    }
}
