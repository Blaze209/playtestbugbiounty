package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1228v implements Parcelable {
    PUBLIC_KEY("public-key");

    public static final Parcelable.Creator<EnumC1228v> CREATOR = new Parcelable.Creator() { // from class: Y7.V
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC1228v.b(parcel.readString());
            } catch (EnumC1228v.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC1228v[i10];
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11288q = "public-key";

    /* JADX INFO: renamed from: Y7.v$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    EnumC1228v(String str) {
    }

    public static EnumC1228v b(String str) throws a {
        for (EnumC1228v enumC1228v : values()) {
            if (str.equals(enumC1228v.f11288q)) {
                return enumC1228v;
            }
        }
        throw new a(String.format("PublicKeyCredentialType %s not supported", str));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f11288q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11288q);
    }
}
