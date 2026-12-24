package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2546r6 extends a {
    public static final Parcelable.Creator<C2546r6> CREATOR = new C2394e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35179q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f35180u;

    public C2546r6() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f35179q);
        c.s(parcel, 3, this.f35180u, false);
        c.b(parcel, iA);
    }

    public C2546r6(int i10, String str) {
        this.f35179q = i10;
        this.f35180u = str;
    }
}
