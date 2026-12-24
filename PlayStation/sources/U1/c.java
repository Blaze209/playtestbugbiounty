package U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: ChapterFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9363u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9364v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9365w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f9366x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f9367y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final i[] f9368z;

    /* JADX INFO: compiled from: ChapterFrame.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(String str, int i10, int i11, long j10, long j11, i[] iVarArr) {
        super("CHAP");
        this.f9363u = str;
        this.f9364v = i10;
        this.f9365w = i11;
        this.f9366x = j10;
        this.f9367y = j11;
        this.f9368z = iVarArr;
    }

    @Override // U1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9364v == cVar.f9364v && this.f9365w == cVar.f9365w && this.f9366x == cVar.f9366x && this.f9367y == cVar.f9367y && S.f(this.f9363u, cVar.f9363u) && Arrays.equals(this.f9368z, cVar.f9368z);
    }

    public int hashCode() {
        int i10 = (((((((527 + this.f9364v) * 31) + this.f9365w) * 31) + ((int) this.f9366x)) * 31) + ((int) this.f9367y)) * 31;
        String str = this.f9363u;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9363u);
        parcel.writeInt(this.f9364v);
        parcel.writeInt(this.f9365w);
        parcel.writeLong(this.f9366x);
        parcel.writeLong(this.f9367y);
        parcel.writeInt(this.f9368z.length);
        for (i iVar : this.f9368z) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    c(Parcel parcel) {
        super("CHAP");
        this.f9363u = (String) S.l(parcel.readString());
        this.f9364v = parcel.readInt();
        this.f9365w = parcel.readInt();
        this.f9366x = parcel.readLong();
        this.f9367y = parcel.readLong();
        int i10 = parcel.readInt();
        this.f9368z = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f9368z[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
