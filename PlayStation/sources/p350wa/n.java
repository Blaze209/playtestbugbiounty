package p350wa;

import Fc.a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import p262qc.h;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: GCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010 \u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000eR\u0014\u0010\"\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0011R\u0014\u0010$\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0011R\u0014\u0010&\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0011R\u0014\u0010(\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u000eR\u0014\u0010*\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0011R\u0014\u0010,\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0011R\u0014\u0010.\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0011¨\u0006/"}, d2 = {"Lwa/n;", "", "<init>", "()V", "", "", "Lwa/c;", "a", "Lkotlin/Lazy;", "c", "()Ljava/util/Map;", "allButtonsWithId", "Lwa/d;", "k", "()Lwa/d;", "dpad", "d", "()Lwa/c;", "buttonA", "e", "buttonB", "i", "buttonX", "j", "buttonY", "g", "buttonMenu", "h", "buttonOptions", "f", "buttonHome", "m", "leftThumbstick", "n", "leftThumbstickButton", "l", "leftShoulder", "o", "leftTrigger", "q", "rightThumbstick", "r", "rightThumbstickButton", "p", "rightShoulder", "s", "rightTrigger", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Lazy allButtonsWithId = h.a(new a() { // from class: wa.m
        @Override // Fc.a
        public final Object invoke() {
            return n.b(this.f48172q);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map b(n nVar) {
        return I.l(t.a("A_OR_CROSS", nVar.getButtonA()), t.a("B_OR_CIRCLE", nVar.getButtonB()), t.a("X_OR_SQUARE", nVar.getButtonX()), t.a("Y_OR_TRIANGLE", nVar.getButtonY()), t.a("LEFT_SHOULDER", nVar.getLeftShoulder()), t.a("LEFT_TRIGGER", nVar.getLeftTrigger()), t.a("RIGHT_SHOULDER", nVar.getRightShoulder()), t.a("RIGHT_TRIGGER", nVar.getRightTrigger()), t.a("DPAD_UP", nVar.getDpad().getUp()), t.a("DPAD_DOWN", nVar.getDpad().getDown()), t.a("DPAD_LEFT", nVar.getDpad().getLeft()), t.a("DPAD_RIGHT", nVar.getDpad().getRight()), t.a("LEFT_STICK_UP", nVar.getLeftThumbstick().getUp()), t.a("LEFT_STICK_DOWN", nVar.getLeftThumbstick().getDown()), t.a("LEFT_STICK_LEFT", nVar.getLeftThumbstick().getLeft()), t.a("LEFT_STICK_RIGHT", nVar.getLeftThumbstick().getRight()), t.a("LEFT_STICK_BUTTON", nVar.getLeftThumbstickButton()), t.a("RIGHT_STICK_UP", nVar.getRightThumbstick().getUp()), t.a("RIGHT_STICK_DOWN", nVar.getRightThumbstick().getDown()), t.a("RIGHT_STICK_LEFT", nVar.getRightThumbstick().getLeft()), t.a("RIGHT_STICK_RIGHT", nVar.getRightThumbstick().getRight()), t.a("RIGHT_STICK_BUTTON", nVar.getRightThumbstickButton()), t.a("SELECT_OR_OPTIONS_OR_SHARE", nVar.getButtonOptions()), t.a("START_OR_MENU_OR_OPTIONS", nVar.getButtonMenu()), t.a("HOME", nVar.getButtonHome()));
    }

    public final Map<String, c> c() {
        return (Map) this.allButtonsWithId.getValue();
    }

    /* JADX INFO: renamed from: d */
    public abstract c getButtonA();

    /* JADX INFO: renamed from: e */
    public abstract c getButtonB();

    /* JADX INFO: renamed from: f */
    public abstract c getButtonHome();

    /* JADX INFO: renamed from: g */
    public abstract c getButtonMenu();

    /* JADX INFO: renamed from: h */
    public abstract c getButtonOptions();

    /* JADX INFO: renamed from: i */
    public abstract c getButtonX();

    /* JADX INFO: renamed from: j */
    public abstract c getButtonY();

    /* JADX INFO: renamed from: k */
    public abstract d getDpad();

    /* JADX INFO: renamed from: l */
    public abstract c getLeftShoulder();

    /* JADX INFO: renamed from: m */
    public abstract d getLeftThumbstick();

    /* JADX INFO: renamed from: n */
    public abstract c getLeftThumbstickButton();

    /* JADX INFO: renamed from: o */
    public abstract c getLeftTrigger();

    /* JADX INFO: renamed from: p */
    public abstract c getRightShoulder();

    /* JADX INFO: renamed from: q */
    public abstract d getRightThumbstick();

    /* JADX INFO: renamed from: r */
    public abstract c getRightThumbstickButton();

    /* JADX INFO: renamed from: s */
    public abstract c getRightTrigger();
}
