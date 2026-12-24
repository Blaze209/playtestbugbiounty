package p123h8;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class N4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f35951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N5 f35952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f35953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Boolean f35954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Boolean f35955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Boolean f35956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f35957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Integer f35958k;

    /* synthetic */ N4(K4 k10, L4 l10) {
        this.f35948a = k10.f35902a;
        this.f35949b = k10.f35903b;
        this.f35950c = k10.f35904c;
        this.f35951d = k10.f35905d;
        this.f35952e = k10.f35906e;
        this.f35953f = k10.f35907f;
        this.f35954g = k10.f35908g;
        this.f35955h = k10.f35909h;
        this.f35956i = k10.f35910i;
        this.f35957j = k10.f35911j;
        this.f35958k = k10.f35912k;
    }

    @InterfaceC2701j(zza = NotificationEvent.TYPE_FG_ALREADY_EXIST)
    public final N5 a() {
        return this.f35952e;
    }

    @InterfaceC2701j(zza = PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG)
    public final Boolean b() {
        return this.f35954g;
    }

    @InterfaceC2701j(zza = PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY)
    public final Boolean c() {
        return this.f35956i;
    }

    @InterfaceC2701j(zza = PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY)
    public final Boolean d() {
        return this.f35955h;
    }

    @InterfaceC2701j(zza = 13)
    public final Integer e() {
        return this.f35957j;
    }

    @InterfaceC2701j(zza = 14)
    public final Integer f() {
        return this.f35958k;
    }

    @InterfaceC2701j(zza = 1)
    public final String g() {
        return this.f35948a;
    }

    @InterfaceC2701j(zza = 2)
    public final String h() {
        return this.f35949b;
    }

    @InterfaceC2701j(zza = 9)
    public final String i() {
        return this.f35953f;
    }

    @InterfaceC2701j(zza = 4)
    public final String j() {
        return this.f35950c;
    }

    @InterfaceC2701j(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final String k() {
        return this.f35951d;
    }
}
