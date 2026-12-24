package p353wd;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class n extends AbstractList<String> implements RandomAccess, o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o f48330u = new n().l();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<Object> f48331q;

    public n() {
        this.f48331q = new ArrayList();
    }

    private static d c(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        return obj instanceof String ? d.o((String) obj) : d.m((byte[]) obj);
    }

    private static String f(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof d ? ((d) obj).C() : j.b((byte[]) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        this.f48331q.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f48331q.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // p353wd.o
    public List<?> g() {
        return Collections.unmodifiableList(this.f48331q);
    }

    @Override // p353wd.o
    public void h(d dVar) {
        this.f48331q.add(dVar);
        ((AbstractList) this).modCount++;
    }

    @Override // p353wd.o
    public d i(int i10) {
        Object obj = this.f48331q.get(i10);
        d dVarC = c(obj);
        if (dVarC != obj) {
            this.f48331q.set(i10, dVarC);
        }
        return dVarC;
    }

    @Override // p353wd.o
    public o l() {
        return new x(this);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f48331q.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String strC = dVar.C();
            if (dVar.t()) {
                this.f48331q.set(i10, strC);
            }
            return strC;
        }
        byte[] bArr = (byte[]) obj;
        String strB = j.b(bArr);
        if (j.a(bArr)) {
            this.f48331q.set(i10, strB);
        }
        return strB;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        Object objRemove = this.f48331q.remove(i10);
        ((AbstractList) this).modCount++;
        return f(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        return f(this.f48331q.set(i10, str));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f48331q.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof o) {
            collection = ((o) collection).g();
        }
        boolean zAddAll = this.f48331q.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public n(o oVar) {
        this.f48331q = new ArrayList(oVar.size());
        addAll(oVar);
    }
}
