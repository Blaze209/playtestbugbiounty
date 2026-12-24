package U;

import android.location.Location;
import java.io.File;

/* JADX INFO: renamed from: U.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_FileOutputOptions_FileOutputOptionsInternal.java */
/* JADX INFO: loaded from: classes.dex */
final class C1106f extends r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Location f9216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f9217d;

    /* JADX INFO: renamed from: U.f$b */
    /* JADX INFO: compiled from: AutoValue_FileOutputOptions_FileOutputOptionsInternal.java */
    static final class b extends r.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Location f9220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private File f9221d;

        b() {
        }

        @Override // U.r.b.a
        r.b d() {
            String str = "";
            if (this.f9218a == null) {
                str = " fileSizeLimit";
            }
            if (this.f9219b == null) {
                str = str + " durationLimitMillis";
            }
            if (this.f9221d == null) {
                str = str + " file";
            }
            if (str.isEmpty()) {
                return new C1106f(this.f9218a.longValue(), this.f9219b.longValue(), this.f9220c, this.f9221d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // U.r.b.a
        r.b.a e(File file) {
            if (file == null) {
                throw new NullPointerException("Null file");
            }
            this.f9221d = file;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // U.AbstractC1126u.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public r.b.a a(long j10) {
            this.f9219b = Long.valueOf(j10);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // U.AbstractC1126u.b.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public r.b.a b(long j10) {
            this.f9218a = Long.valueOf(j10);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // U.AbstractC1126u.b.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public r.b.a c(Location location) {
            this.f9220c = location;
            return this;
        }
    }

    @Override // U.AbstractC1126u.b
    long a() {
        return this.f9215b;
    }

    @Override // U.AbstractC1126u.b
    long b() {
        return this.f9214a;
    }

    @Override // U.AbstractC1126u.b
    Location c() {
        return this.f9216c;
    }

    @Override // U.r.b
    File d() {
        return this.f9217d;
    }

    public boolean equals(Object obj) {
        Location location;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r.b)) {
            return false;
        }
        r.b bVar = (r.b) obj;
        return this.f9214a == bVar.b() && this.f9215b == bVar.a() && ((location = this.f9216c) != null ? location.equals(bVar.c()) : bVar.c() == null) && this.f9217d.equals(bVar.d());
    }

    public int hashCode() {
        long j10 = this.f9214a;
        long j11 = this.f9215b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        Location location = this.f9216c;
        return ((i10 ^ (location == null ? 0 : location.hashCode())) * 1000003) ^ this.f9217d.hashCode();
    }

    public String toString() {
        return "FileOutputOptionsInternal{fileSizeLimit=" + this.f9214a + ", durationLimitMillis=" + this.f9215b + ", location=" + this.f9216c + ", file=" + this.f9217d + "}";
    }

    private C1106f(long j10, long j11, Location location, File file) {
        this.f9214a = j10;
        this.f9215b = j11;
        this.f9216c = location;
        this.f9217d = file;
    }
}
