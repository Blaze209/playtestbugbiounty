package p037c1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: c1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CopyOnWriteMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1783j<E> implements Iterable<E> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f22477q = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map<E, Integer> f22478u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Set<E> f22479v = Collections.emptySet();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<E> f22480w = Collections.emptyList();

    public void b(E e10) {
        synchronized (this.f22477q) {
            try {
                ArrayList arrayList = new ArrayList(this.f22480w);
                arrayList.add(e10);
                this.f22480w = Collections.unmodifiableList(arrayList);
                Integer num = this.f22478u.get(e10);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f22479v);
                    hashSet.add(e10);
                    this.f22479v = Collections.unmodifiableSet(hashSet);
                }
                this.f22478u.put(e10, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c(E e10) {
        int iIntValue;
        synchronized (this.f22477q) {
            try {
                iIntValue = this.f22478u.containsKey(e10) ? this.f22478u.get(e10).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public Set<E> d() {
        Set<E> set;
        synchronized (this.f22477q) {
            set = this.f22479v;
        }
        return set;
    }

    public void f(E e10) {
        synchronized (this.f22477q) {
            try {
                Integer num = this.f22478u.get(e10);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f22480w);
                arrayList.remove(e10);
                this.f22480w = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f22478u.remove(e10);
                    HashSet hashSet = new HashSet(this.f22479v);
                    hashSet.remove(e10);
                    this.f22479v = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f22478u.put(e10, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f22477q) {
            it = this.f22480w.iterator();
        }
        return it;
    }
}
