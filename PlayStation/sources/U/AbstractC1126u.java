package U;

import android.location.Location;

/* JADX INFO: renamed from: U.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1126u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9294a;

    /* JADX INFO: renamed from: U.u$a */
    /* JADX INFO: compiled from: OutputOptions.java */
    static abstract class a<T extends AbstractC1126u, B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b.a<?> f9295a;

        a(b.a<?> aVar) {
            this.f9295a = aVar;
            aVar.b(0L);
            aVar.a(0L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public B a(Location location) {
            if (location != null) {
                boolean z10 = false;
                p340w0.f.b(location.getLatitude() >= -90.0d && location.getLatitude() <= 90.0d, "Latitude must be in the range [-90, 90]");
                if (location.getLongitude() >= -180.0d && location.getLongitude() <= 180.0d) {
                    z10 = true;
                }
                p340w0.f.b(z10, "Longitude must be in the range [-180, 180]");
            }
            this.f9295a.c(location);
            return this;
        }
    }

    /* JADX INFO: renamed from: U.u$b */
    /* JADX INFO: compiled from: OutputOptions.java */
    static abstract class b {

        /* JADX INFO: renamed from: U.u$b$a */
        /* JADX INFO: compiled from: OutputOptions.java */
        static abstract class a<B> {
            a() {
            }

            abstract B a(long j10);

            abstract B b(long j10);

            abstract B c(Location location);
        }

        b() {
        }

        abstract long a();

        abstract long b();

        abstract Location c();
    }

    AbstractC1126u(b bVar) {
        this.f9294a = bVar;
    }

    public long a() {
        return this.f9294a.a();
    }

    public long b() {
        return this.f9294a.b();
    }

    public Location c() {
        return this.f9294a.c();
    }
}
