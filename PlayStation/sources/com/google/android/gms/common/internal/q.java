package com.google.android.gms.common.internal;

import M7.C0853c;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends N7.a {
    public static final Parcelable.Creator<q> CREATOR = new r();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Bundle f26800q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    com.google.android.gms.common.c[] f26801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f26802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    C0853c f26803w;

    q(Bundle bundle, com.google.android.gms.common.c[] cVarArr, int i10, C0853c c0853c) {
        this.f26800q = bundle;
        this.f26801u = cVarArr;
        this.f26802v = i10;
        this.f26803w = c0853c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.e(parcel, 1, this.f26800q, false);
        N7.c.v(parcel, 2, this.f26801u, i10, false);
        N7.c.k(parcel, 3, this.f26802v);
        N7.c.q(parcel, 4, this.f26803w, i10, false);
        N7.c.b(parcel, iA);
    }

    public q() {
    }
}
