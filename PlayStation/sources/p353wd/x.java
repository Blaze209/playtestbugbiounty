package p353wd;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes3.dex */
public class x extends AbstractList<String> implements RandomAccess, o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o f48374q;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ListIterator<String> f48375q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f48376u;

        a(int i10) {
            this.f48376u = i10;
            this.f48375q = x.this.f48374q.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f48375q.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f48375q.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f48375q.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f48375q.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f48375q.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f48375q.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Iterator<String> f48378q;

        b() {
            this.f48378q = x.this.f48374q.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f48378q.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48378q.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public x(o oVar) {
        this.f48374q = oVar;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return this.f48374q.get(i10);
    }

    @Override // p353wd.o
    public List<?> g() {
        return this.f48374q.g();
    }

    @Override // p353wd.o
    public void h(d dVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p353wd.o
    public d i(int i10) {
        return this.f48374q.i(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f48374q.size();
    }

    @Override // p353wd.o
    public o l() {
        return this;
    }
}
