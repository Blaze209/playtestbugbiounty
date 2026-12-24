package R7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends N7.a {
    public static final Parcelable.Creator<f> CREATOR = new j();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f7829q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final String f7830u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final ArrayList f7831v;

    f(int i10, String str, ArrayList arrayList) {
        this.f7829q = i10;
        this.f7830u = str;
        this.f7831v = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7829q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.s(parcel, 2, this.f7830u, false);
        N7.c.w(parcel, 3, this.f7831v, false);
        N7.c.b(parcel, iA);
    }

    f(String str, Map map) {
        ArrayList arrayList;
        this.f7829q = 1;
        this.f7830u = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new g(str2, (a.C0109a) map.get(str2)));
            }
        }
        this.f7831v = arrayList;
    }
}
