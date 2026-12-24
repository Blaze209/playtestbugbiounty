package com.sony.snei.np.android.sso.share.service;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class SsoServiceResponse implements Parcelable {
    public static final Parcelable.Creator<SsoServiceResponse> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ISsoServiceResponse f30092q;

    class a implements Parcelable.Creator<SsoServiceResponse> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SsoServiceResponse createFromParcel(Parcel parcel) {
            return new SsoServiceResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SsoServiceResponse[] newArray(int i10) {
            return new SsoServiceResponse[i10];
        }
    }

    public SsoServiceResponse(ISsoServiceResponse iSsoServiceResponse) {
        this.f30092q = iSsoServiceResponse;
    }

    public void a(Bundle bundle, Bundle bundle2) {
        try {
            ISsoServiceResponse iSsoServiceResponse = this.f30092q;
            if (iSsoServiceResponse != null) {
                iSsoServiceResponse.s2(bundle, bundle2);
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ISsoServiceResponse iSsoServiceResponse = this.f30092q;
        if (iSsoServiceResponse != null) {
            parcel.writeStrongBinder(iSsoServiceResponse.asBinder());
        }
    }

    public SsoServiceResponse(Parcel parcel) {
        this.f30092q = ISsoServiceResponse.Stub.Z(parcel.readStrongBinder());
    }
}
