package p176l1;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: renamed from: l1.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioTimestampPoller.java */
/* JADX INFO: loaded from: classes.dex */
final class C2951z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f38976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f38977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f38978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38979f;

    /* JADX INFO: renamed from: l1.z$a */
    /* JADX INFO: compiled from: AudioTimestampPoller.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f38980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f38981b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f38982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f38983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f38984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f38985f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f38986g;

        public a(AudioTrack audioTrack) {
            this.f38980a = audioTrack;
        }

        public void a() {
            this.f38985f = true;
        }

        public long b() {
            return this.f38984e;
        }

        public long c() {
            return this.f38981b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.f38980a.getTimestamp(this.f38981b);
            if (timestamp) {
                long j10 = this.f38981b.framePosition;
                long j11 = this.f38983d;
                if (j11 > j10) {
                    if (this.f38985f) {
                        this.f38986g += j11;
                        this.f38985f = false;
                    } else {
                        this.f38982c++;
                    }
                }
                this.f38983d = j10;
                this.f38984e = j10 + this.f38986g + (this.f38982c << 32);
            }
            return timestamp;
        }
    }

    public C2951z(AudioTrack audioTrack) {
        this.f38974a = new a(audioTrack);
        h();
    }

    private void i(int i10) {
        this.f38975b = i10;
        if (i10 == 0) {
            this.f38978e = 0L;
            this.f38979f = -1L;
            this.f38976c = System.nanoTime() / 1000;
            this.f38977d = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f38977d = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f38977d = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f38977d = 500000L;
        }
    }

    public void a() {
        if (this.f38975b == 4) {
            h();
        }
    }

    public void b() {
        a aVar = this.f38974a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public long c() {
        a aVar = this.f38974a;
        if (aVar != null) {
            return aVar.b();
        }
        return -1L;
    }

    public long d() {
        a aVar = this.f38974a;
        if (aVar != null) {
            return aVar.c();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f38975b == 2;
    }

    public boolean f(long j10) {
        a aVar = this.f38974a;
        if (aVar == null || j10 - this.f38978e < this.f38977d) {
            return false;
        }
        this.f38978e = j10;
        boolean zD = aVar.d();
        int i10 = this.f38975b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zD) {
                        h();
                    }
                } else if (!zD) {
                    h();
                }
            } else if (!zD) {
                h();
            } else if (this.f38974a.b() > this.f38979f) {
                i(2);
            }
        } else if (zD) {
            if (this.f38974a.c() < this.f38976c) {
                return false;
            }
            this.f38979f = this.f38974a.b();
            i(1);
        } else if (j10 - this.f38976c > 500000) {
            i(3);
        }
        return zD;
    }

    public void g() {
        i(4);
    }

    public void h() {
        if (this.f38974a != null) {
            i(0);
        }
    }
}
