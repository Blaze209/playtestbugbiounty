package R1;

import Z0.C1276u;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: EventMessage.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f7654q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f7655u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f7656v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f7657w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final byte[] f7658x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f7659y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final C1276u f7653z = new C1276u.b().o0("application/id3").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final C1276u f7652A = new C1276u.b().o0("application/x-scte35").K();
    public static final Parcelable.Creator<a> CREATOR = new C0107a();

    /* JADX INFO: renamed from: R1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventMessage.java */
    class C0107a implements Parcelable.Creator<a> {
        C0107a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f7654q = str;
        this.f7655u = str2;
        this.f7656v = j10;
        this.f7657w = j11;
        this.f7658x = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7656v == aVar.f7656v && this.f7657w == aVar.f7657w && S.f(this.f7654q, aVar.f7654q) && S.f(this.f7655u, aVar.f7655u) && Arrays.equals(this.f7658x, aVar.f7658x);
    }

    @Override // Z0.H.b
    public C1276u h() {
        String str = this.f7654q;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f7652A;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f7653z;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f7659y == 0) {
            String str = this.f7654q;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f7655u;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f7656v;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f7657w;
            this.f7659y = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f7658x);
        }
        return this.f7659y;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f7654q + ", id=" + this.f7657w + ", durationMs=" + this.f7656v + ", value=" + this.f7655u;
    }

    @Override // Z0.H.b
    public byte[] u() {
        if (h() != null) {
            return this.f7658x;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f7654q);
        parcel.writeString(this.f7655u);
        parcel.writeLong(this.f7656v);
        parcel.writeLong(this.f7657w);
        parcel.writeByteArray(this.f7658x);
    }

    a(Parcel parcel) {
        this.f7654q = (String) S.l(parcel.readString());
        this.f7655u = (String) S.l(parcel.readString());
        this.f7656v = parcel.readLong();
        this.f7657w = parcel.readLong();
        this.f7658x = (byte[]) S.l(parcel.createByteArray());
    }
}
