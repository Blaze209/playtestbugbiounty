package ye;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.C3373e;
import ze.C3376h;
import ze.DeflaterSink;
import ze.J;

/* JADX INFO: compiled from: MessageDeflater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lye/a;", "Ljava/io/Closeable;", "", "noContextTakeover", "<init>", "(Z)V", "Lze/e;", "Lze/h;", "suffix", "c", "(Lze/e;Lze/h;)Z", "buffer", "Lqc/E;", "b", "(Lze/e;)V", "close", "()V", "q", "Z", "u", "Lze/e;", "deflatedBytes", "Ljava/util/zip/Deflater;", "v", "Ljava/util/zip/Deflater;", "deflater", "Lze/i;", "w", "Lze/i;", "deflaterSink", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class a implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean noContextTakeover;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final C3373e deflatedBytes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Deflater deflater;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final DeflaterSink deflaterSink;

    public a(boolean z10) {
        this.noContextTakeover = z10;
        C3373e c3373e = new C3373e();
        this.deflatedBytes = c3373e;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new DeflaterSink((J) c3373e, deflater);
    }

    private final boolean c(C3373e c3373e, C3376h c3376h) {
        return c3373e.W0(c3373e.getSize() - ((long) c3376h.I()), c3376h);
    }

    public final void b(C3373e buffer) throws IOException {
        l.g(buffer, "buffer");
        if (this.deflatedBytes.getSize() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.deflater.reset();
        }
        this.deflaterSink.F0(buffer, buffer.getSize());
        this.deflaterSink.flush();
        if (c(this.deflatedBytes, b.f50122a)) {
            long size = this.deflatedBytes.getSize() - ((long) 4);
            C3373e.a aVarY0 = C3373e.Y0(this.deflatedBytes, null, 1, null);
            try {
                aVarY0.p(size);
                Cc.a.a(aVarY0, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(aVarY0, th);
                    throw th2;
                }
            }
        } else {
            this.deflatedBytes.Y(0);
        }
        C3373e c3373e = this.deflatedBytes;
        buffer.F0(c3373e, c3373e.getSize());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.deflaterSink.close();
    }
}
