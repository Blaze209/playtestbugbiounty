package Sb;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: renamed from: Sb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlingGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ!\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u0003R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u0014\u0010)\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001cR\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"LSb/b;", "LSb/d;", "<init>", "()V", "Landroid/view/MotionEvent;", "event", "Lqc/E;", "Y0", "(Landroid/view/MotionEvent;)V", "", "Z0", "(Landroid/view/MotionEvent;)Z", "U0", "Landroid/view/VelocityTracker;", "tracker", "T0", "(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V", "o0", "force", "j", "(Z)V", "sourceEvent", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "g0", "k0", "", "N", "I", "getNumberOfPointersRequired", "()I", "X0", "(I)V", "numberOfPointersRequired", "O", "getDirection", "W0", "direction", "", "P", "J", "maxDurationMs", "Q", "minVelocity", "Landroid/os/Handler;", "R", "Landroid/os/Handler;", "handler", "S", "maxNumberOfPointersSimultaneously", "Ljava/lang/Runnable;", "T", "Ljava/lang/Runnable;", "failDelayed", "U", "Landroid/view/VelocityTracker;", "velocityTracker", "V", "a", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1067b extends C1069d<C1067b> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final double f8026W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final double f8027X;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private int maxNumberOfPointersSimultaneously;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private int numberOfPointersRequired = 1;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private int direction = 1;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private final long maxDurationMs = 800;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private final long minVelocity = 2000;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private final Runnable failDelayed = new Runnable() { // from class: Sb.a
        @Override // java.lang.Runnable
        public final void run() {
            C1067b.V0(this.f8024q);
        }
    };

    static {
        k kVar = k.f8101a;
        f8026W = kVar.a(30.0d);
        f8027X = kVar.a(60.0d);
    }

    private final void T0(VelocityTracker tracker, MotionEvent event) {
        float rawX = event.getRawX() - event.getX();
        float rawY = event.getRawY() - event.getY();
        event.offsetLocation(rawX, rawY);
        kotlin.jvm.internal.l.d(tracker);
        tracker.addMovement(event);
        event.offsetLocation(-rawX, -rawY);
    }

    private final void U0(MotionEvent event) {
        if (Z0(event)) {
            return;
        }
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(C1067b c1067b) {
        c1067b.B();
    }

    private final void Y0(MotionEvent event) {
        this.velocityTracker = VelocityTracker.obtain();
        n();
        this.maxNumberOfPointersSimultaneously = 1;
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

    private final boolean Z0(MotionEvent event) {
        boolean z10;
        boolean z11;
        T0(this.velocityTracker, event);
        C.Companion companion = C.INSTANCE;
        VelocityTracker velocityTracker = this.velocityTracker;
        kotlin.jvm.internal.l.d(velocityTracker);
        C cB = companion.b(velocityTracker);
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(Boolean.valueOf(a1(this, cB, numArr[i10].intValue(), f8026W)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i11 = 0; i11 < 4; i11++) {
            arrayList2.add(Boolean.valueOf(a1(this, cB, numArr2[i11].intValue(), f8027X)));
        }
        if (arrayList.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((Boolean) it.next()).booleanValue()) {
                z10 = true;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z11 = false;
            break;
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            if (((Boolean) it2.next()).booleanValue()) {
                z11 = true;
                break;
            }
        }
        boolean z12 = z10 | z11;
        boolean z13 = cB.getMagnitude() > ((double) this.minVelocity);
        if (this.maxNumberOfPointersSimultaneously != this.numberOfPointersRequired || !z12 || !z13) {
            return false;
        }
        Handler handler = this.handler;
        kotlin.jvm.internal.l.d(handler);
        handler.removeCallbacksAndMessages(null);
        i();
        return true;
    }

    private static final boolean a1(C1067b c1067b, C c10, int i10, double d10) {
        return (c1067b.direction & i10) == i10 && c10.l(C.INSTANCE.a(i10), d10);
    }

    public final void W0(int i10) {
        this.direction = i10;
    }

    public final void X0(int i10) {
        this.numberOfPointersRequired = i10;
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
            if (state == 0) {
                Y0(sourceEvent);
            }
            if (state == 2) {
                Z0(sourceEvent);
                if (sourceEvent.getPointerCount() > this.maxNumberOfPointersSimultaneously) {
                    this.maxNumberOfPointersSimultaneously = sourceEvent.getPointerCount();
                }
                if (sourceEvent.getActionMasked() == 1) {
                    U0(sourceEvent);
                }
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
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.velocityTracker = null;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // Sb.C1069d
    public void o0() {
        super.o0();
        this.numberOfPointersRequired = 1;
        this.direction = 1;
    }
}
