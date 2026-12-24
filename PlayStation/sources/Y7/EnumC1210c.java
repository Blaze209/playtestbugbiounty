package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1210c implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");

    public static final Parcelable.Creator<EnumC1210c> CREATOR = new Parcelable.Creator() { // from class: Y7.f0
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC1210c.b(parcel.readString());
            } catch (EnumC1210c.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC1210c[i10];
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11163q;

    /* JADX INFO: renamed from: Y7.c$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class a extends Exception {
        public a(String str) {
            super(String.format("Attestation conveyance preference %s not supported", str));
        }
    }

    EnumC1210c(String str) {
        this.f11163q = str;
    }

    public static EnumC1210c b(String str) throws a {
        for (EnumC1210c enumC1210c : values()) {
            if (str.equals(enumC1210c.f11163q)) {
                return enumC1210c;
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
        return this.f11163q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11163q);
    }
}
