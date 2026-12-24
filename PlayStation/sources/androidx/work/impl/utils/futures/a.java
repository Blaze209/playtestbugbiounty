package androidx.work.impl.utils.futures;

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

/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements q<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f21416w = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Logger f21417x = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final b f21418y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Object f21419z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile Object f21420q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    volatile e f21421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    volatile i f21422v;

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f21423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f21424d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f21425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f21426b;

        static {
            if (a.f21416w) {
                f21424d = null;
                f21423c = null;
            } else {
                f21424d = new c(false, null);
                f21423c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f21425a = z10;
            this.f21426b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f21427b = new d(new C0269a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f21428a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        class C0269a extends Throwable {
            C0269a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f21428a = (Throwable) a.e(th);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f21429d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f21430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f21431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f21432c;

        e(Runnable runnable, Executor executor) {
            this.f21430a = runnable;
            this.f21431b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f21433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f21434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f21435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f21436d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f21437e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f21433a = atomicReferenceFieldUpdater;
            this.f21434b = atomicReferenceFieldUpdater2;
            this.f21435c = atomicReferenceFieldUpdater3;
            this.f21436d = atomicReferenceFieldUpdater4;
            this.f21437e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f21436d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f21437e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f21435c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f21434b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f21433a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final a<V> f21438q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final q<? extends V> f21439u;

        g(a<V> aVar, q<? extends V> qVar) {
            this.f21438q = aVar;
            this.f21439u = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21438q.f21420q != this) {
                return;
            }
            if (a.f21418y.b(this.f21438q, this, a.j(this.f21439u))) {
                a.g(this.f21438q);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f21421u != eVar) {
                        return false;
                    }
                    aVar.f21421u = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f21420q != obj) {
                        return false;
                    }
                    aVar.f21420q = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f21422v != iVar) {
                        return false;
                    }
                    aVar.f21422v = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f21442b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f21441a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f21440c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f21441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f21442b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f21418y.d(this, iVar);
        }

        void b() {
            Thread thread = this.f21441a;
            if (thread != null) {
                this.f21441a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f21418y.e(this, Thread.currentThread());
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
        f21418y = hVar;
        if (th != null) {
            f21417x.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f21419z = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objK = k(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(s(objK));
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

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T e(T t10) {
        t10.getClass();
        return t10;
    }

    private e f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f21421u;
        } while (!f21418y.a(this, eVar2, e.f21429d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f21432c;
            eVar4.f21432c = eVar3;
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
    static void g(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.n();
            aVar.b();
            e eVarF = aVar.f(eVar);
            while (eVarF != null) {
                eVar = eVarF.f21432c;
                Runnable runnable = eVarF.f21430a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f21438q;
                    if (aVar.f21420q == gVar) {
                        if (f21418y.b(aVar, gVar, j(gVar.f21439u))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, eVarF.f21431b);
                }
                eVarF = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f21417x.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f21426b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f21428a);
        }
        if (obj == f21419z) {
            return null;
        }
        return obj;
    }

    static Object j(q<?> qVar) {
        if (qVar instanceof a) {
            Object obj = ((a) qVar).f21420q;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f21425a) {
                return cVar.f21426b != null ? new c(false, cVar.f21426b) : c.f21424d;
            }
            return obj;
        }
        boolean zIsCancelled = qVar.isCancelled();
        if ((!f21416w) && zIsCancelled) {
            return c.f21424d;
        }
        try {
            Object objK = k(qVar);
            return objK == null ? f21419z : objK;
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

    private static <V> V k(Future<V> future) {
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

    private void n() {
        i iVar;
        do {
            iVar = this.f21422v;
        } while (!f21418y.c(this, iVar, i.f21440c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f21442b;
        }
    }

    private void o(i iVar) {
        iVar.f21441a = null;
        while (true) {
            i iVar2 = this.f21422v;
            if (iVar2 == i.f21440c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f21442b;
                if (iVar2.f21441a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f21442b = iVar4;
                    if (iVar3.f21441a == null) {
                    }
                } else if (!f21418y.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String s(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f21420q;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f21416w) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f21423c : c.f21424d;
        }
        a<V> aVar = this;
        boolean z11 = false;
        while (true) {
            if (f21418y.b(aVar, obj, cVar)) {
                if (z10) {
                    aVar.l();
                }
                g(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                q<? extends V> qVar = ((g) obj).f21439u;
                if (!(qVar instanceof a)) {
                    qVar.cancel(z10);
                    return true;
                }
                aVar = (a) qVar;
                obj = aVar.f21420q;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = aVar.f21420q;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.q
    public final void d(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f21421u;
        if (eVar != e.f21429d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f21432c = eVar;
                if (f21418y.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f21421u;
                }
            } while (eVar != e.f21429d);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f21420q;
        if ((obj != null) && (!(obj instanceof g))) {
            return i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f21422v;
            if (iVar != i.f21440c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f21418y.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f21420q;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        o(iVar2);
                        break;
                    }
                    iVar = this.f21422v;
                    if (iVar == i.f21440c) {
                    }
                }
            }
            return i(this.f21420q);
        }
        while (nanos > 0) {
            Object obj3 = this.f21420q;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return i(obj3);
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
        return this.f21420q instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f21420q;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String m() {
        Object obj = this.f21420q;
        if (obj instanceof g) {
            return "setFuture=[" + s(((g) obj).f21439u) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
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
    protected boolean p(V v10) {
        if (v10 == null) {
            v10 = (V) f21419z;
        }
        if (!f21418y.b(this, null, v10)) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean q(Throwable th) {
        if (!f21418y.b(this, null, new d((Throwable) e(th)))) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean r(q<? extends V> qVar) {
        d dVar;
        e(qVar);
        Object obj = this.f21420q;
        if (obj == null) {
            if (qVar.isDone()) {
                if (!f21418y.b(this, null, j(qVar))) {
                    return false;
                }
                g(this);
                return true;
            }
            g gVar = new g(this, qVar);
            if (f21418y.b(this, null, gVar)) {
                try {
                    qVar.d(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f21427b;
                    }
                    f21418y.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f21420q;
        }
        if (obj instanceof c) {
            qVar.cancel(((c) obj).f21425a);
        }
        return false;
    }

    public String toString() {
        String strM;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strM = m();
            } catch (RuntimeException e10) {
                strM = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strM != null && !strM.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strM);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected void b() {
    }

    protected void l() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f21420q;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return i(obj2);
            }
            i iVar = this.f21422v;
            if (iVar != i.f21440c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f21418y.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f21420q;
                            } else {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return i(obj);
                    }
                    iVar = this.f21422v;
                } while (iVar != i.f21440c);
            }
            return i(this.f21420q);
        }
        throw new InterruptedException();
    }
}
