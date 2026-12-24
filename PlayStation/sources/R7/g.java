package R7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends N7.a {
    public static final Parcelable.Creator<g> CREATOR = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f7832q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final String f7833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final a.C0109a f7834v;

    g(int i10, String str, a.C0109a c0109a) {
        this.f7832q = i10;
        this.f7833u = str;
        this.f7834v = c0109a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7832q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.s(parcel, 2, this.f7833u, false);
        N7.c.q(parcel, 3, this.f7834v, i10, false);
        N7.c.b(parcel, iA);
    }

    g(String str, a.C0109a c0109a) {
        this.f7832q = 1;
        this.f7833u = str;
        this.f7834v = c0109a;
    }
}
