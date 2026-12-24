package W1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037c1.C;
import p037c1.I;

/* JADX INFO: compiled from: SpliceInsertCommand.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends W1.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final List<b> f10235A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f10236B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final long f10237C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f10238D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f10239E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f10240F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f10241q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f10242u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f10243v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f10244w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f10245x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f10246y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f10247z;

    /* JADX INFO: compiled from: SpliceInsertCommand.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    /* JADX INFO: compiled from: SpliceInsertCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10250c;

        /* synthetic */ b(int i10, long j10, long j11, a aVar) {
            this(i10, j10, j11);
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f10248a);
            parcel.writeLong(this.f10249b);
            parcel.writeLong(this.f10250c);
        }

        private b(int i10, long j10, long j11) {
            this.f10248a = i10;
            this.f10249b = j10;
            this.f10250c = j11;
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    static d a(C c10, long j10, I i10) {
        List list;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        long j12;
        int iN;
        int iH;
        int iH2;
        boolean z13;
        boolean z14;
        long J10;
        long J11 = c10.J();
        boolean z15 = (c10.H() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z15) {
            list = listEmptyList;
            z10 = false;
            z11 = false;
            j11 = -9223372036854775807L;
            z12 = false;
            j12 = -9223372036854775807L;
            iN = 0;
            iH = 0;
            iH2 = 0;
            z13 = false;
        } else {
            int iH3 = c10.H();
            boolean z16 = (iH3 & 128) != 0;
            boolean z17 = (iH3 & 64) != 0;
            boolean z18 = (iH3 & 32) != 0;
            boolean z19 = (iH3 & 16) != 0;
            long jB = (!z17 || z19) ? -9223372036854775807L : g.b(c10, j10);
            if (!z17) {
                int iH4 = c10.H();
                ArrayList arrayList = new ArrayList(iH4);
                for (int i11 = 0; i11 < iH4; i11++) {
                    int iH5 = c10.H();
                    long jB2 = !z19 ? g.b(c10, j10) : -9223372036854775807L;
                    arrayList.add(new b(iH5, jB2, i10.b(jB2), null));
                }
                listEmptyList = arrayList;
            }
            if (z18) {
                long jH = c10.H();
                boolean z20 = (128 & jH) != 0;
                J10 = ((((jH & 1) << 32) | c10.J()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
                J10 = -9223372036854775807L;
            }
            iN = c10.N();
            z13 = z17;
            iH = c10.H();
            iH2 = c10.H();
            list = listEmptyList;
            long j13 = jB;
            z12 = z14;
            j12 = J10;
            z11 = z19;
            z10 = z16;
            j11 = j13;
        }
        return new d(J11, z15, z10, z13, z11, j11, i10.b(j11), list, z12, j12, iN, iH, iH2);
    }

    @Override // W1.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f10246y + ", programSplicePlaybackPositionUs= " + this.f10247z + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f10241q);
        parcel.writeByte(this.f10242u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10243v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10244w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10245x ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f10246y);
        parcel.writeLong(this.f10247z);
        int size = this.f10235A.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f10235A.get(i11).b(parcel);
        }
        parcel.writeByte(this.f10236B ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f10237C);
        parcel.writeInt(this.f10238D);
        parcel.writeInt(this.f10239E);
        parcel.writeInt(this.f10240F);
    }

    private d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f10241q = j10;
        this.f10242u = z10;
        this.f10243v = z11;
        this.f10244w = z12;
        this.f10245x = z13;
        this.f10246y = j11;
        this.f10247z = j12;
        this.f10235A = Collections.unmodifiableList(list);
        this.f10236B = z14;
        this.f10237C = j13;
        this.f10238D = i10;
        this.f10239E = i11;
        this.f10240F = i12;
    }

    private d(Parcel parcel) {
        this.f10241q = parcel.readLong();
        this.f10242u = parcel.readByte() == 1;
        this.f10243v = parcel.readByte() == 1;
        this.f10244w = parcel.readByte() == 1;
        this.f10245x = parcel.readByte() == 1;
        this.f10246y = parcel.readLong();
        this.f10247z = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(b.a(parcel));
        }
        this.f10235A = Collections.unmodifiableList(arrayList);
        this.f10236B = parcel.readByte() == 1;
        this.f10237C = parcel.readLong();
        this.f10238D = parcel.readInt();
        this.f10239E = parcel.readInt();
        this.f10240F = parcel.readInt();
    }
}
