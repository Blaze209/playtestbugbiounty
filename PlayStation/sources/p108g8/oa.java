package p108g8;

import N7.a;
import N7.c;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class oa extends a {
    public static final Parcelable.Creator<oa> CREATOR = new pa();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ja f35128A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ka f35129B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final na f35130C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final la f35131D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ha f35132E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C2393da f35133F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final C2405ea f35134G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final C2417fa f35135H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35136q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f35137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f35138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final byte[] f35139w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Point[] f35140x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f35141y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C2429ga f35142z;

    public oa(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, C2429ga c2429ga, ja jaVar, ka kaVar, na naVar, la laVar, ha haVar, C2393da c2393da, C2405ea c2405ea, C2417fa c2417fa) {
        this.f35136q = i10;
        this.f35137u = str;
        this.f35138v = str2;
        this.f35139w = bArr;
        this.f35140x = pointArr;
        this.f35141y = i11;
        this.f35142z = c2429ga;
        this.f35128A = jaVar;
        this.f35129B = kaVar;
        this.f35130C = naVar;
        this.f35131D = laVar;
        this.f35132E = haVar;
        this.f35133F = c2393da;
        this.f35134G = c2405ea;
        this.f35135H = c2417fa;
    }

    public final int i() {
        return this.f35136q;
    }

    public final int p() {
        return this.f35141y;
    }

    public final String r() {
        return this.f35138v;
    }

    public final Point[] s() {
        return this.f35140x;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f35136q);
        c.s(parcel, 2, this.f35137u, false);
        c.s(parcel, 3, this.f35138v, false);
        c.f(parcel, 4, this.f35139w, false);
        c.v(parcel, 5, this.f35140x, i10, false);
        c.k(parcel, 6, this.f35141y);
        c.q(parcel, 7, this.f35142z, i10, false);
        c.q(parcel, 8, this.f35128A, i10, false);
        c.q(parcel, 9, this.f35129B, i10, false);
        c.q(parcel, 10, this.f35130C, i10, false);
        c.q(parcel, 11, this.f35131D, i10, false);
        c.q(parcel, 12, this.f35132E, i10, false);
        c.q(parcel, 13, this.f35133F, i10, false);
        c.q(parcel, 14, this.f35134G, i10, false);
        c.q(parcel, 15, this.f35135H, i10, false);
        c.b(parcel, iA);
    }
}
