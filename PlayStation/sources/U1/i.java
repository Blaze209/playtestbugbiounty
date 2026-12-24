package U1;

import Z0.H;

/* JADX INFO: compiled from: Id3Frame.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements H.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f9386q;

    public i(String str) {
        this.f9386q = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f9386q;
    }
}
