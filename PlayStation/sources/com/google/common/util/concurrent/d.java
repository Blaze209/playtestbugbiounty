package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractTransformFuture.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d<I, O, F, T> extends g.a<O> implements Runnable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    q<? extends I> f28531A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    F f28532B;

    /* JADX INFO: compiled from: AbstractTransformFuture.java */
    private static final class a<I, O> extends d<I, O, e<? super I, ? extends O>, q<? extends O>> {
        a(q<? extends I> qVar, e<? super I, ? extends O> eVar) {
            super(qVar, eVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.d
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public q<? extends O> J(e<? super I, ? extends O> eVar, I i10) {
            q<? extends O> qVarApply = eVar.apply(i10);
            S8.n.l(qVarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", eVar);
            return qVarApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.d
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public void K(q<? extends O> qVar) {
            G(qVar);
        }
    }

    d(q<? extends I> qVar, F f10) {
        this.f28531A = (q) S8.n.j(qVar);
        this.f28532B = (F) S8.n.j(f10);
    }

    static <I, O> q<O> I(q<I> qVar, e<? super I, ? extends O> eVar, Executor executor) {
        S8.n.j(executor);
        a aVar = new a(qVar, eVar);
        qVar.d(aVar, t.c(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.a
    protected String B() {
        String str;
        q<? extends I> qVar = this.f28531A;
        F f10 = this.f28532B;
        String strB = super.B();
        if (qVar != null) {
            str = "inputFuture=[" + qVar + "], ";
        } else {
            str = "";
        }
        if (f10 != null) {
            return str + "function=[" + f10 + "]";
        }
        if (strB == null) {
            return null;
        }
        return str + strB;
    }

    abstract T J(F f10, I i10);

    abstract void K(T t10);

    @Override // com.google.common.util.concurrent.a
    protected final void p() {
        A(this.f28531A);
        this.f28531A = null;
        this.f28532B = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        q<? extends I> qVar = this.f28531A;
        F f10 = this.f28532B;
        if ((isCancelled() | (qVar == null)) || (f10 == null)) {
            return;
        }
        this.f28531A = null;
        if (qVar.isCancelled()) {
            G(qVar);
            return;
        }
        try {
            try {
                Object objJ = J(f10, k.b(qVar));
                this.f28532B = null;
                K(objJ);
            } catch (Throwable th) {
                try {
                    w.a(th);
                    F(th);
                } finally {
                    this.f28532B = null;
                }
            }
        } catch (Error e10) {
            F(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            F(e11.getCause());
        } catch (Exception e12) {
            F(e12);
        }
    }
}
