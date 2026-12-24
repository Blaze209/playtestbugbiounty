package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class na extends a {
    public static final Parcelable.Creator<na> CREATOR = new Da();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f35120q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f35121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f35122v;

    public na(String str, String str2, int i10) {
        this.f35120q = str;
        this.f35121u = str2;
        this.f35122v = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f35120q;
        int iA = c.a(parcel);
        c.s(parcel, 1, str, false);
        c.s(parcel, 2, this.f35121u, false);
        c.k(parcel, 3, this.f35122v);
        c.b(parcel, iA);
    }
}
