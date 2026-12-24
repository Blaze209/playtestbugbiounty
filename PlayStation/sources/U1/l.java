package U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: MlltFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends i {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f9391u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9392v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9393w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f9394x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f9395y;

    /* JADX INFO: compiled from: MlltFrame.java */
    class a implements Parcelable.Creator<l> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    public l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f9391u = i10;
        this.f9392v = i11;
        this.f9393w = i12;
        this.f9394x = iArr;
        this.f9395y = iArr2;
    }

    @Override // U1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f9391u == lVar.f9391u && this.f9392v == lVar.f9392v && this.f9393w == lVar.f9393w && Arrays.equals(this.f9394x, lVar.f9394x) && Arrays.equals(this.f9395y, lVar.f9395y);
    }

    public int hashCode() {
        return ((((((((527 + this.f9391u) * 31) + this.f9392v) * 31) + this.f9393w) * 31) + Arrays.hashCode(this.f9394x)) * 31) + Arrays.hashCode(this.f9395y);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f9391u);
        parcel.writeInt(this.f9392v);
        parcel.writeInt(this.f9393w);
        parcel.writeIntArray(this.f9394x);
        parcel.writeIntArray(this.f9395y);
    }

    l(Parcel parcel) {
        super("MLLT");
        this.f9391u = parcel.readInt();
        this.f9392v = parcel.readInt();
        this.f9393w = parcel.readInt();
        this.f9394x = (int[]) S.l(parcel.createIntArray());
        this.f9395y = (int[]) S.l(parcel.createIntArray());
    }
}
