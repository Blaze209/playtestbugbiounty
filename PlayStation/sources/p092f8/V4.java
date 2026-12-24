package p092f8;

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

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class V4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0866p f32799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f32800b = new AtomicLong(-1);

    V4(Context context, String str) {
        this.f32799a = C0865o.b(context, C0867q.a().b("mlkit:natural_language").a());
    }

    public static V4 a(Context context) {
        return new V4(context, "mlkit:natural_language");
    }

    final /* synthetic */ void b(long j10, Exception exc) {
        this.f32800b.set(j10);
    }

    public final synchronized void c(int i10, int i11, long j10, long j11) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f32800b.get() != -1 && jElapsedRealtime - this.f32800b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f32799a.g(new C0864n(0, Arrays.asList(new C0857g(i10, i11, 0, j10, j11, null, null, 0)))).e(new InterfaceC3017g() { // from class: f8.U4
            @Override // p213n8.InterfaceC3017g
            public final void onFailure(Exception exc) {
                this.f32785a.b(jElapsedRealtime, exc);
            }
        });
    }
}
