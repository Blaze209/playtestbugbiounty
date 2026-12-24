package S1;

import Z0.G;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import p037c1.S;

/* JADX INFO: compiled from: VorbisComment.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class b implements H.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f7878q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f7879u;

    /* JADX INFO: compiled from: VorbisComment.java */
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

    public b(String str, String str2) {
        this.f7878q = S8.b.f(str);
        this.f7879u = str2;
    }

    @Override // Z0.H.b
    public void d(G.b bVar) {
        String str = this.f7878q;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                bVar.O(this.f7879u);
                break;
            case "TITLE":
                bVar.o0(this.f7879u);
                break;
            case "DESCRIPTION":
                bVar.V(this.f7879u);
                break;
            case "ALBUMARTIST":
                bVar.N(this.f7879u);
                break;
            case "ARTIST":
                bVar.P(this.f7879u);
                break;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f7878q.equals(bVar.f7878q) && this.f7879u.equals(bVar.f7879u);
    }

    public int hashCode() {
        return ((527 + this.f7878q.hashCode()) * 31) + this.f7879u.hashCode();
    }

    public String toString() {
        return "VC: " + this.f7878q + "=" + this.f7879u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f7878q);
        parcel.writeString(this.f7879u);
    }

    protected b(Parcel parcel) {
        this.f7878q = (String) S.l(parcel.readString());
        this.f7879u = (String) S.l(parcel.readString());
    }
}
