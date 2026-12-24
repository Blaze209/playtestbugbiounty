package K7;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class A extends y {
    A(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // K7.y
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // K7.y
    final boolean b() {
        return false;
    }
}
