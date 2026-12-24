package X2;

import kotlin.Metadata;
import ze.AbstractC3380l;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010.\u001a\u00060*j\u0002`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"LX2/r;", "LX2/s;", "Lze/C;", "file", "Lze/l;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "LX2/s$a;", "metadata", "<init>", "(Lze/C;Lze/l;Ljava/lang/String;Ljava/lang/AutoCloseable;LX2/s$a;)V", "Lqc/E;", "b", "()V", "Lze/g;", "z1", "()Lze/g;", "c", "()Lze/C;", "j1", "close", "q", "Lze/C;", "getFile$coil_core_release", "u", "Lze/l;", "n", "()Lze/l;", "v", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "w", "Ljava/lang/AutoCloseable;", "x", "LX2/s$a;", "getMetadata", "()LX2/s$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "y", "Ljava/lang/Object;", "lock", "", "z", "Z", "isClosed", "A", "Lze/g;", "source", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r implements s {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3375g source;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ze.C file;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3380l fileSystem;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String diskCacheKey;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final AutoCloseable closeable;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final s.a metadata;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    public r(ze.C c10, AbstractC3380l abstractC3380l, String str, AutoCloseable autoCloseable, s.a aVar) {
        this.file = c10;
        this.fileSystem = abstractC3380l;
        this.diskCacheKey = str;
        this.closeable = autoCloseable;
        this.metadata = aVar;
    }

    private final void b() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
    }

    public ze.C c() {
        ze.C c10;
        synchronized (this.lock) {
            b();
            c10 = this.file;
        }
        return c10;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                this.isClosed = true;
                InterfaceC3375g interfaceC3375g = this.source;
                if (interfaceC3375g != null) {
                    p238p3.E.h(interfaceC3375g);
                }
                AutoCloseable autoCloseable = this.closeable;
                if (autoCloseable != null) {
                    p238p3.E.i(autoCloseable);
                }
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // X2.s
    public s.a getMetadata() {
        return this.metadata;
    }

    @Override // X2.s
    public ze.C j1() {
        return c();
    }

    @Override // X2.s
    /* JADX INFO: renamed from: n, reason: from getter */
    public AbstractC3380l getFileSystem() {
        return this.fileSystem;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @Override // X2.s
    public InterfaceC3375g z1() {
        synchronized (this.lock) {
            b();
            InterfaceC3375g interfaceC3375g = this.source;
            if (interfaceC3375g != null) {
                return interfaceC3375g;
            }
            InterfaceC3375g interfaceC3375gD = ze.w.d(getFileSystem().q(this.file));
            this.source = interfaceC3375gD;
            return interfaceC3375gD;
        }
    }
}
