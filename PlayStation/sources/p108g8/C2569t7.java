package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2569t7 extends a {
    public static final Parcelable.Creator<C2569t7> CREATOR = new C2418g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f35202q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f35203u;

    public C2569t7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.s(parcel, 2, this.f35202q, false);
        c.s(parcel, 3, this.f35203u, false);
        c.b(parcel, iA);
    }

    public C2569t7(String str, String str2) {
        this.f35202q = str;
        this.f35203u = str2;
    }
}
