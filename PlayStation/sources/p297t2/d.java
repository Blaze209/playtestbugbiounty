package p297t2;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.E;
import p277rc.C3181o;
import p357x2.e;
import p357x2.f;
import p357x2.g;
import p357x2.h;
import p357x2.j;
import p357x2.k;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003!\u0011\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lt2/d;", "Lx2/h;", "Lt2/g;", "delegate", "Lt2/c;", "autoCloser", "<init>", "(Lx2/h;Lt2/c;)V", "", "enabled", "Lqc/E;", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "q", "Lx2/h;", "b", "()Lx2/h;", "u", "Lt2/c;", "Lt2/d$a;", "v", "Lt2/d$a;", "autoClosingDb", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lx2/g;", "getWritableDatabase", "()Lx2/g;", "writableDatabase", "a", "c", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class d implements h, g {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final h delegate;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final p297t2.c autoCloser;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final a autoClosingDb;

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010)\u001a\u00020!2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\t2\u0012\u0010(\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010'\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010,J)\u0010.\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010-\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010'0&H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0014R\u0016\u00106\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0014R(\u0010=\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0:\u0018\u0001098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lt2/d$a;", "Lx2/g;", "Lt2/c;", "autoCloser", "<init>", "(Lt2/c;)V", "Lqc/E;", "b", "()V", "", "sql", "Lx2/k;", "P", "(Ljava/lang/String;)Lx2/k;", "s", "t0", "H0", "q0", "", "g1", "()Z", "query", "Landroid/database/Cursor;", "D0", "(Ljava/lang/String;)Landroid/database/Cursor;", "Lx2/j;", "m1", "(Lx2/j;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "G1", "(Lx2/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "u0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "E", "(Ljava/lang/String;)V", "bindArgs", "s0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "close", "q", "Lt2/c;", "isOpen", "m", "()Ljava/lang/String;", "path", "q1", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "y", "()Ljava/util/List;", "attachedDbs", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class a implements p357x2.g {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final p297t2.c autoCloser;

        /* JADX INFO: renamed from: t2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lx2/g;", "obj", "", "Landroid/util/Pair;", "", "a", "(Lx2/g;)Ljava/util/List;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class C0536a extends n implements Function1<p357x2.g, List<? extends Pair<String, String>>> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0536a f46607q = new C0536a();

            C0536a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Pair<String, String>> invoke(p357x2.g obj) {
                l.g(obj, "obj");
                return obj.y();
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "db", "", "a", "(Lx2/g;)Ljava/lang/Object;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class b extends n implements Function1<p357x2.g, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ String f46608q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.f46608q = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p357x2.g db2) {
                l.g(db2, "db");
                db2.E(this.f46608q);
                return null;
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "db", "", "a", "(Lx2/g;)Ljava/lang/Object;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class c extends n implements Function1<p357x2.g, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ String f46609q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Object[] f46610u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.f46609q = str;
                this.f46610u = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p357x2.g db2) {
                l.g(db2, "db");
                db2.s0(this.f46609q, this.f46610u);
                return null;
            }
        }

        /* JADX INFO: renamed from: t2.d$a$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
        /* synthetic */ class C0537d extends C2926j implements Function1<p357x2.g, Boolean> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0537d f46611q = new C0537d();

            C0537d() {
                super(1, p357x2.g.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(p357x2.g p10) {
                l.g(p10, "p0");
                return Boolean.valueOf(p10.g1());
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "db", "", "a", "(Lx2/g;)Ljava/lang/Boolean;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class e extends n implements Function1<p357x2.g, Boolean> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final e f46612q = new e();

            e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(p357x2.g db2) {
                l.g(db2, "db");
                return Boolean.valueOf(db2.q1());
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "obj", "", "a", "(Lx2/g;)Ljava/lang/String;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class f extends n implements Function1<p357x2.g, String> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final f f46613q = new f();

            f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(p357x2.g obj) {
                l.g(obj, "obj");
                return obj.m();
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "it", "", "a", "(Lx2/g;)Ljava/lang/Object;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class g extends n implements Function1<p357x2.g, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final g f46614q = new g();

            g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p357x2.g it) {
                l.g(it, "it");
                return null;
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/g;", "db", "", "a", "(Lx2/g;)Ljava/lang/Integer;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class h extends n implements Function1<p357x2.g, Integer> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ String f46615q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ int f46616u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ ContentValues f46617v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ String f46618w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Object[] f46619x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(String str, int i10, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.f46615q = str;
                this.f46616u = i10;
                this.f46617v = contentValues;
                this.f46618w = str2;
                this.f46619x = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(p357x2.g db2) {
                l.g(db2, "db");
                return Integer.valueOf(db2.u0(this.f46615q, this.f46616u, this.f46617v, this.f46618w, this.f46619x));
            }
        }

        public a(p297t2.c autoCloser) {
            l.g(autoCloser, "autoCloser");
            this.autoCloser = autoCloser;
        }

        @Override // p357x2.g
        public Cursor D0(String query) {
            l.g(query, "query");
            try {
                return new c(this.autoCloser.j().D0(query), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.e();
                throw th;
            }
        }

        @Override // p357x2.g
        public void E(String sql) {
            l.g(sql, "sql");
            this.autoCloser.g(new b(sql));
        }

        @Override // p357x2.g
        public Cursor G1(j query, CancellationSignal cancellationSignal) {
            l.g(query, "query");
            try {
                return new c(this.autoCloser.j().G1(query, cancellationSignal), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.e();
                throw th;
            }
        }

        @Override // p357x2.g
        public void H0() {
            if (this.autoCloser.getDelegateDatabase() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                p357x2.g delegateDatabase = this.autoCloser.getDelegateDatabase();
                l.d(delegateDatabase);
                delegateDatabase.H0();
            } finally {
                this.autoCloser.e();
            }
        }

        @Override // p357x2.g
        public k P(String sql) {
            l.g(sql, "sql");
            return new b(sql, this.autoCloser);
        }

        public final void b() {
            this.autoCloser.g(g.f46614q);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.autoCloser.d();
        }

        @Override // p357x2.g
        public boolean g1() {
            if (this.autoCloser.getDelegateDatabase() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.g(C0537d.f46611q)).booleanValue();
        }

        @Override // p357x2.g
        public boolean isOpen() {
            p357x2.g delegateDatabase = this.autoCloser.getDelegateDatabase();
            if (delegateDatabase == null) {
                return false;
            }
            return delegateDatabase.isOpen();
        }

        @Override // p357x2.g
        public String m() {
            return (String) this.autoCloser.g(f.f46613q);
        }

        @Override // p357x2.g
        public Cursor m1(j query) {
            l.g(query, "query");
            try {
                return new c(this.autoCloser.j().m1(query), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.e();
                throw th;
            }
        }

        @Override // p357x2.g
        public void q0() {
            E e10;
            p357x2.g delegateDatabase = this.autoCloser.getDelegateDatabase();
            if (delegateDatabase != null) {
                delegateDatabase.q0();
                e10 = E.f45250a;
            } else {
                e10 = null;
            }
            if (e10 == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // p357x2.g
        public boolean q1() {
            return ((Boolean) this.autoCloser.g(e.f46612q)).booleanValue();
        }

        @Override // p357x2.g
        public void s() {
            try {
                this.autoCloser.j().s();
            } catch (Throwable th) {
                this.autoCloser.e();
                throw th;
            }
        }

        @Override // p357x2.g
        public void s0(String sql, Object[] bindArgs) {
            l.g(sql, "sql");
            l.g(bindArgs, "bindArgs");
            this.autoCloser.g(new c(sql, bindArgs));
        }

        @Override // p357x2.g
        public void t0() {
            try {
                this.autoCloser.j().t0();
            } catch (Throwable th) {
                this.autoCloser.e();
                throw th;
            }
        }

        @Override // p357x2.g
        public int u0(String table, int conflictAlgorithm, ContentValues values, String whereClause, Object[] whereArgs) {
            l.g(table, "table");
            l.g(values, "values");
            return ((Number) this.autoCloser.g(new h(table, conflictAlgorithm, values, whereClause, whereArgs))).intValue();
        }

        @Override // p357x2.g
        public List<Pair<String, String>> y() {
            return (List) this.autoCloser.g(C0536a.f46607q);
        }
    }

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\n \n*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0018J \u0010\u001a\u001a\n \n*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ6\u0010\u001d\u001a(\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00160\u0016 \n*\u0014\u0012\u000e\b\u0001\u0012\n \n*\u0004\u0018\u00010\u00160\u0016\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001f\u0010\u0015J\u0018\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\n \n*\u0004\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b)\u0010*J\u0018\u0010,\u001a\u00020+2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b.\u0010\u0015J\u0018\u00100\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b0\u00101J \u00102\u001a\n \n*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b2\u0010\u001bJ\u0018\u00103\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b3\u0010*J\u0010\u00105\u001a\u000204H\u0096\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u000204H\u0096\u0001¢\u0006\u0004\b7\u00106J\u0010\u00108\u001a\u000204H\u0096\u0001¢\u0006\u0004\b8\u00106J\u0010\u00109\u001a\u000204H\u0096\u0001¢\u0006\u0004\b9\u00106J\u0010\u0010:\u001a\u000204H\u0096\u0001¢\u0006\u0004\b:\u00106J\u0010\u0010;\u001a\u000204H\u0096\u0001¢\u0006\u0004\b;\u00106J\u0018\u0010<\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b<\u0010=J\u0018\u0010>\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b>\u0010=J\u0010\u0010?\u001a\u000204H\u0096\u0001¢\u0006\u0004\b?\u00106J\u0010\u0010@\u001a\u000204H\u0096\u0001¢\u0006\u0004\b@\u00106J\u0010\u0010A\u001a\u000204H\u0096\u0001¢\u0006\u0004\bA\u00106J\u0018\u0010B\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\bB\u0010=J\u0010\u0010C\u001a\u000204H\u0096\u0001¢\u0006\u0004\bC\u00106J \u0010E\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010D0DH\u0096\u0001¢\u0006\u0004\bE\u0010FJ \u0010H\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010G0GH\u0096\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u000204H\u0097\u0001¢\u0006\u0004\bJ\u00106J(\u0010K\u001a\n \n*\u0004\u0018\u00010#0#2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\bK\u0010LJ0\u0010O\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010M0M2\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010N0NH\u0096\u0001¢\u0006\u0004\bO\u0010PJ \u0010Q\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010D0DH\u0096\u0001¢\u0006\u0004\bQ\u0010FJ \u0010R\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010G0GH\u0096\u0001¢\u0006\u0004\bR\u0010IJ\u000f\u0010S\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u0010J%\u0010W\u001a\u00020\f2\u0006\u0010T\u001a\u00020M2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020N0UH\u0017¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020NH\u0017¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\b\u0012\u0004\u0012\u00020N0UH\u0017¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\f2\u0006\u0010]\u001a\u00020#H\u0017¢\u0006\u0004\b^\u0010_R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006d"}, d2 = {"Lt2/d$c;", "Landroid/database/Cursor;", "delegate", "Lt2/c;", "autoCloser", "<init>", "(Landroid/database/Cursor;Lt2/c;)V", "", "p0", "Landroid/database/CharArrayBuffer;", "kotlin.jvm.PlatformType", "p1", "Lqc/E;", "copyStringToBuffer", "(ILandroid/database/CharArrayBuffer;)V", "deactivate", "()V", "", "getBlob", "(I)[B", "getColumnCount", "()I", "", "getColumnIndex", "(Ljava/lang/String;)I", "getColumnIndexOrThrow", "getColumnName", "(I)Ljava/lang/String;", "", "getColumnNames", "()[Ljava/lang/String;", "getCount", "", "getDouble", "(I)D", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "", "getFloat", "(I)F", "getInt", "(I)I", "", "getLong", "(I)J", "getPosition", "", "getShort", "(I)S", "getString", "getType", "", "getWantsAllOnMoveCalls", "()Z", "isAfterLast", "isBeforeFirst", "isClosed", "isFirst", "isLast", "isNull", "(I)Z", "move", "moveToFirst", "moveToLast", "moveToNext", "moveToPosition", "moveToPrevious", "Landroid/database/ContentObserver;", "registerContentObserver", "(Landroid/database/ContentObserver;)V", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "(Landroid/database/DataSetObserver;)V", "requery", "respond", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "setNotificationUri", "(Landroid/content/ContentResolver;Landroid/net/Uri;)V", "unregisterContentObserver", "unregisterDataSetObserver", "close", "cr", "", "uris", "setNotificationUris", "(Landroid/content/ContentResolver;Ljava/util/List;)V", "getNotificationUri", "()Landroid/net/Uri;", "getNotificationUris", "()Ljava/util/List;", "extras", "setExtras", "(Landroid/os/Bundle;)V", "q", "Landroid/database/Cursor;", "u", "Lt2/c;", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    private static final class c implements Cursor {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final Cursor delegate;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final p297t2.c autoCloser;

        public c(Cursor delegate, p297t2.c autoCloser) {
            l.g(delegate, "delegate");
            l.g(autoCloser, "autoCloser");
            this.delegate = delegate;
            this.autoCloser = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
            this.autoCloser.e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int p10, CharArrayBuffer p11) {
            this.delegate.copyStringToBuffer(p10, p11);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.delegate.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int p10) {
            return this.delegate.getBlob(p10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String p10) {
            return this.delegate.getColumnIndex(p10);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String p10) {
            return this.delegate.getColumnIndexOrThrow(p10);
        }

        @Override // android.database.Cursor
        public String getColumnName(int p10) {
            return this.delegate.getColumnName(p10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.delegate.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int p10) {
            return this.delegate.getDouble(p10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.delegate.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int p10) {
            return this.delegate.getFloat(p10);
        }

        @Override // android.database.Cursor
        public int getInt(int p10) {
            return this.delegate.getInt(p10);
        }

        @Override // android.database.Cursor
        public long getLong(int p10) {
            return this.delegate.getLong(p10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return p357x2.c.a(this.delegate);
        }

        @Override // android.database.Cursor
        public List<Uri> getNotificationUris() {
            return f.a(this.delegate);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.delegate.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int p10) {
            return this.delegate.getShort(p10);
        }

        @Override // android.database.Cursor
        public String getString(int p10) {
            return this.delegate.getString(p10);
        }

        @Override // android.database.Cursor
        public int getType(int p10) {
            return this.delegate.getType(p10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.delegate.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.delegate.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.delegate.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.delegate.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.delegate.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.delegate.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int p10) {
            return this.delegate.isNull(p10);
        }

        @Override // android.database.Cursor
        public boolean move(int p10) {
            return this.delegate.move(p10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.delegate.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.delegate.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.delegate.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int p10) {
            return this.delegate.moveToPosition(p10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.delegate.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver p10) {
            this.delegate.registerContentObserver(p10);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver p10) {
            this.delegate.registerDataSetObserver(p10);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.delegate.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle p10) {
            return this.delegate.respond(p10);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle extras) {
            l.g(extras, "extras");
            e.a(this.delegate, extras);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver p10, Uri p11) {
            this.delegate.setNotificationUri(p10, p11);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver cr, List<? extends Uri> uris) {
            l.g(cr, "cr");
            l.g(uris, "uris");
            f.b(this.delegate, cr, uris);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver p10) {
            this.delegate.unregisterContentObserver(p10);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver p10) {
            this.delegate.unregisterDataSetObserver(p10);
        }
    }

    public d(h delegate, p297t2.c autoCloser) {
        l.g(delegate, "delegate");
        l.g(autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
        autoCloser.k(getDelegate());
        this.autoClosingDb = new a(autoCloser);
    }

    @Override // p297t2.g
    /* JADX INFO: renamed from: b, reason: from getter */
    public h getDelegate() {
        return this.delegate;
    }

    @Override // p357x2.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.autoClosingDb.close();
    }

    @Override // p357x2.h
    /* JADX INFO: renamed from: getDatabaseName */
    public String getName() {
        return this.delegate.getName();
    }

    @Override // p357x2.h
    public g getWritableDatabase() {
        this.autoClosingDb.b();
        return this.autoClosingDb;
    }

    @Override // p357x2.h
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        this.delegate.setWriteAheadLoggingEnabled(enabled);
    }

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R(\u00103\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00130/j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lt2/d$b;", "Lx2/k;", "", "sql", "Lt2/c;", "autoCloser", "<init>", "(Ljava/lang/String;Lt2/c;)V", "T", "Lkotlin/Function1;", "block", "t", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "supportSQLiteStatement", "Lqc/E;", "p", "(Lx2/k;)V", "", "bindIndex", "", "value", "A", "(ILjava/lang/Object;)V", "close", "()V", "O", "()I", "", "C1", "()J", "index", "Z0", "(I)V", "n0", "(IJ)V", "", "V", "(ID)V", "F", "(ILjava/lang/String;)V", "", "y0", "(I[B)V", "q", "Ljava/lang/String;", "u", "Lt2/c;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "v", "Ljava/util/ArrayList;", "binds", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    private static final class b implements k {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final String sql;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final p297t2.c autoCloser;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<Object> binds;

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/k;", "obj", "", "a", "(Lx2/k;)Ljava/lang/Long;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class a extends n implements Function1<k, Long> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final a f46623q = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long invoke(k obj) {
                l.g(obj, "obj");
                return Long.valueOf(obj.C1());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: t2.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lx2/g;", "db", "a", "(Lx2/g;)Ljava/lang/Object;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class C0538b<T> extends n implements Function1<g, T> {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Function1<k, T> f46625u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0538b(Function1<? super k, ? extends T> function1) {
                super(1);
                this.f46625u = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final T invoke(g db2) {
                l.g(db2, "db");
                k kVarP = db2.P(b.this.sql);
                b.this.p(kVarP);
                return this.f46625u.invoke(kVarP);
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/k;", "obj", "", "a", "(Lx2/k;)Ljava/lang/Integer;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
        static final class c extends n implements Function1<k, Integer> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final c f46626q = new c();

            c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(k obj) {
                l.g(obj, "obj");
                return Integer.valueOf(obj.O());
            }
        }

        public b(String sql, p297t2.c autoCloser) {
            l.g(sql, "sql");
            l.g(autoCloser, "autoCloser");
            this.sql = sql;
            this.autoCloser = autoCloser;
            this.binds = new ArrayList<>();
        }

        private final void A(int bindIndex, Object value) {
            int size;
            int i10 = bindIndex - 1;
            if (i10 >= this.binds.size() && (size = this.binds.size()) <= i10) {
                while (true) {
                    this.binds.add(null);
                    if (size == i10) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.binds.set(i10, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void p(k supportSQLiteStatement) {
            Iterator<T> it = this.binds.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                Object obj = this.binds.get(i10);
                if (obj == null) {
                    supportSQLiteStatement.Z0(i11);
                } else if (obj instanceof Long) {
                    supportSQLiteStatement.n0(i11, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    supportSQLiteStatement.V(i11, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    supportSQLiteStatement.F(i11, (String) obj);
                } else if (obj instanceof byte[]) {
                    supportSQLiteStatement.y0(i11, (byte[]) obj);
                }
                i10 = i11;
            }
        }

        private final <T> T t(Function1<? super k, ? extends T> block) {
            return (T) this.autoCloser.g(new C0538b(block));
        }

        @Override // p357x2.k
        public long C1() {
            return ((Number) t(a.f46623q)).longValue();
        }

        @Override // p357x2.i
        public void F(int index, String value) {
            l.g(value, "value");
            A(index, value);
        }

        @Override // p357x2.k
        public int O() {
            return ((Number) t(c.f46626q)).intValue();
        }

        @Override // p357x2.i
        public void V(int index, double value) {
            A(index, Double.valueOf(value));
        }

        @Override // p357x2.i
        public void Z0(int index) {
            A(index, null);
        }

        @Override // p357x2.i
        public void n0(int index, long value) {
            A(index, Long.valueOf(value));
        }

        @Override // p357x2.i
        public void y0(int index, byte[] value) {
            l.g(value, "value");
            A(index, value);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
