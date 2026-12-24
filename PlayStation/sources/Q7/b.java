package Q7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends N7.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f7533q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f7534u;

    b(int i10, a aVar) {
        this.f7533q = i10;
        this.f7534u = aVar;
    }

    public static b i(R7.a.b bVar) {
        if (bVar instanceof a) {
            return new b((a) bVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final R7.a.b p() {
        a aVar = this.f7534u;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7533q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.q(parcel, 2, this.f7534u, i10, false);
        N7.c.b(parcel, iA);
    }

    private b(a aVar) {
        this.f7533q = 1;
        this.f7534u = aVar;
    }
}
