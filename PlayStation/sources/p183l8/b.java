package p183l8;

import L7.m;
import N7.a;
import N7.c;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends a implements m {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f39074q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f39075u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Intent f39076v;

    public b() {
        this(2, 0, null);
    }

    @Override // L7.m
    public final Status a() {
        return this.f39075u == 0 ? Status.f26489y : Status.f26485C;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f39074q;
        int iA = c.a(parcel);
        c.k(parcel, 1, i11);
        c.k(parcel, 2, this.f39075u);
        c.q(parcel, 3, this.f39076v, i10, false);
        c.b(parcel, iA);
    }

    b(int i10, int i11, Intent intent) {
        this.f39074q = i10;
        this.f39075u = i11;
        this.f39076v = intent;
    }
}
