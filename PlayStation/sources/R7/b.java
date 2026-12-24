package R7;

import M7.C0858h;
import M7.C0860j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends a implements N7.d {
    @Override // R7.a
    public Object c(String str) {
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        a aVar = (a) obj;
        for (a.C0109a<?, ?> c0109a : a().values()) {
            if (g(c0109a)) {
                if (!aVar.g(c0109a) || !C0858h.b(b(c0109a), aVar.b(c0109a))) {
                    return false;
                }
            } else if (aVar.g(c0109a)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (a.C0109a<?, ?> c0109a : a().values()) {
            if (g(c0109a)) {
                iHashCode = (iHashCode * 31) + C0860j.l(b(c0109a)).hashCode();
            }
        }
        return iHashCode;
    }

    @Override // R7.a
    public boolean i(String str) {
        return false;
    }
}
