package Sb;

import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: RotationGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"LSb/x;", "LSb/d;", "<init>", "()V", "Landroid/view/MotionEvent;", "event", "sourceEvent", "Lqc/E;", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "", "force", "j", "(Z)V", "k0", "p0", "LSb/w;", "N", "LSb/w;", "rotationGestureDetector", "", "value", "O", "D", "W0", "()D", "rotation", "P", "X0", "velocity", "", "Q", "F", "U0", "()F", "anchorX", "R", "V0", "anchorY", "LSb/w$a;", "S", "LSb/w$a;", "gestureListener", "T", "a", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class x extends C1069d<x> {

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private w rotationGestureDetector;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private double rotation;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private double velocity;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private float anchorX = Float.NaN;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private float anchorY = Float.NaN;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private final w.a gestureListener;

    /* JADX INFO: compiled from: RotationGestureHandler.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Sb/x$b", "LSb/w$a;", "LSb/w;", "detector", "", "c", "(LSb/w;)Z", "b", "Lqc/E;", "a", "(LSb/w;)V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements w.a {
        b() {
        }

        @Override // Sb.w.a
        public void a(w detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
            x.this.z();
        }

        @Override // Sb.w.a
        public boolean b(w detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
            return true;
        }

        @Override // Sb.w.a
        public boolean c(w detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
            double rotation = x.this.getRotation();
            x xVar = x.this;
            xVar.rotation = xVar.getRotation() + detector.getRotation();
            long jE = detector.e();
            if (jE > 0) {
                x xVar2 = x.this;
                xVar2.velocity = (xVar2.getRotation() - rotation) / jE;
            }
            if (Math.abs(x.this.getRotation()) < 0.08726646259971647d || x.this.getState() != 2) {
                return true;
            }
            x.this.i();
            return true;
        }
    }

    public x() {
        E0(false);
        this.gestureListener = new b();
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final float getAnchorX() {
        return this.anchorX;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final float getAnchorY() {
        return this.anchorY;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final double getRotation() {
        return this.rotation;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final double getVelocity() {
        return this.velocity;
    }

    @Override // Sb.C1069d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (getState() == 0) {
            p0();
            this.rotationGestureDetector = new w(this.gestureListener);
            this.anchorX = event.getX();
            this.anchorY = event.getY();
            n();
        }
        w wVar = this.rotationGestureDetector;
        if (wVar != null) {
            wVar.f(sourceEvent);
        }
        w wVar2 = this.rotationGestureDetector;
        if (wVar2 != null) {
            PointF pointFO0 = O0(new PointF(wVar2.getAnchorX(), wVar2.getAnchorY()));
            this.anchorX = pointFO0.x;
            this.anchorY = pointFO0.y;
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
        this.rotationGestureDetector = null;
        this.anchorX = Float.NaN;
        this.anchorY = Float.NaN;
        p0();
    }

    @Override // Sb.C1069d
    public void p0() {
        this.velocity = 0.0d;
        this.rotation = 0.0d;
    }
}
