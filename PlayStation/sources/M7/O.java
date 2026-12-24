package M7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class O {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f5918f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f5921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5923e;

    public O(String str, String str2, int i10, boolean z10) {
        C0860j.f(str);
        this.f5919a = str;
        C0860j.f(str2);
        this.f5920b = str2;
        this.f5921c = null;
        this.f5922d = 4225;
        this.f5923e = z10;
    }

    public final ComponentName a() {
        return this.f5921c;
    }

    public final Intent b(Context context) {
        Bundle bundleCall;
        if (this.f5919a == null) {
            return new Intent().setComponent(this.f5921c);
        }
        Intent intent = null;
        if (this.f5923e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f5919a);
            try {
                bundleCall = context.getContentResolver().call(f5918f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e10) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e10.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f5919a)));
            }
        }
        return intent == null ? new Intent(this.f5919a).setPackage(this.f5920b) : intent;
    }

    public final String c() {
        return this.f5920b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        return C0858h.b(this.f5919a, o10.f5919a) && C0858h.b(this.f5920b, o10.f5920b) && C0858h.b(this.f5921c, o10.f5921c) && this.f5923e == o10.f5923e;
    }

    public final int hashCode() {
        return C0858h.c(this.f5919a, this.f5920b, this.f5921c, 4225, Boolean.valueOf(this.f5923e));
    }

    public final String toString() {
        String str = this.f5919a;
        if (str != null) {
            return str;
        }
        C0860j.l(this.f5921c);
        return this.f5921c.flattenToString();
    }
}
