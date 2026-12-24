package O1;

import java.util.List;

/* JADX INFO: compiled from: MotionPhotoDescription.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f6435b;

    /* JADX INFO: compiled from: MotionPhotoDescription.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f6439d;

        public a(String str, String str2, long j10, long j11) {
            this.f6436a = str;
            this.f6437b = str2;
            this.f6438c = j10;
            this.f6439d = j11;
        }
    }

    public c(long j10, List<a> list) {
        this.f6434a = j10;
        this.f6435b = list;
    }

    public V1.a a(long j10) {
        long j11;
        if (this.f6435b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f6435b.size() - 1; size >= 0; size--) {
            a aVar = this.f6435b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f6436a) | z10;
            if (size == 0) {
                j12 -= aVar.f6439d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f6438c;
            }
            long j17 = j12;
            j12 = j11;
            if (!zEquals || j12 == j17) {
                z10 = zEquals;
            } else {
                j16 = j17 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j17;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new V1.a(j13, j14, this.f6434a, j15, j16);
    }
}
