package Y2;

import kotlin.Metadata;
import p017ae.J;
import ze.AbstractC3380l;
import ze.C;
import ze.C3376h;

/* JADX INFO: compiled from: RealDiskCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0003\u001a\u0011\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"LY2/e;", "LY2/a;", "", "maxSize", "Lze/C;", "directory", "Lze/l;", "fileSystem", "Lae/J;", "cleanupDispatcher", "<init>", "(JLze/C;Lze/l;Lae/J;)V", "", "e", "(Ljava/lang/String;)Ljava/lang/String;", "key", "LY2/a$c;", "b", "(Ljava/lang/String;)LY2/a$c;", "LY2/a$b;", "a", "(Ljava/lang/String;)LY2/a$b;", "J", "d", "()J", "Lze/C;", "c", "()Lze/C;", "Lze/l;", "n", "()Lze/l;", "LY2/c;", "LY2/c;", "cache", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C directory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3380l fileSystem;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Y2.c cache;

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"LY2/e$b;", "LY2/a$b;", "LY2/c$b;", "LY2/c;", "editor", "<init>", "(LY2/c$b;)V", "LY2/e$c;", "c", "()LY2/e$c;", "Lqc/E;", "a", "()V", "LY2/c$b;", "Lze/C;", "getMetadata", "()Lze/C;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Y2.c.b editor;

        public b(Y2.c.b bVar) {
            this.editor = bVar;
        }

        @Override // Y2.a.b
        public void a() {
            this.editor.a();
        }

        @Override // Y2.a.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c b() {
            Y2.c.d dVarC = this.editor.c();
            if (dVarC != null) {
                return new c(dVarC);
            }
            return null;
        }

        @Override // Y2.a.b
        public C getData() {
            return this.editor.f(1);
        }

        @Override // Y2.a.b
        public C getMetadata() {
            return this.editor.f(0);
        }
    }

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"LY2/e$c;", "LY2/a$c;", "LY2/c$d;", "LY2/c;", "snapshot", "<init>", "(LY2/c$d;)V", "Lqc/E;", "close", "()V", "LY2/e$b;", "b", "()LY2/e$b;", "q", "LY2/c$d;", "Lze/C;", "getMetadata", "()Lze/C;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c implements a.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final Y2.c.d snapshot;

        public c(Y2.c.d dVar) {
            this.snapshot = dVar;
        }

        @Override // Y2.a.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b x0() {
            Y2.c.b bVarB = this.snapshot.b();
            if (bVarB != null) {
                return new b(bVarB);
            }
            return null;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.snapshot.close();
        }

        @Override // Y2.a.c
        public C getData() {
            return this.snapshot.c(1);
        }

        @Override // Y2.a.c
        public C getMetadata() {
            return this.snapshot.c(0);
        }
    }

    public e(long j10, C c10, AbstractC3380l abstractC3380l, J j11) {
        this.maxSize = j10;
        this.directory = c10;
        this.fileSystem = abstractC3380l;
        this.cache = new Y2.c(getFileSystem(), getDirectory(), j11, getMaxSize(), 3, 2);
    }

    private final String e(String str) {
        return C3376h.INSTANCE.d(str).H().p();
    }

    @Override // Y2.a
    public a.b a(String key) {
        Y2.c.b bVarV0 = this.cache.V0(e(key));
        if (bVarV0 != null) {
            return new b(bVarV0);
        }
        return null;
    }

    @Override // Y2.a
    public a.c b(String key) {
        Y2.c.d dVarY0 = this.cache.Y0(e(key));
        if (dVarY0 != null) {
            return new c(dVarY0);
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public C getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // Y2.a
    /* JADX INFO: renamed from: n, reason: from getter */
    public AbstractC3380l getFileSystem() {
        return this.fileSystem;
    }
}
