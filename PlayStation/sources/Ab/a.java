package Ab;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ApiExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private final HashMap<Integer, a<T>.CallableC0004a<?>> f543a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f544b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f545c;

    /* JADX INFO: renamed from: Ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiExecutorService.java */
    private final class CallableC0004a<V> implements Callable<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<V, T> f546a;

        public CallableC0004a(b<V, T> bVar) {
            this.f546a = bVar;
        }

        public b<V, T> a() {
            return this.f546a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public V call() {
            V v10;
            Exception e10 = null;
            try {
                this.f546a.k(a.this.f545c);
                Object objA = this.f546a.a(a.this.f545c);
                synchronized (a.this.f543a) {
                    a.this.f543a.remove(Integer.valueOf(hashCode()));
                }
                v10 = (V) this.f546a.i(a.this.f545c, objA);
            } catch (Exception e11) {
                e10 = e11;
                synchronized (a.this.f543a) {
                    a.this.f543a.remove(Integer.valueOf(hashCode()));
                    v10 = (V) this.f546a.h((T) a.this.f545c, e10);
                }
            } catch (Throwable th) {
                synchronized (a.this.f543a) {
                    a.this.f543a.remove(Integer.valueOf(hashCode()));
                    this.f546a.e((T) a.this.f545c, (V) this.f546a.i((T) a.this.f545c, null), null);
                    throw th;
                }
            }
            this.f546a.e((T) a.this.f545c, v10, e10);
            return v10;
        }
    }

    public a(T t10) {
        this.f545c = t10;
    }

    public <V> int a(b<V, T> bVar) {
        int iHashCode;
        synchronized (this.f543a) {
            a<T>.CallableC0004a<?> callableC0004a = new CallableC0004a<>(bVar);
            Future<V> futureSubmit = this.f544b.submit(callableC0004a);
            iHashCode = callableC0004a.hashCode();
            bVar.f(futureSubmit);
            this.f543a.put(Integer.valueOf(iHashCode), callableC0004a);
        }
        return iHashCode;
    }

    public boolean c(int i10, boolean z10) {
        Future<?> futureD;
        synchronized (this.f543a) {
            try {
                a<T>.CallableC0004a<?> callableC0004aRemove = this.f543a.remove(Integer.valueOf(i10));
                if (callableC0004aRemove == null || (futureD = callableC0004aRemove.a().d()) == null) {
                    return false;
                }
                return futureD.cancel(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
