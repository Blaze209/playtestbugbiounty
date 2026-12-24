package p186lb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.sony.snei.np.android.sso.client.internal.e.e;

/* JADX INFO: compiled from: SsoServiceInvoker.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f39224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39225b;

    public d(Context context, Intent intent) {
        this.f39224a = new e(context, intent);
        this.f39225b = context.getPackageName();
    }

    private Bundle a(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putInt("kxl", i10);
        bundle2.putString("androidPackageName", this.f39225b);
        return bundle2;
    }

    public Bundle b(Activity activity, Intent intent) {
        return this.f39224a.o0(activity, intent);
    }

    public Bundle c(Bundle bundle) {
        return this.f39224a.v4(a(4, bundle));
    }

    e d() {
        return this.f39224a;
    }

    public Bundle e(Bundle bundle) {
        return this.f39224a.v4(a(7, bundle));
    }

    public Bundle f(Bundle bundle) {
        return this.f39224a.v4(a(8, bundle));
    }

    public Bundle g(Bundle bundle) {
        return this.f39224a.v4(a(3, bundle));
    }

    public Bundle h(Bundle bundle) {
        return this.f39224a.v4(a(1, bundle));
    }

    public Bundle i(Bundle bundle) {
        return this.f39224a.v4(a(6, bundle));
    }

    public Bundle j(Bundle bundle) {
        return this.f39224a.v4(a(9, bundle));
    }

    public Bundle k(Bundle bundle) {
        return this.f39224a.v4(a(10, bundle));
    }

    public Bundle l(Bundle bundle) {
        return this.f39224a.v4(a(11, bundle));
    }

    public Bundle m(Bundle bundle) {
        return this.f39224a.v4(a(5, bundle));
    }
}
