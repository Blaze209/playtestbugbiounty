package p092f8;

import java.util.Iterator;

/* JADX INFO: renamed from: f8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2191c extends r5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient q5 f32911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient o5 f32912w;

    C2191c(q5 q5Var, o5 o5Var) {
        this.f32911v = q5Var;
        this.f32912w = o5Var;
    }

    @Override // p092f8.k5
    final int b(Object[] objArr, int i10) {
        return this.f32912w.b(objArr, 0);
    }

    @Override // p092f8.k5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f32911v.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f32912w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32911v.size();
    }
}
