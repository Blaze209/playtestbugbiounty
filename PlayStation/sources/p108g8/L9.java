package p108g8;

import M7.C0857g;
import M7.C0864n;
import M7.C0865o;
import M7.C0867q;
import M7.InterfaceC0866p;
import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p213n8.InterfaceC3017g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class L9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0866p f34352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f34353b = new AtomicLong(-1);

    L9(Context context, String str) {
        this.f34352a = C0865o.b(context, C0867q.a().b("mlkit:vision").a());
    }

    public static L9 a(Context context) {
        return new L9(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j10, Exception exc) {
        this.f34353b.set(j10);
    }

    public final synchronized void c(int i10, int i11, long j10, long j11) {
        AtomicLong atomicLong = this.f34353b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.f34353b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f34352a.g(new C0864n(0, Arrays.asList(new C0857g(i10, i11, 0, j10, j11, null, null, 0, -1)))).e(new InterfaceC3017g() { // from class: g8.K9
            @Override // p213n8.InterfaceC3017g
            public final void onFailure(Exception exc) {
                this.f34336a.b(jElapsedRealtime, exc);
            }
        });
    }
}
