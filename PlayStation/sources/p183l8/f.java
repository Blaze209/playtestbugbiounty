package p183l8;

import L7.m;
import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends a implements m {
    public static final Parcelable.Creator<f> CREATOR = new g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f39077q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f39078u;

    public f(List list, String str) {
        this.f39077q = list;
        this.f39078u = str;
    }

    @Override // L7.m
    public final Status a() {
        return this.f39078u != null ? Status.f26489y : Status.f26485C;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f39077q;
        int iA = c.a(parcel);
        c.u(parcel, 1, list, false);
        c.s(parcel, 2, this.f39078u, false);
        c.b(parcel, iA);
    }
}
