package p044c8;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class T extends D {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Object[] f22648A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final T f22649B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f22650v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f22651w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient Object[] f22652x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final transient int f22653y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final transient int f22654z;

    static {
        Object[] objArr = new Object[0];
        f22648A = objArr;
        f22649B = new T(objArr, 0, objArr, 0, 0);
    }

    T(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f22650v = objArr;
        this.f22651w = i10;
        this.f22652x = objArr2;
        this.f22653y = i11;
        this.f22654z = i12;
    }

    @Override // p044c8.AbstractC1837w
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f22650v, 0, objArr, 0, this.f22654z);
        return this.f22654z;
    }

    @Override // p044c8.AbstractC1837w
    final int c() {
        return this.f22654z;
    }

    @Override // p044c8.AbstractC1837w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Object[] objArr = this.f22652x;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iA = C1835v.a(obj.hashCode());
        while (true) {
            int i10 = iA & this.f22653y;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iA = i10 + 1;
        }
    }

    @Override // p044c8.AbstractC1837w
    final int f() {
        return 0;
    }

    @Override // p044c8.D, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f22651w;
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

    @Override // p044c8.AbstractC1837w
    final Object[] n() {
        return this.f22650v;
    }

    @Override // p044c8.D
    final boolean p() {
        return true;
    }

    @Override // p044c8.D
    final A s() {
        return A.q(this.f22650v, this.f22654z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22654z;
    }
}
