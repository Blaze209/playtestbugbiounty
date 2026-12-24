package com.google.common.util.concurrent;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import sun.misc.Unsafe;

/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<V> extends X8.a implements q<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f28498w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final p f28499x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final b f28500y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Object f28501z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile Object f28502q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile e f28503u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile l f28504v;

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, l lVar, l lVar2);

        abstract e d(a<?> aVar, e eVar);

        abstract l e(a<?> aVar, l lVar);

        abstract void f(l lVar, l lVar2);

        abstract void g(l lVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f28505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f28506d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f28507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f28508b;

        static {
            if (a.f28498w) {
                f28506d = null;
                f28505c = null;
            } else {
                f28506d = new c(false, null);
                f28505c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f28507a = z10;
            this.f28508b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f28509b = new d(new C0340a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f28510a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        class C0340a extends Throwable {
            C0340a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f28510a = (Throwable) S8.n.j(th);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<l, Thread> f28515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<l, l> f28516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super a<?>, l> f28517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super a<?>, e> f28518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super a<?>, Object> f28519e;

        f(AtomicReferenceFieldUpdater<l, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<l, l> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<? super a<?>, l> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<? super a<?>, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<? super a<?>, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f28515a = atomicReferenceFieldUpdater;
            this.f28516b = atomicReferenceFieldUpdater2;
            this.f28517c = atomicReferenceFieldUpdater3;
            this.f28518d = atomicReferenceFieldUpdater4;
            this.f28519e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f28518d, aVar, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f28519e, aVar, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a<?> aVar, l lVar, l lVar2) {
            return androidx.concurrent.futures.b.a(this.f28517c, aVar, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a<?> aVar, e eVar) {
            return this.f28518d.getAndSet(aVar, eVar);
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a<?> aVar, l lVar) {
            return this.f28517c.getAndSet(aVar, lVar);
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            this.f28516b.lazySet(lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            this.f28515a.lazySet(lVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final a<V> f28520q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final q<? extends V> f28521u;

        g(a<V> aVar, q<? extends V> qVar) {
            this.f28520q = aVar;
            this.f28521u = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((a) this.f28520q).f28502q != this) {
                return;
            }
            if (a.f28500y.b(this.f28520q, this, a.x(this.f28521u))) {
                a.u(this.f28520q, false);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class h extends b {
        private h() {
            super();
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (((a) aVar).f28503u != eVar) {
                        return false;
                    }
                    ((a) aVar).f28503u = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (((a) aVar).f28502q != obj) {
                        return false;
                    }
                    ((a) aVar).f28502q = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a<?> aVar, l lVar, l lVar2) {
            synchronized (aVar) {
                try {
                    if (((a) aVar).f28504v != lVar) {
                        return false;
                    }
                    ((a) aVar).f28504v = lVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a<?> aVar, e eVar) {
            e eVar2;
            synchronized (aVar) {
                try {
                    eVar2 = ((a) aVar).f28503u;
                    if (eVar2 != eVar) {
                        ((a) aVar).f28503u = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a<?> aVar, l lVar) {
            l lVar2;
            synchronized (aVar) {
                try {
                    lVar2 = ((a) aVar).f28504v;
                    if (lVar2 != lVar) {
                        ((a) aVar).f28504v = lVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            lVar.f28530b = lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            lVar.f28529a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    interface i<V> extends q<V> {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static abstract class j<V> extends a<V> implements i<V> {
        j() {
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.a, com.google.common.util.concurrent.q
        public void d(Runnable runnable, Executor executor) {
            super.d(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public V get() {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final V get(long j10, TimeUnit timeUnit) {
            return (V) super.get(j10, timeUnit);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class k extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f28522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f28523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f28524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f28525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f28526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f28527f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$k$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        class C0341a implements PrivilegedExceptionAction<Unsafe> {
            C0341a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new C0341a());
            }
            try {
                f28524c = unsafe.objectFieldOffset(a.class.getDeclaredField("v"));
                f28523b = unsafe.objectFieldOffset(a.class.getDeclaredField("u"));
                f28525d = unsafe.objectFieldOffset(a.class.getDeclaredField("q"));
                f28526e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f28527f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f28522a = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            }
        }

        private k() {
            super();
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return com.google.common.util.concurrent.b.a(f28522a, aVar, f28523b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return com.google.common.util.concurrent.b.a(f28522a, aVar, f28525d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a<?> aVar, l lVar, l lVar2) {
            return com.google.common.util.concurrent.b.a(f28522a, aVar, f28524c, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a<?> aVar, e eVar) {
            e eVar2;
            do {
                eVar2 = ((a) aVar).f28503u;
                if (eVar == eVar2) {
                    return eVar2;
                }
            } while (!a(aVar, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a<?> aVar, l lVar) {
            l lVar2;
            do {
                lVar2 = ((a) aVar).f28504v;
                if (lVar == lVar2) {
                    return lVar2;
                }
            } while (!c(aVar, lVar2, lVar));
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            f28522a.putObject(lVar, f28527f, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            f28522a.putObject(lVar, f28526e, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final l f28528c = new l(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f28529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile l f28530b;

        l(boolean z10) {
        }

        void a(l lVar) {
            a.f28500y.f(this, lVar);
        }

        void b() {
            Thread thread = this.f28529a;
            if (thread != null) {
                this.f28529a = null;
                LockSupport.unpark(thread);
            }
        }

        l() {
            a.f28500y.g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.common.util.concurrent.a$a] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    static {
        boolean z10;
        b hVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f28498w = z10;
        f28499x = new p(a.class);
        ?? r10 = 0;
        r10 = 0;
        try {
            hVar = new k();
            e = null;
        } catch (Error | Exception e10) {
            e = e10;
            try {
                hVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, l.class, "v"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "u"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "q"));
            } catch (Error | Exception e11) {
                hVar = new h();
                r10 = e11;
            }
        }
        f28500y = hVar;
        if (r10 != 0) {
            p pVar = f28499x;
            Logger loggerA = pVar.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", e);
            pVar.a().log(level, "SafeAtomicHelper is broken!", r10);
        }
        f28501z = new Object();
    }

    protected a() {
    }

    private void C() {
        for (l lVarE = f28500y.e(this, l.f28528c); lVarE != null; lVarE = lVarE.f28530b) {
            lVarE.b();
        }
    }

    private void D(l lVar) {
        lVar.f28529a = null;
        while (true) {
            l lVar2 = this.f28504v;
            if (lVar2 == l.f28528c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f28530b;
                if (lVar2.f28529a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f28530b = lVar4;
                    if (lVar3.f28529a == null) {
                    }
                } else if (!f28500y.c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    private void n(StringBuilder sb2) {
        try {
            Object objY = y(this);
            sb2.append("SUCCESS, result=[");
            q(sb2, objY);
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    private void o(StringBuilder sb2) {
        String strA;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f28502q;
        if (obj instanceof g) {
            sb2.append(", setFuture=[");
            r(sb2, ((g) obj).f28521u);
            sb2.append("]");
        } else {
            try {
                strA = S8.r.a(B());
            } catch (Exception | StackOverflowError e10) {
                strA = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strA != null) {
                sb2.append(", info=[");
                sb2.append(strA);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            n(sb2);
        }
    }

    private void q(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    private void r(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (Exception e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    private static CancellationException s(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    private e t(e eVar) {
        e eVar2 = eVar;
        e eVarD = f28500y.d(this, e.f28511d);
        while (eVarD != null) {
            e eVar3 = eVarD.f28514c;
            eVarD.f28514c = eVar2;
            eVar2 = eVarD;
            eVarD = eVar3;
        }
        return eVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public static void u(a<?> aVar, boolean z10) {
        e eVar = null;
        while (true) {
            aVar.C();
            if (z10) {
                aVar.z();
                z10 = false;
            }
            aVar.p();
            e eVarT = aVar.t(eVar);
            while (eVarT != null) {
                eVar = eVarT.f28514c;
                Runnable runnable = eVarT.f28512a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    aVar = gVar.f28520q;
                    if (((a) aVar).f28502q == gVar) {
                        if (f28500y.b(aVar, gVar, x(gVar.f28521u))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarT.f28513b;
                    Objects.requireNonNull(executor);
                    v(runnable2, executor);
                }
                eVarT = eVar;
            }
            return;
        }
    }

    private static void v(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f28499x.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V w(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw s("Task was cancelled.", ((c) obj).f28508b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f28510a);
        }
        return obj == f28501z ? (V) u.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object x(q<?> qVar) {
        Throwable thA;
        if (qVar instanceof i) {
            Object cVar = ((a) qVar).f28502q;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f28507a) {
                    cVar = cVar2.f28508b != null ? new c(false, cVar2.f28508b) : c.f28506d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((qVar instanceof X8.a) && (thA = X8.b.a((X8.a) qVar)) != null) {
            return new d(thA);
        }
        boolean zIsCancelled = qVar.isCancelled();
        if ((!f28498w) && zIsCancelled) {
            c cVar3 = c.f28506d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objY = y(qVar);
            if (!zIsCancelled) {
                return objY == null ? f28501z : objY;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + qVar));
        } catch (Error e10) {
            e = e10;
            return new d(e);
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + qVar, e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new d(e12.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + qVar, e12));
        } catch (Exception e13) {
            e = e13;
            return new d(e);
        }
    }

    private static <V> V y(Future<V> future) {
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

    final void A(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(H());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String B() {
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
    protected boolean E(V v10) {
        if (v10 == null) {
            v10 = (V) f28501z;
        }
        if (!f28500y.b(this, null, v10)) {
            return false;
        }
        u(this, false);
        return true;
    }

    protected boolean F(Throwable th) {
        if (!f28500y.b(this, null, new d((Throwable) S8.n.j(th)))) {
            return false;
        }
        u(this, false);
        return true;
    }

    protected boolean G(q<? extends V> qVar) {
        d dVar;
        S8.n.j(qVar);
        Object obj = this.f28502q;
        if (obj == null) {
            if (qVar.isDone()) {
                if (!f28500y.b(this, null, x(qVar))) {
                    return false;
                }
                u(this, false);
                return true;
            }
            g gVar = new g(this, qVar);
            if (f28500y.b(this, null, gVar)) {
                try {
                    qVar.d(gVar, com.google.common.util.concurrent.f.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Error | Exception unused) {
                        dVar = d.f28509b;
                    }
                    f28500y.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f28502q;
        }
        if (obj instanceof c) {
            qVar.cancel(((c) obj).f28507a);
        }
        return false;
    }

    protected final boolean H() {
        Object obj = this.f28502q;
        return (obj instanceof c) && ((c) obj).f28507a;
    }

    @Override // X8.a
    protected final Throwable c() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.f28502q;
        if (obj instanceof d) {
            return ((d) obj).f28510a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f28502q;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f28498w) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f28505c : c.f28506d;
            Objects.requireNonNull(cVar);
        }
        a<V> aVar = this;
        boolean z11 = false;
        while (true) {
            if (f28500y.b(aVar, obj, cVar)) {
                u(aVar, z10);
                if (!(obj instanceof g)) {
                    return true;
                }
                q<? extends V> qVar = ((g) obj).f28521u;
                if (!(qVar instanceof i)) {
                    qVar.cancel(z10);
                    return true;
                }
                aVar = (a) qVar;
                obj = aVar.f28502q;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = aVar.f28502q;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        e eVar;
        S8.n.k(runnable, "Runnable was null.");
        S8.n.k(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f28503u) != e.f28511d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f28514c = eVar;
                if (f28500y.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f28503u;
                }
            } while (eVar != e.f28511d);
        }
        v(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f28502q;
        if ((obj != null) && (!(obj instanceof g))) {
            return w(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.f28504v;
            if (lVar != l.f28528c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.a(lVar);
                    if (f28500y.c(this, lVar, lVar2)) {
                        do {
                            v.a(this, nanos);
                            if (Thread.interrupted()) {
                                D(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f28502q;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return w(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        D(lVar2);
                        break;
                    }
                    lVar = this.f28504v;
                    if (lVar == l.f28528c) {
                    }
                }
            }
            Object obj3 = this.f28502q;
            Objects.requireNonNull(obj3);
            return w(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f28502q;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return w(obj4);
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
    public boolean isCancelled() {
        return this.f28502q instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f28502q;
        return (!(obj instanceof g)) & (obj != null);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            n(sb2);
        } else {
            o(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f28511d = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f28512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f28513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f28514c;

        e(Runnable runnable, Executor executor) {
            this.f28512a = runnable;
            this.f28513b = executor;
        }

        e() {
            this.f28512a = null;
            this.f28513b = null;
        }
    }

    protected void p() {
    }

    protected void z() {
    }

    @Override // java.util.concurrent.Future
    public V get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f28502q;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return w(obj2);
            }
            l lVar = this.f28504v;
            if (lVar != l.f28528c) {
                l lVar2 = new l();
                do {
                    lVar2.a(lVar);
                    if (f28500y.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f28502q;
                            } else {
                                D(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return w(obj);
                    }
                    lVar = this.f28504v;
                } while (lVar != l.f28528c);
            }
            Object obj3 = this.f28502q;
            Objects.requireNonNull(obj3);
            return w(obj3);
        }
        throw new InterruptedException();
    }
}
