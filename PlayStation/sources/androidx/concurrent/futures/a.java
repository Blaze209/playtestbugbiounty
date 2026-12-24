package androidx.concurrent.futures;

import com.google.common.util.concurrent.q;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AbstractResolvableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements q<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f15216w = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Logger f15217x = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final b f15218y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Object f15219z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile Object f15220q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    volatile e f15221u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    volatile i f15222v;

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f15223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f15224d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f15225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f15226b;

        static {
            if (a.f15216w) {
                f15224d = null;
                f15223c = null;
            } else {
                f15224d = new c(false, null);
                f15223c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f15225a = z10;
            this.f15226b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f15227b = new d(new C0193a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f15228a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractResolvableFuture.java */
        class C0193a extends Throwable {
            C0193a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f15228a = (Throwable) a.h(th);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f15229d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f15230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f15231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f15232c;

        e(Runnable runnable, Executor executor) {
            this.f15230a = runnable;
            this.f15231b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f15233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f15234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f15235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f15236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f15237e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f15233a = atomicReferenceFieldUpdater;
            this.f15234b = atomicReferenceFieldUpdater2;
            this.f15235c = atomicReferenceFieldUpdater3;
            this.f15236d = atomicReferenceFieldUpdater4;
            this.f15237e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f15236d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f15237e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f15235c, aVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            this.f15234b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            this.f15233a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final a<V> f15238q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final q<? extends V> f15239u;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15238q.f15220q != this) {
                return;
            }
            if (a.f15218y.b(this.f15238q, this, a.n(this.f15239u))) {
                a.k(this.f15238q);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f15221u != eVar) {
                        return false;
                    }
                    aVar.f15221u = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f15220q != obj) {
                        return false;
                    }
                    aVar.f15220q = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f15222v != iVar) {
                        return false;
                    }
                    aVar.f15222v = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f15242b = iVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f15241a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f15240c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f15241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f15242b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f15218y.d(this, iVar);
        }

        void b() {
            Thread thread = this.f15241a;
            if (thread != null) {
                this.f15241a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f15218y.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "v"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "u"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "q"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f15218y = hVar;
        if (th != null) {
            f15217x.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f15219z = new Object();
    }

    protected a() {
    }

    private void b(StringBuilder sb2) {
        try {
            Object objO = o(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(x(objO));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException f(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T h(T t10) {
        t10.getClass();
        return t10;
    }

    private e j(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f15221u;
        } while (!f15218y.a(this, eVar2, e.f15229d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f15232c;
            eVar4.f15232c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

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
    static void k(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.t();
            aVar.e();
            e eVarJ = aVar.j(eVar);
            while (eVarJ != null) {
                eVar = eVarJ.f15232c;
                Runnable runnable = eVarJ.f15230a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f15238q;
                    if (aVar.f15220q == gVar) {
                        if (f15218y.b(aVar, gVar, n(gVar.f15239u))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    l(runnable, eVarJ.f15231b);
                }
                eVarJ = eVar;
            }
            return;
        }
    }

    private static void l(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f15217x.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V m(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw f("Task was cancelled.", ((c) obj).f15226b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f15228a);
        }
        if (obj == f15219z) {
            return null;
        }
        return obj;
    }

    static Object n(q<?> qVar) {
        if (qVar instanceof a) {
            Object obj = ((a) qVar).f15220q;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f15225a) {
                return cVar.f15226b != null ? new c(false, cVar.f15226b) : c.f15224d;
            }
            return obj;
        }
        boolean zIsCancelled = qVar.isCancelled();
        if ((!f15216w) && zIsCancelled) {
            return c.f15224d;
        }
        try {
            Object objO = o(qVar);
            return objO == null ? f15219z : objO;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + qVar, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    static <V> V o(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    private void t() {
        i iVar;
        do {
            iVar = this.f15222v;
        } while (!f15218y.c(this, iVar, i.f15240c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f15242b;
        }
    }

    private void u(i iVar) {
        iVar.f15241a = null;
        while (true) {
            i iVar2 = this.f15222v;
            if (iVar2 == i.f15240c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f15242b;
                if (iVar2.f15241a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f15242b = iVar4;
                    if (iVar3.f15241a == null) {
                    }
                } else if (!f15218y.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String x(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f15220q;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f15216w) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f15223c : c.f15224d;
        }
        a<V> aVar = this;
        boolean z11 = false;
        while (true) {
            if (f15218y.b(aVar, obj, cVar)) {
                if (z10) {
                    aVar.p();
                }
                k(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                q<? extends V> qVar = ((g) obj).f15239u;
                if (!(qVar instanceof a)) {
                    qVar.cancel(z10);
                    return true;
                }
                aVar = (a) qVar;
                obj = aVar.f15220q;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = aVar.f15220q;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.q
    public final void d(Runnable runnable, Executor executor) {
        h(runnable);
        h(executor);
        e eVar = this.f15221u;
        if (eVar != e.f15229d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f15232c = eVar;
                if (f15218y.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f15221u;
                }
            } while (eVar != e.f15229d);
        }
        l(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f15220q;
        if ((obj != null) && (!(obj instanceof g))) {
            return m(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f15222v;
            if (iVar != i.f15240c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f15218y.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                u(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f15220q;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        u(iVar2);
                        break;
                    }
                    iVar = this.f15222v;
                    if (iVar == i.f15240c) {
                    }
                }
            }
            return m(this.f15220q);
        }
        while (nanos > 0) {
            Object obj3 = this.f15220q;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15220q instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f15220q;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String q() {
        Object obj = this.f15220q;
        if (obj instanceof g) {
            return "setFuture=[" + x(((g) obj).f15239u) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public String toString() {
        String strQ;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            try {
                strQ = q();
            } catch (RuntimeException e10) {
                strQ = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strQ != null && !strQ.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strQ);
                sb2.append("]");
            } else if (isDone()) {
                b(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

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
    protected boolean v(V v10) {
        if (v10 == null) {
            v10 = (V) f15219z;
        }
        if (!f15218y.b(this, null, v10)) {
            return false;
        }
        k(this);
        return true;
    }

    protected boolean w(Throwable th) {
        if (!f15218y.b(this, null, new d((Throwable) h(th)))) {
            return false;
        }
        k(this);
        return true;
    }

    protected final boolean y() {
        Object obj = this.f15220q;
        return (obj instanceof c) && ((c) obj).f15225a;
    }

    protected void e() {
    }

    protected void p() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f15220q;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m(obj2);
            }
            i iVar = this.f15222v;
            if (iVar != i.f15240c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f15218y.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f15220q;
                            } else {
                                u(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m(obj);
                    }
                    iVar = this.f15222v;
                } while (iVar != i.f15240c);
            }
            return m(this.f15220q);
        }
        throw new InterruptedException();
    }
}
