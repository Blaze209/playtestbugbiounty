package p350wa;

import Zd.a;
import android.os.Build;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: InputDeviceGCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0006R\u001a\u0010\u001d\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u0014\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u001a\u0010)\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b$\u0010(R\u0014\u0010,\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010+R\u0014\u0010.\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0014\u00100\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u001f¨\u00061"}, d2 = {"Lwa/p;", "Lwa/a;", "Lwa/a$c;", "Landroid/view/InputDevice;", "inputDevice", "<init>", "(Landroid/view/InputDevice;)V", "", "keyCode", "Lwa/k;", "k", "(I)Lwa/k;", "Landroid/view/MotionEvent;", "event", "", "e", "(Landroid/view/MotionEvent;)Z", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "c", "Landroid/view/InputDevice;", "j", "()Landroid/view/InputDevice;", "f", "d", "I", "h", "()I", "inputDeviceId", "Z", "()Z", "setAttachedToDevice", "(Z)V", "isAttachedToDevice", "vendorId", "g", "productId", "Lwa/o;", "Lwa/o;", "()Lwa/o;", "extendedGamepad", "", "()Ljava/lang/String;", "productCategory", "a", "vendorName", "b", "hasPSShapes", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p extends a implements a.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private InputDevice inputDevice;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int inputDeviceId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isAttachedToDevice;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int vendorId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int productId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final o extendedGamepad;

    public p(InputDevice inputDevice) {
        InputDevice inputDevice2;
        this.inputDevice = inputDevice;
        InputDevice inputDevice3 = getInputDevice();
        this.inputDeviceId = inputDevice3 != null ? inputDevice3.getId() : -1;
        boolean zIsExternal = false;
        if (Build.VERSION.SDK_INT >= 29 && (inputDevice2 = getInputDevice()) != null) {
            zIsExternal = inputDevice2.isExternal();
        }
        this.isAttachedToDevice = zIsExternal;
        InputDevice inputDevice4 = getInputDevice();
        this.vendorId = inputDevice4 != null ? inputDevice4.getVendorId() : -1;
        InputDevice inputDevice5 = getInputDevice();
        this.productId = inputDevice5 != null ? inputDevice5.getProductId() : -1;
        this.extendedGamepad = new o();
        InputDevice inputDevice6 = getInputDevice();
        i(inputDevice6 != null ? inputDevice6.getControllerNumber() : -1);
    }

    private final k k(int keyCode) {
        if (i.f48158a.k()) {
            String string = Integer.toString(this.vendorId, a.a(16));
            l.f(string, "toString(...)");
            String string2 = Integer.toString(this.productId, a.a(16));
            l.f(string2, "toString(...)");
            Log.d("InputDeviceGCController", "vid: " + string + ", pid: " + string2);
        }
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
    /* JADX INFO: renamed from: a */
    public String getVendorName() {
        String string = Integer.toString(this.vendorId, a.a(16));
        l.f(string, "toString(...)");
        return "Generic Vendor " + string;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: b */
    public boolean getHasPSShapes() {
        InputDevice inputDevice = getInputDevice();
        if ((inputDevice != null ? inputDevice.getName() : null) == null) {
            return false;
        }
        InputDevice inputDevice2 = getInputDevice();
        l.d(inputDevice2);
        String name = inputDevice2.getName();
        l.f(name, "getName(...)");
        return Zd.l.M(name, "PlayStation®", false, 2, null);
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsAttachedToDevice() {
        return this.isAttachedToDevice;
    }

    @Override // wa.a.c
    /* JADX INFO: renamed from: d */
    public String getProductCategory() {
        String string = Integer.toString(this.vendorId, a.a(16));
        l.f(string, "toString(...)");
        String string2 = Integer.toString(this.productId, a.a(16));
        l.f(string2, "toString(...)");
        return "Generic HID (" + string + ", " + string2 + ")";
    }

    @Override // wa.a.c
    public boolean dispatchKeyEvent(KeyEvent event) {
        l.g(event, "event");
        int action = event.getAction();
        if (action == 0) {
            if (i.f48158a.k()) {
                Log.d("InputDeviceGCController", "keyDown " + event.getKeyCode() + " " + event.getDeviceId());
            }
            k kVarK = k(event.getKeyCode());
            if (kVarK != null) {
                kVarK.e(1.0f);
            }
        } else if (action == 1) {
            if (i.f48158a.k()) {
                Log.d("InputDeviceGCController", "keyUp " + event.getKeyCode() + " " + event.getDeviceId());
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
            i iVar = i.f48158a;
            if (iVar.k()) {
                Log.d("InputDeviceGCController", "dpad (" + axisValue + ", " + axisValue2 + ")");
            }
            getExtendedGamepad().k().k(axisValue, axisValue2);
            float axisValue3 = event.getAxisValue(0);
            float axisValue4 = event.getAxisValue(1);
            if (iVar.k()) {
                Log.d("InputDeviceGCController", "left (" + axisValue3 + ", " + axisValue4 + ")");
            }
            getExtendedGamepad().m().k(axisValue3, axisValue4);
            float axisValue5 = event.getAxisValue(11);
            float axisValue6 = event.getAxisValue(14);
            if (iVar.k()) {
                Log.d("InputDeviceGCController", "right (" + axisValue5 + ", " + axisValue6 + ")");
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

    /* JADX INFO: renamed from: j, reason: from getter */
    public InputDevice getInputDevice() {
        return this.inputDevice;
    }
}
