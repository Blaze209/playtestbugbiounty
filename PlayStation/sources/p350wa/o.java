package p350wa;

import kotlin.Metadata;

/* JADX INFO: compiled from: GCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010!\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000eR\u001a\u0010$\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b#\u0010\u000eR\u001a\u0010'\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u001a\u0010*\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b)\u0010\u000eR\u001a\u0010-\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b,\u0010\u000eR\u001a\u00100\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u000eR\u001a\u00103\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\u000eR\u001a\u00106\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\u000eR\u001a\u00109\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010\f\u001a\u0004\b8\u0010\u000e¨\u0006:"}, d2 = {"Lwa/o;", "Lwa/n;", "<init>", "()V", "Lwa/l;", "b", "Lwa/l;", "A", "()Lwa/l;", "dpad", "Lwa/k;", "c", "Lwa/k;", "t", "()Lwa/k;", "buttonA", "d", "u", "buttonB", "e", "y", "buttonX", "f", "z", "buttonY", "g", "C", "leftThumbstick", "h", "D", "leftThumbstickButton", "i", "B", "leftShoulder", "j", "E", "leftTrigger", "k", "G", "rightThumbstick", "l", "H", "rightThumbstickButton", "m", "F", "rightShoulder", "n", "I", "rightTrigger", "o", "x", "buttonOptions", "p", "w", "buttonMenu", "q", "v", "buttonHome", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l dpad = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k buttonA = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k buttonB = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k buttonX = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final k buttonY = new k();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l leftThumbstick = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final k leftThumbstickButton = new k();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final k leftShoulder = new k();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final k leftTrigger = new k();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l rightThumbstick = new l();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final k rightThumbstickButton = new k();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final k rightShoulder = new k();

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final k rightTrigger = new k();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final k buttonOptions = new k();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final k buttonMenu = new k();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final k buttonHome = new k();

    @Override // p350wa.n
    /* JADX INFO: renamed from: A, reason: from getter and merged with bridge method [inline-methods] */
    public l k() {
        return this.dpad;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: B, reason: from getter and merged with bridge method [inline-methods] */
    public k l() {
        return this.leftShoulder;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: C, reason: from getter and merged with bridge method [inline-methods] */
    public l m() {
        return this.leftThumbstick;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: D, reason: from getter and merged with bridge method [inline-methods] */
    public k n() {
        return this.leftThumbstickButton;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: E, reason: from getter and merged with bridge method [inline-methods] */
    public k o() {
        return this.leftTrigger;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: F, reason: from getter and merged with bridge method [inline-methods] */
    public k p() {
        return this.rightShoulder;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: G, reason: from getter and merged with bridge method [inline-methods] */
    public l q() {
        return this.rightThumbstick;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: H, reason: from getter and merged with bridge method [inline-methods] */
    public k r() {
        return this.rightThumbstickButton;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: I, reason: from getter and merged with bridge method [inline-methods] */
    public k s() {
        return this.rightTrigger;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: t, reason: from getter and merged with bridge method [inline-methods] */
    public k d() {
        return this.buttonA;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: u, reason: from getter and merged with bridge method [inline-methods] */
    public k e() {
        return this.buttonB;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: v, reason: from getter and merged with bridge method [inline-methods] */
    public k f() {
        return this.buttonHome;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: w, reason: from getter and merged with bridge method [inline-methods] */
    public k g() {
        return this.buttonMenu;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: x, reason: from getter and merged with bridge method [inline-methods] */
    public k h() {
        return this.buttonOptions;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: y, reason: from getter and merged with bridge method [inline-methods] */
    public k i() {
        return this.buttonX;
    }

    @Override // p350wa.n
    /* JADX INFO: renamed from: z, reason: from getter and merged with bridge method [inline-methods] */
    public k j() {
        return this.buttonY;
    }
}
