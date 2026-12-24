package K7;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static B f5000e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f5002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v f5003c = new v(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5004d = 1;

    B(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f5002b = scheduledExecutorService;
        this.f5001a = context.getApplicationContext();
    }

    public static synchronized B b(Context context) {
        try {
            if (f5000e == null) {
                p011a8.e.a();
                f5000e = new B(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new U7.b("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5000e;
    }

    private final synchronized int f() {
        int i10;
        i10 = this.f5004d;
        this.f5004d = i10 + 1;
        return i10;
    }

    private final synchronized AbstractC3022l g(y yVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(yVar.toString()));
            }
            if (!this.f5003c.g(yVar)) {
                v vVar = new v(this, null);
                this.f5003c = vVar;
                vVar.g(yVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return yVar.f5060b.a();
    }

    public final AbstractC3022l c(int i10, Bundle bundle) {
        return g(new x(f(), i10, bundle));
    }

    public final AbstractC3022l d(int i10, Bundle bundle) {
        return g(new A(f(), i10, bundle));
    }
}
