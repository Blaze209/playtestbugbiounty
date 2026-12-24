package se;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3375g;
import ze.L;
import ze.M;

/* JADX INFO: compiled from: Http2Reader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u000345#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J/\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J/\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J/\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J/\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lse/h;", "Ljava/io/Closeable;", "Lze/g;", "source", "", "client", "<init>", "(Lze/g;Z)V", "Lse/h$c;", "handler", "", "length", "flags", "streamId", "Lqc/E;", "I", "(Lse/h$c;III)V", "padding", "", "Lse/c;", "D", "(IIII)Ljava/util/List;", "t", "b0", "T", "(Lse/h$c;I)V", "i0", "j0", "e0", "S", "A", "m0", "p", "(Lse/h$c;)V", "requireSettings", "c", "(ZLse/h$c;)Z", "close", "()V", "q", "Lze/g;", "u", "Z", "Lse/h$b;", "v", "Lse/h$b;", "continuation", "Lse/d$a;", "w", "Lse/d$a;", "hpackReader", "x", "a", "b", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class h implements Closeable {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Logger f46515y;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g source;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final b continuation;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final d.a hpackReader;

    /* JADX INFO: renamed from: se.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lse/h$a;", "", "<init>", "()V", "", "length", "flags", "padding", "b", "(III)I", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Logger a() {
            return h.f46515y;
        }

        public final int b(int length, int flags, int padding) throws IOException {
            if ((flags & 8) != 0) {
                length--;
            }
            if (padding <= length) {
                return length - padding;
            }
            throw new IOException("PROTOCOL_ERROR padding " + padding + " > remaining length " + length);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J-\u00102\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Lse/h$c;", "", "", "inFinished", "", "streamId", "Lze/g;", "source", "length", "Lqc/E;", "o", "(ZILze/g;I)V", "associatedStreamId", "", "Lse/c;", "headerBlock", "c", "(ZIILjava/util/List;)V", "Lse/b;", "errorCode", "a", "(ILse/b;)V", "clearPrevious", "Lse/m;", "settings", "q", "(ZLse/m;)V", "b", "()V", "ack", "payload1", "payload2", "i", "(ZII)V", "lastGoodStreamId", "Lze/h;", "debugData", "d", "(ILse/b;Lze/h;)V", "", "windowSizeIncrement", "h", "(IJ)V", "streamDependency", "weight", "exclusive", "m", "(IIIZ)V", "promisedStreamId", "requestHeaders", "p", "(IILjava/util/List;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public interface c {
        void a(int streamId, se.b errorCode);

        void b();

        void c(boolean inFinished, int streamId, int associatedStreamId, List<se.c> headerBlock);

        void d(int lastGoodStreamId, se.b errorCode, C3376h debugData);

        void h(int streamId, long windowSizeIncrement);

        void i(boolean ack, int payload1, int payload2);

        void m(int streamId, int streamDependency, int weight, boolean exclusive);

        void o(boolean inFinished, int streamId, InterfaceC3375g source, int length);

        void p(int streamId, int promisedStreamId, List<se.c> requestHeaders);

        void q(boolean clearPrevious, m settings);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        kotlin.jvm.internal.l.f(logger, "getLogger(Http2::class.java.name)");
        f46515y = logger;
    }

    public h(InterfaceC3375g source, boolean z10) {
        kotlin.jvm.internal.l.g(source, "source");
        this.source = source;
        this.client = z10;
        b bVar = new b(source);
        this.continuation = bVar;
        this.hpackReader = new d.a(bVar, 4096, 0, 4, null);
    }

    private final void A(c handler, int length, int flags, int streamId) throws IOException {
        if (length < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i10 = this.source.readInt();
        int i11 = this.source.readInt();
        int i12 = length - 8;
        se.b bVarA = se.b.INSTANCE.a(i11);
        if (bVarA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i11);
        }
        C3376h c3376hC = C3376h.f50862x;
        if (i12 > 0) {
            c3376hC = this.source.C(i12);
        }
        handler.d(i10, bVarA, c3376hC);
    }

    private final List<se.c> D(int length, int padding, int flags, int streamId) throws IOException {
        this.continuation.t(length);
        b bVar = this.continuation;
        bVar.A(bVar.getLeft());
        this.continuation.D(padding);
        this.continuation.p(flags);
        this.continuation.I(streamId);
        this.hpackReader.k();
        return this.hpackReader.e();
    }

    private final void I(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (flags & 1) != 0;
        int iD = (flags & 8) != 0 ? le.e.d(this.source.readByte(), 255) : 0;
        if ((flags & 32) != 0) {
            T(handler, streamId);
            length -= 5;
        }
        handler.c(z10, streamId, -1, D(INSTANCE.b(length, flags, iD), iD, flags, streamId));
    }

    private final void S(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 8) {
            throw new IOException("TYPE_PING length != 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.i((flags & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void T(c handler, int streamId) {
        int i10 = this.source.readInt();
        handler.m(streamId, i10 & Integer.MAX_VALUE, le.e.d(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i10) != 0);
    }

    private final void b0(c handler, int length, int flags, int streamId) throws IOException {
        if (length == 5) {
            if (streamId == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            T(handler, streamId);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + length + " != 5");
        }
    }

    private final void e0(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (flags & 8) != 0 ? le.e.d(this.source.readByte(), 255) : 0;
        handler.p(streamId, this.source.readInt() & Integer.MAX_VALUE, D(INSTANCE.b(length - 4, flags, iD), iD, flags, streamId));
    }

    private final void i0(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + length + " != 4");
        }
        if (streamId == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i10 = this.source.readInt();
        se.b bVarA = se.b.INSTANCE.a(i10);
        if (bVarA != null) {
            handler.a(streamId, bVarA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i10);
    }

    private final void j0(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((flags & 1) != 0) {
            if (length != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.b();
            return;
        }
        if (length % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + length);
        }
        m mVar = new m();
        Lc.d dVarO = Lc.g.o(Lc.g.p(0, length), 6);
        int first = dVarO.getFirst();
        int last = dVarO.getLast();
        int step = dVarO.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int iE = le.e.e(this.source.readShort(), 65535);
                int i10 = this.source.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i10 < 16384 || i10 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i10);
                        }
                    } else {
                        if (i10 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE = 7;
                    }
                } else if (i10 != 0 && i10 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                mVar.h(iE, i10);
                if (first != last) {
                    first += step;
                }
            }
        }
        handler.q(false, mVar);
    }

    private final void m0(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + length);
        }
        long jF = le.e.f(this.source.readInt(), 2147483647L);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.h(streamId, jF);
    }

    private final void t(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (flags & 1) != 0;
        if ((flags & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (flags & 8) != 0 ? le.e.d(this.source.readByte(), 255) : 0;
        handler.o(z10, streamId, this.source, INSTANCE.b(length, flags, iD));
        this.source.skip(iD);
    }

    public final boolean c(boolean requireSettings, c handler) throws IOException {
        kotlin.jvm.internal.l.g(handler, "handler");
        try {
            this.source.A1(9L);
            int iK = le.e.K(this.source);
            if (iK > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iK);
            }
            int iD = le.e.d(this.source.readByte(), 255);
            int iD2 = le.e.d(this.source.readByte(), 255);
            int i10 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger = f46515y;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.f46423a.c(true, i10, iK, iD, iD2));
            }
            if (requireSettings && iD != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + e.f46423a.b(iD));
            }
            switch (iD) {
                case 0:
                    t(handler, iK, iD2, i10);
                    return true;
                case 1:
                    I(handler, iK, iD2, i10);
                    return true;
                case 2:
                    b0(handler, iK, iD2, i10);
                    return true;
                case 3:
                    i0(handler, iK, iD2, i10);
                    return true;
                case 4:
                    j0(handler, iK, iD2, i10);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    e0(handler, iK, iD2, i10);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    S(handler, iK, iD2, i10);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    A(handler, iK, iD2, i10);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    m0(handler, iK, iD2, i10);
                    return true;
                default:
                    this.source.skip(iK);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.source.close();
    }

    public final void p(c handler) throws IOException {
        kotlin.jvm.internal.l.g(handler, "handler");
        if (this.client) {
            if (!c(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC3375g interfaceC3375g = this.source;
        C3376h c3376h = e.CONNECTION_PREFACE;
        C3376h c3376hC = interfaceC3375g.C(c3376h.I());
        Logger logger = f46515y;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(le.e.t("<< CONNECTION " + c3376hC.p(), new Object[0]));
        }
        if (kotlin.jvm.internal.l.c(c3376h, c3376hC)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + c3376hC.O());
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\"\u0010#\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b\u0017\u0010\u001bR\"\u0010'\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u001bR\"\u0010+\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001b¨\u0006,"}, d2 = {"Lse/h$b;", "Lze/L;", "Lze/g;", "source", "<init>", "(Lze/g;)V", "Lqc/E;", "c", "()V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "close", "q", "Lze/g;", "", "u", "I", "getLength", "()I", "A", "(I)V", "length", "v", "getFlags", "p", "flags", "w", "getStreamId", "streamId", "x", "b", "t", "left", "y", "getPadding", "D", "padding", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3375g source;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private int length;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private int flags;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private int streamId;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private int left;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private int padding;

        public b(InterfaceC3375g source) {
            kotlin.jvm.internal.l.g(source, "source");
            this.source = source;
        }

        private final void c() throws IOException {
            int i10 = this.streamId;
            int iK = le.e.K(this.source);
            this.left = iK;
            this.length = iK;
            int iD = le.e.d(this.source.readByte(), 255);
            this.flags = le.e.d(this.source.readByte(), 255);
            Companion companion = h.INSTANCE;
            if (companion.a().isLoggable(Level.FINE)) {
                companion.a().fine(e.f46423a.c(true, this.streamId, this.length, iD, this.flags));
            }
            int i11 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i11;
            if (iD == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        public final void A(int i10) {
            this.length = i10;
        }

        public final void D(int i10) {
            this.padding = i10;
        }

        public final void I(int i10) {
            this.streamId = i10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        @Override // ze.L
        /* JADX INFO: renamed from: h */
        public M getTimeout() {
            return this.source.getTimeout();
        }

        public final void p(int i10) {
            this.flags = i10;
        }

        public final void t(int i10) {
            this.left = i10;
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            kotlin.jvm.internal.l.g(sink, "sink");
            while (true) {
                int i10 = this.left;
                if (i10 != 0) {
                    long jX1 = this.source.x1(sink, Math.min(byteCount, i10));
                    if (jX1 == -1) {
                        return -1L;
                    }
                    this.left -= (int) jX1;
                    return jX1;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                c();
            }
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
