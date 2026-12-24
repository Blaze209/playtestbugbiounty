package P7;

import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class h extends N7.a {
    public static final Parcelable.Creator<h> CREATOR = new m();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f7147q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f7148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Long f7149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Long f7150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f7151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a f7152y;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f7153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f7154b;

        a(long j10, long j11) {
            C0860j.n(j11);
            this.f7153a = j10;
            this.f7154b = j11;
        }
    }

    public h(int i10, int i11, Long l10, Long l11, int i12) {
        this.f7147q = i10;
        this.f7148u = i11;
        this.f7149v = l10;
        this.f7150w = l11;
        this.f7151x = i12;
        this.f7152y = (l10 == null || l11 == null || l11.longValue() == 0) ? null : new a(l10.longValue(), l11.longValue());
    }

    public int i() {
        return this.f7151x;
    }

    public int p() {
        return this.f7148u;
    }

    public int r() {
        return this.f7147q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, r());
        N7.c.k(parcel, 2, p());
        N7.c.o(parcel, 3, this.f7149v, false);
        N7.c.o(parcel, 4, this.f7150w, false);
        N7.c.k(parcel, 5, i());
        N7.c.b(parcel, iA);
    }
}
