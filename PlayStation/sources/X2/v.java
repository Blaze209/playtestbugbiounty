package X2;

import kotlin.Metadata;
import ze.AbstractC3380l;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u00060\u001bj\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"LX2/v;", "LX2/s;", "Lze/g;", "source", "Lze/l;", "fileSystem", "LX2/s$a;", "metadata", "<init>", "(Lze/g;Lze/l;LX2/s$a;)V", "Lqc/E;", "b", "()V", "z1", "()Lze/g;", "Lze/C;", "j1", "()Lze/C;", "close", "q", "Lze/l;", "n", "()Lze/l;", "u", "LX2/s$a;", "getMetadata", "()LX2/s$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "v", "Ljava/lang/Object;", "lock", "", "w", "Z", "isClosed", "x", "Lze/g;", "y", "Lze/C;", "file", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v implements s {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3380l fileSystem;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final s.a metadata;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3375g source;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ze.C file;

    public v(InterfaceC3375g interfaceC3375g, AbstractC3380l abstractC3380l, s.a aVar) {
        this.fileSystem = abstractC3380l;
        this.metadata = aVar;
        this.source = interfaceC3375g;
    }

    private final void b() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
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
                ze.C c10 = this.file;
                if (c10 != null) {
                    getFileSystem().h(c10);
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
        ze.C c10;
        synchronized (this.lock) {
            b();
            c10 = this.file;
        }
        return c10;
    }

    @Override // X2.s
    /* JADX INFO: renamed from: n, reason: from getter */
    public AbstractC3380l getFileSystem() {
        return this.fileSystem;
    }

    @Override // X2.s
    public InterfaceC3375g z1() {
        synchronized (this.lock) {
            b();
            InterfaceC3375g interfaceC3375g = this.source;
            if (interfaceC3375g != null) {
                return interfaceC3375g;
            }
            AbstractC3380l fileSystem = getFileSystem();
            ze.C c10 = this.file;
            kotlin.jvm.internal.l.d(c10);
            InterfaceC3375g interfaceC3375gD = ze.w.d(fileSystem.q(c10));
            this.source = interfaceC3375gD;
            return interfaceC3375gD;
        }
    }
}
