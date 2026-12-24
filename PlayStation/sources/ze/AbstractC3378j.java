package ze;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FileHandle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001-B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001a\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0018H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H$¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u0013H$¢\u0006\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0016\u0010%\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u001b\u0010,\u001a\u00060&j\u0002`'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lze/j;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "readWrite", "<init>", "(Z)V", "", "fileOffset", "Lze/e;", "sink", "byteCount", "T", "(JLze/e;J)J", "size", "()J", "Lze/L;", "b0", "(J)Lze/L;", "Lqc/E;", "close", "()V", "", "array", "", "arrayOffset", "I", "(J[BII)I", "S", "D", "q", "Z", "getReadWrite", "()Z", "u", "closed", "v", "openStreamCount", "Ljava/util/concurrent/locks/ReentrantLock;", "Lokio/Lock;", "w", "Ljava/util/concurrent/locks/ReentrantLock;", "A", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AbstractC3378j implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean readWrite;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int openStreamCount;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final ReentrantLock lock = P.b();

    /* JADX INFO: renamed from: ze.j$a */
    /* JADX INFO: compiled from: FileHandle.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lze/j$a;", "Lze/L;", "Lze/j;", "fileHandle", "", "position", "<init>", "(Lze/j;J)V", "Lze/e;", "sink", "byteCount", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "Lqc/E;", "close", "()V", "q", "Lze/j;", "getFileHandle", "()Lze/j;", "u", "J", "getPosition", "()J", "setPosition", "(J)V", "", "v", "Z", "getClosed", "()Z", "setClosed", "(Z)V", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final AbstractC3378j fileHandle;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private long position;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public a(AbstractC3378j fileHandle, long j10) {
            kotlin.jvm.internal.l.g(fileHandle, "fileHandle");
            this.fileHandle = fileHandle;
            this.position = j10;
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            ReentrantLock lock = this.fileHandle.getLock();
            lock.lock();
            try {
                this.fileHandle.openStreamCount--;
                if (this.fileHandle.openStreamCount == 0 && this.fileHandle.closed) {
                    p262qc.E e10 = p262qc.E.f45250a;
                    lock.unlock();
                    this.fileHandle.D();
                    return;
                }
                lock.unlock();
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }

        @Override // ze.L
        public M h() {
            return M.f50823e;
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) {
            kotlin.jvm.internal.l.g(sink, "sink");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long jT = this.fileHandle.T(this.position, sink, byteCount);
            if (jT != -1) {
                this.position += jT;
            }
            return jT;
        }
    }

    public AbstractC3378j(boolean z10) {
        this.readWrite = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long T(long fileOffset, C3373e sink, long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        long j10 = byteCount + fileOffset;
        long j11 = fileOffset;
        while (j11 < j10) {
            G gJ1 = sink.J1(1);
            byte[] bArr = gJ1.data;
            int i10 = gJ1.limit;
            int I10 = I(j11, bArr, i10, (int) Math.min(j10 - j11, 8192 - i10));
            if (I10 == -1) {
                if (gJ1.pos == gJ1.limit) {
                    sink.head = gJ1.b();
                    H.b(gJ1);
                }
                if (fileOffset != j11) {
                    break;
                }
                return -1L;
            }
            gJ1.limit += I10;
            long j12 = I10;
            j11 += j12;
            sink.t1(sink.getSize() + j12);
        }
        return j11 - fileOffset;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final ReentrantLock getLock() {
        return this.lock;
    }

    protected abstract void D();

    protected abstract int I(long fileOffset, byte[] array, int arrayOffset, int byteCount);

    protected abstract long S();

    public final L b0(long fileOffset) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.openStreamCount++;
            reentrantLock.unlock();
            return new a(this, fileOffset);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                reentrantLock.unlock();
                return;
            }
            this.closed = true;
            if (this.openStreamCount != 0) {
                reentrantLock.unlock();
                return;
            }
            p262qc.E e10 = p262qc.E.f45250a;
            reentrantLock.unlock();
            D();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            p262qc.E e10 = p262qc.E.f45250a;
            reentrantLock.unlock();
            return S();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
