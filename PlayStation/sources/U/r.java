package U;

import android.location.Location;
import java.io.File;

/* JADX INFO: compiled from: FileOutputOptions.java */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC1126u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9285b;

    /* JADX INFO: compiled from: FileOutputOptions.java */
    public static final class a extends AbstractC1126u.a<r, a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b.a f9286b;

        public a(File file) {
            super(new C1106f.b());
            p340w0.f.h(file, "File can't be null.");
            b.a aVar = (b.a) this.f9295a;
            this.f9286b = aVar;
            aVar.e(file);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [U.r$a, java.lang.Object] */
        @Override // U.AbstractC1126u.a
        public /* bridge */ /* synthetic */ a a(Location location) {
            return super.a(location);
        }

        public r b() {
            return new r(this.f9286b.d());
        }
    }

    /* JADX INFO: compiled from: FileOutputOptions.java */
    static abstract class b extends AbstractC1126u.b {

        /* JADX INFO: compiled from: FileOutputOptions.java */
        static abstract class a extends AbstractC1126u.b.a<a> {
            a() {
            }

            abstract b d();

            abstract a e(File file);
        }

        b() {
        }

        abstract File d();
    }

    r(b bVar) {
        super(bVar);
        this.f9285b = bVar;
    }

    public File d() {
        return this.f9285b.d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return this.f9285b.equals(((r) obj).f9285b);
        }
        return false;
    }

    public int hashCode() {
        return this.f9285b.hashCode();
    }

    public String toString() {
        return this.f9285b.toString().replaceFirst("FileOutputOptionsInternal", "FileOutputOptions");
    }
}
