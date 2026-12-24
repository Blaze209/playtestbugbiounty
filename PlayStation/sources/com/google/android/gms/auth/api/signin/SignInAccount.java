package com.google.android.gms.auth.api.signin;

import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public class SignInAccount extends N7.a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    final String f26436q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final GoogleSignInAccount f26437u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    final String f26438v;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f26437u = googleSignInAccount;
        this.f26436q = C0860j.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f26438v = C0860j.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount i() {
        return this.f26437u;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f26436q;
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 4, str, false);
        N7.c.q(parcel, 7, this.f26437u, i10, false);
        N7.c.s(parcel, 8, this.f26438v, false);
        N7.c.b(parcel, iA);
    }
}
