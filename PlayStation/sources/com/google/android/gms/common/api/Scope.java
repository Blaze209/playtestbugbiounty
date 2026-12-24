package com.google.android.gms.common.api;

import M7.C0860j;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class Scope extends N7.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26481q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f26482u;

    Scope(int i10, String str) {
        C0860j.g(str, "scopeUri must not be null or empty");
        this.f26481q = i10;
        this.f26482u = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f26482u.equals(((Scope) obj).f26482u);
        }
        return false;
    }

    public int hashCode() {
        return this.f26482u.hashCode();
    }

    public String i() {
        return this.f26482u;
    }

    public String toString() {
        return this.f26482u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26481q;
        int iA = c.a(parcel);
        c.k(parcel, 1, i11);
        c.s(parcel, 2, i(), false);
        c.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
