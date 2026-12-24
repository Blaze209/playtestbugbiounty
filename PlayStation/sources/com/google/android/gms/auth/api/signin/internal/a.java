package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends N7.a {
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26449q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f26450u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Bundle f26451v;

    a(int i10, int i11, Bundle bundle) {
        this.f26449q = i10;
        this.f26450u = i11;
        this.f26451v = bundle;
    }

    public int i() {
        return this.f26450u;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f26449q);
        N7.c.k(parcel, 2, i());
        N7.c.e(parcel, 3, this.f26451v, false);
        N7.c.b(parcel, iA);
    }
}
