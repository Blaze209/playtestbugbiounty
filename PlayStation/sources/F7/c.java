package F7;

import M7.C0858h;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements L7.a.d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f2532u = new c(new Bundle(), null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Bundle f2533q;

    /* synthetic */ c(Bundle bundle, i iVar) {
        this.f2533q = bundle;
    }

    public final Bundle a() {
        return new Bundle(this.f2533q);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return C0858h.a(this.f2533q, ((c) obj).f2533q);
        }
        return false;
    }

    public final int hashCode() {
        return C0858h.c(this.f2533q);
    }
}
