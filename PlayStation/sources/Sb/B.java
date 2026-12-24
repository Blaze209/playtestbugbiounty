package Sb;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000eJ\u001f\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0014¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0014¢\u0006\u0004\b(\u0010\u0003R\u0016\u0010+\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010/\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u00107\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u00109\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010*R\u0016\u0010;\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010*R\u0016\u0010=\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010*R\u0016\u0010?\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010*R\u0016\u0010A\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010*R\u0016\u0010C\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010*R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00104R\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006P"}, d2 = {"LSb/B;", "LSb/d;", "<init>", "()V", "Lqc/E;", "d1", "T0", "", "c1", "()Z", "o0", "", "numberOfTaps", "b1", "(I)LSb/B;", "", "maxDelayMs", "V0", "(J)LSb/B;", "maxDurationMs", "X0", "", "deltaX", "Y0", "(F)LSb/B;", "deltaY", "Z0", "maxDist", "W0", "minNumberOfPointers", "a1", "Landroid/view/MotionEvent;", "event", "sourceEvent", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "force", "j", "(Z)V", "g0", "k0", "N", "F", "maxDeltaX", "O", "maxDeltaY", "P", "maxDistSq", "Q", "J", "R", "S", "I", "T", "U", "currentMaxNumberOfPointers", "V", "startX", "W", "startY", "X", "offsetX", "Y", "offsetY", "Z", "lastX", "a0", "lastY", "Landroid/os/Handler;", "b0", "Landroid/os/Handler;", "handler", "c0", "tapsSoFar", "Ljava/lang/Runnable;", "d0", "Ljava/lang/Runnable;", "failDelayed", "e0", "a", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class B extends C1069d<B> {

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private float startX;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private float startY;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private float offsetX;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private float offsetY;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private float lastX;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private float lastY;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    private int tapsSoFar;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private float maxDeltaX = Float.MIN_VALUE;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private float maxDeltaY = Float.MIN_VALUE;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private float maxDistSq = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private long maxDurationMs = 500;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private long maxDelayMs = 200;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private int numberOfTaps = 1;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private int minNumberOfPointers = 1;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private int currentMaxNumberOfPointers = 1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    private final Runnable failDelayed = new Runnable() { // from class: Sb.A
        @Override // java.lang.Runnable
        public final void run() {
            B.U0(this.f7990q);
        }
    };

    public B() {
        E0(true);
    }

    private final void T0() {
        Handler handler = this.handler;
        if (handler == null) {
            this.handler = new Handler(Looper.getMainLooper());
        } else {
            kotlin.jvm.internal.l.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        int i10 = this.tapsSoFar + 1;
        this.tapsSoFar = i10;
        if (i10 == this.numberOfTaps && this.currentMaxNumberOfPointers >= this.minNumberOfPointers) {
            i();
            return;
        }
        Handler handler2 = this.handler;
        kotlin.jvm.internal.l.d(handler2);
        handler2.postDelayed(this.failDelayed, this.maxDelayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(B b10) {
        b10.B();
    }

    private final boolean c1() {
        float f10 = (this.lastX - this.startX) + this.offsetX;
        if (this.maxDeltaX != Float.MIN_VALUE && Math.abs(f10) > this.maxDeltaX) {
            return true;
        }
        float f11 = (this.lastY - this.startY) + this.offsetY;
        if (this.maxDeltaY != Float.MIN_VALUE && Math.abs(f11) > this.maxDeltaY) {
            return true;
        }
        float f12 = (f11 * f11) + (f10 * f10);
        float f13 = this.maxDistSq;
        return f13 != Float.MIN_VALUE && f12 > f13;
    }

    private final void d1() {
        Handler handler = this.handler;
        if (handler == null) {
            this.handler = new Handler(Looper.getMainLooper());
        } else {
            kotlin.jvm.internal.l.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.handler;
        kotlin.jvm.internal.l.d(handler2);
        handler2.postDelayed(this.failDelayed, this.maxDurationMs);
    }

    public final B V0(long maxDelayMs) {
        this.maxDelayMs = maxDelayMs;
        return this;
    }

    public final B W0(float maxDist) {
        this.maxDistSq = maxDist * maxDist;
        return this;
    }

    public final B X0(long maxDurationMs) {
        this.maxDurationMs = maxDurationMs;
        return this;
    }

    public final B Y0(float deltaX) {
        this.maxDeltaX = deltaX;
        return this;
    }

    public final B Z0(float deltaY) {
        this.maxDeltaY = deltaY;
        return this;
    }

    public final B a1(int minNumberOfPointers) {
        this.minNumberOfPointers = minNumberOfPointers;
        return this;
    }

    public final B b1(int numberOfTaps) {
        this.numberOfTaps = numberOfTaps;
        return this;
    }

    @Override // Sb.C1069d
    protected void g0() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // Sb.C1069d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (H0(sourceEvent)) {
            int state = getState();
            int actionMasked = sourceEvent.getActionMasked();
            if (state == 0) {
                this.offsetX = 0.0f;
                this.offsetY = 0.0f;
                k kVar = k.f8101a;
                this.startX = kVar.b(sourceEvent, true);
                this.startY = kVar.c(sourceEvent, true);
            }
            if (actionMasked == 5 || actionMasked == 6) {
                this.offsetX += this.lastX - this.startX;
                this.offsetY += this.lastY - this.startY;
                k kVar2 = k.f8101a;
                this.lastX = kVar2.b(sourceEvent, true);
                float fC = kVar2.c(sourceEvent, true);
                this.lastY = fC;
                this.startX = this.lastX;
                this.startY = fC;
            } else {
                k kVar3 = k.f8101a;
                this.lastX = kVar3.b(sourceEvent, true);
                this.lastY = kVar3.c(sourceEvent, true);
            }
            if (this.currentMaxNumberOfPointers < sourceEvent.getPointerCount()) {
                this.currentMaxNumberOfPointers = sourceEvent.getPointerCount();
            }
            if (c1()) {
                B();
                return;
            }
            if (state == 0) {
                if (actionMasked == 0 || actionMasked == 11) {
                    n();
                }
                d1();
                return;
            }
            if (state == 2) {
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 11) {
                            if (actionMasked != 12) {
                                return;
                            }
                        }
                    }
                    T0();
                    return;
                }
                d1();
            }
        }
    }

    @Override // Sb.C1069d
    public void j(boolean force) {
        super.j(force);
        z();
    }

    @Override // Sb.C1069d
    protected void k0() {
        this.tapsSoFar = 0;
        this.currentMaxNumberOfPointers = 0;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // Sb.C1069d
    public void o0() {
        super.o0();
        this.maxDeltaX = Float.MIN_VALUE;
        this.maxDeltaY = Float.MIN_VALUE;
        this.maxDistSq = Float.MIN_VALUE;
        this.maxDurationMs = 500L;
        this.maxDelayMs = 200L;
        this.numberOfTaps = 1;
        this.minNumberOfPointers = 1;
    }
}
