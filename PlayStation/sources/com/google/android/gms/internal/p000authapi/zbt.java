package com.google.android.gms.internal.p000authapi;

import G7.i;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zbt extends zbb implements w {
    public zbt() {
        super("com.google.android.gms.auth.api.identity.internal.ISavePasswordCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) m.a(parcel, Status.CREATOR);
        i iVar = (i) m.a(parcel, i.CREATOR);
        m.b(parcel);
        P3(status, iVar);
        return true;
    }
}
