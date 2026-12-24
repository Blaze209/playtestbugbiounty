package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum d0 implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator<d0> CREATOR = new Parcelable.Creator() { // from class: Y7.b0
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return d0.b(parcel.readString());
            } catch (c0 e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new d0[i10];
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11188q;

    d0(String str) {
        this.f11188q = str;
    }

    public static d0 b(String str) throws c0 {
        for (d0 d0Var : values()) {
            if (str.equals(d0Var.f11188q)) {
                return d0Var;
            }
        }
        throw new c0(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f11188q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11188q);
    }
}
