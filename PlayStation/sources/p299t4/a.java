package p299t4;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g<Object> f46775a = new C0539a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // t4.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // t4.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface d<T> {
        T create();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    private static final class e<T> implements p340w0.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<T> f46776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f46777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p340w0.d<T> f46778c;

        e(p340w0.d<T> dVar, d<T> dVar2, g<T> gVar) {
            this.f46778c = dVar;
            this.f46776a = dVar2;
            this.f46777b = gVar;
        }

        @Override // p340w0.d
        public boolean a(T t10) {
            if (t10 instanceof f) {
                ((f) t10).f().b(true);
            }
            this.f46777b.a(t10);
            return this.f46778c.a(t10);
        }

        @Override // p340w0.d
        public T b() {
            T tB = this.f46778c.b();
            if (tB == null) {
                tB = this.f46776a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof f) {
                ((f) tB).f().b(false);
            }
            return tB;
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface f {
        p299t4.c f();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(T t10);
    }

    private static <T extends f> p340w0.d<T> a(p340w0.d<T> dVar, d<T> dVar2) {
        return b(dVar, dVar2, c());
    }

    private static <T> p340w0.d<T> b(p340w0.d<T> dVar, d<T> dVar2, g<T> gVar) {
        return new e(dVar, dVar2, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) f46775a;
    }

    public static <T extends f> p340w0.d<T> d(int i10, d<T> dVar) {
        return a(new p340w0.e(i10), dVar);
    }

    public static <T> p340w0.d<List<T>> e() {
        return f(20);
    }

    public static <T> p340w0.d<List<T>> f(int i10) {
        return b(new p340w0.e(i10), new b(), new c());
    }

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0539a implements g<Object> {
        C0539a() {
        }

        @Override // t4.a.g
        public void a(Object obj) {
        }
    }
}
