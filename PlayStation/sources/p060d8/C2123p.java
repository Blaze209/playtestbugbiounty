package p060d8;

import java.util.Objects;

/* JADX INFO: renamed from: d8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2123p extends AbstractC2113f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient Object[] f31073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f31074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final transient int f31075y;

    C2123p(Object[] objArr, int i10, int i11) {
        this.f31073w = objArr;
        this.f31074x = i10;
        this.f31075y = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Y.a(i10, this.f31075y, "index");
        Object obj = this.f31073w[i10 + i10 + this.f31074x];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31075y;
    }
}
