package p351wb;

import android.os.Bundle;
import com.sony.snei.np.android.sso.service.d;

/* JADX INFO: compiled from: SsoServiceCallerAttribute.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f48206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f48207b;

    public a(Bundle bundle, boolean z10) {
        String string;
        String str = "";
        if (bundle != null) {
            String string2 = bundle.getString("androidPackageName", "");
            string = bundle.getString("EUf", "");
            str = string2;
        } else {
            string = "";
        }
        this.f48206a = d.a().e().d(str, string);
        this.f48207b = z10;
    }

    public boolean a() {
        return this.f48206a;
    }
}
