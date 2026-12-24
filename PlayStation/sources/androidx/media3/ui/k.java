package androidx.media3.ui;

/* JADX INFO: compiled from: TimeBar.java */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: TimeBar.java */
    public interface a {
        void I(k kVar, long j10);

        void Q(k kVar, long j10, boolean z10);

        void s(k kVar, long j10);
    }

    void a(a aVar);

    void b(long[] jArr, boolean[] zArr, int i10);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j10);

    void setDuration(long j10);

    void setEnabled(boolean z10);

    void setPosition(long j10);
}
