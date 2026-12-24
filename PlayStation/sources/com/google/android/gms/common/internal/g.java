package com.google.android.gms.common.internal;

import M7.C0858h;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends N7.a {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26782q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final IBinder f26783u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.gms.common.a f26784v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f26785w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f26786x;

    g(int i10, IBinder iBinder, com.google.android.gms.common.a aVar, boolean z10, boolean z11) {
        this.f26782q = i10;
        this.f26783u = iBinder;
        this.f26784v = aVar;
        this.f26785w = z10;
        this.f26786x = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f26784v.equals(gVar.f26784v) && C0858h.b(p(), gVar.p());
    }

    public final com.google.android.gms.common.a i() {
        return this.f26784v;
    }

    public final IAccountAccessor p() {
        IBinder iBinder = this.f26783u;
        if (iBinder == null) {
            return null;
        }
        return IAccountAccessor.Stub.h0(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f26782q);
        N7.c.j(parcel, 2, this.f26783u, false);
        N7.c.q(parcel, 3, this.f26784v, i10, false);
        N7.c.c(parcel, 4, this.f26785w);
        N7.c.c(parcel, 5, this.f26786x);
        N7.c.b(parcel, iA);
    }
}
