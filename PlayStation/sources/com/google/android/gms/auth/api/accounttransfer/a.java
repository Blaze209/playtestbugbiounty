package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends N7.a {
    public static final Parcelable.Creator<a> CREATOR = new j();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26362q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f26363u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f26364v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f26365w;

    a(int i10, boolean z10, long j10, boolean z11) {
        this.f26362q = i10;
        this.f26363u = z10;
        this.f26364v = j10;
        this.f26365w = z11;
    }

    public long i() {
        return this.f26364v;
    }

    public boolean p() {
        return this.f26365w;
    }

    public boolean r() {
        return this.f26363u;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f26362q);
        N7.c.c(parcel, 2, r());
        N7.c.n(parcel, 3, i());
        N7.c.c(parcel, 4, p());
        N7.c.b(parcel, iA);
    }
}
