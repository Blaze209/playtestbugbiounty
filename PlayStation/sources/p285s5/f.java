package p285s5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p105g5.C2341d;

/* JADX INFO: compiled from: KAnimatedDrawable2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u00012\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Ls5/f;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Animatable;", "LY4/a;", "Ll5/a;", "animationBackend", "<init>", "(Ll5/a;)V", "", "alpha", "Lqc/E;", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "start", "()V", "stop", "", "isRunning", "()Z", "a", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "getIntrinsicWidth", "getIntrinsicHeight", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "q", "Ll5/a;", "Ls5/c;", "u", "Ls5/c;", "animatedFrameScheduler", "Ls5/d;", "v", "Ls5/d;", "animationListener", "Lg5/d;", "w", "Lg5/d;", "drawableProperties", "s5/f$a", "x", "Ls5/f$a;", "invalidateRunnable", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class f extends Drawable implements Animatable, Y4.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private p180l5.a animationBackend;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final c animatedFrameScheduler;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private d animationListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final C2341d drawableProperties;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final a invalidateRunnable;

    /* JADX INFO: compiled from: KAnimatedDrawable2.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"s5/f$a", "Ljava/lang/Runnable;", "Lqc/E;", "run", "()V", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.unscheduleSelf(this);
            f.this.invalidateSelf();
        }
    }

    public f(p180l5.a animationBackend) {
        l.g(animationBackend, "animationBackend");
        this.animationBackend = animationBackend;
        this.animatedFrameScheduler = new c(new p315u5.a(this.animationBackend));
        this.animationListener = new e();
        C2341d c2341d = new C2341d();
        c2341d.a(this);
        this.drawableProperties = c2341d;
        this.invalidateRunnable = new a();
    }

    @Override // Y4.a
    public void a() {
        this.animationBackend.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        int iA = this.animatedFrameScheduler.a();
        if (iA == -1) {
            iA = this.animationBackend.a() - 1;
            this.animatedFrameScheduler.g(false);
            this.animationListener.c(this);
        } else if (iA == 0 && this.animatedFrameScheduler.h()) {
            this.animationListener.a(this);
        }
        if (this.animationBackend.n(this, canvas, iA)) {
            this.animationListener.d(this, iA);
            this.animatedFrameScheduler.f(iA);
        } else {
            this.animatedFrameScheduler.e();
        }
        long jC = this.animatedFrameScheduler.c();
        if (jC != -1) {
            scheduleSelf(this.invalidateRunnable, jC);
        } else {
            this.animationListener.c(this);
            this.animatedFrameScheduler.g(false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.animationBackend.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.animationBackend.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.animatedFrameScheduler.getRunning();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        l.g(bounds, "bounds");
        this.animationBackend.d(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.drawableProperties.b(alpha);
        this.animationBackend.l(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.drawableProperties.c(colorFilter);
        this.animationBackend.h(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.animationBackend.a() <= 0) {
            return;
        }
        this.animatedFrameScheduler.i();
        this.animationListener.b(this);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.animatedFrameScheduler.j();
        this.animationListener.c(this);
        unscheduleSelf(this.invalidateRunnable);
    }
}
