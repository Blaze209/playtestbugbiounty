package B1;

import java.util.Arrays;

/* JADX INFO: compiled from: TrackSelectionArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C[] f726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f727c;

    public D(C... cArr) {
        this.f726b = cArr;
        this.f725a = cArr.length;
    }

    public C a(int i10) {
        return this.f726b[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f726b, ((D) obj).f726b);
    }

    public int hashCode() {
        if (this.f727c == 0) {
            this.f727c = 527 + Arrays.hashCode(this.f726b);
        }
        return this.f727c;
    }
}
