package M7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: M7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0864n extends N7.a {
    public static final Parcelable.Creator<C0864n> CREATOR = new r();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5972q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f5973u;

    public C0864n(int i10, List list) {
        this.f5972q = i10;
        this.f5973u = list;
    }

    public final int i() {
        return this.f5972q;
    }

    public final List p() {
        return this.f5973u;
    }

    public final void r(C0857g c0857g) {
        if (this.f5973u == null) {
            this.f5973u = new ArrayList();
        }
        this.f5973u.add(c0857g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f5972q);
        N7.c.w(parcel, 2, this.f5973u, false);
        N7.c.b(parcel, iA);
    }
}
