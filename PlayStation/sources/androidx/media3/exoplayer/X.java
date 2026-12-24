package androidx.media3.exoplayer;

import p037c1.C1774a;

/* JADX INFO: compiled from: LoadingInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17520c;

    /* JADX INFO: compiled from: LoadingInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f17521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f17522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17523c;

        public X d() {
            return new X(this);
        }

        public b e(long j10) {
            C1774a.a(j10 >= 0 || j10 == -9223372036854775807L);
            this.f17523c = j10;
            return this;
        }

        public b f(long j10) {
            this.f17521a = j10;
            return this;
        }

        public b g(float f10) {
            C1774a.a(f10 > 0.0f || f10 == -3.4028235E38f);
            this.f17522b = f10;
            return this;
        }

        public b() {
            this.f17521a = -9223372036854775807L;
            this.f17522b = -3.4028235E38f;
            this.f17523c = -9223372036854775807L;
        }

        private b(X x10) {
            this.f17521a = x10.f17518a;
            this.f17522b = x10.f17519b;
            this.f17523c = x10.f17520c;
        }
    }

    public b a() {
        return new b();
    }

    public boolean b(long j10) {
        long j11 = this.f17520c;
        return (j11 == -9223372036854775807L || j10 == -9223372036854775807L || j11 < j10) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x10 = (X) obj;
        return this.f17518a == x10.f17518a && this.f17519b == x10.f17519b && this.f17520c == x10.f17520c;
    }

    public int hashCode() {
        return S8.j.b(Long.valueOf(this.f17518a), Float.valueOf(this.f17519b), Long.valueOf(this.f17520c));
    }

    private X(b bVar) {
        this.f17518a = bVar.f17521a;
        this.f17519b = bVar.f17522b;
        this.f17520c = bVar.f17523c;
    }
}
