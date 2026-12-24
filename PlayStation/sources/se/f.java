package se;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.E;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: Http2Connection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\t\u0018\u0000 Â\u00012\u00020\u0001:\bÃ\u0001Ä\u0001Å\u0001Æ\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\"\u0010#J/\u0010'\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010-\u001a\u00020)H\u0000¢\u0006\u0004\b.\u0010,J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001aH\u0000¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00122\u0006\u0010-\u001a\u00020)¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u00108J)\u0010?\u001a\u00020\u00122\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)2\b\u0010>\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b?\u0010@J#\u0010D\u001a\u00020\u00122\b\b\u0002\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u001a¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0000¢\u0006\u0004\bI\u00108J\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\bJ\u0010KJ%\u0010L\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bO\u0010PJ/\u0010S\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010R\u001a\u00020Q2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\bU\u0010,R\u001a\u0010Z\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010`\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R&\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010l\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010s\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010w\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bt\u0010n\u001a\u0004\bu\u0010p\"\u0004\bv\u0010rR\u0016\u0010y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010WR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0081\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010~R\u0016\u0010\u0083\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010~R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0089\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010\u0089\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0089\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0089\u0001R\u001d\u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0006¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u009d\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u0095\u0001\u001a\u0006\b\u009a\u0001\u0010\u0097\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010¢\u0001\u001a\u00020\u001a2\u0007\u0010\u009e\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0089\u0001\u001a\u0006\b \u0001\u0010¡\u0001R*\u0010¥\u0001\u001a\u00020\u001a2\u0007\u0010\u009e\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0089\u0001\u001a\u0006\b¤\u0001\u0010¡\u0001R*\u0010¨\u0001\u001a\u00020\u001a2\u0007\u0010\u009e\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¦\u0001\u0010\u0089\u0001\u001a\u0006\b§\u0001\u0010¡\u0001R*\u0010«\u0001\u001a\u00020\u001a2\u0007\u0010\u009e\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0089\u0001\u001a\u0006\bª\u0001\u0010¡\u0001R \u0010±\u0001\u001a\u00030¬\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R\u001d\u0010·\u0001\u001a\u00030²\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R!\u0010½\u0001\u001a\u00070¸\u0001R\u00020\u00008\u0006¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001e\u0010Á\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001¨\u0006Ç\u0001"}, d2 = {"Lse/f;", "Ljava/io/Closeable;", "Lse/f$a;", "builder", "<init>", "(Lse/f$a;)V", "", "associatedStreamId", "", "Lse/c;", "requestHeaders", "", "out", "Lse/i;", "P1", "(ILjava/util/List;Z)Lse/i;", "Ljava/io/IOException;", "e", "Lqc/E;", "Y0", "(Ljava/io/IOException;)V", "id", "K1", "(I)Lse/i;", "streamId", "W1", "", "read", "d2", "(J)V", "Q1", "(Ljava/util/List;Z)Lse/i;", "outFinished", "alternating", "f2", "(IZLjava/util/List;)V", "Lze/e;", "buffer", "byteCount", "e2", "(IZLze/e;J)V", "Lse/b;", "errorCode", "i2", "(ILse/b;)V", "statusCode", "h2", "unacknowledgedBytesRead", "j2", "(IJ)V", "reply", "payload1", "payload2", "g2", "(ZII)V", "flush", "()V", "a2", "(Lse/b;)V", "close", "connectionCode", "streamCode", "cause", "V0", "(Lse/b;Lse/b;Ljava/io/IOException;)V", "sendConnectionPreface", "Loe/e;", "taskRunner", "b2", "(ZLoe/e;)V", "nowNs", "O1", "(J)Z", "X1", "V1", "(I)Z", "T1", "(ILjava/util/List;)V", "inFinished", "S1", "(ILjava/util/List;Z)V", "Lze/g;", "source", "R1", "(ILze/g;IZ)V", "U1", "q", "Z", "b1", "()Z", "client", "Lse/f$c;", "u", "Lse/f$c;", "t1", "()Lse/f$c;", "listener", "", "v", "Ljava/util/Map;", "L1", "()Ljava/util/Map;", "streams", "", "w", "Ljava/lang/String;", "d1", "()Ljava/lang/String;", "connectionName", "x", "I", "n1", "()I", "Y1", "(I)V", "lastGoodStreamId", "y", "u1", "setNextStreamId$okhttp", "nextStreamId", "z", "isShutdown", "A", "Loe/e;", "Loe/d;", "B", "Loe/d;", "writerQueue", "C", "pushQueue", "D", "settingsListenerQueue", "Lse/l;", "E", "Lse/l;", "pushObserver", "F", "J", "intervalPingsSent", "G", "intervalPongsReceived", "H", "degradedPingsSent", "degradedPongsReceived", "awaitPongsReceived", "K", "degradedPongDeadlineNs", "Lse/m;", "L", "Lse/m;", "w1", "()Lse/m;", "okHttpSettings", "M", "J1", "Z1", "(Lse/m;)V", "peerSettings", "<set-?>", "N", "getReadBytesTotal", "()J", "readBytesTotal", "O", "getReadBytesAcknowledged", "readBytesAcknowledged", "P", "getWriteBytesTotal", "writeBytesTotal", "Q", "M1", "writeBytesMaximum", "Ljava/net/Socket;", "R", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "socket", "Lse/j;", "S", "Lse/j;", "N1", "()Lse/j;", "writer", "Lse/f$d;", "T", "Lse/f$d;", "getReaderRunnable", "()Lse/f$d;", "readerRunnable", "", "U", "Ljava/util/Set;", "currentPushRequests", "V", "a", "b", "c", "d", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class f implements Closeable {

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final m f46429W;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final oe.e taskRunner;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final oe.d writerQueue;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final oe.d pushQueue;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final oe.d settingsListenerQueue;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final se.l pushObserver;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private long intervalPingsSent;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private long intervalPongsReceived;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private long degradedPingsSent;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private long degradedPongsReceived;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private long awaitPongsReceived;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private long degradedPongDeadlineNs;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private final m okHttpSettings;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private m peerSettings;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private final Socket socket;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private final se.j writer;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private final d readerRunnable;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private final Set<Integer> currentPushRequests;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final c listener;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, se.i> streams;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final String connectionName;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int lastGoodStreamId;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int nextStreamId;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isShutdown;

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00100\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010=\u001a\u0004\b+\u0010>\"\u0004\b?\u0010@R\"\u0010F\u001a\u00020A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010B\u001a\u0004\b7\u0010C\"\u0004\bD\u0010ER\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010G\u001a\u0004\b1\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lse/f$a;", "", "", "client", "Loe/e;", "taskRunner", "<init>", "(ZLoe/e;)V", "Ljava/net/Socket;", "socket", "", "peerName", "Lze/g;", "source", "Lze/f;", "sink", "q", "(Ljava/net/Socket;Ljava/lang/String;Lze/g;Lze/f;)Lse/f$a;", "Lse/f$c;", "listener", "k", "(Lse/f$c;)Lse/f$a;", "", "pingIntervalMillis", "l", "(I)Lse/f$a;", "Lse/f;", "a", "()Lse/f;", "Z", "b", "()Z", "setClient$okhttp", "(Z)V", "Loe/e;", "j", "()Loe/e;", "c", "Ljava/net/Socket;", "h", "()Ljava/net/Socket;", "o", "(Ljava/net/Socket;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "connectionName", "e", "Lze/g;", "i", "()Lze/g;", "p", "(Lze/g;)V", "f", "Lze/f;", "g", "()Lze/f;", "n", "(Lze/f;)V", "Lse/f$c;", "()Lse/f$c;", "setListener$okhttp", "(Lse/f$c;)V", "Lse/l;", "Lse/l;", "()Lse/l;", "setPushObserver$okhttp", "(Lse/l;)V", "pushObserver", "I", "()I", "setPingIntervalMillis$okhttp", "(I)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean client;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final oe.e taskRunner;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public Socket socket;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public String connectionName;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public InterfaceC3375g source;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public InterfaceC3374f sink;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private c listener;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private se.l pushObserver;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private int pingIntervalMillis;

        public a(boolean z10, oe.e taskRunner) {
            kotlin.jvm.internal.l.g(taskRunner, "taskRunner");
            this.client = z10;
            this.taskRunner = taskRunner;
            this.listener = c.f46468b;
            this.pushObserver = se.l.f46570b;
        }

        public final f a() {
            return new f(this);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClient() {
            return this.client;
        }

        public final String c() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.l.u("connectionName");
            return null;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getPingIntervalMillis() {
            return this.pingIntervalMillis;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final se.l getPushObserver() {
            return this.pushObserver;
        }

        public final InterfaceC3374f g() {
            InterfaceC3374f interfaceC3374f = this.sink;
            if (interfaceC3374f != null) {
                return interfaceC3374f;
            }
            kotlin.jvm.internal.l.u("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.socket;
            if (socket != null) {
                return socket;
            }
            kotlin.jvm.internal.l.u("socket");
            return null;
        }

        public final InterfaceC3375g i() {
            InterfaceC3375g interfaceC3375g = this.source;
            if (interfaceC3375g != null) {
                return interfaceC3375g;
            }
            kotlin.jvm.internal.l.u("source");
            return null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final oe.e getTaskRunner() {
            return this.taskRunner;
        }

        public final a k(c listener) {
            kotlin.jvm.internal.l.g(listener, "listener");
            this.listener = listener;
            return this;
        }

        public final a l(int pingIntervalMillis) {
            this.pingIntervalMillis = pingIntervalMillis;
            return this;
        }

        public final void m(String str) {
            kotlin.jvm.internal.l.g(str, "<set-?>");
            this.connectionName = str;
        }

        public final void n(InterfaceC3374f interfaceC3374f) {
            kotlin.jvm.internal.l.g(interfaceC3374f, "<set-?>");
            this.sink = interfaceC3374f;
        }

        public final void o(Socket socket) {
            kotlin.jvm.internal.l.g(socket, "<set-?>");
            this.socket = socket;
        }

        public final void p(InterfaceC3375g interfaceC3375g) {
            kotlin.jvm.internal.l.g(interfaceC3375g, "<set-?>");
            this.source = interfaceC3375g;
        }

        public final a q(Socket socket, String peerName, InterfaceC3375g source, InterfaceC3374f sink) {
            String str;
            kotlin.jvm.internal.l.g(socket, "socket");
            kotlin.jvm.internal.l.g(peerName, "peerName");
            kotlin.jvm.internal.l.g(source, "source");
            kotlin.jvm.internal.l.g(sink, "sink");
            o(socket);
            if (this.client) {
                str = le.e.f39779i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            m(str);
            p(source);
            n(sink);
            return this;
        }
    }

    /* JADX INFO: renamed from: se.f$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lse/f$b;", "", "<init>", "()V", "Lse/m;", "DEFAULT_SETTINGS", "Lse/m;", "a", "()Lse/m;", "", "AWAIT_PING", "I", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a() {
            return f.f46429W;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lse/f$c;", "", "<init>", "()V", "Lse/i;", "stream", "Lqc/E;", "b", "(Lse/i;)V", "Lse/f;", "connection", "Lse/m;", "settings", "a", "(Lse/f;Lse/m;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f46468b = new a();

        /* JADX INFO: compiled from: Http2Connection.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"se/f$c$a", "Lse/f$c;", "Lse/i;", "stream", "Lqc/E;", "b", "(Lse/i;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class a extends c {
            a() {
            }

            @Override // se.f.c
            public void b(se.i stream) {
                kotlin.jvm.internal.l.g(stream, "stream");
                stream.d(b.REFUSED_STREAM, null);
            }
        }

        public void a(f connection, m settings) {
            kotlin.jvm.internal.l.g(connection, "connection");
            kotlin.jvm.internal.l.g(settings, "settings");
        }

        public abstract void b(se.i stream);
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class e extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46481e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f46482f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C3373e f46483g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f46484h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f46485i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z10, f fVar, int i10, C3373e c3373e, int i11, boolean z11) {
            super(str, z10);
            this.f46481e = fVar;
            this.f46482f = i10;
            this.f46483g = c3373e;
            this.f46484h = i11;
            this.f46485i = z11;
        }

        @Override // oe.a
        public long f() {
            try {
                boolean zA = this.f46481e.pushObserver.a(this.f46482f, this.f46483g, this.f46484h, this.f46485i);
                if (zA) {
                    this.f46481e.getWriter().e0(this.f46482f, b.CANCEL);
                }
                if (!zA && !this.f46485i) {
                    return -1L;
                }
                synchronized (this.f46481e) {
                    this.f46481e.currentPushRequests.remove(Integer.valueOf(this.f46482f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: se.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class C0533f extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46486e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f46487f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f46488g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f46489h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0533f(String str, boolean z10, f fVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f46486e = fVar;
            this.f46487f = i10;
            this.f46488g = list;
            this.f46489h = z11;
        }

        @Override // oe.a
        public long f() {
            boolean zD = this.f46486e.pushObserver.d(this.f46487f, this.f46488g, this.f46489h);
            if (zD) {
                try {
                    this.f46486e.getWriter().e0(this.f46487f, b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zD && !this.f46489h) {
                return -1L;
            }
            synchronized (this.f46486e) {
                this.f46486e.currentPushRequests.remove(Integer.valueOf(this.f46487f));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class g extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f46491f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f46492g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, f fVar, int i10, List list) {
            super(str, z10);
            this.f46490e = fVar;
            this.f46491f = i10;
            this.f46492g = list;
        }

        @Override // oe.a
        public long f() {
            if (!this.f46490e.pushObserver.c(this.f46491f, this.f46492g)) {
                return -1L;
            }
            try {
                this.f46490e.getWriter().e0(this.f46491f, b.CANCEL);
                synchronized (this.f46490e) {
                    this.f46490e.currentPushRequests.remove(Integer.valueOf(this.f46491f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class h extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f46494f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f46495g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, f fVar, int i10, b bVar) {
            super(str, z10);
            this.f46493e = fVar;
            this.f46494f = i10;
            this.f46495g = bVar;
        }

        @Override // oe.a
        public long f() {
            this.f46493e.pushObserver.b(this.f46494f, this.f46495g);
            synchronized (this.f46493e) {
                this.f46493e.currentPushRequests.remove(Integer.valueOf(this.f46494f));
                E e10 = E.f45250a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class i extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46496e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, f fVar) {
            super(str, z10);
            this.f46496e = fVar;
        }

        @Override // oe.a
        public long f() {
            this.f46496e.g2(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"se/f$j", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class j extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46497e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f46498f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, f fVar, long j10) {
            super(str, false, 2, null);
            this.f46497e = fVar;
            this.f46498f = j10;
        }

        @Override // oe.a
        public long f() {
            boolean z10;
            synchronized (this.f46497e) {
                if (this.f46497e.intervalPongsReceived < this.f46497e.intervalPingsSent) {
                    z10 = true;
                } else {
                    this.f46497e.intervalPingsSent++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f46497e.Y0(null);
                return -1L;
            }
            this.f46497e.g2(false, 1, 0);
            return this.f46498f;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class k extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f46500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f46501g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, f fVar, int i10, b bVar) {
            super(str, z10);
            this.f46499e = fVar;
            this.f46500f = i10;
            this.f46501g = bVar;
        }

        @Override // oe.a
        public long f() {
            try {
                this.f46499e.h2(this.f46500f, this.f46501g);
                return -1L;
            } catch (IOException e10) {
                this.f46499e.Y0(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class l extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f46502e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f46503f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f46504g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, f fVar, int i10, long j10) {
            super(str, z10);
            this.f46502e = fVar;
            this.f46503f = i10;
            this.f46504g = j10;
        }

        @Override // oe.a
        public long f() {
            try {
                this.f46502e.getWriter().j0(this.f46503f, this.f46504g);
                return -1L;
            } catch (IOException e10) {
                this.f46502e.Y0(e10);
                return -1L;
            }
        }
    }

    static {
        m mVar = new m();
        mVar.h(7, 65535);
        mVar.h(5, 16384);
        f46429W = mVar;
    }

    public f(a builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        boolean client = builder.getClient();
        this.client = client;
        this.listener = builder.getListener();
        this.streams = new LinkedHashMap();
        String strC = builder.c();
        this.connectionName = strC;
        this.nextStreamId = builder.getClient() ? 3 : 2;
        oe.e taskRunner = builder.getTaskRunner();
        this.taskRunner = taskRunner;
        oe.d dVarI = taskRunner.i();
        this.writerQueue = dVarI;
        this.pushQueue = taskRunner.i();
        this.settingsListenerQueue = taskRunner.i();
        this.pushObserver = builder.getPushObserver();
        m mVar = new m();
        if (builder.getClient()) {
            mVar.h(7, 16777216);
        }
        this.okHttpSettings = mVar;
        m mVar2 = f46429W;
        this.peerSettings = mVar2;
        this.writeBytesMaximum = mVar2.c();
        this.socket = builder.h();
        this.writer = new se.j(builder.g(), client);
        this.readerRunnable = new d(this, new se.h(builder.i(), client));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis());
            dVarI.i(new j(strC + " ping", this, nanos), nanos);
        }
    }

    private final se.i P1(int associatedStreamId, List<se.c> requestHeaders, boolean out) {
        int i10;
        se.i iVar;
        boolean z10 = true;
        boolean z11 = !out;
        synchronized (this.writer) {
            try {
                synchronized (this) {
                    try {
                        if (this.nextStreamId > 1073741823) {
                            a2(b.REFUSED_STREAM);
                        }
                        if (this.isShutdown) {
                            throw new se.a();
                        }
                        i10 = this.nextStreamId;
                        this.nextStreamId = i10 + 2;
                        iVar = new se.i(i10, this, z11, false, null);
                        if (out && this.writeBytesTotal < this.writeBytesMaximum && iVar.getWriteBytesTotal() < iVar.getWriteBytesMaximum()) {
                            z10 = false;
                        }
                        if (iVar.u()) {
                            this.streams.put(Integer.valueOf(i10), iVar);
                        }
                        E e10 = E.f45250a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (associatedStreamId == 0) {
                    this.writer.I(z11, i10, requestHeaders);
                } else {
                    if (this.client) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.writer.b0(associatedStreamId, i10, requestHeaders);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            this.writer.flush();
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0(IOException e10) {
        b bVar = b.PROTOCOL_ERROR;
        V0(bVar, bVar, e10);
    }

    public static /* synthetic */ void c2(f fVar, boolean z10, oe.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            eVar = oe.e.f42130i;
        }
        fVar.b2(z10, eVar);
    }

    /* JADX INFO: renamed from: J1, reason: from getter */
    public final m getPeerSettings() {
        return this.peerSettings;
    }

    public final synchronized se.i K1(int id2) {
        return this.streams.get(Integer.valueOf(id2));
    }

    public final Map<Integer, se.i> L1() {
        return this.streams;
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: N1, reason: from getter */
    public final se.j getWriter() {
        return this.writer;
    }

    public final synchronized boolean O1(long nowNs) {
        if (this.isShutdown) {
            return false;
        }
        return this.degradedPongsReceived >= this.degradedPingsSent || nowNs < this.degradedPongDeadlineNs;
    }

    public final se.i Q1(List<se.c> requestHeaders, boolean out) {
        kotlin.jvm.internal.l.g(requestHeaders, "requestHeaders");
        return P1(0, requestHeaders, out);
    }

    public final void R1(int streamId, InterfaceC3375g source, int byteCount, boolean inFinished) {
        kotlin.jvm.internal.l.g(source, "source");
        C3373e c3373e = new C3373e();
        long j10 = byteCount;
        source.A1(j10);
        source.x1(c3373e, j10);
        this.pushQueue.i(new e(this.connectionName + '[' + streamId + "] onData", true, this, streamId, c3373e, byteCount, inFinished), 0L);
    }

    public final void S1(int streamId, List<se.c> requestHeaders, boolean inFinished) {
        kotlin.jvm.internal.l.g(requestHeaders, "requestHeaders");
        this.pushQueue.i(new C0533f(this.connectionName + '[' + streamId + "] onHeaders", true, this, streamId, requestHeaders, inFinished), 0L);
    }

    public final void T1(int streamId, List<se.c> requestHeaders) {
        kotlin.jvm.internal.l.g(requestHeaders, "requestHeaders");
        synchronized (this) {
            if (this.currentPushRequests.contains(Integer.valueOf(streamId))) {
                i2(streamId, b.PROTOCOL_ERROR);
                return;
            }
            this.currentPushRequests.add(Integer.valueOf(streamId));
            this.pushQueue.i(new g(this.connectionName + '[' + streamId + "] onRequest", true, this, streamId, requestHeaders), 0L);
        }
    }

    public final void U1(int streamId, b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        this.pushQueue.i(new h(this.connectionName + '[' + streamId + "] onReset", true, this, streamId, errorCode), 0L);
    }

    public final void V0(b connectionCode, b streamCode, IOException cause) {
        int i10;
        Object[] array;
        kotlin.jvm.internal.l.g(connectionCode, "connectionCode");
        kotlin.jvm.internal.l.g(streamCode, "streamCode");
        if (le.e.f39778h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            a2(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.streams.isEmpty()) {
                    array = null;
                } else {
                    array = this.streams.values().toArray(new se.i[0]);
                    this.streams.clear();
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        se.i[] iVarArr = (se.i[]) array;
        if (iVarArr != null) {
            for (se.i iVar : iVarArr) {
                try {
                    iVar.d(streamCode, cause);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.close();
        } catch (IOException unused4) {
        }
        this.writerQueue.n();
        this.pushQueue.n();
        this.settingsListenerQueue.n();
    }

    public final boolean V1(int streamId) {
        return streamId != 0 && (streamId & 1) == 0;
    }

    public final synchronized se.i W1(int streamId) {
        se.i iVarRemove;
        iVarRemove = this.streams.remove(Integer.valueOf(streamId));
        kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return iVarRemove;
    }

    public final void X1() {
        synchronized (this) {
            long j10 = this.degradedPongsReceived;
            long j11 = this.degradedPingsSent;
            if (j10 < j11) {
                return;
            }
            this.degradedPingsSent = j11 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);
            E e10 = E.f45250a;
            this.writerQueue.i(new i(this.connectionName + " ping", true, this), 0L);
        }
    }

    public final void Y1(int i10) {
        this.lastGoodStreamId = i10;
    }

    public final void Z1(m mVar) {
        kotlin.jvm.internal.l.g(mVar, "<set-?>");
        this.peerSettings = mVar;
    }

    public final void a2(b statusCode) {
        kotlin.jvm.internal.l.g(statusCode, "statusCode");
        synchronized (this.writer) {
            A a10 = new A();
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                int i10 = this.lastGoodStreamId;
                a10.f38639q = i10;
                E e10 = E.f45250a;
                this.writer.D(i10, statusCode, le.e.f39771a);
            }
        }
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final boolean getClient() {
        return this.client;
    }

    public final void b2(boolean sendConnectionPreface, oe.e taskRunner) {
        kotlin.jvm.internal.l.g(taskRunner, "taskRunner");
        if (sendConnectionPreface) {
            this.writer.c();
            this.writer.i0(this.okHttpSettings);
            int iC = this.okHttpSettings.c();
            if (iC != 65535) {
                this.writer.j0(0, iC - 65535);
            }
        }
        taskRunner.i().i(new oe.c(this.connectionName, true, this.readerRunnable), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        V0(b.NO_ERROR, b.CANCEL, null);
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final String getConnectionName() {
        return this.connectionName;
    }

    public final synchronized void d2(long read) {
        long j10 = this.readBytesTotal + read;
        this.readBytesTotal = j10;
        long j11 = j10 - this.readBytesAcknowledged;
        if (j11 >= this.okHttpSettings.c() / 2) {
            j2(0, j11);
            this.readBytesAcknowledged += j11;
        }
    }

    public final void e2(int streamId, boolean outFinished, C3373e buffer, long byteCount) {
        long j10;
        long j11;
        int iMin;
        long j12;
        if (byteCount == 0) {
            this.writer.p(outFinished, streamId, buffer, 0);
            return;
        }
        while (byteCount > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j10 = this.writeBytesTotal;
                            j11 = this.writeBytesMaximum;
                            if (j10 >= j11) {
                                if (!this.streams.containsKey(Integer.valueOf(streamId))) {
                                    throw new IOException("stream closed");
                                }
                                kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(byteCount, j11 - j10), this.writer.getMaxFrameSize());
                j12 = iMin;
                this.writeBytesTotal += j12;
                E e10 = E.f45250a;
            }
            byteCount -= j12;
            this.writer.p(outFinished && byteCount == 0, streamId, buffer, iMin);
        }
    }

    public final void f2(int streamId, boolean outFinished, List<se.c> alternating) {
        kotlin.jvm.internal.l.g(alternating, "alternating");
        this.writer.I(outFinished, streamId, alternating);
    }

    public final void flush() {
        this.writer.flush();
    }

    public final void g2(boolean reply, int payload1, int payload2) {
        try {
            this.writer.T(reply, payload1, payload2);
        } catch (IOException e10) {
            Y0(e10);
        }
    }

    public final void h2(int streamId, b statusCode) {
        kotlin.jvm.internal.l.g(statusCode, "statusCode");
        this.writer.e0(streamId, statusCode);
    }

    public final void i2(int streamId, b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        this.writerQueue.i(new k(this.connectionName + '[' + streamId + "] writeSynReset", true, this, streamId, errorCode), 0L);
    }

    public final void j2(int streamId, long unacknowledgedBytesRead) {
        this.writerQueue.i(new l(this.connectionName + '[' + streamId + "] windowUpdate", true, this, streamId, unacknowledgedBytesRead), 0L);
    }

    /* JADX INFO: renamed from: n1, reason: from getter */
    public final int getLastGoodStreamId() {
        return this.lastGoodStreamId;
    }

    /* JADX INFO: renamed from: t1, reason: from getter */
    public final c getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: u1, reason: from getter */
    public final int getNextStreamId() {
        return this.nextStreamId;
    }

    /* JADX INFO: renamed from: w1, reason: from getter */
    public final m getOkHttpSettings() {
        return this.okHttpSettings;
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\tJ'\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lse/f$d;", "Lse/h$c;", "Lkotlin/Function0;", "Lqc/E;", "Lse/h;", "reader", "<init>", "(Lse/f;Lse/h;)V", "s", "()V", "", "inFinished", "", "streamId", "Lze/g;", "source", "length", "o", "(ZILze/g;I)V", "associatedStreamId", "", "Lse/c;", "headerBlock", "c", "(ZIILjava/util/List;)V", "Lse/b;", "errorCode", "a", "(ILse/b;)V", "clearPrevious", "Lse/m;", "settings", "q", "(ZLse/m;)V", "r", "b", "ack", "payload1", "payload2", "i", "(ZII)V", "lastGoodStreamId", "Lze/h;", "debugData", "d", "(ILse/b;Lze/h;)V", "", "windowSizeIncrement", "h", "(IJ)V", "streamDependency", "weight", "exclusive", "m", "(IIIZ)V", "promisedStreamId", "requestHeaders", "p", "(IILjava/util/List;)V", "Lse/h;", "getReader$okhttp", "()Lse/h;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class d implements se.h.c, Fc.a<E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final se.h reader;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ f f46470u;

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class a extends oe.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f46471e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ C f46472f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, f fVar, C c10) {
                super(str, z10);
                this.f46471e = fVar;
                this.f46472f = c10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // oe.a
            public long f() {
                this.f46471e.getListener().a(this.f46471e, (m) this.f46472f.f38641q);
                return -1L;
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class b extends oe.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f46473e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ se.i f46474f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, f fVar, se.i iVar) {
                super(str, z10);
                this.f46473e = fVar;
                this.f46474f = iVar;
            }

            @Override // oe.a
            public long f() {
                try {
                    this.f46473e.getListener().b(this.f46474f);
                    return -1L;
                } catch (IOException e10) {
                    ue.j.INSTANCE.g().k("Http2Connection.Listener failure for " + this.f46473e.getConnectionName(), 4, e10);
                    try {
                        this.f46474f.d(se.b.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class c extends oe.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f46475e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f46476f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f46477g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, f fVar, int i10, int i11) {
                super(str, z10);
                this.f46475e = fVar;
                this.f46476f = i10;
                this.f46477g = i11;
            }

            @Override // oe.a
            public long f() {
                this.f46475e.g2(true, this.f46476f, this.f46477g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: se.f$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class C0532d extends oe.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f46478e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f46479f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ m f46480g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0532d(String str, boolean z10, d dVar, boolean z11, m mVar) {
                super(str, z10);
                this.f46478e = dVar;
                this.f46479f = z11;
                this.f46480g = mVar;
            }

            @Override // oe.a
            public long f() {
                this.f46478e.r(this.f46479f, this.f46480g);
                return -1L;
            }
        }

        public d(f fVar, se.h reader) {
            kotlin.jvm.internal.l.g(reader, "reader");
            this.f46470u = fVar;
            this.reader = reader;
        }

        @Override // se.h.c
        public void a(int streamId, se.b errorCode) {
            kotlin.jvm.internal.l.g(errorCode, "errorCode");
            if (this.f46470u.V1(streamId)) {
                this.f46470u.U1(streamId, errorCode);
                return;
            }
            se.i iVarW1 = this.f46470u.W1(streamId);
            if (iVarW1 != null) {
                iVarW1.y(errorCode);
            }
        }

        @Override // se.h.c
        public void c(boolean inFinished, int streamId, int associatedStreamId, List<se.c> headerBlock) {
            kotlin.jvm.internal.l.g(headerBlock, "headerBlock");
            if (this.f46470u.V1(streamId)) {
                this.f46470u.S1(streamId, headerBlock, inFinished);
                return;
            }
            f fVar = this.f46470u;
            synchronized (fVar) {
                se.i iVarK1 = fVar.K1(streamId);
                if (iVarK1 != null) {
                    E e10 = E.f45250a;
                    iVarK1.x(le.e.Q(headerBlock), inFinished);
                    return;
                }
                if (fVar.isShutdown) {
                    return;
                }
                if (streamId <= fVar.getLastGoodStreamId()) {
                    return;
                }
                if (streamId % 2 == fVar.getNextStreamId() % 2) {
                    return;
                }
                se.i iVar = new se.i(streamId, fVar, false, inFinished, le.e.Q(headerBlock));
                fVar.Y1(streamId);
                fVar.L1().put(Integer.valueOf(streamId), iVar);
                fVar.taskRunner.i().i(new b(fVar.getConnectionName() + '[' + streamId + "] onStream", true, fVar, iVar), 0L);
            }
        }

        @Override // se.h.c
        public void d(int lastGoodStreamId, se.b errorCode, C3376h debugData) {
            int i10;
            Object[] array;
            kotlin.jvm.internal.l.g(errorCode, "errorCode");
            kotlin.jvm.internal.l.g(debugData, "debugData");
            debugData.I();
            f fVar = this.f46470u;
            synchronized (fVar) {
                array = fVar.L1().values().toArray(new se.i[0]);
                fVar.isShutdown = true;
                E e10 = E.f45250a;
            }
            for (se.i iVar : (se.i[]) array) {
                if (iVar.getId() > lastGoodStreamId && iVar.t()) {
                    iVar.y(se.b.REFUSED_STREAM);
                    this.f46470u.W1(iVar.getId());
                }
            }
        }

        @Override // se.h.c
        public void h(int streamId, long windowSizeIncrement) {
            if (streamId == 0) {
                f fVar = this.f46470u;
                synchronized (fVar) {
                    fVar.writeBytesMaximum = fVar.getWriteBytesMaximum() + windowSizeIncrement;
                    kotlin.jvm.internal.l.e(fVar, "null cannot be cast to non-null type java.lang.Object");
                    fVar.notifyAll();
                    E e10 = E.f45250a;
                }
                return;
            }
            se.i iVarK1 = this.f46470u.K1(streamId);
            if (iVarK1 != null) {
                synchronized (iVarK1) {
                    iVarK1.a(windowSizeIncrement);
                    E e11 = E.f45250a;
                }
            }
        }

        @Override // se.h.c
        public void i(boolean ack, int payload1, int payload2) {
            if (!ack) {
                this.f46470u.writerQueue.i(new c(this.f46470u.getConnectionName() + " ping", true, this.f46470u, payload1, payload2), 0L);
                return;
            }
            f fVar = this.f46470u;
            synchronized (fVar) {
                try {
                    if (payload1 == 1) {
                        fVar.intervalPongsReceived++;
                    } else if (payload1 != 2) {
                        if (payload1 == 3) {
                            fVar.awaitPongsReceived++;
                            kotlin.jvm.internal.l.e(fVar, "null cannot be cast to non-null type java.lang.Object");
                            fVar.notifyAll();
                        }
                        E e10 = E.f45250a;
                    } else {
                        fVar.degradedPongsReceived++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ E invoke() throws Throwable {
            s();
            return E.f45250a;
        }

        @Override // se.h.c
        public void o(boolean inFinished, int streamId, InterfaceC3375g source, int length) {
            kotlin.jvm.internal.l.g(source, "source");
            if (this.f46470u.V1(streamId)) {
                this.f46470u.R1(streamId, source, length, inFinished);
                return;
            }
            se.i iVarK1 = this.f46470u.K1(streamId);
            if (iVarK1 == null) {
                this.f46470u.i2(streamId, se.b.PROTOCOL_ERROR);
                long j10 = length;
                this.f46470u.d2(j10);
                source.skip(j10);
                return;
            }
            iVarK1.w(source, length);
            if (inFinished) {
                iVarK1.x(le.e.f39772b, true);
            }
        }

        @Override // se.h.c
        public void p(int streamId, int promisedStreamId, List<se.c> requestHeaders) {
            kotlin.jvm.internal.l.g(requestHeaders, "requestHeaders");
            this.f46470u.T1(promisedStreamId, requestHeaders);
        }

        @Override // se.h.c
        public void q(boolean clearPrevious, m settings) {
            kotlin.jvm.internal.l.g(settings, "settings");
            this.f46470u.writerQueue.i(new C0532d(this.f46470u.getConnectionName() + " applyAndAckSettings", true, this, clearPrevious, settings), 0L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, se.m] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void r(boolean clearPrevious, m settings) {
            ?? r13;
            long jC;
            int i10;
            se.i[] iVarArr;
            kotlin.jvm.internal.l.g(settings, "settings");
            C c10 = new C();
            se.j writer = this.f46470u.getWriter();
            f fVar = this.f46470u;
            synchronized (writer) {
                synchronized (fVar) {
                    try {
                        m peerSettings = fVar.getPeerSettings();
                        if (clearPrevious) {
                            r13 = settings;
                        } else {
                            m mVar = new m();
                            mVar.g(peerSettings);
                            mVar.g(settings);
                            r13 = mVar;
                        }
                        c10.f38641q = r13;
                        jC = ((long) r13.c()) - ((long) peerSettings.c());
                        iVarArr = (jC == 0 || fVar.L1().isEmpty()) ? null : (se.i[]) fVar.L1().values().toArray(new se.i[0]);
                        fVar.Z1((m) c10.f38641q);
                        fVar.settingsListenerQueue.i(new a(fVar.getConnectionName() + " onSettings", true, fVar, c10), 0L);
                        E e10 = E.f45250a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    fVar.getWriter().b((m) c10.f38641q);
                } catch (IOException e11) {
                    fVar.Y0(e11);
                }
                E e12 = E.f45250a;
            }
            if (iVarArr != null) {
                for (se.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.a(jC);
                        E e13 = E.f45250a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [se.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, se.h] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void s() throws Throwable {
            se.b bVar;
            se.b bVar2 = se.b.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                try {
                    this.reader.p(this);
                    while (this.reader.c(false, this)) {
                    }
                    se.b bVar3 = se.b.NO_ERROR;
                    try {
                        this.f46470u.V0(bVar3, se.b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e11) {
                        e10 = e11;
                        se.b bVar4 = se.b.PROTOCOL_ERROR;
                        f fVar = this.f46470u;
                        fVar.V0(bVar4, bVar4, e10);
                        bVar = fVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f46470u.V0(bVar, bVar2, e10);
                    le.e.m(this.reader);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                this.f46470u.V0(bVar, bVar2, e10);
                le.e.m(this.reader);
                throw th;
            }
            bVar2 = this.reader;
            le.e.m(bVar2);
        }

        @Override // se.h.c
        public void b() {
        }

        @Override // se.h.c
        public void m(int streamId, int streamDependency, int weight, boolean exclusive) {
        }
    }
}
