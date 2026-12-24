package W1;

import Z0.H;

/* JADX INFO: compiled from: SpliceCommand.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements H.b {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SCTE-35 splice command: type=" + getClass().getSimpleName();
    }
}
