package p352wc;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.o;

/* JADX INFO: compiled from: SafeContinuationJvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001e*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003:\u0001\u000fB!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lwc/i;", "T", "Lwc/d;", "Lkotlin/coroutines/jvm/internal/e;", "delegate", "", "initialResult", "<init>", "(Lwc/d;Ljava/lang/Object;)V", "(Lwc/d;)V", "Lqc/o;", "result", "Lqc/E;", "resumeWith", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "q", "Lwc/d;", "Ljava/lang/Object;", "Lwc/g;", "getContext", "()Lwc/g;", "context", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "u", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i<T> implements d<T>, e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f48254u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<i<?>, Object> f48255v = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "result");

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final d<T> delegate;
    private volatile Object result;

    /* JADX INFO: compiled from: SafeContinuationJvm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lwc/i$a;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(d<? super T> delegate, Object obj) {
        l.g(delegate, "delegate");
        this.delegate = delegate;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        p367xc.a aVar = p367xc.a.UNDECIDED;
        if (obj == aVar) {
            if (b.a(f48255v, this, aVar, p367xc.b.e())) {
                return p367xc.b.e();
            }
            obj = this.result;
        }
        if (obj == p367xc.a.RESUMED) {
            return p367xc.b.e();
        }
        if (obj instanceof o.Failure) {
            throw ((o.Failure) obj).exception;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        d<T> dVar = this.delegate;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @Override // p352wc.d
    public g getContext() {
        return this.delegate.getContext();
    }

    @Override // p352wc.d
    public void resumeWith(Object result) {
        while (true) {
            Object obj = this.result;
            p367xc.a aVar = p367xc.a.UNDECIDED;
            if (obj == aVar) {
                if (b.a(f48255v, this, aVar, result)) {
                    return;
                }
            } else {
                if (obj != p367xc.b.e()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (b.a(f48255v, this, p367xc.b.e(), p367xc.a.RESUMED)) {
                    this.delegate.resumeWith(result);
                    return;
                }
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.delegate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(d<? super T> delegate) {
        this(delegate, p367xc.a.UNDECIDED);
        l.g(delegate, "delegate");
    }
}
