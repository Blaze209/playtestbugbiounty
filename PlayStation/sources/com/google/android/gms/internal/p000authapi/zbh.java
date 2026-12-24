package com.google.android.gms.internal.p000authapi;

import G7.C0719a;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zbh extends zbb implements q {
    public zbh() {
        super("com.google.android.gms.auth.api.identity.internal.IAuthorizationCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) m.a(parcel, Status.CREATOR);
        C0719a c0719a = (C0719a) m.a(parcel, C0719a.CREATOR);
        m.b(parcel);
        i4(status, c0719a);
        return true;
    }
}
