package p108g8;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class I6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f34297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U6 f34298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f34299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f34300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Boolean f34301e;

    /* synthetic */ I6(G6 g10, H6 h10) {
        this.f34297a = g10.f34146a;
        this.f34298b = g10.f34147b;
        this.f34299c = g10.f34148c;
        this.f34300d = g10.f34149d;
        this.f34301e = g10.f34150e;
    }

    @M0(zza = 2)
    public final U6 a() {
        return this.f34298b;
    }

    @M0(zza = 4)
    public final Boolean b() {
        return this.f34300d;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final Boolean c() {
        return this.f34301e;
    }

    @M0(zza = 3)
    public final Boolean d() {
        return this.f34299c;
    }

    @M0(zza = 1)
    public final Long e() {
        return this.f34297a;
    }
}
