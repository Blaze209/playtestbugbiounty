package T8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: T8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayListMultimap.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C1076g<K, V> extends AbstractC1077h<K, V> {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    transient int f8731z;

    private C1076g() {
        this(12, 3);
    }

    public static <K, V> C1076g<K, V> C() {
        return new C1076g<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T8.AbstractC1072c
    /* JADX INFO: renamed from: B */
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return super.get(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // T8.AbstractC1073d
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public List<V> s() {
        return new ArrayList(this.f8731z);
    }

    @Override // T8.AbstractC1073d, T8.AbstractC1075f, T8.J
    public /* bridge */ /* synthetic */ Collection a() {
        return super.a();
    }

    @Override // T8.AbstractC1072c, T8.AbstractC1075f, T8.J
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // T8.AbstractC1075f, T8.J
    public /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        return super.b(obj, obj2);
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ boolean c(Object obj) {
        return super.c(obj);
    }

    @Override // T8.AbstractC1073d, T8.J
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // T8.AbstractC1072c, T8.AbstractC1075f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ Set i() {
        return super.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ boolean j(Object obj, Iterable iterable) {
        return super.j(obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T8.AbstractC1072c, T8.AbstractC1073d, T8.J
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // T8.AbstractC1075f, T8.J
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // T8.AbstractC1073d, T8.J
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // T8.AbstractC1073d, T8.AbstractC1075f, T8.J
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    private C1076g(int i10, int i11) {
        super(S.c(i10));
        C1080k.b(i11, "expectedValuesPerKey");
        this.f8731z = i11;
    }
}
