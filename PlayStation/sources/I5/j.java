package I5;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: BufferedDiskCache.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 -2\u00020\u0001:\u0001/B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u0013J\u0015\u0010%\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b%\u0010\u0013J&\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b&\u0010\u0019J\u0015\u0010'\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0017¢\u0006\u0004\b)\u0010#J\u001b\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00162\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00108R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010:¨\u0006<"}, d2 = {"LI5/j;", "", "LG4/k;", "fileCache", "LO4/i;", "pooledByteBufferFactory", "LO4/l;", "pooledByteStreams", "Ljava/util/concurrent/Executor;", "readExecutor", "writeExecutor", "LI5/t;", "imageCacheStatsTracker", "<init>", "(LG4/k;LO4/i;LO4/l;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;LI5/t;)V", "LF4/d;", "key", "", "g", "(LF4/d;)Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCancelled", "LS2/f;", "LO5/j;", "n", "(LF4/d;Ljava/util/concurrent/atomic/AtomicBoolean;)LS2/f;", "pinnedImage", "l", "(LF4/d;LO5/j;)LS2/f;", "LO4/h;", "r", "(LF4/d;)LO4/h;", "encodedImage", "Lqc/E;", "u", "(LF4/d;LO5/j;)V", "j", "k", "m", "f", "(LF4/d;)V", "p", "Ljava/lang/Void;", "s", "(LF4/d;)LS2/f;", "h", "()LS2/f;", "a", "LG4/k;", "b", "LO4/i;", "c", "LO4/l;", "d", "Ljava/util/concurrent/Executor;", "e", "LI5/t;", "LI5/C;", "LI5/C;", "stagingArea", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Class<?> f3736i = j.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final G4.k fileCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final O4.i pooledByteBufferFactory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final O4.l pooledByteStreams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Executor readExecutor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Executor writeExecutor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t imageCacheStatsTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final C stagingArea;

    public j(G4.k fileCache, O4.i pooledByteBufferFactory, O4.l pooledByteStreams, Executor readExecutor, Executor writeExecutor, t imageCacheStatsTracker) {
        kotlin.jvm.internal.l.g(fileCache, "fileCache");
        kotlin.jvm.internal.l.g(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.l.g(pooledByteStreams, "pooledByteStreams");
        kotlin.jvm.internal.l.g(readExecutor, "readExecutor");
        kotlin.jvm.internal.l.g(writeExecutor, "writeExecutor");
        kotlin.jvm.internal.l.g(imageCacheStatsTracker, "imageCacheStatsTracker");
        this.fileCache = fileCache;
        this.pooledByteBufferFactory = pooledByteBufferFactory;
        this.pooledByteStreams = pooledByteStreams;
        this.readExecutor = readExecutor;
        this.writeExecutor = writeExecutor;
        this.imageCacheStatsTracker = imageCacheStatsTracker;
        C cD = C.d();
        kotlin.jvm.internal.l.f(cD, "getInstance(...)");
        this.stagingArea = cD;
    }

    private final boolean g(F4.d key) {
        O5.j jVarC = this.stagingArea.c(key);
        if (jVarC != null) {
            jVarC.close();
            M4.a.y(f3736i, "Found image for %s in staging area", key.getAnimationUriString());
            this.imageCacheStatsTracker.k(key);
            return true;
        }
        M4.a.y(f3736i, "Did not find image for %s in staging area", key.getAnimationUriString());
        this.imageCacheStatsTracker.i(key);
        try {
            return this.fileCache.e(key);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(Object obj, j this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        Object objE = P5.a.e(obj, null);
        try {
            this$0.stagingArea.a();
            this$0.fileCache.a();
            P5.a.f(objE);
            return null;
        } catch (Throwable th) {
            try {
                P5.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                P5.a.f(objE);
                throw th2;
            }
        }
    }

    private final S2.f<O5.j> l(F4.d key, O5.j pinnedImage) {
        M4.a.y(f3736i, "Found image for %s in staging area", key.getAnimationUriString());
        this.imageCacheStatsTracker.k(key);
        S2.f<O5.j> fVarH = S2.f.h(pinnedImage);
        kotlin.jvm.internal.l.f(fVarH, "forResult(...)");
        return fVarH;
    }

    private final S2.f<O5.j> n(final F4.d key, final AtomicBoolean isCancelled) {
        try {
            final Object objD = P5.a.d("BufferedDiskCache_getAsync");
            return S2.f.b(new Callable() { // from class: I5.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.o(objD, isCancelled, this, key);
                }
            }, this.readExecutor);
        } catch (Exception e10) {
            M4.a.I(f3736i, e10, "Failed to schedule disk-cache read for %s", key.getAnimationUriString());
            return S2.f.g(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O5.j o(Object obj, AtomicBoolean isCancelled, j this$0, F4.d key) {
        kotlin.jvm.internal.l.g(isCancelled, "$isCancelled");
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(key, "$key");
        Object objE = P5.a.e(obj, null);
        try {
            if (isCancelled.get()) {
                throw new CancellationException();
            }
            O5.j jVarC = this$0.stagingArea.c(key);
            if (jVarC != null) {
                M4.a.y(f3736i, "Found image for %s in staging area", key.getAnimationUriString());
                this$0.imageCacheStatsTracker.k(key);
            } else {
                M4.a.y(f3736i, "Did not find image for %s in staging area", key.getAnimationUriString());
                this$0.imageCacheStatsTracker.i(key);
                try {
                    O4.h hVarR = this$0.r(key);
                    if (hVarR == null) {
                        P5.a.f(objE);
                        return null;
                    }
                    P4.a aVarT0 = P4.a.T0(hVarR);
                    kotlin.jvm.internal.l.f(aVarT0, "of(...)");
                    try {
                        O5.j jVar = new O5.j((P4.a<O4.h>) aVarT0);
                        P4.a.i0(aVarT0);
                        jVarC = jVar;
                    } catch (Throwable th) {
                        P4.a.i0(aVarT0);
                        throw th;
                    }
                } catch (Exception unused) {
                    P5.a.f(objE);
                    return null;
                }
            }
            if (!Thread.interrupted()) {
                P5.a.f(objE);
                return jVarC;
            }
            M4.a.x(f3736i, "Host thread was interrupted, decreasing reference count");
            jVarC.close();
            throw new InterruptedException();
        } catch (Throwable th2) {
            try {
                P5.a.c(obj, th2);
                throw th2;
            } catch (Throwable th3) {
                P5.a.f(objE);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Object obj, j this$0, F4.d key, O5.j jVar) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(key, "$key");
        Object objE = P5.a.e(obj, null);
        try {
            this$0.u(key, jVar);
            C c10 = this$0.stagingArea;
            kotlin.jvm.internal.l.d(jVar);
            c10.h(key, jVar);
            O5.j.p(jVar);
            P5.a.f(objE);
        } catch (Throwable th) {
            try {
                P5.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                C c11 = this$0.stagingArea;
                kotlin.jvm.internal.l.d(jVar);
                c11.h(key, jVar);
                O5.j.p(jVar);
                P5.a.f(objE);
                throw th2;
            }
        }
    }

    private final O4.h r(F4.d key) throws IOException {
        try {
            Class<?> cls = f3736i;
            M4.a.y(cls, "Disk cache read for %s", key.getAnimationUriString());
            E4.a aVarG = this.fileCache.g(key);
            if (aVarG == null) {
                M4.a.y(cls, "Disk cache miss for %s", key.getAnimationUriString());
                this.imageCacheStatsTracker.e(key);
                return null;
            }
            M4.a.y(cls, "Found entry in disk cache for %s", key.getAnimationUriString());
            this.imageCacheStatsTracker.b(key);
            InputStream inputStreamA = aVarG.a();
            try {
                O4.h hVarD = this.pooledByteBufferFactory.d(inputStreamA, (int) aVarG.size());
                inputStreamA.close();
                M4.a.y(cls, "Successful read from disk cache for %s", key.getAnimationUriString());
                return hVarD;
            } catch (Throwable th) {
                inputStreamA.close();
                throw th;
            }
        } catch (IOException e10) {
            M4.a.I(f3736i, e10, "Exception reading from cache for %s", key.getAnimationUriString());
            this.imageCacheStatsTracker.g(key);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void t(Object obj, j this$0, F4.d key) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(key, "$key");
        Object objE = P5.a.e(obj, null);
        try {
            this$0.stagingArea.g(key);
            this$0.fileCache.b(key);
            P5.a.f(objE);
            return null;
        } catch (Throwable th) {
            try {
                P5.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                P5.a.f(objE);
                throw th2;
            }
        }
    }

    private final void u(F4.d key, final O5.j encodedImage) {
        Class<?> cls = f3736i;
        M4.a.y(cls, "About to write to disk-cache for key %s", key.getAnimationUriString());
        try {
            this.fileCache.c(key, new F4.j() { // from class: I5.i
                @Override // F4.j
                public final void a(OutputStream outputStream) {
                    j.v(encodedImage, this, outputStream);
                }
            });
            this.imageCacheStatsTracker.l(key);
            M4.a.y(cls, "Successful disk-cache write for key %s", key.getAnimationUriString());
        } catch (IOException e10) {
            M4.a.I(f3736i, e10, "Failed to write to disk-cache for key %s", key.getAnimationUriString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(O5.j jVar, j this$0, OutputStream os) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(os, "os");
        kotlin.jvm.internal.l.d(jVar);
        InputStream inputStreamB0 = jVar.b0();
        if (inputStreamB0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this$0.pooledByteStreams.a(inputStreamB0, os);
    }

    public final void f(F4.d key) {
        kotlin.jvm.internal.l.g(key, "key");
        this.fileCache.d(key);
    }

    public final S2.f<Void> h() {
        this.stagingArea.a();
        final Object objD = P5.a.d("BufferedDiskCache_clearAll");
        try {
            return S2.f.b(new Callable() { // from class: I5.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.i(objD, this);
                }
            }, this.writeExecutor);
        } catch (Exception e10) {
            M4.a.I(f3736i, e10, "Failed to schedule disk-cache clear", new Object[0]);
            return S2.f.g(e10);
        }
    }

    public final boolean j(F4.d key) {
        kotlin.jvm.internal.l.g(key, "key");
        return this.stagingArea.b(key) || this.fileCache.f(key);
    }

    public final boolean k(F4.d key) {
        kotlin.jvm.internal.l.g(key, "key");
        if (j(key)) {
            return true;
        }
        return g(key);
    }

    public final S2.f<O5.j> m(F4.d key, AtomicBoolean isCancelled) {
        S2.f<O5.j> fVarN;
        S2.f<O5.j> fVarL;
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(isCancelled, "isCancelled");
        if (!V5.b.d()) {
            O5.j jVarC = this.stagingArea.c(key);
            return (jVarC == null || (fVarL = l(key, jVarC)) == null) ? n(key, isCancelled) : fVarL;
        }
        V5.b.a("BufferedDiskCache#get");
        try {
            O5.j jVarC2 = this.stagingArea.c(key);
            if (jVarC2 == null || (fVarN = l(key, jVarC2)) == null) {
                fVarN = n(key, isCancelled);
            }
            return fVarN;
        } finally {
            V5.b.b();
        }
    }

    public final void p(final F4.d key, O5.j encodedImage) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(encodedImage, "encodedImage");
        if (!V5.b.d()) {
            if (!O5.j.Y0(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.stagingArea.f(key, encodedImage);
            final O5.j jVarC = O5.j.c(encodedImage);
            try {
                final Object objD = P5.a.d("BufferedDiskCache_putAsync");
                this.writeExecutor.execute(new Runnable() { // from class: I5.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD, this, key, jVarC);
                    }
                });
                return;
            } catch (Exception e10) {
                M4.a.I(f3736i, e10, "Failed to schedule disk-cache write for %s", key.getAnimationUriString());
                this.stagingArea.h(key, encodedImage);
                O5.j.p(jVarC);
                return;
            }
        }
        V5.b.a("BufferedDiskCache#put");
        try {
            if (!O5.j.Y0(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.stagingArea.f(key, encodedImage);
            final O5.j jVarC2 = O5.j.c(encodedImage);
            try {
                final Object objD2 = P5.a.d("BufferedDiskCache_putAsync");
                this.writeExecutor.execute(new Runnable() { // from class: I5.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD2, this, key, jVarC2);
                    }
                });
            } catch (Exception e11) {
                M4.a.I(f3736i, e11, "Failed to schedule disk-cache write for %s", key.getAnimationUriString());
                this.stagingArea.h(key, encodedImage);
                O5.j.p(jVarC2);
            }
            E e12 = E.f45250a;
            V5.b.b();
        } catch (Throwable th) {
            V5.b.b();
            throw th;
        }
    }

    public final S2.f<Void> s(final F4.d key) {
        kotlin.jvm.internal.l.g(key, "key");
        this.stagingArea.g(key);
        try {
            final Object objD = P5.a.d("BufferedDiskCache_remove");
            return S2.f.b(new Callable() { // from class: I5.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.t(objD, this, key);
                }
            }, this.writeExecutor);
        } catch (Exception e10) {
            M4.a.I(f3736i, e10, "Failed to schedule disk-cache remove for %s", key.getAnimationUriString());
            return S2.f.g(e10);
        }
    }
}
