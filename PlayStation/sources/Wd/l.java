package Wd;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C2918b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.I;
import p277rc.AbstractC3172f;
import p277rc.C3175i;
import p277rc.Q;

/* JADX INFO: compiled from: SmartSet.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l<T> extends AbstractC3172f<T> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f10459v = new b(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f10460q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10461u;

    /* JADX INFO: compiled from: SmartSet.kt */
    private static final class a<T> implements Iterator<T>, Gc.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator<T> f10462q;

        public a(T[] array) {
            kotlin.jvm.internal.l.g(array, "array");
            this.f10462q = C2918b.a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10462q.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f10462q.next();
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> l<T> a() {
            return new l<>(null);
        }

        public final <T> l<T> b(Collection<? extends T> set) {
            kotlin.jvm.internal.l.g(set, "set");
            l<T> lVar = new l<>(null);
            lVar.addAll(set);
            return lVar;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    private static final class c<T> implements Iterator<T>, Gc.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final T f10463q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f10464u = true;

        public c(T t10) {
            this.f10463q = t10;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10464u;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f10464u) {
                throw new NoSuchElementException();
            }
            this.f10464u = false;
            return this.f10463q;
        }
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final <T> l<T> c() {
        return f10459v.a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t10) {
        Object obj;
        if (size() == 0) {
            this.f10460q = t10;
        } else if (size() == 1) {
            if (kotlin.jvm.internal.l.c(this.f10460q, t10)) {
                return false;
            }
            this.f10460q = new Object[]{this.f10460q, t10};
        } else if (size() < 5) {
            Object obj2 = this.f10460q;
            kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (C3175i.y(objArr, t10)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetE = Q.e(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetE.add(t10);
                obj = linkedHashSetE;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t10;
                obj = objArrCopyOf;
            }
            this.f10460q = obj;
        } else {
            Object obj3 = this.f10460q;
            kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!I.e(obj3).add(t10)) {
                return false;
            }
        }
        m(size() + 1);
        return true;
    }

    @Override // p277rc.AbstractC3172f
    public int b() {
        return this.f10461u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f10460q = null;
        m(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return kotlin.jvm.internal.l.c(this.f10460q, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f10460q;
            kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return C3175i.y((Object[]) obj2, obj);
        }
        Object obj3 = this.f10460q;
        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.emptySet().iterator();
        }
        if (size() == 1) {
            return new c(this.f10460q);
        }
        if (size() < 5) {
            Object obj = this.f10460q;
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f10460q;
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return I.e(obj2).iterator();
    }

    public void m(int i10) {
        this.f10461u = i10;
    }

    private l() {
    }
}
