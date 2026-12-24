package M7;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends N7.a {
    public static final Parcelable.Creator<F> CREATOR = new G();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f5909q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Account f5910u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f5911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final GoogleSignInAccount f5912w;

    F(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f5909q = i10;
        this.f5910u = account;
        this.f5911v = i11;
        this.f5912w = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5909q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.q(parcel, 2, this.f5910u, i10, false);
        N7.c.k(parcel, 3, this.f5911v);
        N7.c.q(parcel, 4, this.f5912w, i10, false);
        N7.c.b(parcel, iA);
    }

    public F(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }
}
