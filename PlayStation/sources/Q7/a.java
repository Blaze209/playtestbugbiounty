package Q7;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends N7.a implements R7.a.b<String, Integer> {
    public static final Parcelable.Creator<a> CREATOR = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f7530q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HashMap f7531u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SparseArray f7532v;

    public a() {
        this.f7530q = 1;
        this.f7531u = new HashMap();
        this.f7532v = new SparseArray();
    }

    @Override // R7.a.b
    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        String str = (String) this.f7532v.get(((Integer) obj).intValue());
        return (str == null && this.f7531u.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public a i(String str, int i10) {
        this.f7531u.put(str, Integer.valueOf(i10));
        this.f7532v.put(i10, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7530q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f7531u.keySet()) {
            arrayList.add(new d(str, ((Integer) this.f7531u.get(str)).intValue()));
        }
        N7.c.w(parcel, 2, arrayList, false);
        N7.c.b(parcel, iA);
    }

    a(int i10, ArrayList arrayList) {
        this.f7530q = i10;
        this.f7531u = new HashMap();
        this.f7532v = new SparseArray();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = (d) arrayList.get(i11);
            i(dVar.f7536u, dVar.f7537v);
        }
    }
}
