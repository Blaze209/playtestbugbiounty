package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2524p5 extends a {
    public static final Parcelable.Creator<C2524p5> CREATOR = new C2370c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f35148q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public double f35149u;

    public C2524p5() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 2, this.f35148q);
        c.h(parcel, 3, this.f35149u);
        c.b(parcel, iA);
    }

    public C2524p5(double d10, double d11) {
        this.f35148q = d10;
        this.f35149u = d11;
    }
}
