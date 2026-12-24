package p108g8;

import N7.a;
import N7.c;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2592v8 extends a {
    public static final Parcelable.Creator<C2592v8> CREATOR = new S8();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public S6 f35237A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public U7 f35238B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C2569t7 f35239C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C2524p5 f35240D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public C2478l3 f35241E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public M3 f35242F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C2501n4 f35243G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public byte[] f35244H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f35245I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public double f35246J;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35247q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f35248u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f35249v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f35250w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Point[] f35251x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public O4 f35252y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C2546r6 f35253z;

    public C2592v8() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f35247q);
        c.s(parcel, 3, this.f35248u, false);
        c.s(parcel, 4, this.f35249v, false);
        c.k(parcel, 5, this.f35250w);
        c.v(parcel, 6, this.f35251x, i10, false);
        c.q(parcel, 7, this.f35252y, i10, false);
        c.q(parcel, 8, this.f35253z, i10, false);
        c.q(parcel, 9, this.f35237A, i10, false);
        c.q(parcel, 10, this.f35238B, i10, false);
        c.q(parcel, 11, this.f35239C, i10, false);
        c.q(parcel, 12, this.f35240D, i10, false);
        c.q(parcel, 13, this.f35241E, i10, false);
        c.q(parcel, 14, this.f35242F, i10, false);
        c.q(parcel, 15, this.f35243G, i10, false);
        c.f(parcel, 16, this.f35244H, false);
        c.c(parcel, 17, this.f35245I);
        c.h(parcel, 18, this.f35246J);
        c.b(parcel, iA);
    }

    public C2592v8(int i10, String str, String str2, int i11, Point[] pointArr, O4 o10, C2546r6 c2546r6, S6 s10, U7 u10, C2569t7 c2569t7, C2524p5 c2524p5, C2478l3 c2478l3, M3 m10, C2501n4 c2501n4, byte[] bArr, boolean z10, double d10) {
        this.f35247q = i10;
        this.f35248u = str;
        this.f35244H = bArr;
        this.f35249v = str2;
        this.f35250w = i11;
        this.f35251x = pointArr;
        this.f35245I = z10;
        this.f35246J = d10;
        this.f35252y = o10;
        this.f35253z = c2546r6;
        this.f35237A = s10;
        this.f35238B = u10;
        this.f35239C = c2569t7;
        this.f35240D = c2524p5;
        this.f35241E = c2478l3;
        this.f35242F = m10;
        this.f35243G = c2501n4;
    }
}
