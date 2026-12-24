package R7;

import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends N7.a {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f7835q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HashMap f7836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f7837v;

    h(int i10, ArrayList arrayList, String str) {
        this.f7835q = i10;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) arrayList.get(i11);
            String str2 = fVar.f7830u;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) C0860j.l(fVar.f7831v)).size();
            for (int i12 = 0; i12 < size2; i12++) {
                g gVar = (g) fVar.f7831v.get(i12);
                map2.put(gVar.f7833u, gVar.f7834v);
            }
            map.put(str2, map2);
        }
        this.f7836u = map;
        this.f7837v = (String) C0860j.l(str);
        r();
    }

    public final String i() {
        return this.f7837v;
    }

    public final Map p(String str) {
        return (Map) this.f7836u.get(str);
    }

    public final void r() {
        Iterator it = this.f7836u.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f7836u.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((a.C0109a) map.get((String) it2.next())).D(this);
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (String str : this.f7836u.keySet()) {
            sb2.append(str);
            sb2.append(":\n");
            Map map = (Map) this.f7836u.get(str);
            for (String str2 : map.keySet()) {
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(map.get(str2));
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f7835q);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f7836u.keySet()) {
            arrayList.add(new f(str, (Map) this.f7836u.get(str)));
        }
        N7.c.w(parcel, 2, arrayList, false);
        N7.c.s(parcel, 3, this.f7837v, false);
        N7.c.b(parcel, iA);
    }
}
