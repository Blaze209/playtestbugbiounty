package Y2;

import Fc.o;
import Zd.j;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p017ae.C1311i;
import p017ae.M;
import p017ae.N;
import p017ae.R0;
import p238p3.C3057c;
import p262qc.C3138a;
import p262qc.E;
import p262qc.p;
import ze.AbstractC3380l;
import ze.AbstractC3381m;
import ze.C;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.J;
import ze.w;

/* JADX INFO: compiled from: DiskLruCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\b\t*\u0001`\b\u0000\u0018\u0000 c2\u00060\u0001j\u0002`\u0002:\u0004defgB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J#\u0010 \u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001cR\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001e2\n\u0010%\u001a\u00060$R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\u001e\u00101\u001a\b\u0018\u000100R\u00020\u00002\u0006\u0010-\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0018\u00010\u001cR\u00020\u00002\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010>\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107R\u0014\u0010@\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00107R\u0014\u0010B\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00107R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060$R\u00020\u00000C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010O\u001a\u00060Kj\u0002`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00109R\u0016\u0010S\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010;R\u0018\u0010V\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010\\\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010XR\u0016\u0010]\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010XR\u0016\u0010_\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010XR\u0014\u0010\u0004\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006h"}, d2 = {"LY2/c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lze/l;", "fileSystem", "Lze/C;", "directory", "Lae/J;", "cleanupDispatcher", "", "maxSize", "", "appVersion", "valueCount", "<init>", "(Lze/l;Lze/C;Lae/J;JII)V", "Lqc/E;", "J1", "()V", "Lze/f;", "t1", "()Lze/f;", "", "line", "K1", "(Ljava/lang/String;)V", "w1", "P1", "LY2/c$b;", "editor", "", "success", "L0", "(LY2/c$b;Z)V", "d1", "()Z", "LY2/c$c;", "entry", "L1", "(LY2/c$c;)Z", "B0", "N1", "M1", "T0", "n1", "key", "O1", "b1", "LY2/c$d;", "Y0", "(Ljava/lang/String;)LY2/c$d;", "V0", "(Ljava/lang/String;)LY2/c$b;", "close", "q", "Lze/C;", "u", "J", "v", "I", "w", "x", "journalFile", "y", "journalFileTmp", "z", "journalFileBackup", "", "A", "Ljava/util/Map;", "lruEntries", "Lae/M;", "B", "Lae/M;", "cleanupScope", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "C", "Ljava/lang/Object;", "lock", "D", "size", "E", "operationsSinceRewrite", "F", "Lze/f;", "journalWriter", "G", "Z", "hasJournalErrors", "H", "initialized", "closed", "mostRecentTrimFailed", "K", "mostRecentRebuildFailed", "Y2/c$e", "L", "LY2/c$e;", "M", "d", "b", "c", "a", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final j f11071N = new j("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Map<String, C0163c> lruEntries;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final M cleanupScope;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private int operationsSinceRewrite;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3374f journalWriter;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean hasJournalErrors;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private final e fileSystem;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C directory;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int appVersion;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int valueCount;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final C journalFile;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final C journalFileTmp;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final C journalFileBackup;

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\b\u0018\u00010\u0014R\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"LY2/c$b;", "", "LY2/c$c;", "LY2/c;", "entry", "<init>", "(LY2/c;LY2/c$c;)V", "", "success", "Lqc/E;", "d", "(Z)V", "", "index", "Lze/C;", "f", "(I)Lze/C;", "e", "()V", "b", "LY2/c$d;", "c", "()LY2/c$d;", "a", "LY2/c$c;", "g", "()LY2/c$c;", "Z", "closed", "", "[Z", "h", "()[Z", "written", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C0163c entry;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean[] written;

        public b(C0163c c0163c) {
            this.entry = c0163c;
            this.written = new boolean[c.this.valueCount];
        }

        private final void d(boolean success) {
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (l.c(this.entry.getCurrentEditor(), this)) {
                        cVar.L0(this, success);
                    }
                    this.closed = true;
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void a() {
            d(false);
        }

        public final void b() {
            d(true);
        }

        public final d c() {
            d dVarY0;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                b();
                dVarY0 = cVar.Y0(this.entry.getKey());
            }
            return dVarY0;
        }

        public final void e() {
            if (l.c(this.entry.getCurrentEditor(), this)) {
                this.entry.m(true);
            }
        }

        public final C f(int index) {
            C c10;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                this.written[index] = true;
                C c11 = this.entry.c().get(index);
                p238p3.j.b(cVar.fileSystem, c11, false, 2, null);
                c10 = c11;
            }
            return c10;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final C0163c getEntry() {
            return this.entry;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }
    }

    /* JADX INFO: renamed from: Y2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"LY2/c$c;", "", "", "key", "<init>", "(LY2/c;Ljava/lang/String;)V", "", "strings", "Lqc/E;", "j", "(Ljava/util/List;)V", "Lze/f;", "writer", "o", "(Lze/f;)V", "LY2/c$d;", "LY2/c;", "n", "()LY2/c$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Lze/C;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "l", "(Z)V", "readable", "f", "h", "m", "zombie", "LY2/c$b;", "LY2/c$b;", "()LY2/c$b;", "i", "(LY2/c$b;)V", "currentEditor", "", "I", "()I", "k", "(I)V", "lockingSnapshotCount", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class C0163c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long[] lengths;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<C> cleanFiles;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<C> dirtyFiles;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean readable;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean zombie;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private b currentEditor;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private int lockingSnapshotCount;

        public C0163c(String str) {
            this.key = str;
            this.lengths = new long[c.this.valueCount];
            this.cleanFiles = new ArrayList<>(c.this.valueCount);
            this.dirtyFiles = new ArrayList<>(c.this.valueCount);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = c.this.valueCount;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.cleanFiles.add(c.this.directory.n(sb2.toString()));
                sb2.append(".tmp");
                this.dirtyFiles.add(c.this.directory.n(sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final ArrayList<C> a() {
            return this.cleanFiles;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        public final ArrayList<C> c() {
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
        public final int getLockingSnapshotCount() {
            return this.lockingSnapshotCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        public final void i(b bVar) {
            this.currentEditor = bVar;
        }

        public final void j(List<String> strings) throws IOException {
            if (strings.size() != c.this.valueCount) {
                throw new IOException("unexpected journal line: " + strings);
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.lengths[i10] = Long.parseLong(strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + strings);
            }
        }

        public final void k(int i10) {
            this.lockingSnapshotCount = i10;
        }

        public final void l(boolean z10) {
            this.readable = z10;
        }

        public final void m(boolean z10) {
            this.zombie = z10;
        }

        public final d n() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList<C> arrayList = this.cleanFiles;
            c cVar = c.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!cVar.fileSystem.j(arrayList.get(i10))) {
                    try {
                        cVar.L1(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.lockingSnapshotCount++;
            return c.this.new d(this);
        }

        public final void o(InterfaceC3374f writer) {
            for (long j10 : this.lengths) {
                writer.Y(32).B1(j10);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"LY2/c$d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "LY2/c$c;", "LY2/c;", "entry", "<init>", "(LY2/c;LY2/c$c;)V", "", "index", "Lze/C;", "c", "(I)Lze/C;", "Lqc/E;", "close", "()V", "LY2/c$b;", "b", "()LY2/c$b;", "q", "LY2/c$c;", "getEntry", "()LY2/c$c;", "", "u", "Z", "closed", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class d implements AutoCloseable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final C0163c entry;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public d(C0163c c0163c) {
            this.entry = c0163c;
        }

        public final b b() {
            b bVarV0;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                close();
                bVarV0 = cVar.V0(this.entry.getKey());
            }
            return bVarV0;
        }

        public final C c(int index) {
            if (this.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.entry.a().get(index);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    C0163c c0163c = this.entry;
                    c0163c.k(c0163c.getLockingSnapshotCount() - 1);
                    if (this.entry.getLockingSnapshotCount() == 0 && this.entry.getZombie()) {
                        cVar.L1(this.entry);
                    }
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Y2/c$e", "Lze/m;", "Lze/C;", "file", "", "mustCreate", "Lze/J;", "p", "(Lze/C;Z)Lze/J;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends AbstractC3381m {
        e(AbstractC3380l abstractC3380l) {
            super(abstractC3380l);
        }

        @Override // ze.AbstractC3381m, ze.AbstractC3380l
        public J p(C file, boolean mustCreate) {
            C cL = file.l();
            if (cL != null) {
                d(cL);
            }
            return super.p(file, mustCreate);
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f11107q;

        f(p352wc.d<? super f> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return c.this.new f(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((f) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f11107q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            Object obj2 = c.this.lock;
            c cVar = c.this;
            synchronized (obj2) {
                if (!cVar.initialized || cVar.closed) {
                    return E.f45250a;
                }
                try {
                    cVar.N1();
                } catch (IOException unused) {
                    cVar.mostRecentTrimFailed = true;
                }
                try {
                    if (cVar.d1()) {
                        cVar.P1();
                    }
                } catch (IOException unused2) {
                    cVar.mostRecentRebuildFailed = true;
                    cVar.journalWriter = w.c(w.b());
                }
                return E.f45250a;
            }
        }
    }

    public c(AbstractC3380l abstractC3380l, C c10, p017ae.J j10, long j11, int i10, int i11) {
        this.directory = c10;
        this.maxSize = j11;
        this.appVersion = i10;
        this.valueCount = i11;
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = c10.n("journal");
        this.journalFileTmp = c10.n("journal.tmp");
        this.journalFileBackup = c10.n("journal.bkp");
        this.lruEntries = C3057c.b(0, 0.0f, 3, null);
        this.cleanupScope = N.a(R0.b(null, 1, null).j0(p017ae.J.M1(j10, 1, null, 2, null)));
        this.lock = new Object();
        this.fileSystem = new e(abstractC3380l);
    }

    private final void B0() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    private final void J1() throws Throwable {
        InterfaceC3375g interfaceC3375gD = w.d(this.fileSystem.q(this.journalFile));
        try {
            String strA1 = interfaceC3375gD.a1();
            String strA2 = interfaceC3375gD.a1();
            String strA3 = interfaceC3375gD.a1();
            String strA4 = interfaceC3375gD.a1();
            String strA5 = interfaceC3375gD.a1();
            if (!l.c("libcore.io.DiskLruCache", strA1) || !l.c("1", strA2) || !l.c(String.valueOf(this.appVersion), strA3) || !l.c(String.valueOf(this.valueCount), strA4) || strA5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strA1 + ", " + strA2 + ", " + strA3 + ", " + strA4 + ", " + strA5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    K1(interfaceC3375gD.a1());
                    i10++;
                } catch (EOFException unused) {
                    this.operationsSinceRewrite = i10 - this.lruEntries.size();
                    if (interfaceC3375gD.X()) {
                        this.journalWriter = t1();
                    } else {
                        P1();
                    }
                    E e10 = E.f45250a;
                    if (interfaceC3375gD != null) {
                        try {
                            interfaceC3375gD.close();
                        } catch (Throwable th) {
                            th = th;
                            if (th != null) {
                                throw th;
                            }
                        }
                    }
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (interfaceC3375gD != null) {
                try {
                    interfaceC3375gD.close();
                } catch (Throwable th3) {
                    C3138a.a(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
        }
    }

    private final void K1(String line) throws IOException {
        String strSubstring;
        int iY = Zd.l.Y(line, ' ', 0, false, 6, null);
        if (iY == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i10 = iY + 1;
        int iY2 = Zd.l.Y(line, ' ', i10, false, 4, null);
        if (iY2 == -1) {
            strSubstring = line.substring(i10);
            l.f(strSubstring, "substring(...)");
            if (iY == 6 && Zd.l.H(line, "REMOVE", false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i10, iY2);
            l.f(strSubstring, "substring(...)");
        }
        Map<String, C0163c> map = this.lruEntries;
        C0163c c0163c = map.get(strSubstring);
        if (c0163c == null) {
            c0163c = new C0163c(strSubstring);
            map.put(strSubstring, c0163c);
        }
        C0163c c0163c2 = c0163c;
        if (iY2 != -1 && iY == 5 && Zd.l.H(line, "CLEAN", false, 2, null)) {
            String strSubstring2 = line.substring(iY2 + 1);
            l.f(strSubstring2, "substring(...)");
            List<String> listZ0 = Zd.l.z0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            c0163c2.l(true);
            c0163c2.i(null);
            c0163c2.j(listZ0);
            return;
        }
        if (iY2 == -1 && iY == 5 && Zd.l.H(line, "DIRTY", false, 2, null)) {
            c0163c2.i(new b(c0163c2));
            return;
        }
        if (iY2 == -1 && iY == 4 && Zd.l.H(line, "READ", false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(b editor, boolean success) {
        synchronized (this.lock) {
            C0163c entry = editor.getEntry();
            if (!l.c(entry.getCurrentEditor(), editor)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!success || entry.getZombie()) {
                int i10 = this.valueCount;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.fileSystem.h(entry.c().get(i11));
                }
            } else {
                int i12 = this.valueCount;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (editor.getWritten()[i13] && !this.fileSystem.j(entry.c().get(i13))) {
                        editor.a();
                        return;
                    }
                }
                int i14 = this.valueCount;
                for (int i15 = 0; i15 < i14; i15++) {
                    C c10 = entry.c().get(i15);
                    C c11 = entry.a().get(i15);
                    if (this.fileSystem.j(c10)) {
                        this.fileSystem.c(c10, c11);
                    } else {
                        p238p3.j.b(this.fileSystem, entry.a().get(i15), false, 2, null);
                    }
                    long j10 = entry.getLengths()[i15];
                    Long size = this.fileSystem.l(c11).getSize();
                    long jLongValue = size != null ? size.longValue() : 0L;
                    entry.getLengths()[i15] = jLongValue;
                    this.size = (this.size - j10) + jLongValue;
                }
            }
            entry.i(null);
            if (entry.getZombie()) {
                L1(entry);
                return;
            }
            this.operationsSinceRewrite++;
            InterfaceC3374f interfaceC3374f = this.journalWriter;
            l.d(interfaceC3374f);
            if (success || entry.getReadable()) {
                entry.l(true);
                interfaceC3374f.A0("CLEAN");
                interfaceC3374f.Y(32);
                interfaceC3374f.A0(entry.getKey());
                entry.o(interfaceC3374f);
                interfaceC3374f.Y(10);
            } else {
                this.lruEntries.remove(entry.getKey());
                interfaceC3374f.A0("REMOVE");
                interfaceC3374f.Y(32);
                interfaceC3374f.A0(entry.getKey());
                interfaceC3374f.Y(10);
            }
            interfaceC3374f.flush();
            if (this.size > this.maxSize || d1()) {
                n1();
            }
            E e10 = E.f45250a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L1(C0163c entry) {
        InterfaceC3374f interfaceC3374f;
        if (entry.getLockingSnapshotCount() > 0 && (interfaceC3374f = this.journalWriter) != null) {
            interfaceC3374f.A0("DIRTY");
            interfaceC3374f.Y(32);
            interfaceC3374f.A0(entry.getKey());
            interfaceC3374f.Y(10);
            interfaceC3374f.flush();
        }
        if (entry.getLockingSnapshotCount() > 0 || entry.getCurrentEditor() != null) {
            entry.m(true);
            return true;
        }
        int i10 = this.valueCount;
        for (int i11 = 0; i11 < i10; i11++) {
            this.fileSystem.h(entry.a().get(i11));
            this.size -= entry.getLengths()[i11];
            entry.getLengths()[i11] = 0;
        }
        this.operationsSinceRewrite++;
        InterfaceC3374f interfaceC3374f2 = this.journalWriter;
        if (interfaceC3374f2 != null) {
            interfaceC3374f2.A0("REMOVE");
            interfaceC3374f2.Y(32);
            interfaceC3374f2.A0(entry.getKey());
            interfaceC3374f2.Y(10);
            interfaceC3374f2.flush();
        }
        this.lruEntries.remove(entry.getKey());
        if (d1()) {
            n1();
        }
        return true;
    }

    private final boolean M1() {
        for (C0163c c0163c : this.lruEntries.values()) {
            if (!c0163c.getZombie()) {
                L1(c0163c);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N1() {
        while (this.size > this.maxSize) {
            if (!M1()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    private final void O1(String key) {
        if (f11071N.b(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1() {
        Throwable th;
        synchronized (this.lock) {
            try {
                InterfaceC3374f interfaceC3374f = this.journalWriter;
                if (interfaceC3374f != null) {
                    interfaceC3374f.close();
                }
                InterfaceC3374f interfaceC3374fC = w.c(this.fileSystem.p(this.journalFileTmp, false));
                try {
                    interfaceC3374fC.A0("libcore.io.DiskLruCache").Y(10);
                    interfaceC3374fC.A0("1").Y(10);
                    interfaceC3374fC.B1(this.appVersion).Y(10);
                    interfaceC3374fC.B1(this.valueCount).Y(10);
                    interfaceC3374fC.Y(10);
                    for (C0163c c0163c : this.lruEntries.values()) {
                        if (c0163c.getCurrentEditor() != null) {
                            interfaceC3374fC.A0("DIRTY");
                            interfaceC3374fC.Y(32);
                            interfaceC3374fC.A0(c0163c.getKey());
                            interfaceC3374fC.Y(10);
                        } else {
                            interfaceC3374fC.A0("CLEAN");
                            interfaceC3374fC.Y(32);
                            interfaceC3374fC.A0(c0163c.getKey());
                            c0163c.o(interfaceC3374fC);
                            interfaceC3374fC.Y(10);
                        }
                    }
                    E e10 = E.f45250a;
                    if (interfaceC3374fC != null) {
                        try {
                            interfaceC3374fC.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    th = null;
                } catch (Throwable th3) {
                    if (interfaceC3374fC != null) {
                        try {
                            interfaceC3374fC.close();
                        } catch (Throwable th4) {
                            C3138a.a(th3, th4);
                        }
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                if (this.fileSystem.j(this.journalFile)) {
                    this.fileSystem.c(this.journalFile, this.journalFileBackup);
                    this.fileSystem.c(this.journalFileTmp, this.journalFile);
                    this.fileSystem.h(this.journalFileBackup);
                } else {
                    this.fileSystem.c(this.journalFileTmp, this.journalFile);
                }
                this.journalWriter = t1();
                this.operationsSinceRewrite = 0;
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
                E e11 = E.f45250a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    private final void T0() throws IOException {
        close();
        p238p3.j.c(this.fileSystem, this.directory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d1() {
        return this.operationsSinceRewrite >= 2000;
    }

    private final void n1() {
        C1311i.d(this.cleanupScope, null, null, new f(null), 3, null);
    }

    private final InterfaceC3374f t1() {
        return w.c(new Y2.d(this.fileSystem.a(this.journalFile), new Function1() { // from class: Y2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c.u1(this.f11069q, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E u1(c cVar, IOException iOException) {
        cVar.hasJournalErrors = true;
        return E.f45250a;
    }

    private final void w1() {
        Iterator<C0163c> it = this.lruEntries.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            C0163c next = it.next();
            int i10 = 0;
            if (next.getCurrentEditor() == null) {
                int i11 = this.valueCount;
                while (i10 < i11) {
                    j10 += next.getLengths()[i10];
                    i10++;
                }
            } else {
                next.i(null);
                int i12 = this.valueCount;
                while (i10 < i12) {
                    this.fileSystem.h(next.a().get(i10));
                    this.fileSystem.h(next.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.size = j10;
    }

    public final b V0(String key) {
        synchronized (this.lock) {
            B0();
            O1(key);
            b1();
            C0163c c0163c = this.lruEntries.get(key);
            if ((c0163c != null ? c0163c.getCurrentEditor() : null) != null) {
                return null;
            }
            if (c0163c != null && c0163c.getLockingSnapshotCount() != 0) {
                return null;
            }
            if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                InterfaceC3374f interfaceC3374f = this.journalWriter;
                l.d(interfaceC3374f);
                interfaceC3374f.A0("DIRTY");
                interfaceC3374f.Y(32);
                interfaceC3374f.A0(key);
                interfaceC3374f.Y(10);
                interfaceC3374f.flush();
                if (this.hasJournalErrors) {
                    return null;
                }
                if (c0163c == null) {
                    c0163c = new C0163c(key);
                    this.lruEntries.put(key, c0163c);
                }
                b bVar = new b(c0163c);
                c0163c.i(bVar);
                return bVar;
            }
            n1();
            return null;
        }
    }

    public final d Y0(String key) {
        d dVarN;
        synchronized (this.lock) {
            B0();
            O1(key);
            b1();
            C0163c c0163c = this.lruEntries.get(key);
            if (c0163c != null && (dVarN = c0163c.n()) != null) {
                this.operationsSinceRewrite++;
                InterfaceC3374f interfaceC3374f = this.journalWriter;
                l.d(interfaceC3374f);
                interfaceC3374f.A0("READ");
                interfaceC3374f.Y(32);
                interfaceC3374f.A0(key);
                interfaceC3374f.Y(10);
                interfaceC3374f.flush();
                if (d1()) {
                    n1();
                }
                return dVarN;
            }
            return null;
        }
    }

    public final void b1() {
        synchronized (this.lock) {
            try {
                if (this.initialized) {
                    return;
                }
                this.fileSystem.h(this.journalFileTmp);
                if (this.fileSystem.j(this.journalFileBackup)) {
                    if (this.fileSystem.j(this.journalFile)) {
                        this.fileSystem.h(this.journalFileBackup);
                    } else {
                        this.fileSystem.c(this.journalFileBackup, this.journalFile);
                    }
                }
                if (this.fileSystem.j(this.journalFile)) {
                    try {
                        J1();
                        w1();
                        this.initialized = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            T0();
                            this.closed = false;
                            P1();
                            this.initialized = true;
                            E e10 = E.f45250a;
                        } catch (Throwable th) {
                            this.closed = false;
                            throw th;
                        }
                    }
                }
                P1();
                this.initialized = true;
                E e11 = E.f45250a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                if (this.initialized && !this.closed) {
                    for (C0163c c0163c : (C0163c[]) this.lruEntries.values().toArray(new C0163c[0])) {
                        b currentEditor = c0163c.getCurrentEditor();
                        if (currentEditor != null) {
                            currentEditor.e();
                        }
                    }
                    N1();
                    N.e(this.cleanupScope, null, 1, null);
                    InterfaceC3374f interfaceC3374f = this.journalWriter;
                    l.d(interfaceC3374f);
                    interfaceC3374f.close();
                    this.journalWriter = null;
                    this.closed = true;
                    E e10 = E.f45250a;
                    return;
                }
                this.closed = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
