package A;

import p354x.C3236g0;

/* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p354x.u0 f46d;

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    class a implements p354x.u0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f47d;

        a(long j10) {
            this.f47d = j10;
        }

        @Override // p354x.u0
        public long c() {
            return this.f47d;
        }

        @Override // p354x.u0
        public x.u0.c e(x.u0.b bVar) {
            return bVar.a() == 1 ? x.u0.c.f48660d : x.u0.c.f48661e;
        }
    }

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public static final class b implements Y0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p354x.u0 f49d;

        public b(long j10) {
            this.f49d = new M(j10);
        }

        @Override // p354x.u0
        public long c() {
            return this.f49d.c();
        }

        @Override // A.Y0
        public p354x.u0 d(long j10) {
            return new b(j10);
        }

        @Override // p354x.u0
        public x.u0.c e(x.u0.b bVar) {
            if (this.f49d.e(bVar).d()) {
                return x.u0.c.f48661e;
            }
            Throwable thB = bVar.b();
            if (thB instanceof V.b) {
                C3236g0.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((V.b) thB).a() > 0) {
                    return x.u0.c.f48663g;
                }
            }
            return x.u0.c.f48660d;
        }
    }

    public M(long j10) {
        this.f46d = new k1(j10, new a(j10));
    }

    @Override // p354x.u0
    public long c() {
        return this.f46d.c();
    }

    @Override // A.Y0
    public p354x.u0 d(long j10) {
        return new M(j10);
    }

    @Override // p354x.u0
    public x.u0.c e(x.u0.b bVar) {
        return this.f46d.e(bVar);
    }
}
