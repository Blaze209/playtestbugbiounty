package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: RemoteMessageCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class V implements Parcelable.Creator<U> {
    static void c(U u10, Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.e(parcel, 2, u10.f28703q, false);
        N7.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public U createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        Bundle bundleF = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            if (N7.b.v(iB) != 2) {
                N7.b.J(parcel, iB);
            } else {
                bundleF = N7.b.f(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new U(bundleF);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U[] newArray(int i10) {
        return new U[i10];
    }
}
