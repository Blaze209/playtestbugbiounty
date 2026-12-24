package p262qc;

import Fc.a;
import androidx.concurrent.futures.b;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0002\u0018\u0000 \u001a*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004:\u0001\u001bB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0019\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lqc/q;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Lkotlin/Function0;", "initializer", "<init>", "(LFc/a;)V", "", "h", "()Z", "", "toString", "()Ljava/lang/String;", "q", "LFc/a;", "", "u", "Ljava/lang/Object;", "_value", "v", "final", "getValue", "()Ljava/lang/Object;", "value", "w", "a", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class q<T> implements Lazy<T>, Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<q<?>, Object> f45273x = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "u");

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private volatile a<? extends T> initializer;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private volatile Object _value;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Object final;

    public q(a<? extends T> initializer) {
        l.g(initializer, "initializer");
        this.initializer = initializer;
        A a10 = A.f45244a;
        this._value = a10;
        this.final = a10;
    }

    @Override // kotlin.Lazy
    public T getValue() {
        T t10 = (T) this._value;
        A a10 = A.f45244a;
        if (t10 != a10) {
            return t10;
        }
        a<? extends T> aVar = this.initializer;
        if (aVar != null) {
            T tInvoke = aVar.invoke();
            if (b.a(f45273x, this, a10, tInvoke)) {
                this.initializer = null;
                return tInvoke;
            }
        }
        return (T) this._value;
    }

    @Override // kotlin.Lazy
    public boolean h() {
        return this._value != A.f45244a;
    }

    public String toString() {
        return h() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
