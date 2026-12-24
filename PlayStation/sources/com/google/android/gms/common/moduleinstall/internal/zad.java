package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zad extends zab implements e {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean E4(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Status status = (Status) Z7.b.a(parcel, Status.CREATOR);
            P7.b bVar = (P7.b) Z7.b.a(parcel, P7.b.CREATOR);
            Z7.b.b(parcel);
            q3(status, bVar);
        } else if (i10 == 2) {
            Status status2 = (Status) Z7.b.a(parcel, Status.CREATOR);
            P7.g gVar = (P7.g) Z7.b.a(parcel, P7.g.CREATOR);
            Z7.b.b(parcel);
            N2(status2, gVar);
        } else if (i10 == 3) {
            Status status3 = (Status) Z7.b.a(parcel, Status.CREATOR);
            P7.e eVar = (P7.e) Z7.b.a(parcel, P7.e.CREATOR);
            Z7.b.b(parcel);
            Q1(status3, eVar);
        } else {
            if (i10 != 4) {
                return false;
            }
            Status status4 = (Status) Z7.b.a(parcel, Status.CREATOR);
            Z7.b.b(parcel);
            H3(status4);
        }
        return true;
    }
}
