package K7;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x extends y {
    x(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // K7.y
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new z(4, "Invalid response to one way request", null));
        }
    }

    @Override // K7.y
    final boolean b() {
        return true;
    }
}
