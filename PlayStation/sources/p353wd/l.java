package p353wd;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f48323e;

    /* JADX INFO: compiled from: LazyField.java */
    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Map.Entry<K, l> f48324q;

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f48324q.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            l value = this.f48324q.getValue();
            if (value == null) {
                return null;
            }
            return value.e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof q) {
                return this.f48324q.getValue().d((q) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, l> entry) {
            this.f48324q = entry;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f48325q;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f48325q = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f48325q.next();
            return next.getValue() instanceof l ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48325q.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f48325q.remove();
        }
    }

    public q e() {
        return c(this.f48323e);
    }

    public boolean equals(Object obj) {
        return e().equals(obj);
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return e().toString();
    }
}
