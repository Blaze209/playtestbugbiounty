package p108g8;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: renamed from: g8.k7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2471k7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I6 f35066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2560s9 f35067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC2407f0 f35068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC2407f0 f35069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C6 f35070e;

    /* synthetic */ C2471k7(C2449i7 c2449i7, C2460j7 c2460j7) {
        this.f35066a = c2449i7.f35043a;
        this.f35067b = c2449i7.f35044b;
        this.f35068c = c2449i7.f35045c;
        this.f35069d = c2449i7.f35046d;
        this.f35070e = c2449i7.f35047e;
    }

    @M0(zza = 3)
    public final AbstractC2407f0 a() {
        return this.f35068c;
    }

    @M0(zza = 4)
    public final AbstractC2407f0 b() {
        return this.f35069d;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final C6 c() {
        return this.f35070e;
    }

    @M0(zza = 1)
    public final I6 d() {
        return this.f35066a;
    }

    @M0(zza = 2)
    public final C2560s9 e() {
        return this.f35067b;
    }
}
