package p210n5;

import E5.c;
import O5.e;
import O5.f;
import O5.n;
import P4.a;
import android.graphics.Bitmap;
import android.util.SparseArray;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: FrescoFrameCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J/\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\"\u0018\u00010\r0!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%¨\u0006'"}, d2 = {"Ln5/b;", "Lm5/b;", "LE5/c;", "animatedFrameCache", "", "enableBitmapReusing", "<init>", "(LE5/c;Z)V", "", "frameNumber", "Lqc/E;", "g", "(I)V", "LP4/a;", "Landroid/graphics/Bitmap;", "e", "(I)LP4/a;", "f", Snapshot.WIDTH, Snapshot.HEIGHT, "b", "(III)LP4/a;", "a", "(I)Z", "clear", "()V", "bitmapReference", "frameType", "c", "(ILP4/a;I)V", "d", "LE5/c;", "Z", "Landroid/util/SparseArray;", "LO5/e;", "Landroid/util/SparseArray;", "preparedPendingFrames", "LP4/a;", "lastRenderedItem", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements p195m5.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class<?> f40654f = b.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c animatedFrameCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean enableBitmapReusing;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<a<e>> preparedPendingFrames;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a<e> lastRenderedItem;

    /* JADX INFO: renamed from: n5.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FrescoFrameCache.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\tR\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ln5/b$a;", "", "<init>", "()V", "LP4/a;", "Landroid/graphics/Bitmap;", "bitmapReference", "LO5/e;", "c", "(LP4/a;)LP4/a;", "closeableImage", "b", "Ljava/lang/Class;", "TAG", "Ljava/lang/Class;", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final a<e> c(a<Bitmap> bitmapReference) {
            f fVarX0 = f.X0(bitmapReference, n.f6611d, 0);
            l.f(fVarX0, "of(...)");
            return a.T0(fVarX0);
        }

        public final a<Bitmap> b(a<e> closeableImage) {
            try {
                if (a.L0(closeableImage)) {
                    l.d(closeableImage);
                    if (closeableImage.m0() instanceof f) {
                        e eVarM0 = closeableImage.m0();
                        l.e(eVarM0, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                        return ((f) eVarM0).M();
                    }
                }
                return null;
            } finally {
                a.i0(closeableImage);
            }
        }

        private Companion() {
        }
    }

    public b(c animatedFrameCache, boolean z10) {
        l.g(animatedFrameCache, "animatedFrameCache");
        this.animatedFrameCache = animatedFrameCache;
        this.enableBitmapReusing = z10;
        this.preparedPendingFrames = new SparseArray<>();
    }

    private final synchronized void g(int frameNumber) {
        a<e> aVar = this.preparedPendingFrames.get(frameNumber);
        if (aVar != null) {
            this.preparedPendingFrames.delete(frameNumber);
            a.i0(aVar);
            M4.a.z(f40654f, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(frameNumber), this.preparedPendingFrames);
        }
    }

    @Override // p195m5.b
    public synchronized boolean a(int frameNumber) {
        return this.animatedFrameCache.b(frameNumber);
    }

    @Override // p195m5.b
    public synchronized a<Bitmap> b(int frameNumber, int width, int height) {
        if (!this.enableBitmapReusing) {
            return null;
        }
        return INSTANCE.b(this.animatedFrameCache.d());
    }

    @Override // p195m5.b
    public synchronized void c(int frameNumber, a<Bitmap> bitmapReference, int frameType) {
        l.g(bitmapReference, "bitmapReference");
        g(frameNumber);
        a<e> aVarC = null;
        try {
            aVarC = INSTANCE.c(bitmapReference);
            if (aVarC != null) {
                a.i0(this.lastRenderedItem);
                this.lastRenderedItem = this.animatedFrameCache.a(frameNumber, aVarC);
            }
            a.i0(aVarC);
        } catch (Throwable th) {
            a.i0(aVarC);
            throw th;
        }
    }

    @Override // p195m5.b
    public synchronized void clear() {
        try {
            a.i0(this.lastRenderedItem);
            this.lastRenderedItem = null;
            int size = this.preparedPendingFrames.size();
            for (int i10 = 0; i10 < size; i10++) {
                a.i0(this.preparedPendingFrames.valueAt(i10));
            }
            this.preparedPendingFrames.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p195m5.b
    public synchronized void d(int frameNumber, a<Bitmap> bitmapReference, int frameType) {
        l.g(bitmapReference, "bitmapReference");
        try {
            a<e> aVarC = INSTANCE.c(bitmapReference);
            if (aVarC == null) {
                a.i0(aVarC);
                return;
            }
            a<e> aVarA = this.animatedFrameCache.a(frameNumber, aVarC);
            if (a.L0(aVarA)) {
                a.i0(this.preparedPendingFrames.get(frameNumber));
                this.preparedPendingFrames.put(frameNumber, aVarA);
                M4.a.z(f40654f, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(frameNumber), this.preparedPendingFrames);
            }
            a.i0(aVarC);
        } catch (Throwable th) {
            a.i0(null);
            throw th;
        }
    }

    @Override // p195m5.b
    public synchronized a<Bitmap> e(int frameNumber) {
        return INSTANCE.b(this.animatedFrameCache.c(frameNumber));
    }

    @Override // p195m5.b
    public synchronized a<Bitmap> f(int frameNumber) {
        return INSTANCE.b(a.b0(this.lastRenderedItem));
    }
}
