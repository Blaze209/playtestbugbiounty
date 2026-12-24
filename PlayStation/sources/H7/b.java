package H7;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends N7.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3514q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final PendingIntent f3515u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3516v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final byte[] f3517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f3518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final Bundle f3519y;

    b(int i10, int i11, PendingIntent pendingIntent, int i12, Bundle bundle, byte[] bArr) {
        this.f3518x = i10;
        this.f3514q = i11;
        this.f3516v = i12;
        this.f3519y = bundle;
        this.f3517w = bArr;
        this.f3515u = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f3514q);
        N7.c.q(parcel, 2, this.f3515u, i10, false);
        N7.c.k(parcel, 3, this.f3516v);
        N7.c.e(parcel, 4, this.f3519y, false);
        N7.c.f(parcel, 5, this.f3517w, false);
        N7.c.k(parcel, 1000, this.f3518x);
        N7.c.b(parcel, iA);
    }
}
