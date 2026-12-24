package p335va;

import android.util.Log;
import kotlin.Metadata;

/* JADX INFO: compiled from: PSMControllerInterceptorView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u0012R$\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001b"}, d2 = {"Lva/a;", "", "<init>", "()V", "", "v", "d", "(F)F", "", "f", "(F)Z", "c", "()Z", "a", "b", "", "e", "()I", "Z", "loggingEnabled", "value", "F", "getValue", "()F", "I", "getRepeat", "repeat", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float value;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int repeat;

    private final float d(float v10) {
        float fMax = Math.max(-1.0f, Math.min(1.0f, v10));
        if (Math.abs(fMax) < 0.5f) {
            return 0.0f;
        }
        return fMax;
    }

    public final boolean a() {
        return this.value > 0.0f;
    }

    public final boolean b() {
        return this.value == 0.0f;
    }

    public final boolean c() {
        return this.value < 0.0f;
    }

    public final int e() {
        int i10 = this.repeat + 1;
        this.repeat = i10;
        return i10;
    }

    public final boolean f(float v10) {
        float fD = d(v10);
        float f10 = this.value;
        this.value = fD;
        if (fD == f10) {
            if (!this.loggingEnabled) {
                return false;
            }
            Log.d("PSMControllerAxisInput", "oldValue: " + f10 + ", newValue: " + fD + ", repeat: " + this.repeat);
            return false;
        }
        if (fD == 0.0f) {
            this.repeat = 0;
        }
        if (this.loggingEnabled) {
            Log.d("PSMControllerAxisInput", "oldValue: " + f10 + ", newValue: " + fD + ", repeat: " + this.repeat);
        }
        return true;
    }
}
