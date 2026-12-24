package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.ga, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2429ga extends a {
    public static final Parcelable.Creator<C2429ga> CREATOR = new wa();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35008q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f35009u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f35010v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f35011w;

    public C2429ga(int i10, String str, String str2, String str3) {
        this.f35008q = i10;
        this.f35009u = str;
        this.f35010v = str2;
        this.f35011w = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f35008q);
        c.s(parcel, 2, this.f35009u, false);
        c.s(parcel, 3, this.f35010v, false);
        c.s(parcel, 4, this.f35011w, false);
        c.b(parcel, iA);
    }
}
