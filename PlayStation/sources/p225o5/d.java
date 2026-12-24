package p225o5;

import Fc.a;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p195m5.b;
import p262qc.E;

/* JADX INFO: compiled from: FixedNumberBitmapFramePreparationStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lo5/d;", "Lo5/a;", "", "framesToPrepare", "<init>", "(I)V", "Lo5/b;", "bitmapFramePreparer", "Lm5/b;", "bitmapFrameCache", "Ll5/a;", "animationBackend", "lastDrawnFrameNumber", "Lkotlin/Function0;", "Lqc/E;", "onAnimationLoaded", "d", "(Lo5/b;Lm5/b;Ll5/a;ILFc/a;)V", "a", "I", "Ljava/lang/Class;", "b", "Ljava/lang/Class;", "TAG", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int framesToPrepare;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Class<d> TAG;

    public d() {
        this(0, 1, null);
    }

    @Override // p225o5.a
    public void a(int i10, int i11, a<E> aVar) {
        a.C0472a.d(this, i10, i11, aVar);
    }

    @Override // p225o5.a
    public P4.a<Bitmap> b(int i10, int i11, int i12) {
        return a.C0472a.b(this, i10, i11, i12);
    }

    @Override // p225o5.a
    public void c() {
        a.C0472a.a(this);
    }

    @Override // p225o5.a
    public void d(b bitmapFramePreparer, b bitmapFrameCache, p180l5.a animationBackend, int lastDrawnFrameNumber, a<E> onAnimationLoaded) {
        l.g(bitmapFramePreparer, "bitmapFramePreparer");
        l.g(bitmapFrameCache, "bitmapFrameCache");
        l.g(animationBackend, "animationBackend");
        int i10 = this.framesToPrepare;
        int i11 = 1;
        if (1 <= i10) {
            while (true) {
                int iA = (lastDrawnFrameNumber + i11) % animationBackend.a();
                if (M4.a.w(2)) {
                    M4.a.z(this.TAG, "Preparing frame %d, last drawn: %d", Integer.valueOf(iA), Integer.valueOf(lastDrawnFrameNumber));
                }
                if (!bitmapFramePreparer.a(bitmapFrameCache, animationBackend, iA)) {
                    return;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        if (onAnimationLoaded != null) {
            onAnimationLoaded.invoke();
        }
    }

    @Override // p225o5.a
    public void onStop() {
        a.C0472a.c(this);
    }

    public d(int i10) {
        this.framesToPrepare = i10;
        this.TAG = d.class;
    }

    public /* synthetic */ d(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 3 : i10);
    }
}
