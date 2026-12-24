package S8;

import java.io.Serializable;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: compiled from: Suppliers.java */
    static class a<T> implements s<T>, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private transient Object f7977q = new Object();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final s<T> f7978u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        volatile transient boolean f7979v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        transient T f7980w;

        a(s<T> sVar) {
            this.f7978u = (s) n.j(sVar);
        }

        @Override // S8.s
        public T get() {
            if (!this.f7979v) {
                synchronized (this.f7977q) {
                    try {
                        if (!this.f7979v) {
                            T t10 = this.f7978u.get();
                            this.f7980w = t10;
                            this.f7979v = true;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) i.a(this.f7980w);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.f7979v) {
                obj = "<supplier that returned " + this.f7980w + ">";
            } else {
                obj = this.f7978u;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    static class b<T> implements s<T> {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final s<Void> f7981w = new s() { // from class: S8.u
            @Override // S8.s
            public final Object get() {
                return t.b.b();
            }
        };

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f7982q = new Object();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private volatile s<T> f7983u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private T f7984v;

        b(s<T> sVar) {
            this.f7983u = (s) n.j(sVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void b() {
            throw new IllegalStateException();
        }

        @Override // S8.s
        public T get() {
            s<T> sVar = this.f7983u;
            s<T> sVar2 = (s<T>) f7981w;
            if (sVar != sVar2) {
                synchronized (this.f7982q) {
                    try {
                        if (this.f7983u != sVar2) {
                            T t10 = this.f7983u.get();
                            this.f7984v = t10;
                            this.f7983u = sVar2;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) i.a(this.f7984v);
        }

        public String toString() {
            Object obj = this.f7983u;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == f7981w) {
                obj = "<supplier that returned " + this.f7984v + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static <T> s<T> a(s<T> sVar) {
        if ((sVar instanceof b) || (sVar instanceof a)) {
            return sVar;
        }
        return sVar instanceof Serializable ? new a(sVar) : new b(sVar);
    }
}
