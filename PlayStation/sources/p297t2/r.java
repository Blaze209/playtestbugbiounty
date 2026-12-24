package p297t2;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import app.notifee.core.event.NotificationEvent;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p159k.c;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;
import p357x2.j;
import p357x2.k;

/* JADX INFO: compiled from: RoomDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b&\u0018\u0000 %2\u00020\u0001:\u0006GL'(53B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u001a\u0010\u0017\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0005\u0012\u0004\u0012\u00020\u00160\u0015H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0011H$¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH$¢\u0006\u0004\b \u0010!J)\u0010\"\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00180\u0015H\u0015¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00050$H\u0017¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0017¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u000bH\u0017¢\u0006\u0004\b(\u0010\u0003J#\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000bH\u0017¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u000bH\u0017¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u000bH\u0017¢\u0006\u0004\b7\u0010\u0003J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J#\u0010>\u001a\u00028\u0000\"\u0004\b\u0000\u0010<2\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020@H\u0014¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FR\u001e\u0010J\u001a\u0004\u0018\u00010@8\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\bG\u0010H\u0012\u0004\bI\u0010\u0003R\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010MR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010PR\u001a\u0010T\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010R\u001a\u0004\bS\u0010!R\u0016\u0010V\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010UR\u0016\u0010W\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010UR$\u0010[\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010\u00188\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\b\u001d\u0010Y\u0012\u0004\bZ\u0010\u0003R6\u0010\u0017\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0005\u0012\u0004\u0012\u00020\u00160\\8\u0004@\u0004X\u0085\u000e¢\u0006\u0012\n\u0004\b6\u0010]\u001a\u0004\b^\u0010#\"\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010eR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020h0g8G¢\u0006\f\n\u0004\bS\u0010i\u001a\u0004\bj\u0010kR#\u0010o\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00010\\8G¢\u0006\f\n\u0004\bm\u0010]\u001a\u0004\bn\u0010#R$\u0010q\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00010\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010]R\u0014\u0010s\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010rR\u0014\u0010\b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010tR\u001a\u0010w\u001a\u00020D8VX\u0096\u0004¢\u0006\f\u0012\u0004\bv\u0010\u0003\u001a\u0004\bu\u0010FR\u0014\u0010y\u001a\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bx\u0010F¨\u0006z"}, d2 = {"Lt2/r;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "clazz", "Lx2/h;", "openHelper", "C", "(Ljava/lang/Class;Lx2/h;)Ljava/lang/Object;", "Lqc/E;", "s", "t", "Ljava/util/concurrent/locks/Lock;", "k", "()Ljava/util/concurrent/locks/Lock;", "Lt2/f;", "configuration", "r", "(Lt2/f;)V", "", "Lu2/a;", "autoMigrationSpecs", "", "Lu2/b;", "j", "(Ljava/util/Map;)Ljava/util/List;", "config", "h", "(Lt2/f;)Lx2/h;", "Lt2/m;", "g", "()Lt2/m;", "p", "()Ljava/util/Map;", "", "o", "()Ljava/util/Set;", "c", "d", "Lx2/j;", "query", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", "x", "(Lx2/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "", "sql", "Lx2/k;", "f", "(Ljava/lang/String;)Lx2/k;", "e", "i", "B", "Ljava/lang/Runnable;", "body", "A", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "z", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lx2/g;", "db", "u", "(Lx2/g;)V", "", "q", "()Z", "a", "Lx2/g;", "getMDatabase$annotations", "mDatabase", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "internalTransactionExecutor", "Lx2/h;", "internalOpenHelper", "Lt2/m;", "l", "invalidationTracker", "Z", "allowMainThreadQueries", "writeAheadLoggingEnabled", "Lt2/r$b;", "Ljava/util/List;", "getMCallbacks$annotations", "mCallbacks", "", "Ljava/util/Map;", "getAutoMigrationSpecs", "setAutoMigrationSpecs", "(Ljava/util/Map;)V", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "readWriteLock", "Lt2/c;", "Lt2/c;", "autoCloser", "Ljava/lang/ThreadLocal;", "", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionId", "()Ljava/lang/ThreadLocal;", "suspendingTransactionId", "m", "getBackingFieldMap", "backingFieldMap", "n", "typeConverters", "()Ljava/util/concurrent/Executor;", "queryExecutor", "()Lx2/h;", "w", "isOpen$annotations", "isOpen", "v", "isMainThread", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected volatile p357x2.g mDatabase;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Executor internalQueryExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Executor internalTransactionExecutor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p357x2.h internalOpenHelper;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean allowMainThreadQueries;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean writeAheadLoggingEnabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    protected List<? extends b> mCallbacks;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private c autoCloser;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Object> backingFieldMap;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Map<Class<?>, Object> typeConverters;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m invalidationTracker = g();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Map<Class<? extends p312u2.a>, p312u2.a> autoMigrationSpecs = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020)0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0018\u0010,\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010@\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010$R\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lt2/r$a;", "Lt2/r;", "T", "", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "Lx2/h$c;", "factory", "f", "(Lx2/h$c;)Lt2/r$a;", "", "Lu2/b;", "migrations", "b", "([Lu2/b;)Lt2/r$a;", "c", "()Lt2/r$a;", "Ljava/util/concurrent/Executor;", "executor", "g", "(Ljava/util/concurrent/Executor;)Lt2/r$a;", "e", "Lt2/r$b;", "callback", "a", "(Lt2/r$b;)Lt2/r$a;", "d", "()Lt2/r;", "Landroid/content/Context;", "Ljava/lang/Class;", "Ljava/lang/String;", "", "Ljava/util/List;", "callbacks", "typeConverters", "Lu2/a;", "autoMigrationSpecs", "Ljava/util/concurrent/Executor;", "queryExecutor", "h", "transactionExecutor", "i", "Lx2/h$c;", "", "j", "Z", "allowMainThreadQueries", "Lt2/r$d;", "k", "Lt2/r$d;", "journalMode", "Landroid/content/Intent;", "l", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "m", "requireMigration", "n", "allowDestructiveMigrationOnDowngrade", "", "o", "J", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "p", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Lt2/r$e;", "q", "Lt2/r$e;", "migrationContainer", "", "", "r", "Ljava/util/Set;", "migrationsNotRequiredFrom", "s", "migrationStartAndEndVersions", "t", "copyFromAssetPath", "Ljava/io/File;", "u", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "v", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static class a<T extends r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Class<T> klass;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<b> callbacks;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final List<Object> typeConverters;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private List<p312u2.a> autoMigrationSpecs;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private Executor queryExecutor;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Executor transactionExecutor;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private x2.h.c factory;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private boolean allowMainThreadQueries;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private d journalMode;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private Intent multiInstanceInvalidationIntent;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private boolean requireMigration;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private boolean allowDestructiveMigrationOnDowngrade;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private long autoCloseTimeout;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private TimeUnit autoCloseTimeUnit;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final e migrationContainer;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private Set<Integer> migrationsNotRequiredFrom;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private Set<Integer> migrationStartAndEndVersions;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private String copyFromAssetPath;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private File copyFromFile;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private Callable<InputStream> copyFromInputStream;

        public a(Context context, Class<T> klass, String str) {
            l.g(context, "context");
            l.g(klass, "klass");
            this.context = context;
            this.klass = klass;
            this.name = str;
            this.callbacks = new ArrayList();
            this.typeConverters = new ArrayList();
            this.autoMigrationSpecs = new ArrayList();
            this.journalMode = d.AUTOMATIC;
            this.requireMigration = true;
            this.autoCloseTimeout = -1L;
            this.migrationContainer = new e();
            this.migrationsNotRequiredFrom = new LinkedHashSet();
        }

        public a<T> a(b callback) {
            l.g(callback, "callback");
            this.callbacks.add(callback);
            return this;
        }

        public a<T> b(p312u2.b... migrations) {
            l.g(migrations, "migrations");
            if (this.migrationStartAndEndVersions == null) {
                this.migrationStartAndEndVersions = new HashSet();
            }
            for (p312u2.b bVar : migrations) {
                Set<Integer> set = this.migrationStartAndEndVersions;
                l.d(set);
                set.add(Integer.valueOf(bVar.f46921a));
                Set<Integer> set2 = this.migrationStartAndEndVersions;
                l.d(set2);
                set2.add(Integer.valueOf(bVar.f46922b));
            }
            this.migrationContainer.b((p312u2.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public a<T> c() {
            this.allowMainThreadQueries = true;
            return this;
        }

        public T d() {
            Executor executor = this.queryExecutor;
            if (executor == null && this.transactionExecutor == null) {
                Executor executorF = c.f();
                this.transactionExecutor = executorF;
                this.queryExecutor = executorF;
            } else if (executor != null && this.transactionExecutor == null) {
                this.transactionExecutor = executor;
            } else if (executor == null) {
                this.queryExecutor = this.transactionExecutor;
            }
            Set<Integer> set = this.migrationStartAndEndVersions;
            if (set != null) {
                l.d(set);
                Iterator<Integer> it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    if (this.migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + iIntValue).toString());
                    }
                }
            }
            x2.h.c wVar = this.factory;
            if (wVar == null) {
                wVar = new p372y2.f();
            }
            if (wVar != null) {
                if (this.autoCloseTimeout > 0) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.autoCloseTimeout;
                    TimeUnit timeUnit = this.autoCloseTimeUnit;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    Executor executor2 = this.queryExecutor;
                    if (executor2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    wVar = new p297t2.e(wVar, new c(j10, timeUnit, executor2));
                }
                String str = this.copyFromAssetPath;
                if (str != null || this.copyFromFile != null || this.copyFromInputStream != null) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i10 = str == null ? 0 : 1;
                    File file = this.copyFromFile;
                    int i11 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.copyFromInputStream;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    wVar = new w(str, file, callable, wVar);
                }
            } else {
                wVar = null;
            }
            x2.h.c cVar = wVar;
            if (cVar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context = this.context;
            String str2 = this.name;
            e eVar = this.migrationContainer;
            List<b> list = this.callbacks;
            boolean z10 = this.allowMainThreadQueries;
            d dVarE = this.journalMode.e(context);
            Executor executor3 = this.queryExecutor;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor4 = this.transactionExecutor;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            p297t2.f fVar = new p297t2.f(context, str2, cVar, eVar, list, z10, dVarE, executor3, executor4, this.multiInstanceInvalidationIntent, this.requireMigration, this.allowDestructiveMigrationOnDowngrade, this.migrationsNotRequiredFrom, this.copyFromAssetPath, this.copyFromFile, this.copyFromInputStream, null, this.typeConverters, this.autoMigrationSpecs);
            T t10 = (T) q.b(this.klass, "_Impl");
            t10.r(fVar);
            return t10;
        }

        public a<T> e() {
            this.requireMigration = false;
            this.allowDestructiveMigrationOnDowngrade = true;
            return this;
        }

        public a<T> f(x2.h.c factory) {
            this.factory = factory;
            return this;
        }

        public a<T> g(Executor executor) {
            l.g(executor, "executor");
            this.queryExecutor = executor;
            return this;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lt2/r$b;", "", "<init>", "()V", "Lx2/g;", "db", "Lqc/E;", "a", "(Lx2/g;)V", "c", "b", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static abstract class b {
        public void a(p357x2.g db2) {
            l.g(db2, "db");
        }

        public void b(p357x2.g db2) {
            l.g(db2, "db");
        }

        public void c(p357x2.g db2) {
            l.g(db2, "db");
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lt2/r$d;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/app/ActivityManager;", "activityManager", "", "d", "(Landroid/app/ActivityManager;)Z", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;)Lt2/r$d;", "q", "u", "v", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean d(ActivityManager activityManager) {
            return p357x2.c.b(activityManager);
        }

        public final d e(Context context) {
            l.g(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            l.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return !d((ActivityManager) systemService) ? WRITE_AHEAD_LOGGING : TRUNCATE;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00062\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0013\"\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00170\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fR,\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"¨\u0006#"}, d2 = {"Lt2/r$e;", "", "<init>", "()V", "Lu2/b;", "migration", "Lqc/E;", "a", "(Lu2/b;)V", "", "result", "", "upgrade", "", "start", "end", "", "e", "(Ljava/util/List;ZII)Ljava/util/List;", "", "migrations", "b", "([Lu2/b;)V", "", "f", "()Ljava/util/Map;", "d", "(II)Ljava/util/List;", "startVersion", "endVersion", "c", "(II)Z", "", "Ljava/util/TreeMap;", "Ljava/util/Map;", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Map<Integer, TreeMap<Integer, p312u2.b>> migrations = new LinkedHashMap();

        private final void a(p312u2.b migration) {
            int i10 = migration.f46921a;
            int i11 = migration.f46922b;
            Map<Integer, TreeMap<Integer, p312u2.b>> map = this.migrations;
            Integer numValueOf = Integer.valueOf(i10);
            TreeMap<Integer, p312u2.b> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, p312u2.b> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + migration);
            }
            treeMap2.put(Integer.valueOf(i11), migration);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0019  */
        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x002c  */
        /* JADX WARN: Code duplicated, block: B:31:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x005f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x0036 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:9:0x0017 A[DONT_INVERT] */
        private final List<p312u2.b> e(List<p312u2.b> result, boolean upgrade, int start, int end) {
            TreeMap<Integer, p312u2.b> treeMap;
            Set<Integer> setKeySet;
            Iterator<Integer> it;
            boolean z10;
            Integer targetVersion;
            int i10;
            int iIntValue;
            int iIntValue2;
            do {
                if (!upgrade) {
                    if (start <= end) {
                        return result;
                    }
                    treeMap = this.migrations.get(Integer.valueOf(start));
                    if (treeMap == null) {
                        if (upgrade) {
                            setKeySet = treeMap.descendingKeySet();
                        } else {
                            setKeySet = treeMap.keySet();
                        }
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z10 = false;
                                break;
                                break;
                            }
                            targetVersion = it.next();
                            if (!upgrade) {
                                i10 = start + 1;
                                l.f(targetVersion, "targetVersion");
                                iIntValue = targetVersion.intValue();
                                if (i10 <= iIntValue) {
                                    continue;
                                }
                            } else {
                                l.f(targetVersion, "targetVersion");
                                iIntValue2 = targetVersion.intValue();
                                if (end <= iIntValue2) {
                                    continue;
                                }
                            }
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (start >= end) {
                        return result;
                    }
                    treeMap = this.migrations.get(Integer.valueOf(start));
                    if (treeMap == null) {
                        if (upgrade) {
                            setKeySet = treeMap.descendingKeySet();
                        } else {
                            setKeySet = treeMap.keySet();
                        }
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z10 = false;
                                break;
                            }
                            targetVersion = it.next();
                            if (!upgrade) {
                                l.f(targetVersion, "targetVersion");
                                iIntValue2 = targetVersion.intValue();
                                if (end <= iIntValue2 && iIntValue2 < start) {
                                    p312u2.b bVar = treeMap.get(targetVersion);
                                    l.d(bVar);
                                    result.add(bVar);
                                    start = targetVersion.intValue();
                                    z10 = true;
                                    break;
                                    break;
                                }
                            } else {
                                i10 = start + 1;
                                l.f(targetVersion, "targetVersion");
                                iIntValue = targetVersion.intValue();
                                if (i10 <= iIntValue && iIntValue <= end) {
                                    p312u2.b bVar2 = treeMap.get(targetVersion);
                                    l.d(bVar2);
                                    result.add(bVar2);
                                    start = targetVersion.intValue();
                                    z10 = true;
                                    break;
                                }
                            }
                        }
                    } else {
                        return null;
                    }
                }
            } while (z10);
            return null;
        }

        public void b(p312u2.b... migrations) {
            l.g(migrations, "migrations");
            for (p312u2.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int startVersion, int endVersion) {
            Map<Integer, Map<Integer, p312u2.b>> mapF = f();
            if (!mapF.containsKey(Integer.valueOf(startVersion))) {
                return false;
            }
            Map<Integer, p312u2.b> mapH = mapF.get(Integer.valueOf(startVersion));
            if (mapH == null) {
                mapH = I.h();
            }
            return mapH.containsKey(Integer.valueOf(endVersion));
        }

        public List<p312u2.b> d(int start, int end) {
            if (start == end) {
                return C3181o.l();
            }
            return e(new ArrayList(), end > start, start, end);
        }

        public Map<Integer, Map<Integer, p312u2.b>> f() {
            return this.migrations;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lt2/r$f;", "", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static abstract class f {
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "it", "", "a", "(Lx2/g;)Ljava/lang/Object;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
    static final class g extends n implements Function1<p357x2.g, Object> {
        g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p357x2.g it) {
            l.g(it, "it");
            r.this.s();
            return null;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "it", "", "a", "(Lx2/g;)Ljava/lang/Object;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
    static final class h extends n implements Function1<p357x2.g, Object> {
        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p357x2.g it) {
            l.g(it, "it");
            r.this.t();
            return null;
        }
    }

    public r() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        l.f(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.backingFieldMap = mapSynchronizedMap;
        this.typeConverters = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T C(Class<T> clazz, p357x2.h openHelper) {
        if (clazz.isInstance(openHelper)) {
            return openHelper;
        }
        if (openHelper instanceof p297t2.g) {
            return (T) C(clazz, ((p297t2.g) openHelper).getDelegate());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        c();
        p357x2.g writableDatabase = m().getWritableDatabase();
        getInvalidationTracker().t(writableDatabase);
        if (writableDatabase.q1()) {
            writableDatabase.t0();
        } else {
            writableDatabase.s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        m().getWritableDatabase().H0();
        if (q()) {
            return;
        }
        getInvalidationTracker().l();
    }

    public static /* synthetic */ Cursor y(r rVar, j jVar, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return rVar.x(jVar, cancellationSignal);
    }

    public void A(Runnable body) {
        l.g(body, "body");
        e();
        try {
            body.run();
            B();
        } finally {
            i();
        }
    }

    public void B() {
        m().getWritableDatabase().q0();
    }

    public void c() {
        if (!this.allowMainThreadQueries && v()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void d() {
        if (!q() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void e() {
        c();
        c cVar = this.autoCloser;
        if (cVar == null) {
            s();
        } else {
            cVar.g(new g());
        }
    }

    public k f(String sql) {
        l.g(sql, "sql");
        c();
        d();
        return m().getWritableDatabase().P(sql);
    }

    protected abstract m g();

    protected abstract p357x2.h h(p297t2.f config);

    public void i() {
        c cVar = this.autoCloser;
        if (cVar == null) {
            t();
        } else {
            cVar.g(new h());
        }
    }

    public List<p312u2.b> j(Map<Class<? extends p312u2.a>, p312u2.a> autoMigrationSpecs) {
        l.g(autoMigrationSpecs, "autoMigrationSpecs");
        return C3181o.l();
    }

    public final Lock k() {
        ReentrantReadWriteLock.ReadLock lock = this.readWriteLock.readLock();
        l.f(lock, "readWriteLock.readLock()");
        return lock;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public m getInvalidationTracker() {
        return this.invalidationTracker;
    }

    public p357x2.h m() {
        p357x2.h hVar = this.internalOpenHelper;
        if (hVar != null) {
            return hVar;
        }
        l.u("internalOpenHelper");
        return null;
    }

    public Executor n() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        l.u("internalQueryExecutor");
        return null;
    }

    public Set<Class<? extends p312u2.a>> o() {
        return Q.d();
    }

    protected Map<Class<?>, List<Class<?>>> p() {
        return I.h();
    }

    public boolean q() {
        return m().getWritableDatabase().g1();
    }

    public void r(p297t2.f configuration) {
        l.g(configuration, "configuration");
        this.internalOpenHelper = h(configuration);
        Set<Class<? extends p312u2.a>> setO = o();
        BitSet bitSet = new BitSet();
        Iterator<Class<? extends p312u2.a>> it = setO.iterator();
        while (true) {
            int i10 = -1;
            if (it.hasNext()) {
                Class<? extends p312u2.a> next = it.next();
                int size = configuration.autoMigrationSpecs.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (next.isAssignableFrom(configuration.autoMigrationSpecs.get(size).getClass())) {
                            bitSet.set(size);
                            i10 = size;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.autoMigrationSpecs.put(next, configuration.autoMigrationSpecs.get(i10));
            } else {
                int size2 = configuration.autoMigrationSpecs.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (p312u2.b bVar : j(this.autoMigrationSpecs)) {
                    if (!configuration.migrationContainer.c(bVar.f46921a, bVar.f46922b)) {
                        configuration.migrationContainer.b(bVar);
                    }
                }
                v vVar = (v) C(v.class, m());
                if (vVar != null) {
                    vVar.t(configuration);
                }
                p297t2.d dVar = (p297t2.d) C(p297t2.d.class, m());
                if (dVar != null) {
                    this.autoCloser = dVar.autoCloser;
                    getInvalidationTracker().o(dVar.autoCloser);
                }
                boolean z10 = configuration.journalMode == d.WRITE_AHEAD_LOGGING;
                m().setWriteAheadLoggingEnabled(z10);
                this.mCallbacks = configuration.callbacks;
                this.internalQueryExecutor = configuration.queryExecutor;
                this.internalTransactionExecutor = new z(configuration.transactionExecutor);
                this.allowMainThreadQueries = configuration.allowMainThreadQueries;
                this.writeAheadLoggingEnabled = z10;
                if (configuration.multiInstanceInvalidationServiceIntent != null) {
                    if (configuration.name == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    getInvalidationTracker().p(configuration.context, configuration.name, configuration.multiInstanceInvalidationServiceIntent);
                }
                Map<Class<?>, List<Class<?>>> mapP = p();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry<Class<?>, List<Class<?>>> entry : mapP.entrySet()) {
                    Class<?> key = entry.getKey();
                    for (Class<?> cls : entry.getValue()) {
                        int size3 = configuration.typeConverters.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i13 = size3 - 1;
                            if (cls.isAssignableFrom(configuration.typeConverters.get(size3).getClass())) {
                                bitSet2.set(size3);
                                break;
                            } else {
                                if (i13 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i13;
                            }
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                        this.typeConverters.put(cls, configuration.typeConverters.get(size3));
                    }
                }
                int size4 = configuration.typeConverters.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i14 = size4 - 1;
                    if (!bitSet2.get(size4)) {
                        throw new IllegalArgumentException("Unexpected type converter " + configuration.typeConverters.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                    if (i14 < 0) {
                        return;
                    } else {
                        size4 = i14;
                    }
                }
            }
        }
    }

    protected void u(p357x2.g db2) {
        l.g(db2, "db");
        getInvalidationTracker().i(db2);
    }

    public final boolean v() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean w() {
        Boolean boolValueOf;
        boolean zIsOpen;
        c cVar = this.autoCloser;
        if (cVar == null) {
            p357x2.g gVar = this.mDatabase;
            if (gVar != null) {
                zIsOpen = gVar.isOpen();
            } else {
                boolValueOf = null;
            }
            return l.c(boolValueOf, Boolean.TRUE);
        }
        zIsOpen = cVar.l();
        boolValueOf = Boolean.valueOf(zIsOpen);
        return l.c(boolValueOf, Boolean.TRUE);
    }

    public Cursor x(j query, CancellationSignal signal) {
        l.g(query, "query");
        c();
        d();
        return signal != null ? m().getWritableDatabase().G1(query, signal) : m().getWritableDatabase().m1(query);
    }

    public <V> V z(Callable<V> body) {
        l.g(body, "body");
        e();
        try {
            V vCall = body.call();
            B();
            return vCall;
        } finally {
            i();
        }
    }
}
