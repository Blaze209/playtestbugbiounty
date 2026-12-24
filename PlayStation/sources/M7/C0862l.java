package M7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0862l extends N7.a {
    public static final Parcelable.Creator<C0862l> CREATOR = new K();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5965q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f5966u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f5967v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f5968w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f5969x;

    public C0862l(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f5965q = i10;
        this.f5966u = z10;
        this.f5967v = z11;
        this.f5968w = i11;
        this.f5969x = i12;
    }

    public int i() {
        return this.f5968w;
    }

    public int p() {
        return this.f5969x;
    }

    public boolean r() {
        return this.f5966u;
    }

    public boolean s() {
        return this.f5967v;
    }

    public int t() {
        return this.f5965q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, t());
        N7.c.c(parcel, 2, r());
        N7.c.c(parcel, 3, s());
        N7.c.k(parcel, 4, i());
        N7.c.k(parcel, 5, p());
        N7.c.b(parcel, iA);
    }
}
