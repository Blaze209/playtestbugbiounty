package p044c8;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class J extends K implements NavigableSet, Z {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Comparator f22632v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    transient J f22633w;

    J(Comparator comparator) {
        this.f22632v = comparator;
    }

    static U A(Comparator comparator) {
        if (O.f22641q.equals(comparator)) {
            return U.f22657y;
        }
        int i10 = A.f22602v;
        return new U(S.f22645y, comparator);
    }

    @Override // java.util.SortedSet, p044c8.Z
    public final Comparator comparator() {
        return this.f22632v;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        obj.getClass();
        return w(obj, false);
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        obj.getClass();
        return z(obj, true);
    }

    abstract J u();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final J descendingSet() {
        J j10 = this.f22633w;
        if (j10 != null) {
            return j10;
        }
        J jU = u();
        this.f22633w = jU;
        jU.f22633w = this;
        return jU;
    }

    abstract J w(Object obj, boolean z10);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final J subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        obj.getClass();
        obj2.getClass();
        C1826q.c(this.f22632v.compare(obj, obj2) <= 0);
        return y(obj, z10, obj2, z11);
    }

    abstract J y(Object obj, boolean z10, Object obj2, boolean z11);

    abstract J z(Object obj, boolean z10);

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet headSet(Object obj, boolean z10) {
        obj.getClass();
        return w(obj, z10);
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet tailSet(Object obj, boolean z10) {
        obj.getClass();
        return z(obj, z10);
    }
}
