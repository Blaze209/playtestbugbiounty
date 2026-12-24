package M7;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C implements L7.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ L7.i f5905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C3023m f5906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0859i.a f5907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ E f5908d;

    C(L7.i iVar, C3023m c3023m, C0859i.a aVar, E e10) {
        this.f5905a = iVar;
        this.f5906b = c3023m;
        this.f5907c = aVar;
        this.f5908d = e10;
    }

    @Override // L7.i.a
    public final void a(Status status) {
        if (!status.t()) {
            this.f5906b.b(C0851a.a(status));
        } else {
            this.f5906b.c(this.f5907c.a(this.f5905a.c(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
