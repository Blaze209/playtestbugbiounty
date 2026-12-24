package F7;

import M7.C0858h;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class g implements L7.a.d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final g f2536w = new g(new f());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f2537q = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f2538u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f2539v;

    public g(f fVar) {
        this.f2538u = fVar.f2534a.booleanValue();
        this.f2539v = fVar.f2535b;
    }

    static /* bridge */ /* synthetic */ String b(g gVar) {
        String str = gVar.f2537q;
        return null;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", this.f2538u);
        bundle.putString("log_session_id", this.f2539v);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        String str = gVar.f2537q;
        return C0858h.b(null, null) && this.f2538u == gVar.f2538u && C0858h.b(this.f2539v, gVar.f2539v);
    }

    public final int hashCode() {
        return C0858h.c(null, Boolean.valueOf(this.f2538u), this.f2539v);
    }
}
