package I7;

import L7.m;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b implements m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Status f3897q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final GoogleSignInAccount f3898u;

    public b(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f3898u = googleSignInAccount;
        this.f3897q = status;
    }

    @Override // L7.m
    public Status a() {
        return this.f3897q;
    }

    public GoogleSignInAccount b() {
        return this.f3898u;
    }
}
