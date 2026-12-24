package p236p1;

import android.util.SparseArray;
import p037c1.I;

/* JADX INFO: compiled from: TimestampAdjusterProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<I> f42270a = new SparseArray<>();

    public I a(int i10) {
        I i11 = this.f42270a.get(i10);
        if (i11 != null) {
            return i11;
        }
        I i12 = new I(9223372036854775806L);
        this.f42270a.put(i10, i12);
        return i12;
    }

    public void b() {
        this.f42270a.clear();
    }
}
