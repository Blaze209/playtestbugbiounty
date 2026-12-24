package com.google.android.gms.common.internal;

import M7.C0853c;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        Bundle bundleF = null;
        C0853c c0853c = null;
        int iD = 0;
        com.google.android.gms.common.c[] cVarArr = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                bundleF = N7.b.f(parcel, iB);
            } else if (iV == 2) {
                cVarArr = (com.google.android.gms.common.c[]) N7.b.s(parcel, iB, com.google.android.gms.common.c.CREATOR);
            } else if (iV == 3) {
                iD = N7.b.D(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                c0853c = (C0853c) N7.b.o(parcel, iB, C0853c.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new q(bundleF, cVarArr, iD, c0853c);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new q[i10];
    }
}
