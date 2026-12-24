package Y7;

import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p044c8.C1824p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class A extends N7.a {
    public static final Parcelable.Creator<A> CREATOR = new Z();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final A f11136v = new A(a.SUPPORTED.toString(), null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final A f11137w = new A(a.NOT_SUPPORTED.toString(), null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f11138q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f11139u;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public enum a implements Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");

        public static final Parcelable.Creator<a> CREATOR = new Y();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f11144q;

        a(String str) {
            this.f11144q = str;
        }

        public static a b(String str) throws b {
            for (a aVar : values()) {
                if (str.equals(aVar.f11144q)) {
                    return aVar;
                }
            }
            throw new b(str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f11144q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f11144q);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class b extends Exception {
        public b(String str) {
            super(String.format("TokenBindingStatus %s not supported", str));
        }
    }

    A(String str, String str2) {
        C0860j.l(str);
        try {
            this.f11138q = a.b(str);
            this.f11139u = str2;
        } catch (b e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return C1824p.a(this.f11138q, a10.f11138q) && C1824p.a(this.f11139u, a10.f11139u);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11138q, this.f11139u});
    }

    public String i() {
        return this.f11139u;
    }

    public String p() {
        return this.f11138q.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, p(), false);
        N7.c.s(parcel, 3, i(), false);
        N7.c.b(parcel, iA);
    }
}
