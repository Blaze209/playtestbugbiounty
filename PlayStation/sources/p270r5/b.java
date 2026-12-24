package p270r5;

import C5.a;
import E5.d;
import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p195m5.c;

/* JADX INFO: compiled from: AnimatedDrawableBackendFrameRenderer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010!R\u0014\u0010#\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010!¨\u0006%"}, d2 = {"Lr5/b;", "Lm5/c;", "Lm5/b;", "bitmapFrameCache", "LC5/a;", "animatedDrawableBackend", "", "isNewRenderImplementation", "<init>", "(Lm5/b;LC5/a;Z)V", "Landroid/graphics/Rect;", "bounds", "Lqc/E;", "d", "(Landroid/graphics/Rect;)V", "", "frameNumber", "Landroid/graphics/Bitmap;", "targetBitmap", "a", "(ILandroid/graphics/Bitmap;)Z", "Lm5/b;", "b", "LC5/a;", "c", "Z", "LE5/d;", "LE5/d;", "animatedImageCompositor", "LE5/d$b;", "e", "LE5/d$b;", "callback", "()I", "intrinsicWidth", "intrinsicHeight", "f", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Class<?> f45608g = b.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p195m5.b bitmapFrameCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a animatedDrawableBackend;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isNewRenderImplementation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private d animatedImageCompositor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final d.b callback;

    /* JADX INFO: renamed from: r5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedDrawableBackendFrameRenderer.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"r5/b$b", "LE5/d$b;", "", "frameNumber", "Landroid/graphics/Bitmap;", "bitmap", "Lqc/E;", "a", "(ILandroid/graphics/Bitmap;)V", "LP4/a;", "b", "(I)LP4/a;", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0504b implements d.b {
        C0504b() {
        }

        @Override // E5.d.b
        public void a(int frameNumber, Bitmap bitmap) {
            l.g(bitmap, "bitmap");
        }

        @Override // E5.d.b
        public P4.a<Bitmap> b(int frameNumber) {
            return b.this.bitmapFrameCache.e(frameNumber);
        }
    }

    public b(p195m5.b bitmapFrameCache, a animatedDrawableBackend, boolean z10) {
        l.g(bitmapFrameCache, "bitmapFrameCache");
        l.g(animatedDrawableBackend, "animatedDrawableBackend");
        this.bitmapFrameCache = bitmapFrameCache;
        this.animatedDrawableBackend = animatedDrawableBackend;
        this.isNewRenderImplementation = z10;
        C0504b c0504b = new C0504b();
        this.callback = c0504b;
        this.animatedImageCompositor = new d(this.animatedDrawableBackend, z10, c0504b);
    }

    @Override // p195m5.c
    public boolean a(int frameNumber, Bitmap targetBitmap) {
        l.g(targetBitmap, "targetBitmap");
        try {
            this.animatedImageCompositor.h(frameNumber, targetBitmap);
            return true;
        } catch (IllegalStateException e10) {
            M4.a.l(f45608g, e10, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(frameNumber));
            return false;
        }
    }

    @Override // p195m5.c
    public int c() {
        return this.animatedDrawableBackend.getHeight();
    }

    @Override // p195m5.c
    public void d(Rect bounds) {
        a aVarG = this.animatedDrawableBackend.g(bounds);
        l.f(aVarG, "forNewBounds(...)");
        if (aVarG != this.animatedDrawableBackend) {
            this.animatedDrawableBackend = aVarG;
            this.animatedImageCompositor = new d(aVarG, this.isNewRenderImplementation, this.callback);
        }
    }

    @Override // p195m5.c
    public int e() {
        return this.animatedDrawableBackend.getWidth();
    }
}
