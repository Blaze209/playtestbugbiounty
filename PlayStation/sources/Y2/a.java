package Y2;

import kotlin.Metadata;
import p017ae.J;
import p238p3.C3059e;
import p238p3.k;
import p238p3.l;
import ze.AbstractC3380l;
import ze.C;

/* JADX INFO: compiled from: DiskCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u000e\u0005\bJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"LY2/a;", "", "", "key", "LY2/a$c;", "b", "(Ljava/lang/String;)LY2/a$c;", "LY2/a$b;", "a", "(Ljava/lang/String;)LY2/a$b;", "Lze/l;", "n", "()Lze/l;", "fileSystem", "c", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: Y2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LY2/a$a;", "", "<init>", "()V", "Lze/C;", "directory", "b", "(Lze/C;)LY2/a$a;", "LY2/a;", "a", "()LY2/a;", "Lze/C;", "Lze/l;", "Lze/l;", "fileSystem", "", "c", "D", "maxSizePercent", "", "d", "J", "minimumMaxSizeBytes", "e", "maximumMaxSizeBytes", "f", "maxSizeBytes", "Lae/J;", "g", "Lae/J;", "cleanupDispatcher", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0162a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private C directory;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private long maxSizeBytes;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private AbstractC3380l fileSystem = l.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private double maxSizePercent = 0.02d;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private long minimumMaxSizeBytes = 10485760;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private long maximumMaxSizeBytes = 262144000;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private J cleanupDispatcher = C3059e.a();

        public final a a() {
            long jL;
            C c10 = this.directory;
            if (c10 == null) {
                throw new IllegalStateException("directory == null");
            }
            double d10 = this.maxSizePercent;
            if (d10 > 0.0d) {
                try {
                    jL = Lc.g.l((long) (d10 * k.a(this.fileSystem, c10)), this.minimumMaxSizeBytes, this.maximumMaxSizeBytes);
                } catch (Exception unused) {
                    jL = this.minimumMaxSizeBytes;
                }
            } else {
                jL = this.maxSizeBytes;
            }
            return new e(jL, c10, this.fileSystem, this.cleanupDispatcher);
        }

        public final C0162a b(C directory) {
            this.directory = directory;
            return this;
        }
    }

    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"LY2/a$b;", "", "LY2/a$c;", "b", "()LY2/a$c;", "Lqc/E;", "a", "()V", "Lze/C;", "getMetadata", "()Lze/C;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        void a();

        c b();

        C getData();

        C getMetadata();
    }

    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"LY2/a$c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "LY2/a$b;", "x0", "()LY2/a$b;", "Lze/C;", "getMetadata", "()Lze/C;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c extends AutoCloseable {
        C getData();

        C getMetadata();

        b x0();
    }

    b a(String key);

    c b(String key);

    /* JADX INFO: renamed from: n */
    AbstractC3380l getFileSystem();
}
