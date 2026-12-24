package W1;

import android.os.Parcel;
import android.os.Parcelable;
import p037c1.C;
import p037c1.S;

/* JADX INFO: compiled from: PrivateCommand.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0149a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f10229q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f10230u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f10231v;

    /* JADX INFO: renamed from: W1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrivateCommand.java */
    class C0149a implements Parcelable.Creator<a> {
        C0149a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(Parcel parcel, C0149a c0149a) {
        this(parcel);
    }

    static a a(C c10, int i10, long j10) {
        long J10 = c10.J();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        c10.l(bArr, 0, i11);
        return new a(J10, bArr, j10);
    }

    @Override // W1.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f10229q + ", identifier= " + this.f10230u + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f10229q);
        parcel.writeLong(this.f10230u);
        parcel.writeByteArray(this.f10231v);
    }

    private a(long j10, byte[] bArr, long j11) {
        this.f10229q = j11;
        this.f10230u = j10;
        this.f10231v = bArr;
    }

    private a(Parcel parcel) {
        this.f10229q = parcel.readLong();
        this.f10230u = parcel.readLong();
        this.f10231v = (byte[]) S.l(parcel.createByteArray());
    }
}
