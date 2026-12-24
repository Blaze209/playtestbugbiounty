package p236p1;

import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HlsTrackMetadataEntry.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements H.b {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f42261q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f42262u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List<b> f42263v;

    /* JADX INFO: compiled from: HlsTrackMetadataEntry.java */
    class a implements Parcelable.Creator<h> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h(String str, String str2, List<b> list) {
        this.f42261q = str;
        this.f42262u = str2;
        this.f42263v = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return TextUtils.equals(this.f42261q, hVar.f42261q) && TextUtils.equals(this.f42262u, hVar.f42262u) && this.f42263v.equals(hVar.f42263v);
    }

    public int hashCode() {
        String str = this.f42261q;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f42262u;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f42263v.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HlsTrackMetadataEntry");
        if (this.f42261q != null) {
            str = " [" + this.f42261q + ", " + this.f42262u + "]";
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f42261q);
        parcel.writeString(this.f42262u);
        int size = this.f42263v.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeParcelable(this.f42263v.get(i11), 0);
        }
    }

    h(Parcel parcel) {
        this.f42261q = parcel.readString();
        this.f42262u = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((b) parcel.readParcelable(b.class.getClassLoader()));
        }
        this.f42263v = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: compiled from: HlsTrackMetadataEntry.java */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f42264q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final int f42265u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final String f42266v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final String f42267w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final String f42268x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final String f42269y;

        /* JADX INFO: compiled from: HlsTrackMetadataEntry.java */
        class a implements Parcelable.Creator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(int i10, int i11, String str, String str2, String str3, String str4) {
            this.f42264q = i10;
            this.f42265u = i11;
            this.f42266v = str;
            this.f42267w = str2;
            this.f42268x = str3;
            this.f42269y = str4;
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
            b bVar = (b) obj;
            return this.f42264q == bVar.f42264q && this.f42265u == bVar.f42265u && TextUtils.equals(this.f42266v, bVar.f42266v) && TextUtils.equals(this.f42267w, bVar.f42267w) && TextUtils.equals(this.f42268x, bVar.f42268x) && TextUtils.equals(this.f42269y, bVar.f42269y);
        }

        public int hashCode() {
            int i10 = ((this.f42264q * 31) + this.f42265u) * 31;
            String str = this.f42266v;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f42267w;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f42268x;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f42269y;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f42264q);
            parcel.writeInt(this.f42265u);
            parcel.writeString(this.f42266v);
            parcel.writeString(this.f42267w);
            parcel.writeString(this.f42268x);
            parcel.writeString(this.f42269y);
        }

        b(Parcel parcel) {
            this.f42264q = parcel.readInt();
            this.f42265u = parcel.readInt();
            this.f42266v = parcel.readString();
            this.f42267w = parcel.readString();
            this.f42268x = parcel.readString();
            this.f42269y = parcel.readString();
        }
    }
}
