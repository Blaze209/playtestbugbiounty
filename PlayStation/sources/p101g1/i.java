package p101g1;

import java.io.File;

/* JADX INFO: compiled from: CacheSpan.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f33732q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f33733u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f33734v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f33735w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final File f33736x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f33737y;

    public i(String str, long j10, long j11, long j12, File file) {
        this.f33732q = str;
        this.f33733u = j10;
        this.f33734v = j11;
        this.f33735w = file != null;
        this.f33736x = file;
        this.f33737y = j12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        if (!this.f33732q.equals(iVar.f33732q)) {
            return this.f33732q.compareTo(iVar.f33732q);
        }
        long j10 = this.f33733u - iVar.f33733u;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }

    public boolean d() {
        return !this.f33735w;
    }

    public boolean e() {
        return this.f33734v == -1;
    }

    public String toString() {
        return "[" + this.f33733u + ", " + this.f33734v + "]";
    }
}
