package Sb;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: PinchGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0003R$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0016\u0010*\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"LSb/u;", "LSb/d;", "<init>", "()V", "Landroid/view/MotionEvent;", "event", "sourceEvent", "Lqc/E;", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "", "force", "j", "(Z)V", "k0", "p0", "", "value", "N", "D", "Z0", "()D", "scale", "O", "a1", "velocity", "", "P", "F", "X0", "()F", "focalPointX", "Q", "Y0", "focalPointY", "LSb/y;", "R", "LSb/y;", "scaleGestureDetector", "S", "startingSpan", "T", "spanSlop", "LSb/y$b;", "U", "LSb/y$b;", "gestureListener", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u extends C1069d<u> {

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private double scale;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private double velocity;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private y scaleGestureDetector;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private float startingSpan;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private float spanSlop;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private float focalPointX = Float.NaN;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private float focalPointY = Float.NaN;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private final y.b gestureListener = new a();

    /* JADX INFO: compiled from: PinchGestureHandler.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Sb/u$a", "LSb/y$b;", "LSb/y;", "detector", "", "c", "(LSb/y;)Z", "b", "Lqc/E;", "a", "(LSb/y;)V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements y.b {
        a() {
            u.this.E0(false);
        }

        @Override // Sb.y.b
        public void a(y detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
        }

        @Override // Sb.y.b
        public boolean b(y detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
            u.this.startingSpan = detector.d();
            return true;
        }

        @Override // Sb.y.b
        public boolean c(y detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
            double scale = u.this.getScale();
            u uVar = u.this;
            uVar.scale = uVar.getScale() * ((double) detector.g());
            double dI = detector.i();
            if (dI > 0.0d) {
                u uVar2 = u.this;
                uVar2.velocity = (uVar2.getScale() - scale) / dI;
            }
            if (Math.abs(u.this.startingSpan - detector.d()) < u.this.spanSlop || u.this.getState() != 2) {
                return true;
            }
            u.this.i();
            return true;
        }
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final float getFocalPointX() {
        return this.focalPointX;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final float getFocalPointY() {
        return this.focalPointY;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final double getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final double getVelocity() {
        return this.velocity;
    }

    @Override // Sb.C1069d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (getState() == 0) {
            View view = getView();
            kotlin.jvm.internal.l.d(view);
            Context context = view.getContext();
            p0();
            this.scaleGestureDetector = new y(context, this.gestureListener);
            this.spanSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.focalPointX = event.getX();
            this.focalPointY = event.getY();
            n();
        }
        y yVar = this.scaleGestureDetector;
        if (yVar != null) {
            yVar.k(sourceEvent);
        }
        y yVar2 = this.scaleGestureDetector;
        if (yVar2 != null) {
            PointF pointFO0 = O0(new PointF(yVar2.e(), yVar2.f()));
            this.focalPointX = pointFO0.x;
            this.focalPointY = pointFO0.y;
        }
        if (sourceEvent.getActionMasked() == 1) {
            if (getState() == 4) {
                z();
            } else {
                B();
            }
        }
    }

    @Override // Sb.C1069d
    public void j(boolean force) {
        if (getState() != 4) {
            p0();
        }
        super.j(force);
    }

    @Override // Sb.C1069d
    protected void k0() {
        this.scaleGestureDetector = null;
        this.focalPointX = Float.NaN;
        this.focalPointY = Float.NaN;
        p0();
    }

    @Override // Sb.C1069d
    public void p0() {
        this.velocity = 0.0d;
        this.scale = 1.0d;
    }
}
