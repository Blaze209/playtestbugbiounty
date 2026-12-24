package M7;

import android.content.Intent;
import com.google.android.gms.common.api.internal.InterfaceC2027i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x extends y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ Intent f5983q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ InterfaceC2027i f5984u;

    x(Intent intent, InterfaceC2027i interfaceC2027i, int i10) {
        this.f5983q = intent;
        this.f5984u = interfaceC2027i;
    }

    @Override // M7.y
    public final void a() {
        Intent intent = this.f5983q;
        if (intent != null) {
            this.f5984u.startActivityForResult(intent, 2);
        }
    }
}
