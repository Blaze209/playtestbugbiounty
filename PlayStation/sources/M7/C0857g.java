package M7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0857g extends N7.a {
    public static final Parcelable.Creator<C0857g> CREATOR = new A();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f5950A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f5951B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5952q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f5953u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f5954v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f5955w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f5956x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f5957y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f5958z;

    @Deprecated
    public C0857g(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13) {
        this(i10, i11, i12, j10, j11, str, str2, i13, -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5952q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.k(parcel, 2, this.f5953u);
        N7.c.k(parcel, 3, this.f5954v);
        N7.c.n(parcel, 4, this.f5955w);
        N7.c.n(parcel, 5, this.f5956x);
        N7.c.s(parcel, 6, this.f5957y, false);
        N7.c.s(parcel, 7, this.f5958z, false);
        N7.c.k(parcel, 8, this.f5950A);
        N7.c.k(parcel, 9, this.f5951B);
        N7.c.b(parcel, iA);
    }

    public C0857g(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f5952q = i10;
        this.f5953u = i11;
        this.f5954v = i12;
        this.f5955w = j10;
        this.f5956x = j11;
        this.f5957y = str;
        this.f5958z = str2;
        this.f5950A = i13;
        this.f5951B = i14;
    }
}
