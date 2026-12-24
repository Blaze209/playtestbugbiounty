package Sb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import p277rc.C3181o;
import p277rc.G;

/* JADX INFO: compiled from: LongPressGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0014¢\u0006\u0004\b$\u0010\u0010R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00104\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010.R\u0016\u00108\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010.R\u0016\u0010:\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010'R\u0016\u0010<\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010'R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00103R\u0011\u0010E\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006H"}, d2 = {"LSb/o;", "LSb/d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/MotionEvent;", "ev", "", "excludePointer", "Lqc/n;", "", "T0", "(Landroid/view/MotionEvent;Z)Lqc/n;", "Lqc/E;", "o0", "()V", "maxDist", "X0", "(F)LSb/o;", "", "numberOfPointers", "Z0", "(I)LSb/o;", "event", "sourceEvent", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "newState", "previousState", "l0", "(II)V", "prevState", "u", "t", "(Landroid/view/MotionEvent;)V", "k0", "", "N", "J", "getMinDurationMs", "()J", "Y0", "(J)V", "minDurationMs", "O", "F", "defaultMaxDistSq", "P", "maxDistSq", "Q", "I", "numberOfPointersRequired", "R", "startX", "S", "startY", "T", "startTime", "U", "previousTime", "Landroid/os/Handler;", "V", "Landroid/os/Handler;", "handler", "W", "currentPointers", "V0", "()I", "duration", "X", "a", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o extends C1069d<o> {

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private long minDurationMs;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private final float defaultMaxDistSq;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private float maxDistSq;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private int numberOfPointersRequired;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private float startX;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private float startY;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private long startTime;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private long previousTime;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private int currentPointers;

    public o(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        this.minDurationMs = 500L;
        E0(true);
        float f10 = context.getResources().getDisplayMetrics().density * 10.0f;
        float f11 = f10 * f10;
        this.defaultMaxDistSq = f11;
        this.maxDistSq = f11;
        this.numberOfPointersRequired = 1;
    }

    private final p262qc.n<Float, Float> T0(MotionEvent ev, boolean excludePointer) {
        if (excludePointer) {
            int pointerCount = ev.getPointerCount();
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i10 = 0; i10 < pointerCount; i10++) {
                if (i10 != ev.getActionIndex()) {
                    x10 += ev.getX(i10);
                    y10 += ev.getY(i10);
                }
            }
            return new p262qc.n<>(Float.valueOf(x10 / (ev.getPointerCount() - 1)), Float.valueOf(y10 / (ev.getPointerCount() - 1)));
        }
        Lc.f fVarP = Lc.g.p(0, ev.getPointerCount());
        ArrayList arrayList = new ArrayList(C3181o.w(fVarP, 10));
        Iterator<Integer> it = fVarP.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(ev.getX(((G) it).c())));
        }
        float fX = (float) C3181o.X(arrayList);
        Lc.f fVarP2 = Lc.g.p(0, ev.getPointerCount());
        ArrayList arrayList2 = new ArrayList(C3181o.w(fVarP2, 10));
        Iterator<Integer> it2 = fVarP2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(ev.getY(((G) it2).c())));
        }
        return new p262qc.n<>(Float.valueOf(fX), Float.valueOf((float) C3181o.X(arrayList2)));
    }

    static /* synthetic */ p262qc.n U0(o oVar, MotionEvent motionEvent, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return oVar.T0(motionEvent, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(o oVar) {
        oVar.i();
    }

    public final int V0() {
        return (int) (this.previousTime - this.startTime);
    }

    public final o X0(float maxDist) {
        this.maxDistSq = maxDist * maxDist;
        return this;
    }

    public final void Y0(long j10) {
        this.minDurationMs = j10;
    }

    public final o Z0(int numberOfPointers) {
        this.numberOfPointersRequired = numberOfPointers;
        return this;
    }

    @Override // Sb.C1069d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (H0(sourceEvent)) {
            if (getState() == 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.previousTime = jUptimeMillis;
                this.startTime = jUptimeMillis;
                n();
                p262qc.n nVarU0 = U0(this, sourceEvent, false, 2, null);
                float fFloatValue = ((Number) nVarU0.a()).floatValue();
                float fFloatValue2 = ((Number) nVarU0.b()).floatValue();
                this.startX = fFloatValue;
                this.startY = fFloatValue2;
                this.currentPointers++;
            }
            if (sourceEvent.getActionMasked() == 5) {
                this.currentPointers++;
                p262qc.n nVarU1 = U0(this, sourceEvent, false, 2, null);
                float fFloatValue3 = ((Number) nVarU1.a()).floatValue();
                float fFloatValue4 = ((Number) nVarU1.b()).floatValue();
                this.startX = fFloatValue3;
                this.startY = fFloatValue4;
                if (this.currentPointers > this.numberOfPointersRequired) {
                    B();
                    this.currentPointers = 0;
                }
            }
            if (getState() == 2 && this.currentPointers == this.numberOfPointersRequired && (sourceEvent.getActionMasked() == 0 || sourceEvent.getActionMasked() == 5)) {
                Handler handler = new Handler(Looper.getMainLooper());
                this.handler = handler;
                long j10 = this.minDurationMs;
                if (j10 > 0) {
                    kotlin.jvm.internal.l.d(handler);
                    handler.postDelayed(new Runnable() { // from class: Sb.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            o.W0(this.f8108q);
                        }
                    }, this.minDurationMs);
                } else if (j10 == 0) {
                    i();
                }
            }
            if (sourceEvent.getActionMasked() == 1 || sourceEvent.getActionMasked() == 12) {
                this.currentPointers--;
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    handler2.removeCallbacksAndMessages(null);
                    this.handler = null;
                }
                if (getState() == 4) {
                    z();
                    return;
                } else {
                    B();
                    return;
                }
            }
            if (sourceEvent.getActionMasked() != 6) {
                p262qc.n nVarU2 = U0(this, sourceEvent, false, 2, null);
                float fFloatValue5 = ((Number) nVarU2.a()).floatValue();
                float fFloatValue6 = ((Number) nVarU2.b()).floatValue();
                float f10 = fFloatValue5 - this.startX;
                float f11 = fFloatValue6 - this.startY;
                if ((f10 * f10) + (f11 * f11) > this.maxDistSq) {
                    if (getState() == 4) {
                        o();
                        return;
                    } else {
                        B();
                        return;
                    }
                }
                return;
            }
            int i10 = this.currentPointers - 1;
            this.currentPointers = i10;
            if (i10 < this.numberOfPointersRequired && getState() != 4) {
                B();
                this.currentPointers = 0;
                return;
            }
            p262qc.n<Float, Float> nVarT0 = T0(sourceEvent, true);
            float fFloatValue7 = nVarT0.a().floatValue();
            float fFloatValue8 = nVarT0.b().floatValue();
            this.startX = fFloatValue7;
            this.startY = fFloatValue8;
        }
    }

    @Override // Sb.C1069d
    protected void k0() {
        super.k0();
        this.currentPointers = 0;
    }

    @Override // Sb.C1069d
    protected void l0(int newState, int previousState) {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.handler = null;
        }
    }

    @Override // Sb.C1069d
    public void o0() {
        super.o0();
        this.minDurationMs = 500L;
        this.maxDistSq = this.defaultMaxDistSq;
    }

    @Override // Sb.C1069d
    public void t(MotionEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        this.previousTime = SystemClock.uptimeMillis();
        super.t(event);
    }

    @Override // Sb.C1069d
    public void u(int newState, int prevState) {
        this.previousTime = SystemClock.uptimeMillis();
        super.u(newState, prevState);
    }
}
