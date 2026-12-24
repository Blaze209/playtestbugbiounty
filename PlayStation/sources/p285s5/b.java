package p285s5;

import Y4.a;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p105g5.C2341d;

/* JADX INFO: compiled from: AnimatedDrawable2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001-B\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u0013J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R$\u0010;\u001a\u00020\b2\u0006\u00107\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u0010R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0016\u0010?\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00109R\u0016\u0010B\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00109R\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00109R\u0016\u0010H\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010AR\u0016\u0010J\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00109R\u0016\u0010L\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00109R\u0016\u0010N\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010AR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010[¨\u0006^"}, d2 = {"Ls5/b;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Animatable;", "LY4/a;", "Ll5/a;", "_animationBackend", "<init>", "(Ll5/a;)V", "", "targetAnimationTimeMs", "Lqc/E;", "d", "(J)V", "c", "()V", "b", "()J", "", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "start", "stop", "", "isRunning", "()Z", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "level", "onLevelChange", "(I)Z", "a", "q", "Ll5/a;", "Lu5/b;", "u", "Lu5/b;", "frameScheduler", "v", "Z", "_isRunning", "value", "w", "J", "getStartTimeMs", "startTimeMs", "x", "lastFrameAnimationTimeMs", "y", "expectedRenderTimeMs", "z", "I", "lastDrawnFrameNumber", "A", "pausedStartTimeMsDifference", "B", "pausedLastFrameAnimationTimeMsDifference", "C", "pausedLastDrawnFrameNumber", "D", "frameSchedulingDelayMs", "E", "frameSchedulingOffsetMs", "F", "_droppedFrames", "Ls5/d;", "G", "Ls5/d;", "animationListener", "Ll5/a$a;", "H", "Ll5/a$a;", "animationBackendListener", "Lg5/d;", "Lg5/d;", "drawableProperties", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "invalidateRunnable", "K", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class b extends Drawable implements Animatable, a {

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final Class<?> f46136L = b.class;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final d f46137M = new e();

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private long pausedStartTimeMsDifference;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private long pausedLastFrameAnimationTimeMsDifference;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private int pausedLastDrawnFrameNumber;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private long frameSchedulingDelayMs;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private long frameSchedulingOffsetMs;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private int _droppedFrames;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private volatile d animationListener;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final p180l5.a.InterfaceC0444a animationBackendListener;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private C2341d drawableProperties;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Runnable invalidateRunnable;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private p180l5.a _animationBackend;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private p315u5.b frameScheduler;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private volatile boolean _isRunning;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long startTimeMs;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private long lastFrameAnimationTimeMs;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private long expectedRenderTimeMs;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int lastDrawnFrameNumber;

    /* JADX INFO: renamed from: s5.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AnimatedDrawable2.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Ls5/b$a;", "", "<init>", "()V", "Ll5/a;", "animationBackend", "Lu5/b;", "b", "(Ll5/a;)Lu5/b;", "Ljava/lang/Class;", "TAG", "Ljava/lang/Class;", "Ls5/d;", "NO_OP_LISTENER", "Ls5/d;", "", "DEFAULT_FRAME_SCHEDULING_DELAY_MS", "I", "DEFAULT_FRAME_SCHEDULING_OFFSET_MS", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final p315u5.b b(p180l5.a animationBackend) {
            if (animationBackend == null) {
                return null;
            }
            return new p315u5.a(animationBackend);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: s5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedDrawable2.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"s5/b$b", "Ljava/lang/Runnable;", "Lqc/E;", "run", "()V", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RunnableC0517b implements Runnable {
        RunnableC0517b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.unscheduleSelf(this);
            b.this.invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final long b() {
        return SystemClock.uptimeMillis();
    }

    private final void c() {
        this._droppedFrames++;
        if (M4.a.w(2)) {
            M4.a.y(f46136L, "Dropped a frame. Count: %s", Integer.valueOf(this._droppedFrames));
        }
    }

    private final void d(long targetAnimationTimeMs) {
        long j10 = this.startTimeMs + targetAnimationTimeMs;
        this.expectedRenderTimeMs = j10;
        scheduleSelf(this.invalidateRunnable, j10);
    }

    @Override // Y4.a
    public void a() {
        p180l5.a aVar = this._animationBackend;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        if (this._animationBackend == null || this.frameScheduler == null) {
            return;
        }
        long jB = b();
        long jMax = this._isRunning ? (jB - this.startTimeMs) + this.frameSchedulingOffsetMs : (long) Math.max(this.lastFrameAnimationTimeMs, 0.0d);
        p315u5.b bVar = this.frameScheduler;
        l.d(bVar);
        int iB = bVar.b(jMax, this.lastFrameAnimationTimeMs);
        if (iB == -1) {
            p180l5.a aVar = this._animationBackend;
            l.d(aVar);
            iB = aVar.a() - 1;
            this.animationListener.c(this);
            this._isRunning = false;
        } else if (iB == 0 && this.lastDrawnFrameNumber != -1 && jB >= this.expectedRenderTimeMs) {
            this.animationListener.a(this);
        }
        p180l5.a aVar2 = this._animationBackend;
        l.d(aVar2);
        boolean zN = aVar2.n(this, canvas, iB);
        if (zN) {
            this.animationListener.d(this, iB);
            this.lastDrawnFrameNumber = iB;
        }
        if (!zN) {
            c();
        }
        long jB2 = b();
        if (this._isRunning) {
            p315u5.b bVar2 = this.frameScheduler;
            l.d(bVar2);
            long jA = bVar2.a(jB2 - this.startTimeMs);
            if (jA != -1) {
                d(jA + this.frameSchedulingDelayMs);
            } else {
                this.animationListener.c(this);
                this._isRunning = false;
            }
        }
        this.lastFrameAnimationTimeMs = jMax;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        p180l5.a aVar = this._animationBackend;
        return aVar != null ? aVar.c() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        p180l5.a aVar = this._animationBackend;
        return aVar != null ? aVar.e() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this._isRunning;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        l.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        p180l5.a aVar = this._animationBackend;
        if (aVar != null) {
            aVar.d(bounds);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int level) {
        if (this._isRunning) {
            return false;
        }
        long j10 = level;
        if (this.lastFrameAnimationTimeMs == j10) {
            return false;
        }
        this.lastFrameAnimationTimeMs = j10;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (this.drawableProperties == null) {
            this.drawableProperties = new C2341d();
        }
        C2341d c2341d = this.drawableProperties;
        l.d(c2341d);
        c2341d.b(alpha);
        p180l5.a aVar = this._animationBackend;
        if (aVar != null) {
            aVar.l(alpha);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.drawableProperties == null) {
            this.drawableProperties = new C2341d();
        }
        C2341d c2341d = this.drawableProperties;
        l.d(c2341d);
        c2341d.c(colorFilter);
        p180l5.a aVar = this._animationBackend;
        if (aVar != null) {
            aVar.h(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        p180l5.a aVar;
        if (this._isRunning || (aVar = this._animationBackend) == null) {
            return;
        }
        l.d(aVar);
        if (aVar.a() <= 1) {
            return;
        }
        this._isRunning = true;
        long jB = b();
        long j10 = jB - this.pausedStartTimeMsDifference;
        this.startTimeMs = j10;
        this.expectedRenderTimeMs = j10;
        this.lastFrameAnimationTimeMs = jB - this.pausedLastFrameAnimationTimeMsDifference;
        this.lastDrawnFrameNumber = this.pausedLastDrawnFrameNumber;
        invalidateSelf();
        this.animationListener.b(this);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this._isRunning) {
            long jB = b();
            this.pausedStartTimeMsDifference = jB - this.startTimeMs;
            this.pausedLastFrameAnimationTimeMsDifference = jB - this.lastFrameAnimationTimeMs;
            this.pausedLastDrawnFrameNumber = this.lastDrawnFrameNumber;
            this._isRunning = false;
            this.startTimeMs = 0L;
            this.expectedRenderTimeMs = 0L;
            this.lastFrameAnimationTimeMs = -1L;
            this.lastDrawnFrameNumber = -1;
            unscheduleSelf(this.invalidateRunnable);
            this.animationListener.c(this);
        }
    }

    public /* synthetic */ b(p180l5.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    public b(p180l5.a aVar) {
        this._animationBackend = aVar;
        this.frameSchedulingDelayMs = 8L;
        this.animationListener = f46137M;
        p180l5.a.InterfaceC0444a interfaceC0444a = new p180l5.a.InterfaceC0444a() { // from class: s5.a
        };
        this.animationBackendListener = interfaceC0444a;
        this.invalidateRunnable = new RunnableC0517b();
        this.frameScheduler = INSTANCE.b(this._animationBackend);
        p180l5.a aVar2 = this._animationBackend;
        if (aVar2 != null) {
            aVar2.g(interfaceC0444a);
        }
    }
}
