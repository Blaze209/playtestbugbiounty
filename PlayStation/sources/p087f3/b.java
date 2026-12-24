package p087f3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SingleParameterLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00060\u0003j\u0002`\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lf3/b;", "P", "T", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "Lkotlin/Function1;", "initializer", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "parameter", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "_value", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b<P, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1<? super P, ? extends T> initializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object _value = d.f32541a;

    public b(Function1<? super P, ? extends T> function1) {
        this.initializer = function1;
    }

    public final T a(P parameter) {
        T tInvoke;
        T t10 = (T) this._value;
        d dVar = d.f32541a;
        if (t10 != dVar) {
            return t10;
        }
        synchronized (this) {
            tInvoke = (T) this._value;
            if (tInvoke == dVar) {
                Function1<? super P, ? extends T> function1 = this.initializer;
                l.d(function1);
                tInvoke = function1.invoke(parameter);
                this._value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
    }
}
