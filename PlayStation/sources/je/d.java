package je;

import android.graphics.Color;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f37743a;

    public d(Bundle bundle) {
        this.f37743a = bundle;
    }

    public Integer a() {
        if (this.f37743a.containsKey("lightColor")) {
            return Integer.valueOf(Color.parseColor(this.f37743a.getString("lightColor")));
        }
        return null;
    }
}
