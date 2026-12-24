package p350wa;

import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SimulatedGCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010(\u001a\u0004\u0018\u00010\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b#\u0010'R\u001a\u0010)\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010-\u001a\u00020*8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b\u0019\u0010,R\u001a\u00100\u001a\u00020*8\u0016X\u0096D¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010,R\u001a\u00102\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b1\u0010\u0016R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00104R\u0016\u00107\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104¨\u00068"}, d2 = {"Lwa/q;", "Lwa/a;", "Lwa/a$c;", "<init>", "()V", "", "keyCode", "Lwa/k;", "k", "(I)Lwa/k;", "Landroid/view/KeyEvent;", "event", "", "j", "(Landroid/view/KeyEvent;)Z", "Landroid/view/MotionEvent;", "e", "(Landroid/view/MotionEvent;)Z", "dispatchKeyEvent", "c", "Z", "getLoggingEnabled", "()Z", "loggingEnabled", "Lwa/o;", "d", "Lwa/o;", "g", "()Lwa/o;", "extendedGamepad", "I", "h", "()I", "inputDeviceId", "Landroid/view/InputDevice;", "f", "Landroid/view/InputDevice;", "getInputDevice", "()Landroid/view/InputDevice;", "(Landroid/view/InputDevice;)V", "inputDevice", "isAttachedToDevice", "", "Ljava/lang/String;", "()Ljava/lang/String;", "productCategory", "i", "a", "vendorName", "b", "hasPSShapes", "", "F", "dpadX", "l", "dpadY", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q extends a implements a.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o extendedGamepad;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int inputDeviceId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private InputDevice inputDevice;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean isAttachedToDevice;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String productCategory;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String vendorName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean hasPSShapes;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float dpadX;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float dpadY;

    public q() {
        i(0);
        this.extendedGamepad = new o();
        this.inputDeviceId = -1;
        this.isAttachedToDevice = true;
        this.productCategory = "Simulated Device";
        this.vendorName = "Simulated Device";
    }

    private final boolean j(KeyEvent event) {
        switch (event.getKeyCode()) {
            case 200:
                this.dpadY = event.getAction() != 0 ? 0.0f : -1.0f;
                getExtendedGamepad().k().k(this.dpadX, this.dpadY);
                return true;
            case 201:
                this.dpadY = event.getAction() != 0 ? 0.0f : 1.0f;
                getExtendedGamepad().k().k(this.dpadX, this.dpadY);
                return true;
            case 202:
                this.dpadX = event.getAction() != 0 ? 0.0f : -1.0f;
                getExtendedGamepad().k().k(this.dpadX, this.dpadY);
                return true;
            case 203:
                this.dpadX = event.getAction() != 0 ? 0.0f : 1.0f;
                getExtendedGamepad().k().k(this.dpadX, this.dpadY);
                return true;
            default:
                return false;
        }
    }

    private final k k(int keyCode) {
        switch (keyCode) {
            case 96:
                return getExtendedGamepad().d();
            case 97:
                return getExtendedGamepad().e();
            case 98:
            case 101:
            default:
                return null;
            case 99:
                return getExtendedGamepad().i();
            case 100:
                return getExtendedGamepad().j();
            case 102:
                return getExtendedGamepad().l();
            case 103:
                return getExtendedGamepad().p();
            case 104:
                return getExtendedGamepad().o();
            case 105:
                return getExtendedGamepad().s();
            case 106:
                return getExtendedGamepad().n();
            case 107:
                return getExtendedGamepad().r();
            case 108:
                return getExtendedGamepad().g();
            case 109:
                return getExtendedGamepad().h();
            case 110:
                return getExtendedGamepad().f();
        }
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getVendorName() {
        return this.vendorName;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getHasPSShapes() {
        return this.hasPSShapes;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsAttachedToDevice() {
        return this.isAttachedToDevice;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getProductCategory() {
        return this.productCategory;
    }

    @Override // wa.a.c
    public boolean dispatchKeyEvent(KeyEvent event) {
        l.g(event, "event");
        if (j(event)) {
            return true;
        }
        int action = event.getAction();
        if (action == 0) {
            if (this.loggingEnabled) {
                Log.d("SimulatedGCController", "keyDown " + event.getKeyCode() + " " + event.getDeviceId());
            }
            k kVarK = k(event.getKeyCode());
            if (kVarK != null) {
                kVarK.e(1.0f);
            }
        } else if (action == 1) {
            if (this.loggingEnabled) {
                Log.d("SimulatedGCController", "keyUp " + event.getKeyCode() + " " + event.getDeviceId());
            }
            k kVarK2 = k(event.getKeyCode());
            if (kVarK2 != null) {
                kVarK2.e(0.0f);
            }
        }
        return true;
    }

    @Override // wa.a.c
    public boolean e(MotionEvent event) {
        l.g(event, "event");
        if (event.getAction() == 2) {
            float axisValue = event.getAxisValue(15);
            float axisValue2 = event.getAxisValue(16);
            if (this.loggingEnabled) {
                Log.d("SimulatedGCController", "dpad (" + axisValue + ", " + axisValue2 + ")");
            }
            getExtendedGamepad().k().k(axisValue, axisValue2);
            float axisValue3 = event.getAxisValue(0);
            float axisValue4 = event.getAxisValue(1);
            if (this.loggingEnabled) {
                Log.d("SimulatedGCController", "left (" + axisValue3 + ", " + axisValue4 + ")");
            }
            getExtendedGamepad().m().k(axisValue3, axisValue4);
            float axisValue5 = event.getAxisValue(11);
            float axisValue6 = event.getAxisValue(14);
            if (this.loggingEnabled) {
                Log.d("SimulatedGCController", "right (" + axisValue5 + ", " + axisValue6 + ")");
            }
            getExtendedGamepad().q().k(axisValue5, axisValue6);
        }
        return true;
    }

    @Override // wa.a.c
    public void f(InputDevice inputDevice) {
        this.inputDevice = inputDevice;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: g, reason: from getter */
    public o getExtendedGamepad() {
        return this.extendedGamepad;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: h, reason: from getter */
    public int getInputDeviceId() {
        return this.inputDeviceId;
    }
}
