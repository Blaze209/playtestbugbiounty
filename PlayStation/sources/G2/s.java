package G2;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: WorkInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f2961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.b f2963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<String> f2964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.work.b f2965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2967g;

    /* JADX INFO: compiled from: WorkInfo.java */
    public enum a {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean d() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public s(UUID uuid, a aVar, androidx.work.b bVar, List<String> list, androidx.work.b bVar2, int i10, int i11) {
        this.f2961a = uuid;
        this.f2962b = aVar;
        this.f2963c = bVar;
        this.f2964d = new HashSet(list);
        this.f2965e = bVar2;
        this.f2966f = i10;
        this.f2967g = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f2966f == sVar.f2966f && this.f2967g == sVar.f2967g && this.f2961a.equals(sVar.f2961a) && this.f2962b == sVar.f2962b && this.f2963c.equals(sVar.f2963c) && this.f2964d.equals(sVar.f2964d)) {
            return this.f2965e.equals(sVar.f2965e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((this.f2961a.hashCode() * 31) + this.f2962b.hashCode()) * 31) + this.f2963c.hashCode()) * 31) + this.f2964d.hashCode()) * 31) + this.f2965e.hashCode()) * 31) + this.f2966f) * 31) + this.f2967g;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f2961a + "', mState=" + this.f2962b + ", mOutputData=" + this.f2963c + ", mTags=" + this.f2964d + ", mProgress=" + this.f2965e + '}';
    }
}
