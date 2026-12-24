package p108g8;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: renamed from: g8.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2590v6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f35231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f35232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f35233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f35234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f35235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f35236f;

    /* synthetic */ C2590v6(C2568t6 c2568t6, C2579u6 c2579u6) {
        this.f35231a = c2568t6.f35196a;
        this.f35232b = c2568t6.f35197b;
        this.f35233c = c2568t6.f35198c;
        this.f35234d = c2568t6.f35199d;
        this.f35235e = c2568t6.f35200e;
        this.f35236f = c2568t6.f35201f;
    }

    @M0(zza = 3)
    public final Long a() {
        return this.f35233c;
    }

    @M0(zza = 4)
    public final Long b() {
        return this.f35234d;
    }

    @M0(zza = 1)
    public final Long c() {
        return this.f35231a;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final Long d() {
        return this.f35235e;
    }

    @M0(zza = 2)
    public final Long e() {
        return this.f35232b;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED)
    public final Long f() {
        return this.f35236f;
    }
}
