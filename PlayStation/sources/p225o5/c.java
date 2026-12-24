package p225o5;

import H5.d;
import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p195m5.b;
import p262qc.E;

/* JADX INFO: compiled from: DefaultBitmapFramePreparer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0016B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lo5/c;", "Lo5/b;", "LH5/d;", "platformBitmapFactory", "Lm5/c;", "bitmapFrameRenderer", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Ljava/util/concurrent/ExecutorService;", "executorService", "<init>", "(LH5/d;Lm5/c;Landroid/graphics/Bitmap$Config;Ljava/util/concurrent/ExecutorService;)V", "Ll5/a;", "backend", "", "frameNumber", "g", "(Ll5/a;I)I", "Lm5/b;", "bitmapFrameCache", "animationBackend", "", "a", "(Lm5/b;Ll5/a;I)Z", "LH5/d;", "b", "Lm5/c;", "c", "Landroid/graphics/Bitmap$Config;", "d", "Ljava/util/concurrent/ExecutorService;", "Ljava/lang/Class;", "e", "Ljava/lang/Class;", "TAG", "Landroid/util/SparseArray;", "Ljava/lang/Runnable;", "f", "Landroid/util/SparseArray;", "pendingFrameDecodeJobs", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d platformBitmapFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p195m5.c bitmapFrameRenderer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Bitmap.Config bitmapConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ExecutorService executorService;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Class<c> TAG;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<Runnable> pendingFrameDecodeJobs;

    /* JADX INFO: compiled from: DefaultBitmapFramePreparer.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lo5/c$a;", "Ljava/lang/Runnable;", "Ll5/a;", "animationBackend", "Lm5/b;", "bitmapFrameCache", "", "frameNumber", "frameId", "<init>", "(Lo5/c;Ll5/a;Lm5/b;II)V", "frameType", "", "a", "(II)Z", "LP4/a;", "Landroid/graphics/Bitmap;", "bitmapReference", "b", "(ILP4/a;I)Z", "Lqc/E;", "run", "()V", "q", "Ll5/a;", "u", "Lm5/b;", "v", "I", "w", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final p180l5.a animationBackend;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final b bitmapFrameCache;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final int frameNumber;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private final int frameId;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ c f41675x;

        public a(c cVar, p180l5.a animationBackend, b bitmapFrameCache, int i10, int i11) {
            l.g(animationBackend, "animationBackend");
            l.g(bitmapFrameCache, "bitmapFrameCache");
            this.f41675x = cVar;
            this.animationBackend = animationBackend;
            this.bitmapFrameCache = bitmapFrameCache;
            this.frameNumber = i10;
            this.frameId = i11;
        }

        private final boolean a(int frameNumber, int frameType) {
            P4.a<Bitmap> aVarB;
            int i10 = 2;
            try {
                if (frameType == 1) {
                    aVarB = this.bitmapFrameCache.b(frameNumber, this.animationBackend.e(), this.animationBackend.c());
                } else {
                    if (frameType != 2) {
                        P4.a.i0(null);
                        return false;
                    }
                    aVarB = this.f41675x.platformBitmapFactory.b(this.animationBackend.e(), this.animationBackend.c(), this.f41675x.bitmapConfig);
                    i10 = -1;
                }
                boolean zB = b(frameNumber, aVarB, frameType);
                P4.a.i0(aVarB);
                return (zB || i10 == -1) ? zB : a(frameNumber, i10);
            } catch (RuntimeException e10) {
                M4.a.G(this.f41675x.TAG, "Failed to create frame bitmap", e10);
                return false;
            } finally {
                P4.a.i0(null);
            }
        }

        private final boolean b(int frameNumber, P4.a<Bitmap> bitmapReference, int frameType) {
            if (P4.a.L0(bitmapReference) && bitmapReference != null) {
                p195m5.c cVar = this.f41675x.bitmapFrameRenderer;
                Bitmap bitmapM0 = bitmapReference.m0();
                l.f(bitmapM0, "get(...)");
                if (cVar.a(frameNumber, bitmapM0)) {
                    M4.a.y(this.f41675x.TAG, "Frame %d ready.", Integer.valueOf(frameNumber));
                    synchronized (this.f41675x.pendingFrameDecodeJobs) {
                        this.bitmapFrameCache.d(frameNumber, bitmapReference, frameType);
                        E e10 = E.f45250a;
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.bitmapFrameCache.a(this.frameNumber)) {
                    M4.a.y(this.f41675x.TAG, "Frame %d is cached already.", Integer.valueOf(this.frameNumber));
                    SparseArray sparseArray = this.f41675x.pendingFrameDecodeJobs;
                    c cVar = this.f41675x;
                    synchronized (sparseArray) {
                        cVar.pendingFrameDecodeJobs.remove(this.frameId);
                        E e10 = E.f45250a;
                    }
                    return;
                }
                if (a(this.frameNumber, 1)) {
                    M4.a.y(this.f41675x.TAG, "Prepared frame %d.", Integer.valueOf(this.frameNumber));
                } else {
                    M4.a.k(this.f41675x.TAG, "Could not prepare frame %d.", Integer.valueOf(this.frameNumber));
                }
                SparseArray sparseArray2 = this.f41675x.pendingFrameDecodeJobs;
                c cVar2 = this.f41675x;
                synchronized (sparseArray2) {
                    cVar2.pendingFrameDecodeJobs.remove(this.frameId);
                    E e11 = E.f45250a;
                }
            } catch (Throwable th) {
                SparseArray sparseArray3 = this.f41675x.pendingFrameDecodeJobs;
                c cVar3 = this.f41675x;
                synchronized (sparseArray3) {
                    cVar3.pendingFrameDecodeJobs.remove(this.frameId);
                    E e12 = E.f45250a;
                    throw th;
                }
            }
        }
    }

    public c(d platformBitmapFactory, p195m5.c bitmapFrameRenderer, Bitmap.Config bitmapConfig, ExecutorService executorService) {
        l.g(platformBitmapFactory, "platformBitmapFactory");
        l.g(bitmapFrameRenderer, "bitmapFrameRenderer");
        l.g(bitmapConfig, "bitmapConfig");
        l.g(executorService, "executorService");
        this.platformBitmapFactory = platformBitmapFactory;
        this.bitmapFrameRenderer = bitmapFrameRenderer;
        this.bitmapConfig = bitmapConfig;
        this.executorService = executorService;
        this.TAG = c.class;
        this.pendingFrameDecodeJobs = new SparseArray<>();
    }

    private final int g(p180l5.a backend, int frameNumber) {
        return (backend.hashCode() * 31) + frameNumber;
    }

    @Override // p225o5.b
    public boolean a(b bitmapFrameCache, p180l5.a animationBackend, int frameNumber) {
        l.g(bitmapFrameCache, "bitmapFrameCache");
        l.g(animationBackend, "animationBackend");
        int iG = g(animationBackend, frameNumber);
        synchronized (this.pendingFrameDecodeJobs) {
            if (this.pendingFrameDecodeJobs.get(iG) != null) {
                M4.a.y(this.TAG, "Already scheduled decode job for frame %d", Integer.valueOf(frameNumber));
                return true;
            }
            if (bitmapFrameCache.a(frameNumber)) {
                M4.a.y(this.TAG, "Frame %d is cached already.", Integer.valueOf(frameNumber));
                return true;
            }
            a aVar = new a(this, animationBackend, bitmapFrameCache, frameNumber, iG);
            this.pendingFrameDecodeJobs.put(iG, aVar);
            this.executorService.execute(aVar);
            E e10 = E.f45250a;
            return true;
        }
    }
}
