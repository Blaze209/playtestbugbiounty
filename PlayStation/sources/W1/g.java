package W1;

import android.os.Parcel;
import android.os.Parcelable;
import p037c1.C;
import p037c1.I;

/* JADX INFO: compiled from: TimeSignalCommand.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f10265q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f10266u;

    /* JADX INFO: compiled from: TimeSignalCommand.java */
    class a implements Parcelable.Creator<g> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    /* synthetic */ g(long j10, long j11, a aVar) {
        this(j10, j11);
    }

    static g a(C c10, long j10, I i10) {
        long jB = b(c10, j10);
        return new g(jB, i10.b(jB));
    }

    static long b(C c10, long j10) {
        long jH = c10.H();
        if ((128 & jH) != 0) {
            return 8589934591L & ((((jH & 1) << 32) | c10.J()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // W1.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f10265q + ", playbackPositionUs= " + this.f10266u + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f10265q);
        parcel.writeLong(this.f10266u);
    }

    private g(long j10, long j11) {
        this.f10265q = j10;
        this.f10266u = j11;
    }
}
