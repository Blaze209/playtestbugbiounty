package p058d6;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p340w0.d;

/* JADX INFO: compiled from: ClearableSynchronizedPool.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0016"}, d2 = {"Ld6/b;", "", "T", "Lw0/d;", "", "maxSize", "<init>", "(I)V", "b", "()Ljava/lang/Object;", "instance", "", "a", "(Ljava/lang/Object;)Z", "Lqc/E;", "c", "()V", "", "[Ljava/lang/Object;", "pool", "I", "size", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object[] pool;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int size;

    public b(int i10) {
        this.pool = new Object[i10];
    }

    @Override // p340w0.d
    public synchronized boolean a(T instance) {
        l.g(instance, "instance");
        int i10 = this.size;
        Object[] objArr = this.pool;
        if (i10 == objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.size = i10 + 1;
        return true;
    }

    @Override // p340w0.d
    public synchronized T b() {
        int i10 = this.size;
        if (i10 == 0) {
            return null;
        }
        int i11 = i10 - 1;
        this.size = i11;
        T t10 = (T) this.pool[i11];
        l.e(t10, "null cannot be cast to non-null type T of com.facebook.react.common.ClearableSynchronizedPool");
        this.pool[i11] = null;
        return t10;
    }

    public final synchronized void c() {
        try {
            int i10 = this.size;
            for (int i11 = 0; i11 < i10; i11++) {
                this.pool[i11] = null;
            }
            this.size = 0;
        } catch (Throwable th) {
            throw th;
        }
    }
}
