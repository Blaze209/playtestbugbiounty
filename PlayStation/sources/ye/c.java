package ye;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.C3373e;
import ze.L;
import ze.r;

/* JADX INFO: compiled from: MessageInflater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lye/c;", "Ljava/io/Closeable;", "", "noContextTakeover", "<init>", "(Z)V", "Lze/e;", "buffer", "Lqc/E;", "b", "(Lze/e;)V", "close", "()V", "q", "Z", "u", "Lze/e;", "deflatedBytes", "Ljava/util/zip/Inflater;", "v", "Ljava/util/zip/Inflater;", "inflater", "Lze/r;", "w", "Lze/r;", "inflaterSource", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class c implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean noContextTakeover;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final C3373e deflatedBytes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Inflater inflater;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final r inflaterSource;

    public c(boolean z10) {
        this.noContextTakeover = z10;
        C3373e c3373e = new C3373e();
        this.deflatedBytes = c3373e;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new r((L) c3373e, inflater);
    }

    public final void b(C3373e buffer) throws IOException {
        l.g(buffer, "buffer");
        if (this.deflatedBytes.getSize() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.inflater.reset();
        }
        this.deflatedBytes.v1(buffer);
        this.deflatedBytes.Q(65535);
        long bytesRead = this.inflater.getBytesRead() + this.deflatedBytes.getSize();
        do {
            this.inflaterSource.b(buffer, Long.MAX_VALUE);
        } while (this.inflater.getBytesRead() < bytesRead);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.inflaterSource.close();
    }
}
