package p123h8;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class A3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f35539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC2809y3 f35540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC2767s3 f35541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f35542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f35543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f35544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f35545g;

    /* synthetic */ A3(C2802x3 c2802x3, C2815z3 c2815z3) {
        this.f35539a = c2802x3.f36599a;
        this.f35540b = c2802x3.f36600b;
        this.f35541c = c2802x3.f36601c;
        this.f35542d = c2802x3.f36602d;
        this.f35543e = c2802x3.f36603e;
        this.f35544f = c2802x3.f36604f;
        this.f35545g = c2802x3.f36605g;
    }

    @InterfaceC2701j(zza = 3)
    public final EnumC2767s3 a() {
        return this.f35541c;
    }

    @InterfaceC2701j(zza = 2)
    public final EnumC2809y3 b() {
        return this.f35540b;
    }

    @InterfaceC2701j(zza = 4)
    public final Integer c() {
        return this.f35542d;
    }

    @InterfaceC2701j(zza = BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED)
    public final Integer d() {
        return this.f35544f;
    }

    @InterfaceC2701j(zza = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public final Integer e() {
        return this.f35543e;
    }

    @InterfaceC2701j(zza = NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED)
    public final Integer f() {
        return this.f35545g;
    }

    @InterfaceC2701j(zza = 1)
    public final Long g() {
        return this.f35539a;
    }
}
