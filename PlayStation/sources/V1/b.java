package V1;

import S8.j;
import T8.AbstractC1085p;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: SlowMotionData.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements H.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<C0138b> f9677q;

    /* JADX INFO: compiled from: SlowMotionData.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C0138b.class.getClassLoader());
            return new b(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: renamed from: V1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SlowMotionData.java */
    public static final class C0138b implements Parcelable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f9679q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final long f9680u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f9681v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final Comparator<C0138b> f9678w = new Comparator() { // from class: V1.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.C0138b.b((b.C0138b) obj, (b.C0138b) obj2);
            }
        };
        public static final Parcelable.Creator<C0138b> CREATOR = new a();

        /* JADX INFO: renamed from: V1.b$b$a */
        /* JADX INFO: compiled from: SlowMotionData.java */
        class a implements Parcelable.Creator<C0138b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0138b createFromParcel(Parcel parcel) {
                return new C0138b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0138b[] newArray(int i10) {
                return new C0138b[i10];
            }
        }

        public C0138b(long j10, long j11, int i10) {
            C1774a.a(j10 < j11);
            this.f9679q = j10;
            this.f9680u = j11;
            this.f9681v = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int b(C0138b c0138b, C0138b c0138b2) {
            return AbstractC1085p.j().e(c0138b.f9679q, c0138b2.f9679q).e(c0138b.f9680u, c0138b2.f9680u).d(c0138b.f9681v, c0138b2.f9681v).i();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0138b.class != obj.getClass()) {
                return false;
            }
            C0138b c0138b = (C0138b) obj;
            return this.f9679q == c0138b.f9679q && this.f9680u == c0138b.f9680u && this.f9681v == c0138b.f9681v;
        }

        public int hashCode() {
            return j.b(Long.valueOf(this.f9679q), Long.valueOf(this.f9680u), Integer.valueOf(this.f9681v));
        }

        public String toString() {
            return S.K("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f9679q), Long.valueOf(this.f9680u), Integer.valueOf(this.f9681v));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f9679q);
            parcel.writeLong(this.f9680u);
            parcel.writeInt(this.f9681v);
        }
    }

    public b(List<C0138b> list) {
        this.f9677q = list;
        C1774a.a(!a(list));
    }

    private static boolean a(List<C0138b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = list.get(0).f9680u;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (list.get(i10).f9679q < j10) {
                return true;
            }
            j10 = list.get(i10).f9680u;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f9677q.equals(((b) obj).f9677q);
    }

    public int hashCode() {
        return this.f9677q.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f9677q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f9677q);
    }
}
