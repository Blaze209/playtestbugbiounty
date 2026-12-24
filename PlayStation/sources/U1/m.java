package U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: PrivFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f9397v;

    /* JADX INFO: compiled from: PrivFrame.java */
    class a implements Parcelable.Creator<m> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f9396u = str;
        this.f9397v = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return S.f(this.f9396u, mVar.f9396u) && Arrays.equals(this.f9397v, mVar.f9397v);
    }

    public int hashCode() {
        String str = this.f9396u;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f9397v);
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": owner=" + this.f9396u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9396u);
        parcel.writeByteArray(this.f9397v);
    }

    m(Parcel parcel) {
        super("PRIV");
        this.f9396u = (String) S.l(parcel.readString());
        this.f9397v = (byte[]) S.l(parcel.createByteArray());
    }
}
