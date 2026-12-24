package Yd;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00060\u001bj\u0002`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R*\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"LYd/j;", "T", "LYd/k;", "", "Lwc/d;", "Lqc/E;", "<init>", "()V", "q", "()Ljava/lang/Object;", "", "p", "()Ljava/lang/Throwable;", "", "hasNext", "()Z", "next", "value", "g", "(Ljava/lang/Object;Lwc/d;)Ljava/lang/Object;", "iterator", "n", "(Ljava/util/Iterator;Lwc/d;)Ljava/lang/Object;", "Lqc/o;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "Lkotlin/sequences/State;", "I", "state", "u", "Ljava/lang/Object;", "nextValue", "v", "Ljava/util/Iterator;", "nextIterator", "w", "Lwc/d;", "getNextStep", "()Lwc/d;", "r", "(Lwc/d;)V", "nextStep", "Lwc/g;", "getContext", "()Lwc/g;", "context", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class j<T> extends k<T> implements Iterator<T>, p352wc.d<E>, Gc.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private T nextValue;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Iterator<? extends T> nextIterator;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private p352wc.d<? super E> nextStep;

    private final Throwable p() {
        int i10 = this.state;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.state);
    }

    private final T q() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // Yd.k
    public Object g(T t10, p352wc.d<? super E> dVar) {
        this.nextValue = t10;
        this.state = 3;
        this.nextStep = dVar;
        Object objE = p367xc.b.e();
        if (objE == p367xc.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objE == p367xc.b.e() ? objE : E.f45250a;
    }

    @Override // p352wc.d
    public p352wc.g getContext() {
        return p352wc.h.f48253q;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.state;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw p();
                }
                Iterator<? extends T> it = this.nextIterator;
                kotlin.jvm.internal.l.d(it);
                if (it.hasNext()) {
                    this.state = 2;
                    return true;
                }
                this.nextIterator = null;
            }
            this.state = 5;
            p352wc.d<? super E> dVar = this.nextStep;
            kotlin.jvm.internal.l.d(dVar);
            this.nextStep = null;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            dVar.resumeWith(p262qc.o.b(E.f45250a));
        }
    }

    @Override // Yd.k
    public Object n(Iterator<? extends T> it, p352wc.d<? super E> dVar) {
        if (!it.hasNext()) {
            return E.f45250a;
        }
        this.nextIterator = it;
        this.state = 2;
        this.nextStep = dVar;
        Object objE = p367xc.b.e();
        if (objE == p367xc.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objE == p367xc.b.e() ? objE : E.f45250a;
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i10 = this.state;
        if (i10 == 0 || i10 == 1) {
            return q();
        }
        if (i10 == 2) {
            this.state = 1;
            Iterator<? extends T> it = this.nextIterator;
            kotlin.jvm.internal.l.d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw p();
        }
        this.state = 0;
        T t10 = this.nextValue;
        this.nextValue = null;
        return t10;
    }

    public final void r(p352wc.d<? super E> dVar) {
        this.nextStep = dVar;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p352wc.d
    public void resumeWith(Object result) {
        p262qc.p.b(result);
        this.state = 4;
    }
}
