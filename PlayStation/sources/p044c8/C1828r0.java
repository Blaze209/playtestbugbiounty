package p044c8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: c8.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1828r0 extends AbstractC1832t0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22733q = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f22734u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ A0 f22735v;

    C1828r0(A0 a10) {
        this.f22735v = a10;
        this.f22734u = a10.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22733q < this.f22734u;
    }

    @Override // p044c8.InterfaceC1836v0
    public final byte zza() {
        int i10 = this.f22733q;
        if (i10 >= this.f22734u) {
            throw new NoSuchElementException();
        }
        this.f22733q = i10 + 1;
        return this.f22735v.c(i10);
    }
}
