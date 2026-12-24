package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: Y7.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1229w extends N7.a {
    public static final Parcelable.Creator<C1229w> CREATOR = new W();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f11290q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f11291u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f11292v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f11293w;

    public C1229w(byte[] bArr, String str, String str2, String str3) {
        this.f11290q = (byte[]) C0860j.l(bArr);
        this.f11291u = (String) C0860j.l(str);
        this.f11292v = str2;
        this.f11293w = (String) C0860j.l(str3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1229w)) {
            return false;
        }
        C1229w c1229w = (C1229w) obj;
        return Arrays.equals(this.f11290q, c1229w.f11290q) && C0858h.b(this.f11291u, c1229w.f11291u) && C0858h.b(this.f11292v, c1229w.f11292v) && C0858h.b(this.f11293w, c1229w.f11293w);
    }

    public int hashCode() {
        return C0858h.c(this.f11290q, this.f11291u, this.f11292v, this.f11293w);
    }

    public String i() {
        return this.f11293w;
    }

    public String p() {
        return this.f11292v;
    }

    public byte[] r() {
        return this.f11290q;
    }

    public String s() {
        return this.f11291u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.f(parcel, 2, r(), false);
        N7.c.s(parcel, 3, s(), false);
        N7.c.s(parcel, 4, p(), false);
        N7.c.s(parcel, 5, i(), false);
        N7.c.b(parcel, iA);
    }
}
