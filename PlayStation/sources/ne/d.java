package ne;

import Zd.j;
import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.C3142e;
import p262qc.E;
import ze.AbstractC3383o;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.J;
import ze.L;
import ze.w;

/* JADX INFO: compiled from: DiskLruCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0001t\u0018\u0000 x2\u00020\u00012\u00020\u0002:\u0004yz{|B9\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u0019J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0012J\u000f\u0010#\u001a\u00020\u0010H\u0000¢\u0006\u0004\b#\u0010\u0012J\u001e\u0010%\u001a\b\u0018\u00010$R\u00020\u00002\u0006\u0010 \u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\b\u0018\u00010(R\u00020\u00002\u0006\u0010 \u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020\nH\u0007¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00102\n\u0010+\u001a\u00060(R\u00020\u00002\u0006\u0010,\u001a\u00020\u001bH\u0000¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0016¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020\u001b2\n\u00102\u001a\u000601R\u00020\u0000H\u0000¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0012J\u000f\u00106\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010\u0012J\r\u00107\u001a\u00020\u0010¢\u0006\u0004\b7\u0010\u0012J\r\u00108\u001a\u00020\u0010¢\u0006\u0004\b8\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010\t\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010B\u001a\u0004\bD\u0010ER*\u0010\u000b\u001a\u00020\n2\u0006\u0010F\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010>R\u0014\u0010P\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010>R\u0014\u0010R\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010>R\u0016\u0010T\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010HR\u0018\u0010W\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR*\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u000601R\u00020\u00000X8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010BR\u0016\u0010b\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010aR\"\u0010j\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010a\u001a\u0004\bg\u0010\u001d\"\u0004\bh\u0010iR\u0016\u0010k\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010aR\u0016\u0010m\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010aR\u0016\u0010o\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010HR\u0014\u0010s\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006}"}, d2 = {"Lne/d;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Lte/a;", "fileSystem", "Ljava/io/File;", "directory", "", "appVersion", "valueCount", "", "maxSize", "Loe/e;", "taskRunner", "<init>", "(Lte/a;Ljava/io/File;IIJLoe/e;)V", "Lqc/E;", "n1", "()V", "Lze/f;", "b1", "()Lze/f;", "", "line", "t1", "(Ljava/lang/String;)V", "d1", "", "Y0", "()Z", "T", "K1", "key", "M1", "V0", "u1", "Lne/d$d;", "m0", "(Ljava/lang/String;)Lne/d$d;", "expectedSequenceNumber", "Lne/d$b;", "i0", "(Ljava/lang/String;J)Lne/d$b;", "editor", "success", "b0", "(Lne/d$b;Z)V", "w1", "(Ljava/lang/String;)Z", "Lne/d$c;", "entry", "J1", "(Lne/d$c;)Z", "flush", "close", "L1", "e0", "q", "Lte/a;", "L0", "()Lte/a;", "u", "Ljava/io/File;", "B0", "()Ljava/io/File;", "v", "I", "w", "T0", "()I", "value", "x", "J", "getMaxSize", "()J", "setMaxSize", "(J)V", "y", "journalFile", "z", "journalFileTmp", "A", "journalFileBackup", "B", "size", "C", "Lze/f;", "journalWriter", "Ljava/util/LinkedHashMap;", "D", "Ljava/util/LinkedHashMap;", "getLruEntries$okhttp", "()Ljava/util/LinkedHashMap;", "lruEntries", "E", "redundantOpCount", "F", "Z", "hasJournalErrors", "G", "civilizedFileSystem", "H", "initialized", "v0", "setClosed$okhttp", "(Z)V", "closed", "mostRecentTrimFailed", "K", "mostRecentRebuildFailed", "L", "nextSequenceNumber", "Loe/d;", "M", "Loe/d;", "cleanupQueue", "ne/d$e", "N", "Lne/d$e;", "cleanupTask", "O", "a", "b", "c", "d", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final String f41059P = "journal";

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final String f41060Q = "journal.tmp";

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final String f41061R = "journal.bkp";

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final String f41062S = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final String f41063T = "1";

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final long f41064U = -1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final j f41065V = new j("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final String f41066W = "CLEAN";

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final String f41067X = "DIRTY";

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final String f41068Y = "REMOVE";

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final String f41069Z = "READ";

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final File journalFileBackup;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3374f journalWriter;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashMap<String, c> lruEntries;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private int redundantOpCount;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean hasJournalErrors;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean civilizedFileSystem;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private long nextSequenceNumber;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final oe.d cleanupQueue;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private final e cleanupTask;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final te.a fileSystem;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final File directory;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int appVersion;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int valueCount;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private long maxSize;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final File journalFile;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final File journalFileTmp;

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\tJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\tR\u001e\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lne/d$b;", "", "Lne/d$c;", "Lne/d;", "entry", "<init>", "(Lne/d;Lne/d$c;)V", "Lqc/E;", "c", "()V", "", "index", "Lze/J;", "f", "(I)Lze/J;", "b", "a", "Lne/d$c;", "d", "()Lne/d$c;", "", "[Z", "e", "()[Z", "written", "", "Z", "done", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final c entry;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean[] written;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean done;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f41094d;

        /* JADX INFO: compiled from: DiskLruCache.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/io/IOException;", "it", "Lqc/E;", "a", "(Ljava/io/IOException;)V"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
        static final class a extends n implements Function1<IOException, E> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ d f41095q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ b f41096u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, b bVar) {
                super(1);
                this.f41095q = dVar;
                this.f41096u = bVar;
            }

            public final void a(IOException it) {
                l.g(it, "it");
                d dVar = this.f41095q;
                b bVar = this.f41096u;
                synchronized (dVar) {
                    bVar.c();
                    E e10 = E.f45250a;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ E invoke(IOException iOException) {
                a(iOException);
                return E.f45250a;
            }
        }

        public b(d dVar, c entry) {
            l.g(entry, "entry");
            this.f41094d = dVar;
            this.entry = entry;
            this.written = entry.getReadable() ? null : new boolean[dVar.getValueCount()];
        }

        public final void a() {
            d dVar = this.f41094d;
            synchronized (dVar) {
                try {
                    if (this.done) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (l.c(this.entry.getCurrentEditor(), this)) {
                        dVar.b0(this, false);
                    }
                    this.done = true;
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            d dVar = this.f41094d;
            synchronized (dVar) {
                try {
                    if (this.done) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (l.c(this.entry.getCurrentEditor(), this)) {
                        dVar.b0(this, true);
                    }
                    this.done = true;
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (l.c(this.entry.getCurrentEditor(), this)) {
                if (this.f41094d.civilizedFileSystem) {
                    this.f41094d.b0(this, false);
                } else {
                    this.entry.q(true);
                }
            }
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getEntry() {
            return this.entry;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }

        public final J f(int index) {
            d dVar = this.f41094d;
            synchronized (dVar) {
                if (this.done) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!l.c(this.entry.getCurrentEditor(), this)) {
                    return w.b();
                }
                if (!this.entry.getReadable()) {
                    boolean[] zArr = this.written;
                    l.d(zArr);
                    zArr[index] = true;
                }
                try {
                    return new ne.e(dVar.getFileSystem().b(this.entry.c().get(index)), new a(dVar, this));
                } catch (FileNotFoundException unused) {
                    return w.b();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0018\u00010\u0017R\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R \u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b'\u0010)R\"\u00102\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R(\u0010<\u001a\b\u0018\u000107R\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u00108\u001a\u0004\b \u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b3\u0010?\"\u0004\b@\u0010AR\"\u0010H\u001a\u00020C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010D\u001a\u0004\b=\u0010E\"\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lne/d$c;", "", "", "key", "<init>", "(Lne/d;Ljava/lang/String;)V", "", "strings", "", "j", "(Ljava/util/List;)Ljava/lang/Void;", "", "index", "Lze/L;", "k", "(I)Lze/L;", "Lqc/E;", "m", "(Ljava/util/List;)V", "Lze/f;", "writer", "s", "(Lze/f;)V", "Lne/d$d;", "Lne/d;", "r", "()Lne/d$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "", "Ljava/io/File;", "c", "Ljava/util/List;", "()Ljava/util/List;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "o", "(Z)V", "readable", "f", "i", "q", "zombie", "Lne/d$b;", "Lne/d$b;", "()Lne/d$b;", "l", "(Lne/d$b;)V", "currentEditor", "h", "I", "()I", "n", "(I)V", "lockingSourceCount", "", "J", "()J", "p", "(J)V", "sequenceNumber", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long[] lengths;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<File> cleanFiles;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<File> dirtyFiles;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean readable;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean zombie;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private b currentEditor;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private int lockingSourceCount;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private long sequenceNumber;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ d f41106j;

        /* JADX INFO: compiled from: DiskLruCache.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"ne/d$c$a", "Lze/o;", "Lqc/E;", "close", "()V", "", "u", "Z", "closed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class a extends AbstractC3383o {

            /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
            private boolean closed;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ d f41108v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ c f41109w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(L l10, d dVar, c cVar) {
                super(l10);
                this.f41108v = dVar;
                this.f41109w = cVar;
            }

            @Override // ze.AbstractC3383o, ze.L, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.closed) {
                    return;
                }
                this.closed = true;
                d dVar = this.f41108v;
                c cVar = this.f41109w;
                synchronized (dVar) {
                    try {
                        cVar.n(cVar.getLockingSourceCount() - 1);
                        if (cVar.getLockingSourceCount() == 0 && cVar.getZombie()) {
                            dVar.J1(cVar);
                        }
                        E e10 = E.f45250a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(d dVar, String key) {
            l.g(key, "key");
            this.f41106j = dVar;
            this.key = key;
            this.lengths = new long[dVar.getValueCount()];
            this.cleanFiles = new ArrayList();
            this.dirtyFiles = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            int valueCount = dVar.getValueCount();
            for (int i10 = 0; i10 < valueCount; i10++) {
                sb2.append(i10);
                this.cleanFiles.add(new File(this.f41106j.getDirectory(), sb2.toString()));
                sb2.append(".tmp");
                this.dirtyFiles.add(new File(this.f41106j.getDirectory(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void j(List<String> strings) throws IOException {
            throw new IOException("unexpected journal line: " + strings);
        }

        private final L k(int index) {
            L lA = this.f41106j.getFileSystem().a(this.cleanFiles.get(index));
            if (this.f41106j.civilizedFileSystem) {
                return lA;
            }
            this.lockingSourceCount++;
            return new a(lA, this.f41106j, this);
        }

        public final List<File> a() {
            return this.cleanFiles;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        public final List<File> c() {
            return this.dirtyFiles;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long[] getLengths() {
            return this.lengths;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLockingSourceCount() {
            return this.lockingSourceCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final long getSequenceNumber() {
            return this.sequenceNumber;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        public final void l(b bVar) {
            this.currentEditor = bVar;
        }

        public final void m(List<String> strings) throws IOException {
            l.g(strings, "strings");
            if (strings.size() != this.f41106j.getValueCount()) {
                j(strings);
                throw new C3142e();
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.lengths[i10] = Long.parseLong(strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                j(strings);
                throw new C3142e();
            }
        }

        public final void n(int i10) {
            this.lockingSourceCount = i10;
        }

        public final void o(boolean z10) {
            this.readable = z10;
        }

        public final void p(long j10) {
            this.sequenceNumber = j10;
        }

        public final void q(boolean z10) {
            this.zombie = z10;
        }

        public final C0466d r() {
            d dVar = this.f41106j;
            if (le.e.f39778h && !Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
            }
            if (!this.readable) {
                return null;
            }
            if (!this.f41106j.civilizedFileSystem && (this.currentEditor != null || this.zombie)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.lengths.clone();
            try {
                int valueCount = this.f41106j.getValueCount();
                for (int i10 = 0; i10 < valueCount; i10++) {
                    arrayList.add(k(i10));
                }
                return new C0466d(this.f41106j, this.key, this.sequenceNumber, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    le.e.m((L) it.next());
                }
                try {
                    this.f41106j.J1(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(InterfaceC3374f writer) {
            l.g(writer, "writer");
            for (long j10 : this.lengths) {
                writer.Y(32).B1(j10);
            }
        }
    }

    /* JADX INFO: renamed from: ne.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0018\u00010\rR\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lne/d$d;", "Ljava/io/Closeable;", "", "key", "", "sequenceNumber", "", "Lze/L;", "sources", "", "lengths", "<init>", "(Lne/d;Ljava/lang/String;JLjava/util/List;[J)V", "Lne/d$b;", "Lne/d;", "b", "()Lne/d$b;", "", "index", "c", "(I)Lze/L;", "Lqc/E;", "close", "()V", "q", "Ljava/lang/String;", "u", "J", "v", "Ljava/util/List;", "w", "[J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class C0466d implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final long sequenceNumber;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final List<L> sources;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private final long[] lengths;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ d f41114x;

        /* JADX WARN: Multi-variable type inference failed */
        public C0466d(d dVar, String key, long j10, List<? extends L> sources, long[] lengths) {
            l.g(key, "key");
            l.g(sources, "sources");
            l.g(lengths, "lengths");
            this.f41114x = dVar;
            this.key = key;
            this.sequenceNumber = j10;
            this.sources = sources;
            this.lengths = lengths;
        }

        public final b b() {
            return this.f41114x.i0(this.key, this.sequenceNumber);
        }

        public final L c(int index) {
            return this.sources.get(index);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<L> it = this.sources.iterator();
            while (it.hasNext()) {
                le.e.m(it.next());
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ne/d$e", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class e extends oe.a {
        e(String str) {
            super(str, false, 2, null);
        }

        @Override // oe.a
        public long f() {
            d dVar = d.this;
            synchronized (dVar) {
                if (!dVar.initialized || dVar.getClosed()) {
                    return -1L;
                }
                try {
                    dVar.L1();
                } catch (IOException unused) {
                    dVar.mostRecentTrimFailed = true;
                }
                try {
                    if (dVar.Y0()) {
                        dVar.u1();
                        dVar.redundantOpCount = 0;
                    }
                } catch (IOException unused2) {
                    dVar.mostRecentRebuildFailed = true;
                    dVar.journalWriter = w.c(w.b());
                }
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/io/IOException;", "it", "Lqc/E;", "a", "(Ljava/io/IOException;)V"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class f extends n implements Function1<IOException, E> {
        f() {
            super(1);
        }

        public final void a(IOException it) {
            l.g(it, "it");
            d dVar = d.this;
            if (!le.e.f39778h || Thread.holdsLock(dVar)) {
                d.this.hasJournalErrors = true;
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(IOException iOException) {
            a(iOException);
            return E.f45250a;
        }
    }

    public d(te.a fileSystem, File directory, int i10, int i11, long j10, oe.e taskRunner) {
        l.g(fileSystem, "fileSystem");
        l.g(directory, "directory");
        l.g(taskRunner, "taskRunner");
        this.fileSystem = fileSystem;
        this.directory = directory;
        this.appVersion = i10;
        this.valueCount = i11;
        this.maxSize = j10;
        this.lruEntries = new LinkedHashMap<>(0, 0.75f, true);
        this.cleanupQueue = taskRunner.i();
        this.cleanupTask = new e(le.e.f39779i + " Cache");
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = new File(directory, f41059P);
        this.journalFileTmp = new File(directory, f41060Q);
        this.journalFileBackup = new File(directory, f41061R);
    }

    private final boolean K1() {
        for (c toEvict : this.lruEntries.values()) {
            if (!toEvict.getZombie()) {
                l.f(toEvict, "toEvict");
                J1(toEvict);
                return true;
            }
        }
        return false;
    }

    private final void M1(String key) {
        if (f41065V.b(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    private final synchronized void T() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Y0() {
        int i10 = this.redundantOpCount;
        return i10 >= 2000 && i10 >= this.lruEntries.size();
    }

    private final InterfaceC3374f b1() {
        return w.c(new ne.e(this.fileSystem.g(this.journalFile), new f()));
    }

    private final void d1() {
        this.fileSystem.f(this.journalFileTmp);
        Iterator<c> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            l.f(next, "i.next()");
            c cVar = next;
            int i10 = 0;
            if (cVar.getCurrentEditor() == null) {
                int i11 = this.valueCount;
                while (i10 < i11) {
                    this.size += cVar.getLengths()[i10];
                    i10++;
                }
            } else {
                cVar.l(null);
                int i12 = this.valueCount;
                while (i10 < i12) {
                    this.fileSystem.f(cVar.a().get(i10));
                    this.fileSystem.f(cVar.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    public static /* synthetic */ b j0(d dVar, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = f41064U;
        }
        return dVar.i0(str, j10);
    }

    private final void n1() throws IOException {
        InterfaceC3375g interfaceC3375gD = w.d(this.fileSystem.a(this.journalFile));
        try {
            String strA1 = interfaceC3375gD.a1();
            String strA2 = interfaceC3375gD.a1();
            String strA3 = interfaceC3375gD.a1();
            String strA4 = interfaceC3375gD.a1();
            String strA5 = interfaceC3375gD.a1();
            if (!l.c(f41062S, strA1) || !l.c(f41063T, strA2) || !l.c(String.valueOf(this.appVersion), strA3) || !l.c(String.valueOf(this.valueCount), strA4) || strA5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strA1 + ", " + strA2 + ", " + strA4 + ", " + strA5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    t1(interfaceC3375gD.a1());
                    i10++;
                } catch (EOFException unused) {
                    this.redundantOpCount = i10 - this.lruEntries.size();
                    if (interfaceC3375gD.X()) {
                        this.journalWriter = b1();
                    } else {
                        u1();
                    }
                    E e10 = E.f45250a;
                    Cc.a.a(interfaceC3375gD, null);
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(interfaceC3375gD, th);
                throw th2;
            }
        }
    }

    private final void t1(String line) throws IOException {
        String strSubstring;
        int iY = Zd.l.Y(line, ' ', 0, false, 6, null);
        if (iY == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i10 = iY + 1;
        int iY2 = Zd.l.Y(line, ' ', i10, false, 4, null);
        if (iY2 == -1) {
            strSubstring = line.substring(i10);
            l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str = f41068Y;
            if (iY == str.length() && Zd.l.H(line, str, false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i10, iY2);
            l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        c cVar = this.lruEntries.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.lruEntries.put(strSubstring, cVar);
        }
        if (iY2 != -1) {
            String str2 = f41066W;
            if (iY == str2.length() && Zd.l.H(line, str2, false, 2, null)) {
                String strSubstring2 = line.substring(iY2 + 1);
                l.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List<String> listZ0 = Zd.l.z0(strSubstring2, new char[]{' '}, false, 0, 6, null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(listZ0);
                return;
            }
        }
        if (iY2 == -1) {
            String str3 = f41067X;
            if (iY == str3.length() && Zd.l.H(line, str3, false, 2, null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (iY2 == -1) {
            String str4 = f41069Z;
            if (iY == str4.length() && Zd.l.H(line, str4, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    public final File getDirectory() {
        return this.directory;
    }

    public final boolean J1(c entry) {
        InterfaceC3374f interfaceC3374f;
        l.g(entry, "entry");
        if (!this.civilizedFileSystem) {
            if (entry.getLockingSourceCount() > 0 && (interfaceC3374f = this.journalWriter) != null) {
                interfaceC3374f.A0(f41067X);
                interfaceC3374f.Y(32);
                interfaceC3374f.A0(entry.getKey());
                interfaceC3374f.Y(10);
                interfaceC3374f.flush();
            }
            if (entry.getLockingSourceCount() > 0 || entry.getCurrentEditor() != null) {
                entry.q(true);
                return true;
            }
        }
        b currentEditor = entry.getCurrentEditor();
        if (currentEditor != null) {
            currentEditor.c();
        }
        int i10 = this.valueCount;
        for (int i11 = 0; i11 < i10; i11++) {
            this.fileSystem.f(entry.a().get(i11));
            this.size -= entry.getLengths()[i11];
            entry.getLengths()[i11] = 0;
        }
        this.redundantOpCount++;
        InterfaceC3374f interfaceC3374f2 = this.journalWriter;
        if (interfaceC3374f2 != null) {
            interfaceC3374f2.A0(f41068Y);
            interfaceC3374f2.Y(32);
            interfaceC3374f2.A0(entry.getKey());
            interfaceC3374f2.Y(10);
        }
        this.lruEntries.remove(entry.getKey());
        if (Y0()) {
            oe.d.j(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return true;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final te.a getFileSystem() {
        return this.fileSystem;
    }

    public final void L1() {
        while (this.size > this.maxSize) {
            if (!K1()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final int getValueCount() {
        return this.valueCount;
    }

    public final synchronized void V0() {
        try {
            if (le.e.f39778h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.initialized) {
                return;
            }
            if (this.fileSystem.d(this.journalFileBackup)) {
                if (this.fileSystem.d(this.journalFile)) {
                    this.fileSystem.f(this.journalFileBackup);
                } else {
                    this.fileSystem.e(this.journalFileBackup, this.journalFile);
                }
            }
            this.civilizedFileSystem = le.e.F(this.fileSystem, this.journalFileBackup);
            if (this.fileSystem.d(this.journalFile)) {
                try {
                    n1();
                    d1();
                    this.initialized = true;
                    return;
                } catch (IOException e10) {
                    ue.j.INSTANCE.g().k("DiskLruCache " + this.directory + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        e0();
                        this.closed = false;
                        u1();
                        this.initialized = true;
                    } catch (Throwable th) {
                        this.closed = false;
                        throw th;
                    }
                }
            }
            u1();
            this.initialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b0(b editor, boolean success) {
        l.g(editor, "editor");
        c entry = editor.getEntry();
        if (!l.c(entry.getCurrentEditor(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (success && !entry.getReadable()) {
            int i10 = this.valueCount;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] written = editor.getWritten();
                l.d(written);
                if (!written[i11]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.fileSystem.d(entry.c().get(i11))) {
                    editor.a();
                    return;
                }
            }
        }
        int i12 = this.valueCount;
        for (int i13 = 0; i13 < i12; i13++) {
            File file = entry.c().get(i13);
            if (!success || entry.getZombie()) {
                this.fileSystem.f(file);
            } else if (this.fileSystem.d(file)) {
                File file2 = entry.a().get(i13);
                this.fileSystem.e(file, file2);
                long j10 = entry.getLengths()[i13];
                long jH = this.fileSystem.h(file2);
                entry.getLengths()[i13] = jH;
                this.size = (this.size - j10) + jH;
            }
        }
        entry.l(null);
        if (entry.getZombie()) {
            J1(entry);
            return;
        }
        this.redundantOpCount++;
        InterfaceC3374f interfaceC3374f = this.journalWriter;
        l.d(interfaceC3374f);
        if (entry.getReadable() || success) {
            entry.o(true);
            interfaceC3374f.A0(f41066W).Y(32);
            interfaceC3374f.A0(entry.getKey());
            entry.s(interfaceC3374f);
            interfaceC3374f.Y(10);
            if (success) {
                long j11 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j11;
                entry.p(j11);
            }
        } else {
            this.lruEntries.remove(entry.getKey());
            interfaceC3374f.A0(f41068Y).Y(32);
            interfaceC3374f.A0(entry.getKey());
            interfaceC3374f.Y(10);
        }
        interfaceC3374f.flush();
        if (this.size > this.maxSize || Y0()) {
            oe.d.j(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b currentEditor;
        try {
            if (this.initialized && !this.closed) {
                Collection<c> collectionValues = this.lruEntries.values();
                l.f(collectionValues, "lruEntries.values");
                for (c cVar : (c[]) collectionValues.toArray(new c[0])) {
                    if (cVar.getCurrentEditor() != null && (currentEditor = cVar.getCurrentEditor()) != null) {
                        currentEditor.c();
                    }
                }
                L1();
                InterfaceC3374f interfaceC3374f = this.journalWriter;
                l.d(interfaceC3374f);
                interfaceC3374f.close();
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e0() {
        close();
        this.fileSystem.c(this.directory);
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.initialized) {
            T();
            L1();
            InterfaceC3374f interfaceC3374f = this.journalWriter;
            l.d(interfaceC3374f);
            interfaceC3374f.flush();
        }
    }

    public final synchronized b i0(String key, long expectedSequenceNumber) {
        l.g(key, "key");
        V0();
        T();
        M1(key);
        c cVar = this.lruEntries.get(key);
        if (expectedSequenceNumber != f41064U && (cVar == null || cVar.getSequenceNumber() != expectedSequenceNumber)) {
            return null;
        }
        if ((cVar != null ? cVar.getCurrentEditor() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.getLockingSourceCount() != 0) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            InterfaceC3374f interfaceC3374f = this.journalWriter;
            l.d(interfaceC3374f);
            interfaceC3374f.A0(f41067X).Y(32).A0(key).Y(10);
            interfaceC3374f.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, key);
                this.lruEntries.put(key, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        oe.d.j(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        return null;
    }

    public final synchronized C0466d m0(String key) {
        l.g(key, "key");
        V0();
        T();
        M1(key);
        c cVar = this.lruEntries.get(key);
        if (cVar == null) {
            return null;
        }
        C0466d c0466dR = cVar.r();
        if (c0466dR == null) {
            return null;
        }
        this.redundantOpCount++;
        InterfaceC3374f interfaceC3374f = this.journalWriter;
        l.d(interfaceC3374f);
        interfaceC3374f.A0(f41069Z).Y(32).A0(key).Y(10);
        if (Y0()) {
            oe.d.j(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return c0466dR;
    }

    public final synchronized void u1() {
        try {
            InterfaceC3374f interfaceC3374f = this.journalWriter;
            if (interfaceC3374f != null) {
                interfaceC3374f.close();
            }
            InterfaceC3374f interfaceC3374fC = w.c(this.fileSystem.b(this.journalFileTmp));
            try {
                interfaceC3374fC.A0(f41062S).Y(10);
                interfaceC3374fC.A0(f41063T).Y(10);
                interfaceC3374fC.B1(this.appVersion).Y(10);
                interfaceC3374fC.B1(this.valueCount).Y(10);
                interfaceC3374fC.Y(10);
                for (c cVar : this.lruEntries.values()) {
                    if (cVar.getCurrentEditor() != null) {
                        interfaceC3374fC.A0(f41067X).Y(32);
                        interfaceC3374fC.A0(cVar.getKey());
                        interfaceC3374fC.Y(10);
                    } else {
                        interfaceC3374fC.A0(f41066W).Y(32);
                        interfaceC3374fC.A0(cVar.getKey());
                        cVar.s(interfaceC3374fC);
                        interfaceC3374fC.Y(10);
                    }
                }
                E e10 = E.f45250a;
                Cc.a.a(interfaceC3374fC, null);
                if (this.fileSystem.d(this.journalFile)) {
                    this.fileSystem.e(this.journalFile, this.journalFileBackup);
                }
                this.fileSystem.e(this.journalFileTmp, this.journalFile);
                this.fileSystem.f(this.journalFileBackup);
                this.journalWriter = b1();
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(interfaceC3374fC, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final synchronized boolean w1(String key) {
        l.g(key, "key");
        V0();
        T();
        M1(key);
        c cVar = this.lruEntries.get(key);
        if (cVar == null) {
            return false;
        }
        boolean zJ1 = J1(cVar);
        if (zJ1 && this.size <= this.maxSize) {
            this.mostRecentTrimFailed = false;
        }
        return zJ1;
    }
}
