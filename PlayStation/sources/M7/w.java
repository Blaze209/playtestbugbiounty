package M7;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class w extends y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ Intent f5980q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ Activity f5981u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ int f5982v;

    w(Intent intent, Activity activity, int i10) {
        this.f5980q = intent;
        this.f5981u = activity;
        this.f5982v = i10;
    }

    @Override // M7.y
    public final void a() {
        Intent intent = this.f5980q;
        if (intent != null) {
            this.f5981u.startActivityForResult(intent, this.f5982v);
        }
    }
}
