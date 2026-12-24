package p108g8;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class W8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC2407f0 f34863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f34864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Boolean f34865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Boolean f34866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Boolean f34867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f34868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Integer f34869k;

    /* synthetic */ W8(U8 u10, V8 v10) {
        this.f34859a = u10.f34530a;
        this.f34860b = u10.f34531b;
        this.f34861c = u10.f34532c;
        this.f34862d = u10.f34533d;
        this.f34863e = u10.f34534e;
        this.f34864f = u10.f34535f;
        this.f34865g = u10.f34536g;
        this.f34866h = u10.f34537h;
        this.f34867i = u10.f34538i;
        this.f34868j = u10.f34539j;
        this.f34869k = u10.f34540k;
    }

    @M0(zza = NotificationEvent.TYPE_FG_ALREADY_EXIST)
    public final AbstractC2407f0 a() {
        return this.f34863e;
    }

    @M0(zza = PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG)
    public final Boolean b() {
        return this.f34865g;
    }

    @M0(zza = PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY)
    public final Boolean c() {
        return this.f34867i;
    }

    @M0(zza = PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY)
    public final Boolean d() {
        return this.f34866h;
    }

    @M0(zza = 13)
    public final Integer e() {
        return this.f34868j;
    }

    @M0(zza = 14)
    public final Integer f() {
        return this.f34869k;
    }

    @M0(zza = 1)
    public final String g() {
        return this.f34859a;
    }

    @M0(zza = 2)
    public final String h() {
        return this.f34860b;
    }

    @M0(zza = 9)
    public final String i() {
        return this.f34864f;
    }

    @M0(zza = 4)
    public final String j() {
        return this.f34861c;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final String k() {
        return this.f34862d;
    }
}
