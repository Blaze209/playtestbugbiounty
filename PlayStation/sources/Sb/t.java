package Sb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PanGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 |2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001}B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0010J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u0010J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0010J\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u0010J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010\u0010J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020!¢\u0006\u0004\b&\u0010$J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\r¢\u0006\u0004\b/\u0010\u0010J\u0015\u00101\u001a\u00020\u00002\u0006\u00100\u001a\u00020\r¢\u0006\u0004\b1\u0010\u0010J\u0015\u00103\u001a\u00020\u00002\u0006\u00102\u001a\u00020\r¢\u0006\u0004\b3\u0010\u0010J\u001f\u00107\u001a\u00020\n2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000204H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\nH\u0014¢\u0006\u0004\b<\u0010\fJ\u000f\u0010=\u001a\u00020\nH\u0014¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\fR$\u0010D\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR$\u0010G\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010CR\u0014\u0010I\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010AR\u0016\u0010K\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010AR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010AR\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010AR\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010AR\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010AR\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010AR\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010AR\u0016\u0010\u001b\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010AR\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010AR\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010AR\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010AR\u0016\u0010W\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010AR\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010%\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR\u0016\u0010\\\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010AR\u0016\u0010^\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010AR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010AR\u0016\u0010`\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010AR\u0016\u0010b\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010AR\u0016\u0010d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010AR\u0018\u0010g\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010fR\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010TR\u0016\u0010k\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010o\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010qR$\u0010w\u001a\u00020s2\u0006\u0010?\u001a\u00020s8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b>\u0010t\u001a\u0004\bu\u0010vR\u0011\u0010y\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bx\u0010CR\u0011\u0010{\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bz\u0010C¨\u0006~"}, d2 = {"LSb/t;", "LSb/d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "p1", "()Z", "q1", "Lqc/E;", "o0", "()V", "", "activeOffsetXStart", "b1", "(F)LSb/t;", "activeOffsetXEnd", "a1", "failOffsetXStart", "g1", "failOffsetXEnd", "f1", "activeOffsetYStart", "d1", "activeOffsetYEnd", "c1", "failOffsetYStart", "i1", "failOffsetYEnd", "h1", "minDist", "k1", "", "minPointers", "l1", "(I)LSb/t;", "maxPointers", "j1", "averageTouches", "e1", "(Z)LSb/t;", "", "time", "Z0", "(J)LSb/t;", "minVelocity", "m1", "minVelocityX", "n1", "minVelocityY", "o1", "Landroid/view/MotionEvent;", "event", "sourceEvent", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "force", "j", "(Z)V", "g0", "k0", "p0", "value", "N", "F", "X0", "()F", "velocityX", "O", "Y0", "velocityY", "P", "defaultMinDistSq", "Q", "minDistSq", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a0", "b0", "minVelocitySq", "c0", "I", "d0", "e0", "startX", "f0", "startY", "offsetX", "offsetY", "i0", "lastX", "j0", "lastY", "Landroid/view/VelocityTracker;", "Landroid/view/VelocityTracker;", "velocityTracker", "l0", "m0", "J", "activateAfterLongPress", "Ljava/lang/Runnable;", "n0", "Ljava/lang/Runnable;", "activateDelayed", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "LSb/z;", "LSb/z;", "U0", "()LSb/z;", "stylusData", "V0", "translationX", "W0", "translationY", "q0", "a", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t extends C1069d<t> {

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private float velocityX;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private float velocityY;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private final float defaultMinDistSq;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private float minDistSq;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    private float startX;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private float startY;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private float offsetX;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private float offsetY;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private float lastX;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private float lastY;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private boolean averageTouches;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private long activateAfterLongPress;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private float activeOffsetXStart = Float.MAX_VALUE;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private float activeOffsetXEnd = Float.MIN_VALUE;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private float failOffsetXStart = Float.MIN_VALUE;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private float failOffsetXEnd = Float.MAX_VALUE;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private float activeOffsetYStart = Float.MAX_VALUE;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private float activeOffsetYEnd = Float.MIN_VALUE;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private float failOffsetYStart = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private float failOffsetYEnd = Float.MAX_VALUE;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private float minVelocityX = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private float minVelocityY = Float.MAX_VALUE;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    private float minVelocitySq = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    private int minPointers = 1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    private int maxPointers = 10;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final Runnable activateDelayed = new Runnable() { // from class: Sb.s
        @Override // java.lang.Runnable
        public final void run() {
            t.T0(this.f8132q);
        }
    };

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private StylusData stylusData = new StylusData(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);

    /* JADX INFO: renamed from: Sb.t$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PanGestureHandler.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LSb/t$a;", "", "<init>", "()V", "Landroid/view/VelocityTracker;", "tracker", "Landroid/view/MotionEvent;", "event", "Lqc/E;", "b", "(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V", "", "MIN_VALUE_IGNORE", "F", "MAX_VALUE_IGNORE", "", "DEFAULT_MIN_POINTERS", "I", "DEFAULT_MAX_POINTERS", "", "DEFAULT_ACTIVATE_AFTER_LONG_PRESS", "J", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(VelocityTracker tracker, MotionEvent event) {
            float rawX = event.getRawX() - event.getX();
            float rawY = event.getRawY() - event.getY();
            event.offsetLocation(rawX, rawY);
            kotlin.jvm.internal.l.d(tracker);
            tracker.addMovement(event);
            event.offsetLocation(-rawX, -rawY);
        }

        private Companion() {
        }
    }

    public t(Context context) {
        this.minDistSq = Float.MIN_VALUE;
        kotlin.jvm.internal.l.d(context);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        float f10 = scaledTouchSlop * scaledTouchSlop;
        this.defaultMinDistSq = f10;
        this.minDistSq = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(t tVar) {
        tVar.i();
    }

    private final boolean p1() {
        float f10 = (this.lastX - this.startX) + this.offsetX;
        float f11 = this.activeOffsetXStart;
        if (f11 != Float.MAX_VALUE && f10 < f11) {
            return true;
        }
        float f12 = this.activeOffsetXEnd;
        if (f12 != Float.MIN_VALUE && f10 > f12) {
            return true;
        }
        float f13 = (this.lastY - this.startY) + this.offsetY;
        float f14 = this.activeOffsetYStart;
        if (f14 != Float.MAX_VALUE && f13 < f14) {
            return true;
        }
        float f15 = this.activeOffsetYEnd;
        if (f15 != Float.MIN_VALUE && f13 > f15) {
            return true;
        }
        float f16 = (f10 * f10) + (f13 * f13);
        float f17 = this.minDistSq;
        if (f17 != Float.MAX_VALUE && f16 >= f17) {
            return true;
        }
        float f18 = this.velocityX;
        float f19 = this.minVelocityX;
        if (f19 != Float.MAX_VALUE && ((f19 < 0.0f && f18 <= f19) || (0.0f <= f19 && f19 <= f18))) {
            return true;
        }
        float f20 = this.velocityY;
        float f21 = this.minVelocityY;
        if (f21 != Float.MAX_VALUE && ((f21 < 0.0f && f18 <= f21) || (0.0f <= f21 && f21 <= f18))) {
            return true;
        }
        float f22 = (f18 * f18) + (f20 * f20);
        float f23 = this.minVelocitySq;
        return f23 != Float.MAX_VALUE && f22 >= f23;
    }

    private final boolean q1() {
        float f10 = (this.lastX - this.startX) + this.offsetX;
        float f11 = (this.lastY - this.startY) + this.offsetY;
        if (this.activateAfterLongPress > 0 && (f10 * f10) + (f11 * f11) > this.defaultMinDistSq) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            return true;
        }
        float f12 = this.failOffsetXStart;
        if (f12 != Float.MIN_VALUE && f10 < f12) {
            return true;
        }
        float f13 = this.failOffsetXEnd;
        if (f13 != Float.MAX_VALUE && f10 > f13) {
            return true;
        }
        float f14 = this.failOffsetYStart;
        if (f14 != Float.MIN_VALUE && f11 < f14) {
            return true;
        }
        float f15 = this.failOffsetYEnd;
        return f15 != Float.MAX_VALUE && f11 > f15;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final StylusData getStylusData() {
        return this.stylusData;
    }

    public final float V0() {
        return (this.lastX - this.startX) + this.offsetX;
    }

    public final float W0() {
        return (this.lastY - this.startY) + this.offsetY;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final float getVelocityX() {
        return this.velocityX;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final float getVelocityY() {
        return this.velocityY;
    }

    public final t Z0(long time) {
        this.activateAfterLongPress = time;
        return this;
    }

    public final t a1(float activeOffsetXEnd) {
        this.activeOffsetXEnd = activeOffsetXEnd;
        return this;
    }

    public final t b1(float activeOffsetXStart) {
        this.activeOffsetXStart = activeOffsetXStart;
        return this;
    }

    public final t c1(float activeOffsetYEnd) {
        this.activeOffsetYEnd = activeOffsetYEnd;
        return this;
    }

    public final t d1(float activeOffsetYStart) {
        this.activeOffsetYStart = activeOffsetYStart;
        return this;
    }

    public final t e1(boolean averageTouches) {
        this.averageTouches = averageTouches;
        return this;
    }

    public final t f1(float failOffsetXEnd) {
        this.failOffsetXEnd = failOffsetXEnd;
        return this;
    }

    @Override // Sb.C1069d
    protected void g0() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final t g1(float failOffsetXStart) {
        this.failOffsetXStart = failOffsetXStart;
        return this;
    }

    @Override // Sb.C1069d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (H0(sourceEvent)) {
            if (event.getToolType(0) == 2) {
                this.stylusData = StylusData.INSTANCE.a(event);
            }
            int state = getState();
            int actionMasked = sourceEvent.getActionMasked();
            if (actionMasked == 5 || actionMasked == 6) {
                this.offsetX += this.lastX - this.startX;
                this.offsetY += this.lastY - this.startY;
                k kVar = k.f8101a;
                this.lastX = kVar.b(sourceEvent, this.averageTouches);
                float fC = kVar.c(sourceEvent, this.averageTouches);
                this.lastY = fC;
                this.startX = this.lastX;
                this.startY = fC;
            } else {
                k kVar2 = k.f8101a;
                this.lastX = kVar2.b(sourceEvent, this.averageTouches);
                this.lastY = kVar2.c(sourceEvent, this.averageTouches);
            }
            if (state != 0 || sourceEvent.getPointerCount() < this.minPointers) {
                VelocityTracker velocityTracker = this.velocityTracker;
                if (velocityTracker != null) {
                    INSTANCE.b(velocityTracker, sourceEvent);
                    VelocityTracker velocityTracker2 = this.velocityTracker;
                    kotlin.jvm.internal.l.d(velocityTracker2);
                    velocityTracker2.computeCurrentVelocity(1000);
                    VelocityTracker velocityTracker3 = this.velocityTracker;
                    kotlin.jvm.internal.l.d(velocityTracker3);
                    this.velocityX = velocityTracker3.getXVelocity();
                    VelocityTracker velocityTracker4 = this.velocityTracker;
                    kotlin.jvm.internal.l.d(velocityTracker4);
                    this.velocityY = velocityTracker4.getYVelocity();
                }
            } else {
                p0();
                this.offsetX = 0.0f;
                this.offsetY = 0.0f;
                this.velocityX = 0.0f;
                this.velocityY = 0.0f;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.velocityTracker = velocityTrackerObtain;
                INSTANCE.b(velocityTrackerObtain, sourceEvent);
                n();
                if (this.activateAfterLongPress > 0) {
                    if (this.handler == null) {
                        this.handler = new Handler(Looper.getMainLooper());
                    }
                    Handler handler = this.handler;
                    kotlin.jvm.internal.l.d(handler);
                    handler.postDelayed(this.activateDelayed, this.activateAfterLongPress);
                }
            }
            if (actionMasked == 1 || actionMasked == 12) {
                if (state == 4) {
                    z();
                    return;
                } else {
                    B();
                    return;
                }
            }
            if (actionMasked == 5 && sourceEvent.getPointerCount() > this.maxPointers) {
                if (state == 4) {
                    o();
                    return;
                } else {
                    B();
                    return;
                }
            }
            if (actionMasked == 6 && state == 4 && sourceEvent.getPointerCount() < this.minPointers) {
                B();
                return;
            }
            if (state == 2) {
                if (q1()) {
                    B();
                } else if (p1()) {
                    i();
                }
            }
        }
    }

    public final t h1(float failOffsetYEnd) {
        this.failOffsetYEnd = failOffsetYEnd;
        return this;
    }

    public final t i1(float failOffsetYStart) {
        this.failOffsetYStart = failOffsetYStart;
        return this;
    }

    @Override // Sb.C1069d
    public void j(boolean force) {
        if (getState() != 4) {
            p0();
        }
        super.j(force);
    }

    public final t j1(int maxPointers) {
        this.maxPointers = maxPointers;
        return this;
    }

    @Override // Sb.C1069d
    protected void k0() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
        this.stylusData = new StylusData(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);
    }

    public final t k1(float minDist) {
        this.minDistSq = minDist * minDist;
        return this;
    }

    public final t l1(int minPointers) {
        this.minPointers = minPointers;
        return this;
    }

    public final t m1(float minVelocity) {
        this.minVelocitySq = minVelocity * minVelocity;
        return this;
    }

    public final t n1(float minVelocityX) {
        this.minVelocityX = minVelocityX;
        return this;
    }

    @Override // Sb.C1069d
    public void o0() {
        super.o0();
        this.activeOffsetXStart = Float.MAX_VALUE;
        this.activeOffsetXEnd = Float.MIN_VALUE;
        this.failOffsetXStart = Float.MIN_VALUE;
        this.failOffsetXEnd = Float.MAX_VALUE;
        this.activeOffsetYStart = Float.MAX_VALUE;
        this.activeOffsetYEnd = Float.MIN_VALUE;
        this.failOffsetYStart = Float.MIN_VALUE;
        this.failOffsetYEnd = Float.MAX_VALUE;
        this.minVelocityX = Float.MAX_VALUE;
        this.minVelocityY = Float.MAX_VALUE;
        this.minVelocitySq = Float.MAX_VALUE;
        this.minDistSq = this.defaultMinDistSq;
        this.minPointers = 1;
        this.maxPointers = 10;
        this.activateAfterLongPress = 0L;
        this.averageTouches = false;
    }

    public final t o1(float minVelocityY) {
        this.minVelocityY = minVelocityY;
        return this;
    }

    @Override // Sb.C1069d
    public void p0() {
        this.startX = this.lastX;
        this.startY = this.lastY;
    }
}
