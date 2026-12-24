package p092f8;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: renamed from: f8.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2268o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o5 f33474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f33475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Boolean f33476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Boolean f33477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Boolean f33478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f33479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Integer f33480k;

    /* synthetic */ C2268o4(C2256m4 c2256m4, C2262n4 c2262n4) {
        this.f33470a = c2256m4.f33428a;
        this.f33471b = c2256m4.f33429b;
        this.f33472c = c2256m4.f33430c;
        this.f33473d = c2256m4.f33431d;
        this.f33474e = c2256m4.f33432e;
        this.f33475f = c2256m4.f33433f;
        this.f33476g = c2256m4.f33434g;
        this.f33477h = c2256m4.f33435h;
        this.f33478i = c2256m4.f33436i;
        this.f33479j = c2256m4.f33437j;
        this.f33480k = c2256m4.f33438k;
    }

    @InterfaceC2257n(zza = NotificationEvent.TYPE_FG_ALREADY_EXIST)
    public final o5 a() {
        return this.f33474e;
    }

    @InterfaceC2257n(zza = PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG)
    public final Boolean b() {
        return this.f33476g;
    }

    @InterfaceC2257n(zza = PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY)
    public final Boolean c() {
        return this.f33478i;
    }

    @InterfaceC2257n(zza = PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY)
    public final Boolean d() {
        return this.f33477h;
    }

    @InterfaceC2257n(zza = 13)
    public final Integer e() {
        return this.f33479j;
    }

    @InterfaceC2257n(zza = 14)
    public final Integer f() {
        return this.f33480k;
    }

    @InterfaceC2257n(zza = 1)
    public final String g() {
        return this.f33470a;
    }

    @InterfaceC2257n(zza = 2)
    public final String h() {
        return this.f33471b;
    }

    @InterfaceC2257n(zza = 9)
    public final String i() {
        return this.f33475f;
    }

    @InterfaceC2257n(zza = 4)
    public final String j() {
        return this.f33472c;
    }

    @InterfaceC2257n(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final String k() {
        return this.f33473d;
    }
}
