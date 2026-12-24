package p365xa;

import android.content.Context;
import android.os.Build;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.LogEvent;
import app.notifee.core.event.NotificationEvent;
import com.playstation.pushcluster.PushClusterModule;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.I;
import kotlin.jvm.internal.l;
import p017ae.C1340x;
import p017ae.InterfaceC1336v;
import p063db.q;
import p262qc.E;
import p262qc.n;
import p262qc.o;
import p262qc.p;
import p262qc.t;
import p277rc.C3181o;

/* JADX INFO: compiled from: PushCluster.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003F{DB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b.\u0010-J\u0018\u0010/\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tH\u0086@¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b1\u0010\u000eJ-\u00105\u001a\u0002042\u0006\u00102\u001a\u00020\u00102\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b7\u0010\u000eJ\u0015\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0018\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<H\u0086@¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010(R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010:R\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0016\u0010R\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010:R\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001e\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0018\u0010_\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020*0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bI\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0011\u0010s\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0011\u0010u\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bt\u0010\u001bR$\u0010z\u001a\u00020\u00162\u0006\u0010v\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010r\"\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lxa/z;", "Ldb/e;", "<init>", "()V", "Lqc/E;", "K", "S", "o0", "r0", "", "error", "R", "(Ljava/lang/String;)Ljava/lang/String;", "B", "(Lwc/d;)Ljava/lang/Object;", "accountId", "", "awaitTransition", "b0", "(Ljava/lang/String;ZLwc/d;)Ljava/lang/Object;", "d0", "D", "", "connectionStateToExit", "s0", "(ILwc/d;)Ljava/lang/Object;", "T", "()Ljava/lang/String;", "apiName", "returnCode", "F", "(Ljava/lang/String;I)Ljava/lang/String;", "errorMessage", "severity", "W", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeTelemetryEventEmitter", "J", "(Landroid/content/Context;Lcom/playstation/telemetry/NativeTelemetryEventEmitter;)V", "Lcom/playstation/pushcluster/a;", "listener", "A", "(Lcom/playstation/pushcluster/a;)Z", "V", "a0", "(Ljava/lang/String;Lwc/d;)Ljava/lang/Object;", "p0", "success", "errorCode", "Lxa/c;", "Q", "(ZLjava/lang/String;Ljava/lang/String;)Lxa/c;", "q0", "Lxa/z$c;", "runningMode", "Z", "(Lxa/z$c;)V", "Ldb/j;", "keepAliveStatusType", "C", "(Ldb/j;Lwc/d;)Ljava/lang/Object;", "message", "onReceiveMessage", "(Ljava/lang/String;)V", "", "b", "REQUEST_TIMEOUT", "c", "Lxa/z$c;", "d", "I", "nextTransactionId", "e", "isWebSocketInitialized", "f", "Ljava/lang/String;", "appVersion", "g", "h", "startRequested", "", "i", "Ljava/lang/Object;", "connectionLock", "Lae/v;", "j", "Lae/v;", "connectionAttempt", "k", "pendingDisconnect", "l", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeTelemetryEmitter", "", "m", "Ljava/util/Set;", "listeners", "Lxa/z$a;", "n", "Lxa/z$a;", "pushConnectionListener", "Lxa/b;", "o", "Lkotlin/Lazy;", "()Lxa/b;", "mockWebSocketTransitionCoordinator", "Ljava/util/Timer;", "p", "Ljava/util/Timer;", "sessionTimeoutTimer", "G", "()I", "connectionState", "H", "connectionStatus", "value", "getFakePushDropRate", "Y", "(I)V", "fakePushDropRate", "a", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z extends p063db.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static int nextTransactionId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static boolean isWebSocketInitialized;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static volatile boolean startRequested;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static InterfaceC1336v<E> connectionAttempt;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static InterfaceC1336v<E> pendingDisconnect;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static NativeTelemetryEventEmitter nativeTelemetryEmitter;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final a pushConnectionListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final Lazy mockWebSocketTransitionCoordinator;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static Timer sessionTimeoutTimer;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f49604a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long REQUEST_TIMEOUT = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static c runningMode = c.IDLE;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static String appVersion = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static String accountId = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final Object connectionLock = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final Set<com.playstation.pushcluster.a> listeners = new LinkedHashSet();

    /* JADX INFO: compiled from: PushCluster.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\b0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R8\u00105\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b\u0012\u0004\u0012\u00020201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lxa/z$a;", "Ldb/d;", "<init>", "()V", "", "tranId", "", "returnCode", "Lqc/E;", "n", "(Ljava/lang/String;I)V", "Lkotlin/Function1;", "callback", "o", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "onConnected", "", "error", "onConnectionFailed", "(Ljava/lang/Throwable;)V", "c", "statusCode", "", "a", "(ILjava/lang/Throwable;)Z", "retryInterval", "d", "(ILjava/lang/String;I)V", "b", "Lkotlin/Function0;", "LFc/a;", "getOnConnectedCallback", "()LFc/a;", "p", "(LFc/a;)V", "onConnectedCallback", "Lkotlin/jvm/functions/Function1;", "getOnConnectionFailedCallback", "()Lkotlin/jvm/functions/Function1;", "q", "(Lkotlin/jvm/functions/Function1;)V", "onConnectionFailedCallback", "getOnDisconnectedCallback", "r", "onDisconnectedCallback", "getOnStatusChangedCallback", "s", "onStatusChangedCallback", "", "Lqc/n;", "Ljava/util/TimerTask;", "e", "Ljava/util/Map;", "callbacks", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements p063db.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private volatile Fc.a<E> onConnectedCallback = new Fc.a() { // from class: xa.v
            @Override // Fc.a
            public final Object invoke() {
                return z.a.j();
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private volatile Function1<? super Throwable, E> onConnectionFailedCallback = new Function1() { // from class: xa.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.a.k((Throwable) obj);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private volatile Function1<? super Throwable, E> onDisconnectedCallback = new Function1() { // from class: xa.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.a.l((Throwable) obj);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private volatile Fc.a<E> onStatusChangedCallback = new Fc.a() { // from class: xa.y
            @Override // Fc.a
            public final Object invoke() {
                return z.a.m();
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Map<String, n<Function1<Integer, E>, TimerTask>> callbacks = new LinkedHashMap();

        /* JADX INFO: renamed from: xa.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Timer.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"xa/z$a$a", "Ljava/util/TimerTask;", "Lqc/E;", "run", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0582a extends TimerTask {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ String f49625q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ a f49626u;

            public C0582a(String str, a aVar) {
                this.f49625q = str;
                this.f49626u = aVar;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                b.f49627a.a("timeout. tranId: " + this.f49625q);
                this.f49626u.n(this.f49625q, -1);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E j() {
            return E.f45250a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E k(Throwable th) {
            l.g(th, "<unused var>");
            return E.f45250a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E l(Throwable th) {
            return E.f45250a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E m() {
            return E.f45250a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void n(String tranId, int returnCode) {
            Function1 function1;
            synchronized (this) {
                n nVar = (n) I.d(this.callbacks).remove(tranId);
                if (nVar != null) {
                    function1 = (Function1) nVar.a();
                    ((TimerTask) nVar.b()).cancel();
                } else {
                    function1 = null;
                }
            }
            if (function1 != null) {
                function1.invoke(Integer.valueOf(returnCode));
            }
        }

        @Override // p063db.d
        public boolean a(int statusCode, Throwable error) {
            b.f49627a.a("shouldTryReconnect called. statusCode: " + statusCode + ", error: " + error);
            return z.startRequested;
        }

        @Override // p063db.d
        public void b(int retryInterval, String tranId, int returnCode) {
            b.f49627a.a("onChangeKeepAliveStatusType called. tranId:" + tranId + ", returnCode:" + returnCode);
            n(tranId, returnCode);
        }

        @Override // p063db.d
        public void c(Throwable error) {
            b.f49627a.a("onDisconnected called. " + error);
            this.onStatusChangedCallback.invoke();
            this.onDisconnectedCallback.invoke(error);
        }

        @Override // p063db.d
        public void d(int retryInterval, String tranId, int returnCode) {
            b.f49627a.a("onChangeUserStatus called. tranId:" + tranId + ", returnCode:" + returnCode);
            n(tranId, returnCode);
        }

        public final void o(String tranId, Function1<? super Integer, E> callback) {
            l.g(tranId, "tranId");
            l.g(callback, "callback");
            b.f49627a.a("setCallback in. tranId:" + tranId);
            Timer timer = new Timer();
            long j10 = z.REQUEST_TIMEOUT;
            C0582a c0582a = new C0582a(tranId, this);
            timer.schedule(c0582a, j10);
            synchronized (this) {
                this.callbacks.put(tranId, new n<>(callback, c0582a));
                E e10 = E.f45250a;
            }
        }

        @Override // p063db.d
        public void onConnected() {
            b.f49627a.a("onConnected called.");
            this.onStatusChangedCallback.invoke();
            this.onConnectedCallback.invoke();
            z.f49604a.D();
        }

        @Override // p063db.d
        public void onConnectionFailed(Throwable error) {
            l.g(error, "error");
            b.f49627a.a("onConnectionFailed called. " + error);
            this.onStatusChangedCallback.invoke();
            this.onConnectionFailedCallback.invoke(error);
        }

        public final void p(Fc.a<E> aVar) {
            l.g(aVar, "<set-?>");
            this.onConnectedCallback = aVar;
        }

        public final void q(Function1<? super Throwable, E> function1) {
            l.g(function1, "<set-?>");
            this.onConnectionFailedCallback = function1;
        }

        public final void r(Function1<? super Throwable, E> function1) {
            l.g(function1, "<set-?>");
            this.onDisconnectedCallback = function1;
        }

        public final void s(Fc.a<E> aVar) {
            l.g(aVar, "<set-?>");
            this.onStatusChangedCallback = aVar;
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lxa/z$b;", "", "<init>", "()V", "", "message", "Lqc/E;", "a", "(Ljava/lang/String;)V", "b", "Ljava/lang/String;", "TAG", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f49627a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG = PushClusterModule.NAME;

        private b() {
        }

        public final void a(String message) {
            l.g(message, "message");
        }

        public final void b(String message) {
            l.g(message, "message");
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lxa/z$c;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum c {
        IDLE,
        PARTY;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f49632w = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49633a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.PARTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f49633a = iArr;
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function1<Integer, E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p352wc.d<E> f49634q;

        /* JADX WARN: Multi-variable type inference failed */
        e(p352wc.d<? super E> dVar) {
            this.f49634q = dVar;
        }

        public final void a(int i10) {
            b.f49627a.a("returnCode: " + i10);
            z zVar = z.f49604a;
            String strF = zVar.F("changeKeepAliveStatusType", i10);
            z.X(zVar, strF, Integer.valueOf(i10), null, 4, null);
            if (i10 == 0) {
                p352wc.d<E> dVar = this.f49634q;
                o.Companion companion = o.INSTANCE;
                dVar.resumeWith(o.b(E.f45250a));
            } else {
                p352wc.d<E> dVar2 = this.f49634q;
                o.Companion companion2 = o.INSTANCE;
                dVar2.resumeWith(o.b(p.a(new B(A.NETWORK, strF))));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(Integer num) {
            a(num.intValue());
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.pushcluster.PushCluster$mockWebSocketTransitionCoordinator$2$3", f = "PushCluster.kt", l = {180}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function1<p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f49635q;

        f(p352wc.d<? super f> dVar) {
            super(1, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p352wc.d<? super E> dVar) {
            return ((f) create(dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(p352wc.d<?> dVar) {
            return new f(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f49635q;
            if (i10 == 0) {
                p.b(obj);
                z zVar = z.f49604a;
                this.f49635q = 1;
                if (zVar.p0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.b(obj);
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.pushcluster.PushCluster$mockWebSocketTransitionCoordinator$2$4", f = "PushCluster.kt", l = {181}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function1<p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f49636q;

        g(p352wc.d<? super g> dVar) {
            super(1, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p352wc.d<? super E> dVar) {
            return ((g) create(dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(p352wc.d<?> dVar) {
            return new g(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f49636q;
            if (i10 == 0) {
                p.b(obj);
                z zVar = z.f49604a;
                String str = z.accountId;
                this.f49636q = 1;
                if (z.c0(zVar, str, false, this, 2, null) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.b(obj);
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.pushcluster.PushCluster", f = "PushCluster.kt", l = {228, 234, 240, 251, 253, 254, 267}, m = "startConnection")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f49637q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f49638u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f49639v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f49640w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f49642y;

        h(p352wc.d<? super h> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f49640w = obj;
            this.f49642y |= Integer.MIN_VALUE;
            return z.this.b0(null, false, this);
        }
    }

    /* JADX INFO: compiled from: Timer.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"xa/z$i", "Ljava/util/TimerTask;", "Lqc/E;", "run", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class i extends TimerTask {
        public i() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            cancel();
            b.f49627a.a("session timeout");
            Iterator it = z.listeners.iterator();
            while (it.hasNext()) {
                ((com.playstation.pushcluster.a) it.next()).onSessionTimeoutTimerExpired();
            }
            z.sessionTimeoutTimer = null;
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.pushcluster.PushCluster", f = "PushCluster.kt", l = {350, 355, 378}, m = "stop")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f49644q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f49645u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f49647w;

        j(p352wc.d<? super j> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f49645u = obj;
            this.f49647w |= Integer.MIN_VALUE;
            return z.this.p0(this);
        }
    }

    /* JADX INFO: compiled from: PushCluster.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.pushcluster.PushCluster", f = "PushCluster.kt", l = {481}, m = "waitStatusChangesFrom")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f49648q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f49649u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f49650v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f49651w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f49653y;

        k(p352wc.d<? super k> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f49651w = obj;
            this.f49653y |= Integer.MIN_VALUE;
            return z.this.s0(0, this);
        }
    }

    static {
        a aVar = new a();
        aVar.s(new Fc.a() { // from class: xa.e
            @Override // Fc.a
            public final Object invoke() {
                return z.U();
            }
        });
        pushConnectionListener = aVar;
        mockWebSocketTransitionCoordinator = p262qc.h.a(new Fc.a() { // from class: xa.m
            @Override // Fc.a
            public final Object invoke() {
                return z.L();
            }
        });
    }

    private z() {
    }

    private final Object B(p352wc.d<? super E> dVar) {
        Object objA = I().a(dVar);
        return objA == p367xc.b.e() ? objA : E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        if (accountId.length() == 0) {
            return;
        }
        try {
            String strT = T();
            p063db.f.n().f(accountId, q.ACTIVE, strT);
            pushConnectionListener.o(strT, new Function1() { // from class: xa.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return z.E(((Integer) obj).intValue());
                }
            });
        } catch (Exception e10) {
            b.f49627a.a("WARNING: " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E E(int i10) {
        b.f49627a.a("returnCode: " + i10);
        if (i10 != 0) {
            z zVar = f49604a;
            X(zVar, zVar.F("changeUserStatus", i10), Integer.valueOf(i10), null, 4, null);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String F(String apiName, int returnCode) {
        if (returnCode == 0) {
            return apiName + " succeeded";
        }
        return apiName + " failed " + (returnCode == -1 ? "by timeout" : "with errorCode");
    }

    private final C3312b I() {
        return (C3312b) mockWebSocketTransitionCoordinator.getValue();
    }

    private final void K() {
        if (isWebSocketInitialized) {
            return;
        }
        b bVar = b.f49627a;
        String str = appVersion;
        String str2 = Build.VERSION.RELEASE;
        bVar.a("appVersion: " + str + ", osVersion: " + str2);
        p063db.f.n().p(new p063db.h(C3314d.class, appVersion, str2, 30000, p063db.j.IDLE));
        p063db.f.n().d(C3181o.l(), this);
        isWebSocketInitialized = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3312b L() {
        return new C3312b(new Fc.a() { // from class: xa.n
            @Override // Fc.a
            public final Object invoke() {
                return Boolean.valueOf(z.M());
            }
        }, new Fc.a() { // from class: xa.o
            @Override // Fc.a
            public final Object invoke() {
                return Boolean.valueOf(z.N());
            }
        }, new f(null), new g(null), new Fc.a() { // from class: xa.p
            @Override // Fc.a
            public final Object invoke() {
                return z.O();
            }
        }, new Fc.p() { // from class: xa.q
            @Override // Fc.p
            public final Object j(Object obj, Object obj2, Object obj3) {
                return z.P(((Boolean) obj).booleanValue(), (String) obj2, (String) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M() {
        return f49604a.G() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N() {
        return startRequested;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E O() {
        f49604a.S();
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MockWebSocketTransitionResult P(boolean z10, String str, String str2) {
        return f49604a.Q(z10, str, str2);
    }

    private final String R(String error) {
        return new Zd.j("ssl=[0-z]+:").c(String.valueOf(error), "ssl=omitted:");
    }

    private final void S() {
        Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            ((com.playstation.pushcluster.a) it.next()).onConnectionStatusChanged();
        }
    }

    private final String T() {
        int i10 = nextTransactionId;
        nextTransactionId = i10 + 1;
        return String.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E U() {
        f49604a.S();
        return E.f45250a;
    }

    private final void W(String errorMessage, Integer returnCode, String severity) {
        String str = errorMessage + ", runningMode:" + runningMode;
        Integer num = (returnCode == null || returnCode.intValue() == -1) ? null : returnCode;
        if (severity == null) {
            if (returnCode != null && returnCode.intValue() == 0) {
                severity = LogEvent.LEVEL_INFO;
            } else {
                severity = runningMode == c.IDLE ? "normal" : "major";
            }
        }
        NativeTelemetryEventEmitter nativeTelemetryEventEmitter = nativeTelemetryEmitter;
        if (nativeTelemetryEventEmitter != null) {
            Map<String, Object> mapM = p277rc.I.m(t.a("apiUrl", "pushcl"), t.a("httpRequestMethod", ""), t.a("httpErrorCode", 0), t.a("errorType", "Connectivity"), t.a("errorMessage", str), t.a("severity", severity), t.a("mobileFeatureArea", "core"), t.a("testCaseId", ZonedDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"))));
            if (num != null) {
                mapM.put("psnErrorCode", String.valueOf(num.intValue()));
            }
            nativeTelemetryEventEmitter.sendNetworkError(mapM);
        }
    }

    static /* synthetic */ void X(z zVar, String str, Integer num, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        zVar.W(str, num, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:57:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0112  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143  */
    /* JADX WARN: Code duplicated, block: B:76:0x0146  */
    /* JADX WARN: Code duplicated, block: B:78:0x0150  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object b0(String str, boolean z10, p352wc.d<? super E> dVar) throws B {
        h hVar;
        boolean z11;
        String str2;
        z zVar;
        z zVar2;
        InterfaceC1336v<E> interfaceC1336v;
        int iG;
        z zVar3;
        boolean z12;
        if (dVar instanceof h) {
            hVar = (h) dVar;
            int i10 = hVar.f49642y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f49642y = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(dVar);
            }
        } else {
            hVar = new h(dVar);
        }
        Object obj = hVar.f49640w;
        Object objE = p367xc.b.e();
        switch (hVar.f49642y) {
            case 0:
                p.b(obj);
                if (z10) {
                    hVar.f49637q = this;
                    hVar.f49638u = str;
                    hVar.f49639v = z10;
                    hVar.f49642y = 1;
                    if (B(hVar) == objE) {
                        return objE;
                    }
                    zVar2 = this;
                    z11 = z10;
                    str2 = str;
                    zVar = zVar2;
                } else {
                    z11 = z10;
                    str2 = str;
                    zVar = this;
                }
                b.f49627a.a("connectionState: " + zVar.G());
                accountId = str2;
                startRequested = true;
                synchronized (connectionLock) {
                    interfaceC1336v = connectionAttempt;
                }
                if (interfaceC1336v != null) {
                    hVar.f49637q = null;
                    hVar.f49638u = null;
                    hVar.f49642y = 2;
                    if (interfaceC1336v.T(hVar) == objE) {
                        return objE;
                    }
                    return E.f45250a;
                }
                iG = zVar.G();
                if (iG != 1) {
                    return E.f45250a;
                }
                if (iG != 2) {
                    if (iG != 3) {
                        zVar.G();
                        hVar.f49637q = null;
                        hVar.f49638u = null;
                        hVar.f49642y = 7;
                        if (zVar.d0(hVar) == objE) {
                            return objE;
                        }
                        return E.f45250a;
                    }
                    hVar.f49637q = zVar;
                    hVar.f49638u = null;
                    hVar.f49642y = 3;
                    if (zVar.s0(3, hVar) == objE) {
                        return objE;
                    }
                    if (zVar.G() == 1) {
                        return E.f45250a;
                    }
                    throw new B(A.INVALID_SEQUENCE, "start during connecting");
                }
                hVar.f49637q = zVar;
                hVar.f49638u = str2;
                hVar.f49639v = z11;
                hVar.f49642y = 4;
                if (zVar.s0(2, hVar) == objE) {
                    return objE;
                }
                zVar3 = zVar;
                z12 = z11;
                if (zVar3.G() != 0) {
                    if (zVar3.G() == 1) {
                        return E.f45250a;
                    }
                    throw new B(A.INVALID_SEQUENCE, "start during disconnecting");
                }
                if (z12) {
                    hVar.f49637q = zVar3;
                    hVar.f49638u = str2;
                    hVar.f49639v = z12;
                    hVar.f49642y = 5;
                    if (zVar3.B(hVar) == objE) {
                        return objE;
                    }
                }
                hVar.f49637q = null;
                hVar.f49638u = null;
                hVar.f49642y = 6;
                if (zVar3.b0(str2, z12, hVar) == objE) {
                    return objE;
                }
                return E.f45250a;
            case 1:
                z10 = hVar.f49639v;
                str = (String) hVar.f49638u;
                zVar2 = (z) hVar.f49637q;
                p.b(obj);
                z11 = z10;
                str2 = str;
                zVar = zVar2;
                b.f49627a.a("connectionState: " + zVar.G());
                accountId = str2;
                startRequested = true;
                synchronized (connectionLock) {
                    interfaceC1336v = connectionAttempt;
                    if (interfaceC1336v != null) {
                        hVar.f49637q = null;
                        hVar.f49638u = null;
                        hVar.f49642y = 2;
                        if (interfaceC1336v.T(hVar) == objE) {
                            return objE;
                        }
                        return E.f45250a;
                    }
                    iG = zVar.G();
                    if (iG != 1) {
                        return E.f45250a;
                    }
                    if (iG != 2) {
                        if (iG != 3) {
                            zVar.G();
                            hVar.f49637q = null;
                            hVar.f49638u = null;
                            hVar.f49642y = 7;
                            if (zVar.d0(hVar) == objE) {
                                return objE;
                            }
                            return E.f45250a;
                        }
                        hVar.f49637q = zVar;
                        hVar.f49638u = null;
                        hVar.f49642y = 3;
                        if (zVar.s0(3, hVar) == objE) {
                            return objE;
                        }
                        if (zVar.G() == 1) {
                            return E.f45250a;
                        }
                        throw new B(A.INVALID_SEQUENCE, "start during connecting");
                    }
                    hVar.f49637q = zVar;
                    hVar.f49638u = str2;
                    hVar.f49639v = z11;
                    hVar.f49642y = 4;
                    if (zVar.s0(2, hVar) == objE) {
                        return objE;
                    }
                    zVar3 = zVar;
                    z12 = z11;
                    if (zVar3.G() != 0) {
                        if (zVar3.G() == 1) {
                            return E.f45250a;
                        }
                        throw new B(A.INVALID_SEQUENCE, "start during disconnecting");
                    }
                    if (z12) {
                        hVar.f49637q = zVar3;
                        hVar.f49638u = str2;
                        hVar.f49639v = z12;
                        hVar.f49642y = 5;
                        if (zVar3.B(hVar) == objE) {
                            return objE;
                        }
                    }
                    hVar.f49637q = null;
                    hVar.f49638u = null;
                    hVar.f49642y = 6;
                    if (zVar3.b0(str2, z12, hVar) == objE) {
                        return objE;
                    }
                    return E.f45250a;
                }
            case 2:
                p.b(obj);
                return E.f45250a;
            case 3:
                zVar = (z) hVar.f49637q;
                p.b(obj);
                if (zVar.G() == 1) {
                    return E.f45250a;
                }
                throw new B(A.INVALID_SEQUENCE, "start during connecting");
            case 4:
                z12 = hVar.f49639v;
                str2 = (String) hVar.f49638u;
                zVar3 = (z) hVar.f49637q;
                p.b(obj);
                if (zVar3.G() != 0) {
                    if (zVar3.G() == 1) {
                        return E.f45250a;
                    }
                    throw new B(A.INVALID_SEQUENCE, "start during disconnecting");
                }
                if (z12) {
                    hVar.f49637q = zVar3;
                    hVar.f49638u = str2;
                    hVar.f49639v = z12;
                    hVar.f49642y = 5;
                    if (zVar3.B(hVar) == objE) {
                        return objE;
                    }
                }
                hVar.f49637q = null;
                hVar.f49638u = null;
                hVar.f49642y = 6;
                if (zVar3.b0(str2, z12, hVar) == objE) {
                    return objE;
                }
                return E.f45250a;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                z12 = hVar.f49639v;
                str2 = (String) hVar.f49638u;
                zVar3 = (z) hVar.f49637q;
                p.b(obj);
                hVar.f49637q = null;
                hVar.f49638u = null;
                hVar.f49642y = 6;
                if (zVar3.b0(str2, z12, hVar) == objE) {
                    return objE;
                }
                return E.f45250a;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                p.b(obj);
                return E.f45250a;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                p.b(obj);
                return E.f45250a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object c0(z zVar, String str, boolean z10, p352wc.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return zVar.b0(str, z10, dVar);
    }

    private final Object d0(p352wc.d<? super E> dVar) {
        final InterfaceC1336v<E> interfaceC1336vB = C1340x.b(null, 1, null);
        synchronized (connectionLock) {
            connectionAttempt = interfaceC1336vB;
            E e10 = E.f45250a;
        }
        try {
            K();
            a aVar = pushConnectionListener;
            aVar.p(new Fc.a() { // from class: xa.r
                @Override // Fc.a
                public final Object invoke() {
                    return z.e0(interfaceC1336vB);
                }
            });
            aVar.q(new Function1() { // from class: xa.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return z.h0(interfaceC1336vB, (Throwable) obj);
                }
            });
            aVar.r(new Function1() { // from class: xa.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return z.k0((Throwable) obj);
                }
            });
            p063db.f.n().r(aVar);
            S();
        } catch (Exception e11) {
            synchronized (connectionLock) {
                try {
                    if (connectionAttempt == interfaceC1336vB) {
                        connectionAttempt = null;
                    }
                    E e12 = E.f45250a;
                    b.f49627a.b(e11.toString());
                    S();
                    interfaceC1336vB.b1(e11);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Object objT = interfaceC1336vB.T(dVar);
        return objT == p367xc.b.e() ? objT : E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E e0(InterfaceC1336v interfaceC1336v) {
        E e10 = E.f45250a;
        if (interfaceC1336v.d1(e10)) {
            synchronized (connectionLock) {
                if (connectionAttempt == interfaceC1336v) {
                    connectionAttempt = null;
                }
            }
            a aVar = pushConnectionListener;
            aVar.p(new Fc.a() { // from class: xa.u
                @Override // Fc.a
                public final Object invoke() {
                    return z.f0();
                }
            });
            aVar.q(new Function1() { // from class: xa.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return z.g0((Throwable) obj);
                }
            });
        }
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E f0() {
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E g0(Throwable it) {
        l.g(it, "it");
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E h0(InterfaceC1336v interfaceC1336v, Throwable error) {
        l.g(error, "error");
        if (interfaceC1336v.b1(error)) {
            synchronized (connectionLock) {
                try {
                    if (connectionAttempt == interfaceC1336v) {
                        connectionAttempt = null;
                    }
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            a aVar = pushConnectionListener;
            aVar.p(new Fc.a() { // from class: xa.j
                @Override // Fc.a
                public final Object invoke() {
                    return z.i0();
                }
            });
            aVar.q(new Function1() { // from class: xa.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return z.j0((Throwable) obj);
                }
            });
            z zVar = f49604a;
            String strR = zVar.R(error.getMessage());
            if (error instanceof p063db.c) {
                p063db.c cVar = (p063db.c) error;
                strR = strR + ", statusCode=" + cVar.b() + ", errorCode=" + cVar.a();
            }
            X(zVar, "Connection failed: " + strR, null, null, 6, null);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E i0() {
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E j0(Throwable it) {
        l.g(it, "it");
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E k0(Throwable th) {
        InterfaceC1336v<E> interfaceC1336v;
        InterfaceC1336v<E> interfaceC1336v2;
        Object obj = connectionLock;
        synchronized (obj) {
            interfaceC1336v = pendingDisconnect;
            pendingDisconnect = null;
        }
        if (interfaceC1336v != null) {
            synchronized (obj) {
                interfaceC1336v2 = connectionAttempt;
                connectionAttempt = null;
            }
            if (interfaceC1336v2 != null) {
                interfaceC1336v2.b1(new CancellationException("Push Cluster connection stopped"));
            }
            a aVar = pushConnectionListener;
            aVar.p(new Fc.a() { // from class: xa.g
                @Override // Fc.a
                public final Object invoke() {
                    return z.l0();
                }
            });
            aVar.q(new Function1() { // from class: xa.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return z.m0((Throwable) obj2);
                }
            });
            interfaceC1336v.d1(E.f45250a);
        } else {
            z zVar = f49604a;
            zVar.W("Disconnected: " + zVar.R(th != null ? th.getMessage() : null), null, "normal");
            zVar.o0();
            pushConnectionListener.p(new Fc.a() { // from class: xa.i
                @Override // Fc.a
                public final Object invoke() {
                    return z.n0();
                }
            });
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E l0() {
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E m0(Throwable it) {
        l.g(it, "it");
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E n0() {
        b.f49627a.a("reconnected.");
        f49604a.r0();
        return E.f45250a;
    }

    private final void o0() {
        if (runningMode != c.IDLE && sessionTimeoutTimer == null) {
            long jO = p063db.f.n().o();
            b.f49627a.a("start SessionTimeoutTimer. serverPresenceTimeout = " + jO);
            Timer timerA = p337vc.b.a(null, false);
            timerA.schedule(new i(), jO, jO);
            sessionTimeoutTimer = timerA;
            E e10 = E.f45250a;
        }
    }

    private final void r0() {
        Timer timer = sessionTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            b.f49627a.a("SessionTimeoutTimer is stopped.");
            sessionTimeoutTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0056 -> B:21:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object s0(int r8, p352wc.d<? super p262qc.E> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof xa.z.k
            if (r0 == 0) goto L13
            r0 = r9
            xa.z$k r0 = (xa.z.k) r0
            int r1 = r0.f49653y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49653y = r1
            goto L18
        L13:
            xa.z$k r0 = new xa.z$k
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f49651w
            java.lang.Object r1 = p367xc.b.e()
            int r2 = r0.f49653y
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r8 = r0.f49650v
            int r2 = r0.f49649u
            java.lang.Object r4 = r0.f49648q
            xa.z r4 = (p365xa.z) r4
            p262qc.p.b(r9)
            goto L58
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            p262qc.p.b(r9)
            r9 = 300(0x12c, float:4.2E-43)
            r4 = r7
        L3f:
            int r2 = r4.G()
            if (r2 != r8) goto L60
            r0.f49648q = r4
            r0.f49649u = r8
            r0.f49650v = r9
            r0.f49653y = r3
            r5 = 100
            java.lang.Object r2 = p017ae.X.a(r5, r0)
            if (r2 != r1) goto L56
            return r1
        L56:
            r2 = r8
            r8 = r9
        L58:
            int r9 = r8 + (-1)
            if (r8 != 0) goto L5e
            r8 = r2
            goto L60
        L5e:
            r8 = r2
            goto L3f
        L60:
            xa.z$b r9 = xa.z.b.f49627a
            int r0 = r4.G()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "connectionState before:"
            r1.append(r2)
            r1.append(r8)
            java.lang.String r8 = ", after:"
            r1.append(r8)
            r1.append(r0)
            java.lang.String r8 = r1.toString()
            r9.a(r8)
            r4.S()
            qc.E r8 = p262qc.E.f45250a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p365xa.z.s0(int, wc.d):java.lang.Object");
    }

    public final boolean A(com.playstation.pushcluster.a listener) {
        l.g(listener, "listener");
        return listeners.add(listener);
    }

    public final Object C(p063db.j jVar, p352wc.d<? super E> dVar) throws Throwable {
        p352wc.i iVar = new p352wc.i(p367xc.b.c(dVar));
        b.f49627a.a("keepAliveStatusType: " + jVar);
        try {
            String strT = f49604a.T();
            p063db.f.n().e(jVar, strT);
            pushConnectionListener.o(strT, new e(iVar));
        } catch (Exception e10) {
            o.Companion companion = o.INSTANCE;
            iVar.resumeWith(o.b(p.a(e10)));
        }
        Object objA = iVar.a();
        if (objA == p367xc.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA == p367xc.b.e() ? objA : E.f45250a;
    }

    public final int G() {
        return p063db.f.n().l();
    }

    public final String H() {
        int iG = G();
        if (iG == 0) {
            return "disconnected";
        }
        if (iG == 1) {
            return "connected";
        }
        if (iG != 2) {
            return iG != 3 ? "unknown" : "connecting";
        }
        return "disconnecting";
    }

    public final void J(Context context, NativeTelemetryEventEmitter nativeTelemetryEventEmitter) {
        l.g(context, "context");
        l.g(nativeTelemetryEventEmitter, "nativeTelemetryEventEmitter");
        appVersion = new Ca.b(context).b();
        C3314d.Companion companion = C3314d.INSTANCE;
        companion.c(appVersion);
        companion.b(context.getApplicationInfo().loadLabel(context.getPackageManager()).toString());
        nativeTelemetryEmitter = nativeTelemetryEventEmitter;
    }

    public final MockWebSocketTransitionResult Q(boolean success, String errorCode, String errorMessage) {
        return new MockWebSocketTransitionResult(success, errorCode, errorMessage);
    }

    public final boolean V(com.playstation.pushcluster.a listener) {
        l.g(listener, "listener");
        return listeners.remove(listener);
    }

    public final void Y(int i10) {
        C3314d.INSTANCE.d(i10);
    }

    public final void Z(c runningMode2) {
        l.g(runningMode2, "runningMode");
        b.f49627a.a("runningMode = " + runningMode2);
        if (runningMode == runningMode2) {
            return;
        }
        runningMode = runningMode2;
        int i10 = d.f49633a[runningMode2.ordinal()];
        if (i10 == 1) {
            r0();
        } else if (i10 != 2) {
            throw new p262qc.l();
        }
    }

    public final Object a0(String str, p352wc.d<? super E> dVar) throws B {
        Object objB0 = b0(str, true, dVar);
        return objB0 == p367xc.b.e() ? objB0 : E.f45250a;
    }

    @Override // p063db.e
    public void onReceiveMessage(String message) {
        l.g(message, "message");
        Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            ((com.playstation.pushcluster.a) it.next()).onWebSocketMessageReceived(message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00b2, please report this as an issue */
    public final Object p0(p352wc.d<? super E> dVar) throws B {
        j jVar;
        InterfaceC1336v<E> interfaceC1336v;
        z zVar;
        if (dVar instanceof j) {
            jVar = (j) dVar;
            int i10 = jVar.f49647w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f49647w = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(dVar);
            }
        } else {
            jVar = new j(dVar);
        }
        Object obj = jVar.f49645u;
        Object objE = p367xc.b.e();
        int i11 = jVar.f49647w;
        if (i11 != 0) {
            if (i11 == 1) {
                p.b(obj);
                return E.f45250a;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.b(obj);
                startRequested = false;
                return E.f45250a;
            }
            zVar = (z) jVar.f49644q;
            p.b(obj);
            if (zVar.G() == 0) {
                startRequested = false;
                return E.f45250a;
            }
            throw new B(A.INVALID_SEQUENCE, "unexpected connectionState " + zVar.G());
        }
        p.b(obj);
        if (!isWebSocketInitialized) {
            startRequested = false;
            throw new B(A.INVALID_SEQUENCE, "PushCluster is not initialized");
        }
        b.f49627a.a("connectionState: " + G());
        int iG = G();
        if (iG == 0) {
            startRequested = false;
            synchronized (connectionLock) {
                interfaceC1336v = connectionAttempt;
                connectionAttempt = null;
            }
            if (interfaceC1336v != null) {
                kotlin.coroutines.jvm.internal.b.a(interfaceC1336v.b1(new CancellationException("Push Cluster connection stopped")));
            }
            S();
            return E.f45250a;
        }
        if (iG != 2) {
            if (iG == 3) {
                startRequested = false;
                jVar.f49647w = 1;
                if (q0(jVar) == objE) {
                    return objE;
                }
                return E.f45250a;
            }
            if (G() != 1) {
                G();
            }
            jVar.f49644q = this;
            jVar.f49647w = 3;
            if (q0(jVar) == objE) {
                return objE;
            }
            startRequested = false;
            return E.f45250a;
        }
        jVar.f49644q = this;
        jVar.f49647w = 2;
        if (s0(2, jVar) == objE) {
            return objE;
        }
        zVar = this;
        if (zVar.G() == 0) {
            startRequested = false;
            return E.f45250a;
        }
        throw new B(A.INVALID_SEQUENCE, "unexpected connectionState " + zVar.G());
    }

    public final Object q0(p352wc.d<? super E> dVar) {
        n nVarA;
        r0();
        synchronized (connectionLock) {
            try {
                InterfaceC1336v<E> interfaceC1336v = pendingDisconnect;
                if (interfaceC1336v == null || (nVarA = t.a(interfaceC1336v, kotlin.coroutines.jvm.internal.b.a(false))) == null) {
                    InterfaceC1336v<E> interfaceC1336vB = C1340x.b(null, 1, null);
                    pendingDisconnect = interfaceC1336vB;
                    nVarA = t.a(interfaceC1336vB, kotlin.coroutines.jvm.internal.b.a(true));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC1336v<E> interfaceC1336v2 = (InterfaceC1336v) nVarA.a();
        if (((Boolean) nVarA.b()).booleanValue()) {
            try {
                p063db.f.n().s();
                S();
            } catch (Exception e10) {
                synchronized (connectionLock) {
                    try {
                        if (pendingDisconnect == interfaceC1336v2) {
                            pendingDisconnect = null;
                        }
                        E e11 = E.f45250a;
                        b.f49627a.b(e10.toString());
                        S();
                        kotlin.coroutines.jvm.internal.b.a(interfaceC1336v2.b1(e10));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        Object objT = interfaceC1336v2.T(dVar);
        return objT == p367xc.b.e() ? objT : E.f45250a;
    }
}
