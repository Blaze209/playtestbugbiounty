package p108g8;

import M7.C0858h;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: renamed from: g8.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2360b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U6 f34914a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f34916c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2560s9 f34918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC2407f0 f34919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC2407f0 f34920g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f34915b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C6 f34917d = null;

    /* synthetic */ C2360b1(Z0 z10, C2348a1 c2348a1) {
        this.f34914a = z10.f34896a;
        this.f34916c = z10.f34897b;
        this.f34918e = z10.f34898c;
        this.f34919f = z10.f34899d;
        this.f34920g = z10.f34900e;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED)
    public final AbstractC2407f0 a() {
        return this.f34919f;
    }

    @M0(zza = NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED)
    public final AbstractC2407f0 b() {
        return this.f34920g;
    }

    @M0(zza = 1)
    public final U6 c() {
        return this.f34914a;
    }

    @M0(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final C2560s9 d() {
        return this.f34918e;
    }

    @M0(zza = 3)
    public final Boolean e() {
        return this.f34916c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2360b1)) {
            return false;
        }
        C2360b1 c2360b1 = (C2360b1) obj;
        return C0858h.b(this.f34914a, c2360b1.f34914a) && C0858h.b(null, null) && C0858h.b(this.f34916c, c2360b1.f34916c) && C0858h.b(null, null) && C0858h.b(this.f34918e, c2360b1.f34918e) && C0858h.b(this.f34919f, c2360b1.f34919f) && C0858h.b(this.f34920g, c2360b1.f34920g);
    }

    public final int hashCode() {
        return C0858h.c(this.f34914a, null, this.f34916c, null, this.f34918e, this.f34919f, this.f34920g);
    }
}
