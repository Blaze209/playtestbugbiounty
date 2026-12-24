package D7;

import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends N7.a {
    public static final Parcelable.Creator<b> CREATOR = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f1617q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final List f1618u;

    b(int i10, List list) {
        this.f1617q = i10;
        this.f1618u = (List) C0860j.l(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f1617q);
        N7.c.w(parcel, 2, this.f1618u, false);
        N7.c.b(parcel, iA);
    }
}
