package W1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037c1.C;

/* JADX INFO: compiled from: SpliceScheduleCommand.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends W1.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<c> f10251q;

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10253b;

        /* synthetic */ b(int i10, long j10, a aVar) {
            this(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f10252a);
            parcel.writeLong(this.f10253b);
        }

        private b(int i10, long j10) {
            this.f10252a = i10;
            this.f10253b = j10;
        }
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    static f a(C c10) {
        int iH = c10.H();
        ArrayList arrayList = new ArrayList(iH);
        for (int i10 = 0; i10 < iH; i10++) {
            arrayList.add(c.e(c10));
        }
        return new f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f10251q.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f10251q.get(i11).f(parcel);
        }
    }

    private f(List<c> list) {
        this.f10251q = Collections.unmodifiableList(list);
    }

    private f(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(c.d(parcel));
        }
        this.f10251q = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10257d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f10258e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f10259f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f10260g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f10261h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f10262i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f10263j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f10264k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List<b> list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f10254a = j10;
            this.f10255b = z10;
            this.f10256c = z11;
            this.f10257d = z12;
            this.f10259f = Collections.unmodifiableList(list);
            this.f10258e = j11;
            this.f10260g = z13;
            this.f10261h = j12;
            this.f10262i = i10;
            this.f10263j = i11;
            this.f10264k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(C c10) {
            ArrayList arrayList;
            boolean z10;
            long j10;
            boolean z11;
            long j11;
            int i10;
            int i11;
            int iH;
            boolean z12;
            boolean z13;
            long J10;
            long J11 = c10.J();
            boolean z14 = (c10.H() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                j10 = -9223372036854775807L;
                z11 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iH = 0;
                z12 = false;
            } else {
                int iH2 = c10.H();
                boolean z15 = (iH2 & 128) != 0;
                boolean z16 = (iH2 & 64) != 0;
                boolean z17 = (iH2 & 32) != 0;
                long J12 = z16 ? c10.J() : -9223372036854775807L;
                if (!z16) {
                    int iH3 = c10.H();
                    ArrayList arrayList3 = new ArrayList(iH3);
                    for (int i12 = 0; i12 < iH3; i12++) {
                        arrayList3.add(new b(c10.H(), c10.J(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jH = c10.H();
                    boolean z18 = (128 & jH) != 0;
                    J10 = ((((jH & 1) << 32) | c10.J()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    J10 = -9223372036854775807L;
                }
                int iN = c10.N();
                int iH4 = c10.H();
                z12 = z16;
                iH = c10.H();
                j11 = J10;
                arrayList = arrayList2;
                long j12 = J12;
                i10 = iN;
                i11 = iH4;
                j10 = j12;
                boolean z19 = z15;
                z11 = z13;
                z10 = z19;
            }
            return new c(J11, z14, z10, z12, arrayList, j10, z11, j11, i10, i11, iH);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f10254a);
            parcel.writeByte(this.f10255b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f10256c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f10257d ? (byte) 1 : (byte) 0);
            int size = this.f10259f.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                this.f10259f.get(i10).d(parcel);
            }
            parcel.writeLong(this.f10258e);
            parcel.writeByte(this.f10260g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f10261h);
            parcel.writeInt(this.f10262i);
            parcel.writeInt(this.f10263j);
            parcel.writeInt(this.f10264k);
        }

        private c(Parcel parcel) {
            this.f10254a = parcel.readLong();
            this.f10255b = parcel.readByte() == 1;
            this.f10256c = parcel.readByte() == 1;
            this.f10257d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(b.c(parcel));
            }
            this.f10259f = Collections.unmodifiableList(arrayList);
            this.f10258e = parcel.readLong();
            this.f10260g = parcel.readByte() == 1;
            this.f10261h = parcel.readLong();
            this.f10262i = parcel.readInt();
            this.f10263j = parcel.readInt();
            this.f10264k = parcel.readInt();
        }
    }
}
