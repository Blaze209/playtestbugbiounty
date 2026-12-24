package K7;

import android.os.Bundle;
import android.util.Log;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f5059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C3023m f5060b = new C3023m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f5061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f5062d;

    y(int i10, int i11, Bundle bundle) {
        this.f5059a = i10;
        this.f5061c = i11;
        this.f5062d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(z zVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + zVar.toString());
        }
        this.f5060b.b(zVar);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f5060b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f5061c + " id=" + this.f5059a + " oneWay=" + b() + "}";
    }
}
