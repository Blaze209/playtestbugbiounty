package p225o5;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p195m5.b;
import p262qc.E;

/* JADX INFO: compiled from: BitmapFramePreparationStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JA\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lo5/a;", "", "Lo5/b;", "bitmapFramePreparer", "Lm5/b;", "bitmapFrameCache", "Ll5/a;", "animationBackend", "", "lastDrawnFrameNumber", "Lkotlin/Function0;", "Lqc/E;", "onAnimationLoaded", "d", "(Lo5/b;Lm5/b;Ll5/a;ILFc/a;)V", "canvasWidth", "canvasHeight", "a", "(IILFc/a;)V", "onStop", "()V", "c", "frameNumber", "LP4/a;", "Landroid/graphics/Bitmap;", "b", "(III)LP4/a;", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {
    void a(int canvasWidth, int canvasHeight, Fc.a<E> onAnimationLoaded);

    P4.a<Bitmap> b(int frameNumber, int canvasWidth, int canvasHeight);

    void c();

    void d(b bitmapFramePreparer, b bitmapFrameCache, p180l5.a animationBackend, int lastDrawnFrameNumber, Fc.a<E> onAnimationLoaded);

    void onStop();

    /* JADX INFO: renamed from: o5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFramePreparationStrategy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class C0472a {
        public static P4.a<Bitmap> b(a aVar, int i10, int i11, int i12) {
            return null;
        }

        public static void e(a aVar, b bitmapFramePreparer, b bitmapFrameCache, p180l5.a animationBackend, int i10, Fc.a<E> aVar2) {
            l.g(bitmapFramePreparer, "bitmapFramePreparer");
            l.g(bitmapFrameCache, "bitmapFrameCache");
            l.g(animationBackend, "animationBackend");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void f(a aVar, b bVar, b bVar2, p180l5.a aVar2, int i10, Fc.a aVar3, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareFrames");
            }
            if ((i11 & 16) != 0) {
                aVar3 = null;
            }
            aVar.d(bVar, bVar2, aVar2, i10, aVar3);
        }

        public static void a(a aVar) {
        }

        public static void c(a aVar) {
        }

        public static void d(a aVar, int i10, int i11, Fc.a<E> aVar2) {
        }
    }
}
