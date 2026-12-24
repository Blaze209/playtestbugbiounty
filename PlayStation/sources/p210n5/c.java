package p210n5;

import P4.a;
import android.graphics.Bitmap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p195m5.b;

/* JADX INFO: compiled from: KeepLastFrameCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 \u00172\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ/\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J-\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c¨\u0006\u001e"}, d2 = {"Ln5/c;", "Lm5/b;", "<init>", "()V", "Lqc/E;", "g", "", "frameNumber", "LP4/a;", "Landroid/graphics/Bitmap;", "e", "(I)LP4/a;", "f", Snapshot.WIDTH, Snapshot.HEIGHT, "b", "(III)LP4/a;", "", "a", "(I)Z", "clear", "bitmapReference", "frameType", "c", "(ILP4/a;I)V", "d", "I", "lastFrameNumber", "LP4/a;", "lastBitmapReference", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int lastFrameNumber = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a<Bitmap> lastBitmapReference;

    private final synchronized void g() {
        a.i0(this.lastBitmapReference);
        this.lastBitmapReference = null;
        this.lastFrameNumber = -1;
    }

    @Override // p195m5.b
    public synchronized boolean a(int frameNumber) {
        return frameNumber == this.lastFrameNumber && a.L0(this.lastBitmapReference);
    }

    @Override // p195m5.b
    public synchronized a<Bitmap> b(int frameNumber, int width, int height) {
        a<Bitmap> aVarB0;
        try {
            aVarB0 = a.b0(this.lastBitmapReference);
            g();
        } catch (Throwable th) {
            g();
            throw th;
        }
        return aVarB0;
    }

    @Override // p195m5.b
    public synchronized void c(int frameNumber, a<Bitmap> bitmapReference, int frameType) {
        try {
            l.g(bitmapReference, "bitmapReference");
            if (this.lastBitmapReference != null) {
                Bitmap bitmapM0 = bitmapReference.m0();
                a<Bitmap> aVar = this.lastBitmapReference;
                if (l.c(bitmapM0, aVar != null ? aVar.m0() : null)) {
                    return;
                }
            }
            a.i0(this.lastBitmapReference);
            this.lastBitmapReference = a.b0(bitmapReference);
            this.lastFrameNumber = frameNumber;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p195m5.b
    public synchronized void clear() {
        g();
    }

    @Override // p195m5.b
    public void d(int frameNumber, a<Bitmap> bitmapReference, int frameType) {
        l.g(bitmapReference, "bitmapReference");
    }

    @Override // p195m5.b
    public synchronized a<Bitmap> e(int frameNumber) {
        return this.lastFrameNumber == frameNumber ? a.b0(this.lastBitmapReference) : null;
    }

    @Override // p195m5.b
    public synchronized a<Bitmap> f(int frameNumber) {
        return a.b0(this.lastBitmapReference);
    }
}
