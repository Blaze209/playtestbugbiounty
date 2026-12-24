package M7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0853c extends N7.a {
    public static final Parcelable.Creator<C0853c> CREATOR = new N();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0862l f5939q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f5940u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f5941v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int[] f5942w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f5943x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f5944y;

    public C0853c(C0862l c0862l, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f5939q = c0862l;
        this.f5940u = z10;
        this.f5941v = z11;
        this.f5942w = iArr;
        this.f5943x = i10;
        this.f5944y = iArr2;
    }

    public int i() {
        return this.f5943x;
    }

    public int[] p() {
        return this.f5942w;
    }

    public int[] r() {
        return this.f5944y;
    }

    public boolean s() {
        return this.f5940u;
    }

    public boolean t() {
        return this.f5941v;
    }

    public final C0862l w() {
        return this.f5939q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, this.f5939q, i10, false);
        N7.c.c(parcel, 2, s());
        N7.c.c(parcel, 3, t());
        N7.c.l(parcel, 4, p(), false);
        N7.c.k(parcel, 5, i());
        N7.c.l(parcel, 6, r(), false);
        N7.c.b(parcel, iA);
    }
}
