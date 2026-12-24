package com.google.android.gms.common;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c extends N7.a {
    public static final Parcelable.Creator<c> CREATOR = new m();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f26706q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Deprecated
    private final int f26707u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f26708v;

    public c(String str, int i10, long j10) {
        this.f26706q = str;
        this.f26707u = i10;
        this.f26708v = j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (((i() != null && i().equals(cVar.i())) || (i() == null && cVar.i() == null)) && p() == cVar.p()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C0858h.c(i(), Long.valueOf(p()));
    }

    public String i() {
        return this.f26706q;
    }

    public long p() {
        long j10 = this.f26708v;
        return j10 == -1 ? this.f26707u : j10;
    }

    public final String toString() {
        C0858h.a aVarD = C0858h.d(this);
        aVarD.a("name", i());
        aVarD.a("version", Long.valueOf(p()));
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, i(), false);
        N7.c.k(parcel, 2, this.f26707u);
        N7.c.n(parcel, 3, p());
        N7.c.b(parcel, iA);
    }

    public c(String str, long j10) {
        this.f26706q = str;
        this.f26708v = j10;
        this.f26707u = -1;
    }
}
