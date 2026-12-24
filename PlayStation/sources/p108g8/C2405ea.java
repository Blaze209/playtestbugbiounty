package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.ea, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2405ea extends a {
    public static final Parcelable.Creator<C2405ea> CREATOR = new ua();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ia f34961q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f34962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f34963v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ja[] f34964w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C2429ga[] f34965x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String[] f34966y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C2369ba[] f34967z;

    public C2405ea(ia iaVar, String str, String str2, ja[] jaVarArr, C2429ga[] c2429gaArr, String[] strArr, C2369ba[] c2369baArr) {
        this.f34961q = iaVar;
        this.f34962u = str;
        this.f34963v = str2;
        this.f34964w = jaVarArr;
        this.f34965x = c2429gaArr;
        this.f34966y = strArr;
        this.f34967z = c2369baArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.q(parcel, 1, this.f34961q, i10, false);
        c.s(parcel, 2, this.f34962u, false);
        c.s(parcel, 3, this.f34963v, false);
        c.v(parcel, 4, this.f34964w, i10, false);
        c.v(parcel, 5, this.f34965x, i10, false);
        c.t(parcel, 6, this.f34966y, false);
        c.v(parcel, 7, this.f34967z, i10, false);
        c.b(parcel, iA);
    }
}
