package p055d3;

import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: RealMemoryCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0018\u0010 \u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010!¨\u0006\""}, d2 = {"Ld3/g;", "Ld3/d;", "Ld3/j;", "strongMemoryCache", "Ld3/k;", "weakMemoryCache", "<init>", "(Ld3/j;Ld3/k;)V", "Ld3/d$b;", "key", "Ld3/d$c;", "b", "(Ld3/d$b;)Ld3/d$c;", "value", "Lqc/E;", "d", "(Ld3/d$b;Ld3/d$c;)V", "", "e", "(Ld3/d$b;)Z", "", "size", "c", "(J)V", "clear", "()V", "a", "Ld3/j;", "Ld3/k;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "Ljava/lang/Object;", "lock", "()J", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j strongMemoryCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k weakMemoryCache;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    public g(j jVar, k kVar) {
        this.strongMemoryCache = jVar;
        this.weakMemoryCache = kVar;
    }

    @Override // p055d3.d
    public long a() {
        long jA;
        synchronized (this.lock) {
            jA = this.strongMemoryCache.a();
        }
        return jA;
    }

    @Override // p055d3.d
    public d.Value b(d.Key key) {
        d.Value valueB;
        synchronized (this.lock) {
            try {
                valueB = this.strongMemoryCache.b(key);
                if (valueB == null) {
                    valueB = this.weakMemoryCache.b(key);
                }
                if (valueB != null && !valueB.getImage().getShareable()) {
                    e(key);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueB;
    }

    @Override // p055d3.d
    public void c(long size) {
        synchronized (this.lock) {
            this.strongMemoryCache.c(size);
            E e10 = E.f45250a;
        }
    }

    @Override // p055d3.d
    public void clear() {
        synchronized (this.lock) {
            this.strongMemoryCache.clear();
            this.weakMemoryCache.clear();
            E e10 = E.f45250a;
        }
    }

    @Override // p055d3.d
    public void d(d.Key key, d.Value value) {
        synchronized (this.lock) {
            long jA = value.getImage().a();
            if (jA < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jA).toString());
            }
            this.strongMemoryCache.e(key, value.getImage(), value.a(), jA);
            E e10 = E.f45250a;
        }
    }

    public boolean e(d.Key key) {
        boolean z10;
        synchronized (this.lock) {
            z10 = this.strongMemoryCache.d(key) || this.weakMemoryCache.d(key);
        }
        return z10;
    }
}
