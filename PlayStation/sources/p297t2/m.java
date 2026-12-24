package p297t2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationClient;
import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;
import p357x2.a;
import p357x2.g;
import p357x2.k;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u00045)-:BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0017¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0017¢\u0006\u0004\b+\u0010*J\u000f\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u0010\u001fJ#\u00101\u001a\u00020\u00112\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\rH\u0000¢\u0006\u0004\b3\u0010\u001dJ\u000f\u00104\u001a\u00020\u0011H\u0000¢\u0006\u0004\b4\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00109R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00109R&\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u00109\u001a\u0004\b;\u0010<R\"\u0010A\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b?\u0010@R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010H\u001a\u00020D8GX\u0087\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bE\u0010GR\u0016\u0010J\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010IR$\u0010P\u001a\u0004\u0018\u00010K8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010L\u001a\u0004\b:\u0010M\"\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010RR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010UR&\u0010[\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020X0W8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b/\u0010Y\u001a\u0004\bB\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010]R\u0014\u0010`\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010_R\u0014\u0010a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010_R\u001a\u0010e\u001a\u00020b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010c\u0012\u0004\bd\u0010\u001f¨\u0006f"}, d2 = {"Lt2/m;", "", "Lt2/r;", "database", "", "", "shadowTablesMap", "", "viewTables", "", "tableNames", "<init>", "(Lt2/r;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "Lx2/g;", "db", "", "tableId", "Lqc/E;", "r", "(Lx2/g;I)V", "q", "names", "n", "([Ljava/lang/String;)[Ljava/lang/String;", "Lt2/c;", "autoCloser", "o", "(Lt2/c;)V", "i", "(Lx2/g;)V", "k", "()V", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "p", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Lt2/m$c;", "observer", "b", "(Lt2/m$c;)V", "m", "", "c", "()Z", "l", "tables", "j", "([Ljava/lang/String;)V", "t", "s", "a", "Lt2/r;", "e", "()Lt2/r;", "Ljava/util/Map;", "d", "h", "()Ljava/util/Map;", "tableIdLookup", "[Ljava/lang/String;", "getTablesNames$room_runtime_release", "()[Ljava/lang/String;", "tablesNames", "f", "Lt2/c;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "Z", "initialized", "Lx2/k;", "Lx2/k;", "()Lx2/k;", "setCleanupStatement$room_runtime_release", "(Lx2/k;)V", "cleanupStatement", "Lt2/m$b;", "Lt2/m$b;", "observedTableTracker", "Lt2/k;", "Lt2/k;", "invalidationLiveDataContainer", "Ll/b;", "Lt2/m$d;", "Ll/b;", "()Ll/b;", "observerMap", "Landroidx/room/MultiInstanceInvalidationClient;", "Landroidx/room/MultiInstanceInvalidationClient;", "multiInstanceInvalidationClient", "Ljava/lang/Object;", "syncTriggersLock", "trackerLock", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getRefreshRunnable$annotations", "refreshRunnable", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public class m {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String[] f46657r = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r database;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<String, String> shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Set<String>> viewTables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Integer> tableIdLookup;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String[] tablesNames;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private p297t2.c autoCloser;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean pendingRefresh;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private volatile boolean initialized;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private volatile k cleanupStatement;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b observedTableTracker;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final k invalidationLiveDataContainer;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final p174l.b<c, d> observerMap;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private MultiInstanceInvalidationClient multiInstanceInvalidationClient;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Object syncTriggersLock;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Object trackerLock;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final Runnable refreshRunnable;

    /* JADX INFO: renamed from: t2.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lt2/m$a;", "", "<init>", "()V", "", "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lx2/g;", "database", "Lqc/E;", "a", "(Lx2/g;)V", "CREATE_TRACKING_TABLE_SQL", "Ljava/lang/String;", "INVALIDATED_COLUMN_NAME", "TABLE_ID_COLUMN_NAME", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(g database) {
            l.g(database, "database");
            if (database.q1()) {
                database.t0();
            } else {
                database.s();
            }
        }

        public final String b(String tableName, String triggerType) {
            l.g(tableName, "tableName");
            l.g(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\f\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lt2/m$b;", "", "", "tableCount", "<init>", "(I)V", "", "tableIds", "", "b", "([I)Z", "c", "Lqc/E;", "d", "()V", "a", "()[I", "", "[J", "getTableObservers", "()[J", "tableObservers", "", "[Z", "triggerStates", "[I", "triggerStateChanges", "Z", "getNeedsSync", "()Z", "setNeedsSync", "(Z)V", "needsSync", "e", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long[] tableObservers;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean[] triggerStates;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int[] triggerStateChanges;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean needsSync;

        public b(int i10) {
            this.tableObservers = new long[i10];
            this.triggerStates = new boolean[i10];
            this.triggerStateChanges = new int[i10];
        }

        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.needsSync) {
                        return null;
                    }
                    long[] jArr = this.tableObservers;
                    int length = jArr.length;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < length) {
                        int i12 = i11 + 1;
                        int i13 = 1;
                        boolean z10 = jArr[i10] > 0;
                        boolean[] zArr = this.triggerStates;
                        if (z10 != zArr[i11]) {
                            int[] iArr = this.triggerStateChanges;
                            if (!z10) {
                                i13 = 2;
                            }
                            iArr[i11] = i13;
                        } else {
                            this.triggerStateChanges[i11] = 0;
                        }
                        zArr[i11] = z10;
                        i10++;
                        i11 = i12;
                    }
                    this.needsSync = false;
                    return (int[]) this.triggerStateChanges.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean b(int... tableIds) {
            boolean z10;
            l.g(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = this.tableObservers;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            this.needsSync = true;
                            z10 = true;
                        }
                    }
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        public final boolean c(int... tableIds) {
            boolean z10;
            l.g(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = this.tableObservers;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            this.needsSync = true;
                            z10 = true;
                        }
                    }
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        public final void d() {
            synchronized (this) {
                Arrays.fill(this.triggerStates, false);
                this.needsSync = true;
                E e10 = E.f45250a;
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lt2/m$c;", "", "", "", "tables", "<init>", "([Ljava/lang/String;)V", "", "Lqc/E;", "c", "(Ljava/util/Set;)V", "a", "[Ljava/lang/String;", "()[Ljava/lang/String;", "", "b", "()Z", "isRemote", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String[] tables;

        public c(String[] tables) {
            l.g(tables, "tables");
            this.tables = tables;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String[] getTables() {
            return this.tables;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(Set<String> tables);
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lt2/m$d;", "", "Lt2/m$c;", "observer", "", "tableIds", "", "", "tableNames", "<init>", "(Lt2/m$c;[I[Ljava/lang/String;)V", "", "", "invalidatedTablesIds", "Lqc/E;", "b", "(Ljava/util/Set;)V", "tables", "c", "([Ljava/lang/String;)V", "a", "Lt2/m$c;", "getObserver$room_runtime_release", "()Lt2/m$c;", "[I", "()[I", "[Ljava/lang/String;", "d", "Ljava/util/Set;", "singleTableSet", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final c observer;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int[] tableIds;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String[] tableNames;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Set<String> singleTableSet;

        public d(c observer, int[] tableIds, String[] tableNames) {
            l.g(observer, "observer");
            l.g(tableIds, "tableIds");
            l.g(tableNames, "tableNames");
            this.observer = observer;
            this.tableIds = tableIds;
            this.tableNames = tableNames;
            this.singleTableSet = !(tableNames.length == 0) ? Q.c(tableNames[0]) : Q.d();
            if (tableIds.length != tableNames.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int[] getTableIds() {
            return this.tableIds;
        }

        public final void b(Set<Integer> invalidatedTablesIds) {
            Set<String> setD;
            l.g(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.tableIds;
            int length = iArr.length;
            if (length != 0) {
                int i10 = 0;
                if (length != 1) {
                    Set setB = Q.b();
                    int[] iArr2 = this.tableIds;
                    int length2 = iArr2.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                            setB.add(this.tableNames[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    setD = Q.a(setB);
                } else {
                    setD = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.singleTableSet : Q.d();
                }
            } else {
                setD = Q.d();
            }
            if (setD.isEmpty()) {
                return;
            }
            this.observer.c(setD);
        }

        public final void c(String[] tables) {
            Set<String> setD;
            l.g(tables, "tables");
            int length = this.tableNames.length;
            if (length == 0) {
                setD = Q.d();
            } else if (length == 1) {
                int length2 = tables.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        setD = Q.d();
                        break;
                    } else {
                        if (Zd.l.t(tables[i10], this.tableNames[0], true)) {
                            setD = this.singleTableSet;
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                Set setB = Q.b();
                for (String str : tables) {
                    for (String str2 : this.tableNames) {
                        if (Zd.l.t(str2, str, true)) {
                            setB.add(str2);
                        }
                    }
                }
                setD = Q.a(setB);
            }
            if (setD.isEmpty()) {
                return;
            }
            this.observer.c(setD);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"t2/m$e", "Ljava/lang/Runnable;", "", "", "a", "()Ljava/util/Set;", "Lqc/E;", "run", "()V", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class e implements Runnable {
        e() {
        }

        private final Set<Integer> a() throws IOException {
            m mVar = m.this;
            Set setB = Q.b();
            Cursor cursorY = r.y(mVar.getDatabase(), new a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (cursorY.moveToNext()) {
                try {
                    setB.add(Integer.valueOf(cursorY.getInt(0)));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Cc.a.a(cursorY, th);
                        throw th2;
                    }
                }
            }
            E e10 = E.f45250a;
            Cc.a.a(cursorY, null);
            Set<Integer> setA = Q.a(setB);
            if (!setA.isEmpty()) {
                if (m.this.getCleanupStatement() == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                k cleanupStatement = m.this.getCleanupStatement();
                if (cleanupStatement == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cleanupStatement.O();
            }
            return setA;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set<Integer> setD;
            p297t2.c cVar;
            Lock lockK = m.this.getDatabase().k();
            lockK.lock();
            try {
                try {
                    if (!m.this.c()) {
                        lockK.unlock();
                        p297t2.c cVar2 = m.this.autoCloser;
                        if (cVar2 != null) {
                            cVar2.e();
                            return;
                        }
                        return;
                    }
                    if (!m.this.getPendingRefresh().compareAndSet(true, false)) {
                        lockK.unlock();
                        p297t2.c cVar3 = m.this.autoCloser;
                        if (cVar3 != null) {
                            cVar3.e();
                            return;
                        }
                        return;
                    }
                    if (m.this.getDatabase().q()) {
                        lockK.unlock();
                        p297t2.c cVar4 = m.this.autoCloser;
                        if (cVar4 != null) {
                            cVar4.e();
                            return;
                        }
                        return;
                    }
                    g writableDatabase = m.this.getDatabase().m().getWritableDatabase();
                    writableDatabase.t0();
                    try {
                        setD = a();
                        writableDatabase.q0();
                        writableDatabase.H0();
                        lockK.unlock();
                        cVar = m.this.autoCloser;
                        if (cVar != null) {
                            cVar.e();
                        }
                        if (setD.isEmpty()) {
                            return;
                        }
                        p174l.b<c, d> bVarF = m.this.f();
                        m mVar = m.this;
                        synchronized (bVarF) {
                            try {
                                Iterator<Map.Entry<K, V>> it = mVar.f().iterator();
                                while (it.hasNext()) {
                                    ((d) ((Map.Entry) it.next()).getValue()).b(setD);
                                }
                                E e10 = E.f45250a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        writableDatabase.H0();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    lockK.unlock();
                    p297t2.c cVar5 = m.this.autoCloser;
                    if (cVar5 != null) {
                        cVar5.e();
                    }
                    throw th3;
                }
            } catch (SQLiteException e11) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
                setD = Q.d();
                lockK.unlock();
                cVar = m.this.autoCloser;
                if (cVar != null) {
                }
            } catch (IllegalStateException e12) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e12);
                setD = Q.d();
                lockK.unlock();
                cVar = m.this.autoCloser;
                if (cVar != null) {
                }
            }
        }
    }

    public m(r database, Map<String, String> shadowTablesMap, Map<String, Set<String>> viewTables, String... tableNames) {
        String lowerCase;
        l.g(database, "database");
        l.g(shadowTablesMap, "shadowTablesMap");
        l.g(viewTables, "viewTables");
        l.g(tableNames, "tableNames");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.pendingRefresh = new AtomicBoolean(false);
        this.observedTableTracker = new b(tableNames.length);
        this.invalidationLiveDataContainer = new k(database);
        this.observerMap = new p174l.b<>();
        this.syncTriggersLock = new Object();
        this.trackerLock = new Object();
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale US = Locale.US;
            l.f(US, "US");
            String lowerCase2 = str.toLowerCase(US);
            l.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i10));
            String str2 = this.shadowTablesMap.get(tableNames[i10]);
            if (str2 != null) {
                l.f(US, "US");
                lowerCase = str2.toLowerCase(US);
                l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale US2 = Locale.US;
            l.f(US2, "US");
            String lowerCase3 = value.toLowerCase(US2);
            l.f(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String key = entry.getKey();
                l.f(US2, "US");
                String lowerCase4 = key.toLowerCase(US2);
                l.f(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase4, (Integer) I.i(map, lowerCase3));
            }
        }
        this.refreshRunnable = new e();
    }

    private final String[] n(String[] names) {
        Set setB = Q.b();
        for (String str : names) {
            Map<String, Set<String>> map = this.viewTables;
            Locale US = Locale.US;
            l.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map<String, Set<String>> map2 = this.viewTables;
                l.f(US, "US");
                String lowerCase2 = str.toLowerCase(US);
                l.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Set<String> set = map2.get(lowerCase2);
                l.d(set);
                setB.addAll(set);
            } else {
                setB.add(str);
            }
        }
        Object[] array = Q.a(setB).toArray(new String[0]);
        l.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    private final void q(g db2, int tableId) {
        db2.E("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + tableId + ", 0)");
        String str = this.tablesNames[tableId];
        for (String str2 : f46657r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + INSTANCE.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + tableId + " AND invalidated = 0; END";
            l.f(str3, "StringBuilder().apply(builderAction).toString()");
            db2.E(str3);
        }
    }

    private final void r(g db2, int tableId) {
        String str = this.tablesNames[tableId];
        for (String str2 : f46657r) {
            String str3 = "DROP TRIGGER IF EXISTS " + INSTANCE.b(str, str2);
            l.f(str3, "StringBuilder().apply(builderAction).toString()");
            db2.E(str3);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void b(c observer) {
        d dVarO;
        l.g(observer, "observer");
        String[] strArrN = n(observer.getTables());
        ArrayList arrayList = new ArrayList(strArrN.length);
        for (String str : strArrN) {
            Map<String, Integer> map = this.tableIdLookup;
            Locale US = Locale.US;
            l.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] iArrO0 = C3181o.O0(arrayList);
        d dVar = new d(observer, iArrO0, strArrN);
        synchronized (this.observerMap) {
            dVarO = this.observerMap.o(observer, dVar);
        }
        if (dVarO == null && this.observedTableTracker.b(Arrays.copyOf(iArrO0, iArrO0.length))) {
            s();
        }
    }

    public final boolean c() {
        if (!this.database.w()) {
            return false;
        }
        if (!this.initialized) {
            this.database.m().getWritableDatabase();
        }
        if (this.initialized) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final k getCleanupStatement() {
        return this.cleanupStatement;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final r getDatabase() {
        return this.database;
    }

    public final p174l.b<c, d> f() {
        return this.observerMap;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final AtomicBoolean getPendingRefresh() {
        return this.pendingRefresh;
    }

    public final Map<String, Integer> h() {
        return this.tableIdLookup;
    }

    public final void i(g database) {
        l.g(database, "database");
        synchronized (this.trackerLock) {
            if (this.initialized) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.E("PRAGMA temp_store = MEMORY;");
            database.E("PRAGMA recursive_triggers='ON';");
            database.E("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            t(database);
            this.cleanupStatement = database.P("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.initialized = true;
            E e10 = E.f45250a;
        }
    }

    public final void j(String... tables) {
        l.g(tables, "tables");
        synchronized (this.observerMap) {
            try {
                Iterator<Map.Entry<K, V>> it = this.observerMap.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    l.f(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    d dVar = (d) entry.getValue();
                    if (!cVar.b()) {
                        dVar.c(tables);
                    }
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.trackerLock) {
            this.initialized = false;
            this.observedTableTracker.d();
            E e10 = E.f45250a;
        }
    }

    public void l() {
        if (this.pendingRefresh.compareAndSet(false, true)) {
            p297t2.c cVar = this.autoCloser;
            if (cVar != null) {
                cVar.j();
            }
            this.database.n().execute(this.refreshRunnable);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void m(c observer) {
        d dVarP;
        l.g(observer, "observer");
        synchronized (this.observerMap) {
            dVarP = this.observerMap.p(observer);
        }
        if (dVarP != null) {
            b bVar = this.observedTableTracker;
            int[] tableIds = dVarP.getTableIds();
            if (bVar.c(Arrays.copyOf(tableIds, tableIds.length))) {
                s();
            }
        }
    }

    public final void o(p297t2.c autoCloser) {
        l.g(autoCloser, "autoCloser");
        this.autoCloser = autoCloser;
        autoCloser.m(new Runnable() { // from class: t2.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f46655q.k();
            }
        });
    }

    public final void p(Context context, String name, Intent serviceIntent) {
        l.g(context, "context");
        l.g(name, "name");
        l.g(serviceIntent, "serviceIntent");
        this.multiInstanceInvalidationClient = new MultiInstanceInvalidationClient(context, name, serviceIntent, this, this.database.n());
    }

    public final void s() {
        if (this.database.w()) {
            t(this.database.m().getWritableDatabase());
        }
    }

    public final void t(g database) {
        l.g(database, "database");
        if (database.g1()) {
            return;
        }
        try {
            Lock lockK = this.database.k();
            lockK.lock();
            try {
                synchronized (this.syncTriggersLock) {
                    int[] iArrA = this.observedTableTracker.a();
                    if (iArrA == null) {
                        lockK.unlock();
                        return;
                    }
                    INSTANCE.a(database);
                    try {
                        int length = iArrA.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            int i12 = iArrA[i10];
                            int i13 = i11 + 1;
                            if (i12 == 1) {
                                q(database, i11);
                            } else if (i12 == 2) {
                                r(database, i11);
                            }
                            i10++;
                            i11 = i13;
                        }
                        database.q0();
                        database.H0();
                        E e10 = E.f45250a;
                        lockK.unlock();
                    } catch (Throwable th) {
                        database.H0();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                lockK.unlock();
                throw th2;
            }
        } catch (SQLiteException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        } catch (IllegalStateException e12) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e12);
        }
    }
}
