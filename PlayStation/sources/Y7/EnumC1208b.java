package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1208b implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator<EnumC1208b> CREATOR = new Parcelable.Creator() { // from class: Y7.E
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC1208b.b(parcel.readString());
            } catch (EnumC1208b.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC1208b[i10];
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11158q;

    /* JADX INFO: renamed from: Y7.b$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class a extends Exception {
        public a(String str) {
            super(String.format("Attachment %s not supported", str));
        }
    }

    EnumC1208b(String str) {
        this.f11158q = str;
    }

    public static EnumC1208b b(String str) throws a {
        for (EnumC1208b enumC1208b : values()) {
            if (str.equals(enumC1208b.f11158q)) {
                return enumC1208b;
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
        return this.f11158q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11158q);
    }
}
