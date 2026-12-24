package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class U7 extends a {
    public static final Parcelable.Creator<U7> CREATOR = new C2430h();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f34527q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f34529v;

    public U7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.s(parcel, 2, this.f34527q, false);
        c.s(parcel, 3, this.f34528u, false);
        c.k(parcel, 4, this.f34529v);
        c.b(parcel, iA);
    }

    public U7(String str, String str2, int i10) {
        this.f34527q = str;
        this.f34528u = str2;
        this.f34529v = i10;
    }
}
