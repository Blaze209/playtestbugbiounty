package com.google.android.gms.common.api;

import L7.d;
import L7.m;
import M7.C0858h;
import N7.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class Status extends N7.a implements m, ReflectedParcelable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26491q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f26492u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final PendingIntent f26493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.gms.common.a f26494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Status f26488x = new Status(-1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Status f26489y = new Status(0);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Status f26490z = new Status(14);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Status f26483A = new Status(8);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Status f26484B = new Status(15);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Status f26485C = new Status(16);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Status f26487E = new Status(17);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Status f26486D = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i10, String str, PendingIntent pendingIntent, com.google.android.gms.common.a aVar) {
        this.f26491q = i10;
        this.f26492u = str;
        this.f26493v = pendingIntent;
        this.f26494w = aVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f26491q == status.f26491q && C0858h.b(this.f26492u, status.f26492u) && C0858h.b(this.f26493v, status.f26493v) && C0858h.b(this.f26494w, status.f26494w);
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(this.f26491q), this.f26492u, this.f26493v, this.f26494w);
    }

    public com.google.android.gms.common.a i() {
        return this.f26494w;
    }

    @ResultIgnorabilityUnspecified
    public int p() {
        return this.f26491q;
    }

    public String r() {
        return this.f26492u;
    }

    public boolean s() {
        return this.f26493v != null;
    }

    public boolean t() {
        return this.f26491q <= 0;
    }

    public String toString() {
        C0858h.a aVarD = C0858h.d(this);
        aVarD.a("statusCode", w());
        aVarD.a("resolution", this.f26493v);
        return aVarD.toString();
    }

    public final String w() {
        String str = this.f26492u;
        return str != null ? str : d.a(this.f26491q);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, p());
        c.s(parcel, 2, r(), false);
        c.q(parcel, 3, this.f26493v, i10, false);
        c.q(parcel, 4, i(), i10, false);
        c.b(parcel, iA);
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(com.google.android.gms.common.a aVar, String str) {
        this(aVar, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(com.google.android.gms.common.a aVar, String str, int i10) {
        this(i10, str, aVar.r(), aVar);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }

    @Override // L7.m
    public Status a() {
        return this;
    }
}
