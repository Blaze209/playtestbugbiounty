package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import java.util.Arrays;
import java.util.List;
import p044c8.Y0;

/* JADX INFO: renamed from: Y7.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1225s extends N7.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final EnumC1228v f11274q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f11275u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f11276v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final p044c8.D f11273w = p044c8.D.t(Y0.f22671a, Y0.f22672b);
    public static final Parcelable.Creator<C1225s> CREATOR = new S();

    public C1225s(String str, byte[] bArr, List<Transport> list) {
        C0860j.l(str);
        try {
            this.f11274q = EnumC1228v.b(str);
            this.f11275u = (byte[]) C0860j.l(bArr);
            this.f11276v = list;
        } catch (EnumC1228v.a e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof C1225s)) {
            return false;
        }
        C1225s c1225s = (C1225s) obj;
        if (!this.f11274q.equals(c1225s.f11274q) || !Arrays.equals(this.f11275u, c1225s.f11275u)) {
            return false;
        }
        List list2 = this.f11276v;
        if (list2 == null && c1225s.f11276v == null) {
            return true;
        }
        return list2 != null && (list = c1225s.f11276v) != null && list2.containsAll(list) && c1225s.f11276v.containsAll(this.f11276v);
    }

    public int hashCode() {
        return C0858h.c(this.f11274q, Integer.valueOf(Arrays.hashCode(this.f11275u)), this.f11276v);
    }

    public byte[] i() {
        return this.f11275u;
    }

    public List<Transport> p() {
        return this.f11276v;
    }

    public String r() {
        return this.f11274q.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, r(), false);
        N7.c.f(parcel, 3, i(), false);
        N7.c.w(parcel, 4, p(), false);
        N7.c.b(parcel, iA);
    }
}
