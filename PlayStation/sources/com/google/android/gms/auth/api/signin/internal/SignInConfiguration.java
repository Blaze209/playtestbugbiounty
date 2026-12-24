package com.google.android.gms.auth.api.signin.internal;

import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class SignInConfiguration extends N7.a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new q();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f26441q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final GoogleSignInOptions f26442u;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        this.f26441q = C0860j.f(str);
        this.f26442u = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f26441q.equals(signInConfiguration.f26441q)) {
            GoogleSignInOptions googleSignInOptions = this.f26442u;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f26442u;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new b().a(this.f26441q).a(this.f26442u).b();
    }

    public final GoogleSignInOptions i() {
        return this.f26442u;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f26441q;
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, str, false);
        N7.c.q(parcel, 5, this.f26442u, i10, false);
        N7.c.b(parcel, iA);
    }
}
