package U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: BinaryFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final byte[] f9362u;

    /* JADX INFO: compiled from: BinaryFrame.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(String str, byte[] bArr) {
        super(str);
        this.f9362u = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9386q.equals(bVar.f9386q) && Arrays.equals(this.f9362u, bVar.f9362u);
    }

    public int hashCode() {
        return ((527 + this.f9386q.hashCode()) * 31) + Arrays.hashCode(this.f9362u);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9386q);
        parcel.writeByteArray(this.f9362u);
    }

    b(Parcel parcel) {
        super((String) S.l(parcel.readString()));
        this.f9362u = (byte[]) S.l(parcel.createByteArray());
    }
}
