package Sb;

import android.view.MotionEvent;
import com.rnlineargradient.LinearGradientManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: GestureUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LSb/k;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "event", "", "averageTouches", "", "b", "(Landroid/view/MotionEvent;Z)F", "c", "", LinearGradientManager.PROP_ANGLE, "a", "(D)D", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8101a = new k();

    private k() {
    }

    public final double a(double angle) {
        return Math.cos(Math.toRadians(angle / 2.0d));
    }

    public final float b(MotionEvent event, boolean averageTouches) {
        kotlin.jvm.internal.l.g(event, "event");
        int actionIndex = event.getActionMasked() == 6 ? event.getActionIndex() : -1;
        if (!averageTouches) {
            int pointerCount = event.getPointerCount();
            int i10 = pointerCount - 1;
            if (i10 == actionIndex) {
                i10 = pointerCount - 2;
            }
            return event.getX(i10);
        }
        int pointerCount2 = event.getPointerCount();
        float x10 = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < pointerCount2; i12++) {
            if (i12 != actionIndex) {
                x10 += event.getX(i12);
                i11++;
            }
        }
        return x10 / i11;
    }

    public final float c(MotionEvent event, boolean averageTouches) {
        kotlin.jvm.internal.l.g(event, "event");
        int actionIndex = event.getActionMasked() == 6 ? event.getActionIndex() : -1;
        if (!averageTouches) {
            int pointerCount = event.getPointerCount();
            int i10 = pointerCount - 1;
            if (i10 == actionIndex) {
                i10 = pointerCount - 2;
            }
            return event.getY(i10);
        }
        int pointerCount2 = event.getPointerCount();
        float y10 = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < pointerCount2; i12++) {
            if (i12 != actionIndex) {
                y10 += event.getY(i12);
                i11++;
            }
        }
        return y10 / i11;
    }
}
