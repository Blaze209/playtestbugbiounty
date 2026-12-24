package P4;

import L4.k;
import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements Cloneable, Closeable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f7112y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f7114q = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final i<T> f7115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final c f7116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final Throwable f7117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Class<a> f7111x = a.class;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final h<Closeable> f7113z = new C0100a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final c f7110A = new b();

    /* JADX INFO: renamed from: P4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloseableReference.java */
    class C0100a implements h<Closeable> {
        C0100a() {
        }

        @Override // P4.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Closeable closeable) {
            try {
                L4.b.a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: CloseableReference.java */
    class b implements c {
        b() {
        }

        @Override // P4.a.c
        public void a(i<Object> iVar, Throwable th) {
            Object objF = iVar.f();
            M4.a.H(a.f7111x, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(iVar)), objF == null ? null : objF.getClass().getName());
        }

        @Override // P4.a.c
        public boolean b() {
            return false;
        }
    }

    /* JADX INFO: compiled from: CloseableReference.java */
    public interface c {
        void a(i<Object> iVar, Throwable th);

        boolean b();
    }

    protected a(i<T> iVar, c cVar, Throwable th) {
        this.f7115u = (i) k.g(iVar);
        iVar.b();
        this.f7116v = cVar;
        this.f7117w = th;
    }

    public static boolean L0(a<?> aVar) {
        return aVar != null && aVar.B0();
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;)LP4/a<TT;>; */
    public static a T0(Closeable closeable) {
        return Y0(closeable, f7113z);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;LP4/a$c;)LP4/a<TT;>; */
    public static a V0(Closeable closeable, c cVar) {
        if (closeable == null) {
            return null;
        }
        return d1(closeable, f7113z, cVar, cVar.b() ? new Throwable() : null);
    }

    public static <T> a<T> Y0(T t10, h<T> hVar) {
        return b1(t10, hVar, f7110A);
    }

    public static <T> a<T> b0(a<T> aVar) {
        if (aVar != null) {
            return aVar.T();
        }
        return null;
    }

    public static <T> a<T> b1(T t10, h<T> hVar, c cVar) {
        if (t10 == null) {
            return null;
        }
        return d1(t10, hVar, cVar, cVar.b() ? new Throwable() : null);
    }

    public static <T> a<T> d1(T t10, h<T> hVar, c cVar, Throwable th) {
        if (t10 == null) {
            return null;
        }
        if ((t10 instanceof Bitmap) || (t10 instanceof d)) {
            int i10 = f7112y;
            if (i10 == 1) {
                return new P4.c(t10, hVar, cVar, th);
            }
            if (i10 == 2) {
                return new g(t10, hVar, cVar, th);
            }
            if (i10 == 3) {
                return new e(t10);
            }
        }
        return new P4.b(t10, hVar, cVar, th);
    }

    public static <T> List<a<T>> e0(Collection<a<T>> collection) {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<a<T>> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(b0(it.next()));
        }
        return arrayList;
    }

    public static void i0(a<?> aVar) {
        if (aVar != null) {
            aVar.close();
        }
    }

    public static void j0(Iterable<? extends a<?>> iterable) {
        if (iterable != null) {
            Iterator<? extends a<?>> it = iterable.iterator();
            while (it.hasNext()) {
                i0(it.next());
            }
        }
    }

    public synchronized boolean B0() {
        return !this.f7114q;
    }

    @Override // 
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public abstract a<T> clone();

    public synchronized a<T> T() {
        if (!B0()) {
            return null;
        }
        return clone();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.f7114q) {
                    return;
                }
                this.f7114q = true;
                this.f7115u.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized T m0() {
        k.i(!this.f7114q);
        return (T) k.g(this.f7115u.f());
    }

    public int v0() {
        if (B0()) {
            return System.identityHashCode(this.f7115u.f());
        }
        return 0;
    }

    protected a(T t10, h<T> hVar, c cVar, Throwable th, boolean z10) {
        this.f7115u = new i<>(t10, hVar, z10);
        this.f7116v = cVar;
        this.f7117w = th;
    }
}
