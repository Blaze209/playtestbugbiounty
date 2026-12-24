package U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: ChapterTocFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9369u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f9370v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f9371w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String[] f9372x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final i[] f9373y;

    /* JADX INFO: compiled from: ChapterTocFrame.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f9369u = str;
        this.f9370v = z10;
        this.f9371w = z11;
        this.f9372x = strArr;
        this.f9373y = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9370v == dVar.f9370v && this.f9371w == dVar.f9371w && S.f(this.f9369u, dVar.f9369u) && Arrays.equals(this.f9372x, dVar.f9372x) && Arrays.equals(this.f9373y, dVar.f9373y);
    }

    public int hashCode() {
        int i10 = (((527 + (this.f9370v ? 1 : 0)) * 31) + (this.f9371w ? 1 : 0)) * 31;
        String str = this.f9369u;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9369u);
        parcel.writeByte(this.f9370v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9371w ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f9372x);
        parcel.writeInt(this.f9373y.length);
        for (i iVar : this.f9373y) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    d(Parcel parcel) {
        super("CTOC");
        this.f9369u = (String) S.l(parcel.readString());
        this.f9370v = parcel.readByte() != 0;
        this.f9371w = parcel.readByte() != 0;
        this.f9372x = (String[]) S.l(parcel.createStringArray());
        int i10 = parcel.readInt();
        this.f9373y = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f9373y[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
