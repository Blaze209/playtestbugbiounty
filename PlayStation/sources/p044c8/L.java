package p044c8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class L extends AbstractC1799c0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f22636q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ Object f22637u;

    L(Object obj) {
        this.f22637u = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f22636q;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f22636q) {
            throw new NoSuchElementException();
        }
        this.f22636q = true;
        return this.f22637u;
    }
}
