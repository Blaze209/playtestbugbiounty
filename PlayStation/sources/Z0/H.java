package Z0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable {
    public static final Parcelable.Creator<H> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b[] f11918q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f11919u;

    /* JADX INFO: compiled from: Metadata.java */
    class a implements Parcelable.Creator<H> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public H createFromParcel(Parcel parcel) {
            return new H(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public H[] newArray(int i10) {
            return new H[i10];
        }
    }

    public H(b... bVarArr) {
        this(-9223372036854775807L, bVarArr);
    }

    public H a(b... bVarArr) {
        return bVarArr.length == 0 ? this : new H(this.f11919u, (b[]) p037c1.S.g1(this.f11918q, bVarArr));
    }

    public H b(H h10) {
        return h10 == null ? this : a(h10.f11918q);
    }

    public H c(long j10) {
        return this.f11919u == j10 ? this : new H(j10, this.f11918q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || H.class != obj.getClass()) {
            return false;
        }
        H h10 = (H) obj;
        return Arrays.equals(this.f11918q, h10.f11918q) && this.f11919u == h10.f11919u;
    }

    public b g(int i10) {
        return this.f11918q[i10];
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f11918q) * 31) + W8.h.a(this.f11919u);
    }

    public int i() {
        return this.f11918q.length;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("entries=");
        sb2.append(Arrays.toString(this.f11918q));
        if (this.f11919u == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f11919u;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f11918q.length);
        for (b bVar : this.f11918q) {
            parcel.writeParcelable(bVar, 0);
        }
        parcel.writeLong(this.f11919u);
    }

    public H(long j10, b... bVarArr) {
        this.f11919u = j10;
        this.f11918q = bVarArr;
    }

    public H(List<? extends b> list) {
        this((b[]) list.toArray(new b[0]));
    }

    public H(long j10, List<? extends b> list) {
        this(j10, (b[]) list.toArray(new b[0]));
    }

    H(Parcel parcel) {
        this.f11918q = new b[parcel.readInt()];
        int i10 = 0;
        while (true) {
            b[] bVarArr = this.f11918q;
            if (i10 < bVarArr.length) {
                bVarArr[i10] = (b) parcel.readParcelable(b.class.getClassLoader());
                i10++;
            } else {
                this.f11919u = parcel.readLong();
                return;
            }
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    public interface b extends Parcelable {
        default C1276u h() {
            return null;
        }

        default byte[] u() {
            return null;
        }

        default void d(G.b bVar) {
        }
    }
}
