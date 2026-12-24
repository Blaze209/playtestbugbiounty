package ye;

import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: WebSocketReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001>B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0016R\u0016\u0010,\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010<¨\u0006?"}, d2 = {"Lye/g;", "Ljava/io/Closeable;", "", "isClient", "Lze/g;", "source", "Lye/g$a;", "frameCallback", "perMessageDeflate", "noContextTakeover", "<init>", "(ZLze/g;Lye/g$a;ZZ)V", "Lqc/E;", "p", "()V", "c", "A", "D", "t", "b", "close", "q", "Z", "u", "Lze/g;", "getSource", "()Lze/g;", "v", "Lye/g$a;", "w", "x", "y", "closed", "", "z", "I", "opcode", "", "J", "frameLength", "B", "isFinalFrame", "C", "isControlFrame", "readingCompressedMessage", "Lze/e;", "E", "Lze/e;", "controlFrameBuffer", "F", "messageFrameBuffer", "Lye/c;", "G", "Lye/c;", "messageInflater", "", "H", "[B", "maskKey", "Lze/e$a;", "Lze/e$a;", "maskCursor", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class g implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private long frameLength;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean isFinalFrame;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean isControlFrame;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private boolean readingCompressedMessage;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final C3373e controlFrameBuffer;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final C3373e messageFrameBuffer;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private c messageInflater;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final byte[] maskKey;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final C3373e.a maskCursor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isClient;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g source;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final a frameCallback;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final boolean perMessageDeflate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean noContextTakeover;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int opcode;

    /* JADX INFO: compiled from: WebSocketReader.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lye/g$a;", "", "", "text", "Lqc/E;", "d", "(Ljava/lang/String;)V", "Lze/h;", "bytes", "a", "(Lze/h;)V", "payload", "c", "f", "", "code", "reason", "h", "(ILjava/lang/String;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public interface a {
        void a(C3376h bytes);

        void c(C3376h payload);

        void d(String text);

        void f(C3376h payload);

        void h(int code, String reason);
    }

    public g(boolean z10, InterfaceC3375g source, a frameCallback, boolean z11, boolean z12) {
        l.g(source, "source");
        l.g(frameCallback, "frameCallback");
        this.isClient = z10;
        this.source = source;
        this.frameCallback = frameCallback;
        this.perMessageDeflate = z11;
        this.noContextTakeover = z12;
        this.controlFrameBuffer = new C3373e();
        this.messageFrameBuffer = new C3373e();
        this.maskKey = z10 ? null : new byte[4];
        this.maskCursor = z10 ? null : new C3373e.a();
    }

    private final void A() throws IOException {
        int i10 = this.opcode;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: " + le.e.R(i10));
        }
        t();
        if (this.readingCompressedMessage) {
            c cVar = this.messageInflater;
            if (cVar == null) {
                cVar = new c(this.noContextTakeover);
                this.messageInflater = cVar;
            }
            cVar.b(this.messageFrameBuffer);
        }
        if (i10 == 1) {
            this.frameCallback.d(this.messageFrameBuffer.n1());
        } else {
            this.frameCallback.a(this.messageFrameBuffer.b1());
        }
    }

    private final void D() throws IOException {
        while (!this.closed) {
            p();
            if (!this.isControlFrame) {
                return;
            } else {
                c();
            }
        }
    }

    private final void c() throws ProtocolException, EOFException {
        short s10;
        String strN1;
        long j10 = this.frameLength;
        if (j10 > 0) {
            this.source.N(this.controlFrameBuffer, j10);
            if (!this.isClient) {
                C3373e c3373e = this.controlFrameBuffer;
                C3373e.a aVar = this.maskCursor;
                l.d(aVar);
                c3373e.V0(aVar);
                this.maskCursor.t(0L);
                f fVar = f.f50175a;
                C3373e.a aVar2 = this.maskCursor;
                byte[] bArr = this.maskKey;
                l.d(bArr);
                fVar.b(aVar2, bArr);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                long size = this.controlFrameBuffer.getSize();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s10 = this.controlFrameBuffer.readShort();
                    strN1 = this.controlFrameBuffer.n1();
                    String strA = f.f50175a.a(s10);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s10 = 1005;
                    strN1 = "";
                }
                this.frameCallback.h(s10, strN1);
                this.closed = true;
                return;
            case 9:
                this.frameCallback.c(this.controlFrameBuffer.b1());
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                this.frameCallback.f(this.controlFrameBuffer.b1());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + le.e.R(this.opcode));
        }
    }

    private final void p() throws IOException {
        boolean z10;
        if (this.closed) {
            throw new IOException("closed");
        }
        long timeoutNanos = this.source.getTimeout().getTimeoutNanos();
        this.source.getTimeout().b();
        try {
            int iD = le.e.d(this.source.readByte(), 255);
            this.source.getTimeout().g(timeoutNanos, TimeUnit.NANOSECONDS);
            int i10 = iD & 15;
            this.opcode = i10;
            boolean z11 = (iD & 128) != 0;
            this.isFinalFrame = z11;
            boolean z12 = (iD & 8) != 0;
            this.isControlFrame = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iD & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.perMessageDeflate) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.readingCompressedMessage = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iD & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iD & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iD2 = le.e.d(this.source.readByte(), 255);
            boolean z14 = (iD2 & 128) != 0;
            if (z14 == this.isClient) {
                throw new ProtocolException(this.isClient ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = iD2 & 127;
            this.frameLength = j10;
            if (j10 == 126) {
                this.frameLength = le.e.e(this.source.readShort(), 65535);
            } else if (j10 == 127) {
                long j11 = this.source.readLong();
                this.frameLength = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + le.e.S(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                InterfaceC3375g interfaceC3375g = this.source;
                byte[] bArr = this.maskKey;
                l.d(bArr);
                interfaceC3375g.readFully(bArr);
            }
        } catch (Throwable th) {
            this.source.getTimeout().g(timeoutNanos, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void t() throws IOException {
        while (!this.closed) {
            long j10 = this.frameLength;
            if (j10 > 0) {
                this.source.N(this.messageFrameBuffer, j10);
                if (!this.isClient) {
                    C3373e c3373e = this.messageFrameBuffer;
                    C3373e.a aVar = this.maskCursor;
                    l.d(aVar);
                    c3373e.V0(aVar);
                    this.maskCursor.t(this.messageFrameBuffer.getSize() - this.frameLength);
                    f fVar = f.f50175a;
                    C3373e.a aVar2 = this.maskCursor;
                    byte[] bArr = this.maskKey;
                    l.d(bArr);
                    fVar.b(aVar2, bArr);
                    this.maskCursor.close();
                }
            }
            if (this.isFinalFrame) {
                return;
            }
            D();
            if (this.opcode != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + le.e.R(this.opcode));
            }
        }
        throw new IOException("closed");
    }

    public final void b() {
        p();
        if (this.isControlFrame) {
            c();
        } else {
            A();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c cVar = this.messageInflater;
        if (cVar != null) {
            cVar.close();
        }
    }
}
