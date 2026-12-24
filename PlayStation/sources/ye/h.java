package ye;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3374f;

/* JADX INFO: compiled from: WebSocketWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001a\u0010\u0014J\u001d\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010!R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u0004\u0018\u00010=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lye/h;", "Ljava/io/Closeable;", "", "isClient", "Lze/f;", "sink", "Ljava/util/Random;", "random", "perMessageDeflate", "noContextTakeover", "", "minimumDeflateSize", "<init>", "(ZLze/f;Ljava/util/Random;ZZJ)V", "", "opcode", "Lze/h;", "payload", "Lqc/E;", "c", "(ILze/h;)V", "t", "(Lze/h;)V", "A", "code", "reason", "b", "formatOpcode", "data", "p", "close", "()V", "q", "Z", "u", "Lze/f;", "getSink", "()Lze/f;", "v", "Ljava/util/Random;", "getRandom", "()Ljava/util/Random;", "w", "x", "y", "J", "Lze/e;", "z", "Lze/e;", "messageBuffer", "sinkBuffer", "B", "writerClosed", "Lye/a;", "C", "Lye/a;", "messageDeflater", "", "D", "[B", "maskKey", "Lze/e$a;", "E", "Lze/e$a;", "maskCursor", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class h implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final C3373e sinkBuffer;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean writerClosed;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private a messageDeflater;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final byte[] maskKey;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final C3373e.a maskCursor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isClient;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3374f sink;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Random random;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final boolean perMessageDeflate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean noContextTakeover;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final long minimumDeflateSize;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final C3373e messageBuffer;

    public h(boolean z10, InterfaceC3374f sink, Random random, boolean z11, boolean z12, long j10) {
        l.g(sink, "sink");
        l.g(random, "random");
        this.isClient = z10;
        this.sink = sink;
        this.random = random;
        this.perMessageDeflate = z11;
        this.noContextTakeover = z12;
        this.minimumDeflateSize = j10;
        this.messageBuffer = new C3373e();
        this.sinkBuffer = sink.getBufferField();
        this.maskKey = z10 ? new byte[4] : null;
        this.maskCursor = z10 ? new C3373e.a() : null;
    }

    private final void c(int opcode, C3376h payload) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int I10 = payload.I();
        if (I10 > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.sinkBuffer.Y(opcode | 128);
        if (this.isClient) {
            this.sinkBuffer.Y(I10 | 128);
            Random random = this.random;
            byte[] bArr = this.maskKey;
            l.d(bArr);
            random.nextBytes(bArr);
            this.sinkBuffer.k1(this.maskKey);
            if (I10 > 0) {
                long size = this.sinkBuffer.getSize();
                this.sinkBuffer.x(payload);
                C3373e c3373e = this.sinkBuffer;
                C3373e.a aVar = this.maskCursor;
                l.d(aVar);
                c3373e.V0(aVar);
                this.maskCursor.t(size);
                f.f50175a.b(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.Y(I10);
            this.sinkBuffer.x(payload);
        }
        this.sink.flush();
    }

    public final void A(C3376h payload) throws IOException {
        l.g(payload, "payload");
        c(10, payload);
    }

    public final void b(int code, C3376h reason) {
        C3376h c3376hB1 = C3376h.f50862x;
        if (code != 0 || reason != null) {
            if (code != 0) {
                f.f50175a.c(code);
            }
            C3373e c3373e = new C3373e();
            c3373e.L(code);
            if (reason != null) {
                c3373e.x(reason);
            }
            c3376hB1 = c3373e.b1();
        }
        try {
            c(8, c3376hB1);
        } finally {
            this.writerClosed = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        a aVar = this.messageDeflater;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void p(int formatOpcode, C3376h data) throws IOException {
        l.g(data, "data");
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        this.messageBuffer.x(data);
        int i10 = formatOpcode | 128;
        if (this.perMessageDeflate && data.I() >= this.minimumDeflateSize) {
            a aVar = this.messageDeflater;
            if (aVar == null) {
                aVar = new a(this.noContextTakeover);
                this.messageDeflater = aVar;
            }
            aVar.b(this.messageBuffer);
            i10 = formatOpcode | 192;
        }
        long size = this.messageBuffer.getSize();
        this.sinkBuffer.Y(i10);
        int i11 = this.isClient ? 128 : 0;
        if (size <= 125) {
            this.sinkBuffer.Y(i11 | ((int) size));
        } else if (size <= 65535) {
            this.sinkBuffer.Y(i11 | 126);
            this.sinkBuffer.L((int) size);
        } else {
            this.sinkBuffer.Y(i11 | 127);
            this.sinkBuffer.R1(size);
        }
        if (this.isClient) {
            Random random = this.random;
            byte[] bArr = this.maskKey;
            l.d(bArr);
            random.nextBytes(bArr);
            this.sinkBuffer.k1(this.maskKey);
            if (size > 0) {
                C3373e c3373e = this.messageBuffer;
                C3373e.a aVar2 = this.maskCursor;
                l.d(aVar2);
                c3373e.V0(aVar2);
                this.maskCursor.t(0L);
                f.f50175a.b(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        }
        this.sinkBuffer.F0(this.messageBuffer, size);
        this.sink.K();
    }

    public final void t(C3376h payload) {
        l.g(payload, "payload");
        c(9, payload);
    }
}
