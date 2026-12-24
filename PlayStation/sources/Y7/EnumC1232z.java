package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1232z implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");

    public static final Parcelable.Creator<EnumC1232z> CREATOR = new Parcelable.Creator() { // from class: Y7.X
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            try {
                return EnumC1232z.b(string);
            } catch (EnumC1232z.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC1232z[i10];
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11309q;

    /* JADX INFO: renamed from: Y7.z$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class a extends Exception {
        public a(String str) {
            super(String.format("Resident key requirement %s not supported", str));
        }
    }

    EnumC1232z(String str) {
        this.f11309q = str;
    }

    public static EnumC1232z b(String str) throws a {
        for (EnumC1232z enumC1232z : values()) {
            if (str.equals(enumC1232z.f11309q)) {
                return enumC1232z;
            }
        }
        throw new a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f11309q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11309q);
    }
}
