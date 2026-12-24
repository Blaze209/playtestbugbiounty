package p350wa;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: GCControllerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010\u000fJ\u0017\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020\u001c¢\u0006\u0004\b(\u0010)R\"\u00100\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00068\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-\"\u0004\b4\u0010/R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0017068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R'\u0010@\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<8\u0006¢\u0006\f\n\u0004\b\u0019\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010A¨\u0006C"}, d2 = {"Lwa/i;", "Landroid/hardware/input/InputManager$InputDeviceListener;", "<init>", "()V", "Landroid/view/InputDevice;", "inputDevice", "", "m", "(Landroid/view/InputDevice;)Z", "", "i", "()Ljava/util/Set;", "Landroid/view/KeyEvent;", "event", "l", "(Landroid/view/KeyEvent;)Z", "Landroid/content/Context;", "context", "Landroid/os/Handler;", "handler", "Lqc/E;", "n", "(Landroid/content/Context;Landroid/os/Handler;)V", "Lwa/a$b;", "listener", "e", "(Lwa/a$b;)V", "p", "", "deviceId", "onInputDeviceAdded", "(I)V", "onInputDeviceRemoved", "onInputDeviceChanged", "Landroid/view/MotionEvent;", "h", "(Landroid/view/MotionEvent;)Z", "g", "keyCode", "", "f", "(I)Ljava/lang/String;", "b", "Z", "k", "()Z", "setLoggingEnabled", "(Z)V", "loggingEnabled", "value", "c", "getRemoteEnabled$ppr_mobile_ps_mobile_rn_controller_focus_release", "q", "remoteEnabled", "", "d", "Ljava/util/Set;", "connectionListeners", "Ljava/util/ArrayList;", "Lwa/a$c;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "j", "()Ljava/util/ArrayList;", "controllers", "Landroid/os/Handler;", "inputDeviceListenerHandler", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i implements InputManager.InputDeviceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f48158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static boolean loggingEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean remoteEnabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final Set<a.b> connectionListeners;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final ArrayList<a.c> controllers;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static Handler inputDeviceListenerHandler;

    static {
        i iVar = new i();
        f48158a = iVar;
        connectionListeners = new LinkedHashSet();
        controllers = new ArrayList<>();
        if (loggingEnabled) {
            Log.d("GCControllerManager", "init");
        }
        Iterator<T> it = iVar.i().iterator();
        while (it.hasNext()) {
            p pVar = new p((InputDevice) it.next());
            if (loggingEnabled) {
                Log.d("GCControllerManager", "added " + pVar);
            }
            controllers.add(pVar);
        }
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(a.c controller) {
        l.g(controller, "controller");
        return controller instanceof q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final Set<InputDevice> i() {
        if (loggingEnabled) {
            Log.d("GCControllerManager", "findControllerInputDevices");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int[] deviceIds = InputDevice.getDeviceIds();
        if (loggingEnabled) {
            Log.d("GCControllerManager", "deviceIds.size " + deviceIds.length);
        }
        l.d(deviceIds);
        for (int i10 : deviceIds) {
            InputDevice device = InputDevice.getDevice(i10);
            if (device != null && f48158a.m(device)) {
                if (loggingEnabled) {
                    Log.d("GCControllerManager", "deviceId " + i10 + " is a gamepad");
                }
                linkedHashSet.add(device);
            }
        }
        return linkedHashSet;
    }

    private final boolean l(KeyEvent event) {
        Object next;
        boolean z10 = event.getDeviceId() == -1 && event.getKeyCode() == 165 && event.getAction() == 0;
        if (!remoteEnabled || !z10) {
            return false;
        }
        Iterator<T> it = controllers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((a.c) next) instanceof q));
        a.c cVar = (a.c) next;
        if (cVar != null) {
            controllers.remove(cVar);
            Iterator<T> it2 = connectionListeners.iterator();
            while (it2.hasNext()) {
                ((a.b) it2.next()).didDisconnect(cVar);
            }
        } else {
            q qVar = new q();
            controllers.add(qVar);
            Iterator<T> it3 = connectionListeners.iterator();
            while (it3.hasNext()) {
                ((a.b) it3.next()).didConnect(qVar);
            }
        }
        return true;
    }

    private final boolean m(InputDevice inputDevice) {
        boolean z10 = (inputDevice.getSources() & 1025) != 0;
        boolean z11 = (inputDevice.getSources() & 513) != 0;
        boolean z12 = (inputDevice.getSources() & 16777232) != 0;
        boolean zIsExternal = Build.VERSION.SDK_INT >= 29 ? inputDevice.isExternal() : true;
        boolean zIsVirtual = inputDevice.isVirtual();
        if (loggingEnabled) {
            List<String> listO = C3181o.o(zIsExternal ? "isExternal" : null, !zIsVirtual ? "isHardware" : null, z10 ? "isGamePad" : null, z11 ? "hasDpad" : null, z12 ? "hasAnalogSticks" : null);
            ArrayList arrayList = new ArrayList();
            for (String str : listO) {
                if (str != null) {
                    arrayList.add(str);
                }
            }
            if (loggingEnabled) {
                Log.d("GCControllerManager", ".name " + inputDevice.getName() + " " + arrayList);
            }
        }
        return z10 && z11 && z12 && !zIsVirtual && zIsExternal;
    }

    public static /* synthetic */ void o(i iVar, Context context, Handler handler, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            handler = null;
        }
        iVar.n(context, handler);
    }

    public final void e(a.b listener) {
        l.g(listener, "listener");
        connectionListeners.add(listener);
    }

    public final String f(int keyCode) {
        switch (keyCode) {
            case 96:
                return "A_OR_CROSS";
            case 97:
                return "B_OR_CIRCLE";
            case 98:
            case 101:
            default:
                return null;
            case 99:
                return "X_OR_SQUARE";
            case 100:
                return "Y_OR_TRIANGLE";
            case 102:
                return "LEFT_SHOULDER";
            case 103:
                return "RIGHT_SHOULDER";
            case 104:
                return "LEFT_TRIGGER";
            case 105:
                return "RIGHT_TRIGGER";
            case 106:
                return "LEFT_STICK_BUTTON";
            case 107:
                return "RIGHT_STICK_BUTTON";
            case 108:
                return "START_OR_MENU_OR_OPTIONS";
            case 109:
                return "SELECT_OR_OPTIONS_OR_SHARE";
            case 110:
                return "HOME";
        }
    }

    public final boolean g(KeyEvent event) {
        Object next;
        l.g(event, "event");
        if (!l(event)) {
            Iterator<T> it = controllers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((a.c) next).getInputDeviceId() != event.getDeviceId());
            a.c cVar = (a.c) next;
            if (!(cVar != null ? cVar.dispatchKeyEvent(event) : false)) {
                return false;
            }
        }
        return true;
    }

    public final boolean h(MotionEvent event) {
        Object next;
        l.g(event, "event");
        Iterator<T> it = controllers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.c) next).getInputDeviceId() != event.getDeviceId());
        a.c cVar = (a.c) next;
        if (cVar != null) {
            return cVar.e(event);
        }
        return false;
    }

    public final ArrayList<a.c> j() {
        return controllers;
    }

    public final boolean k() {
        return loggingEnabled;
    }

    public final void n(Context context, Handler handler) {
        l.g(context, "context");
        InputManager inputManager = (InputManager) context.getSystemService("input");
        if (inputManager != null) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            inputDeviceListenerHandler = handler;
            if (loggingEnabled) {
                Log.d("GCControllerManager", "registered as inputDeviceListener");
            }
            i iVar = f48158a;
            Handler handler2 = inputDeviceListenerHandler;
            if (handler2 == null) {
                l.u("inputDeviceListenerHandler");
                handler2 = null;
            }
            inputManager.registerInputDeviceListener(iVar, handler2);
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceAdded(int deviceId) {
        InputDevice device = InputDevice.getDevice(deviceId);
        if (device == null || !m(device)) {
            return;
        }
        if (loggingEnabled) {
            Log.d("GCControllerManager", "deviceId " + deviceId + " is a gamepad");
        }
        p pVar = new p(device);
        controllers.add(pVar);
        Iterator<T> it = connectionListeners.iterator();
        while (it.hasNext()) {
            ((a.b) it.next()).didConnect(pVar);
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceChanged(int deviceId) {
        Object next;
        Iterator<T> it = controllers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.c) next).getInputDeviceId() != deviceId);
        a.c cVar = (a.c) next;
        if (cVar != null) {
            InputDevice device = InputDevice.getDevice(deviceId);
            if (device != null && f48158a.m(device)) {
                cVar.f(device);
                return;
            }
            controllers.remove(cVar);
            Iterator<T> it2 = connectionListeners.iterator();
            while (it2.hasNext()) {
                ((a.b) it2.next()).didDisconnect(cVar);
            }
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceRemoved(int deviceId) {
        Object next;
        Iterator<T> it = controllers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.c) next).getInputDeviceId() != deviceId);
        a.c cVar = (a.c) next;
        if (cVar != null) {
            controllers.remove(cVar);
            Iterator<T> it2 = connectionListeners.iterator();
            while (it2.hasNext()) {
                ((a.b) it2.next()).didDisconnect(cVar);
            }
        }
    }

    public final void p(a.b listener) {
        l.g(listener, "listener");
        connectionListeners.remove(listener);
    }

    public final void q(boolean z10) {
        if (!z10) {
            ArrayList<a.c> arrayList = controllers;
            final Function1 function1 = new Function1() { // from class: wa.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(i.c((a.c) obj));
                }
            };
            arrayList.removeIf(new Predicate() { // from class: wa.h
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return i.d(function1, obj);
                }
            });
        }
        remoteEnabled = z10;
    }
}
