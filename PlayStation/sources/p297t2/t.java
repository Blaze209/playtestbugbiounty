package p297t2;

import Cc.a;
import android.database.Cursor;
import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p357x2.g;
import p357x2.h;

/* JADX INFO: compiled from: RoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0017\u0018\u0000 \u00172\u00020\u0001:\u0003\u001f\u0012\u001bB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ'\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e¨\u0006 "}, d2 = {"Lt2/t;", "Lx2/h$a;", "Lt2/f;", "configuration", "Lt2/t$b;", "delegate", "", "identityHash", "legacyHash", "<init>", "(Lt2/f;Lt2/t$b;Ljava/lang/String;Ljava/lang/String;)V", "Lx2/g;", "db", "Lqc/E;", "h", "(Lx2/g;)V", "j", "i", "b", "d", "", "oldVersion", "newVersion", "g", "(Lx2/g;II)V", "e", "f", "c", "Lt2/f;", "Lt2/t$b;", "Ljava/lang/String;", "a", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public class t extends h.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private f configuration;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b delegate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String identityHash;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String legacyHash;

    /* JADX INFO: renamed from: t2.t$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lt2/t$a;", "", "<init>", "()V", "Lx2/g;", "db", "", "b", "(Lx2/g;)Z", "a", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(g db2) throws IOException {
            l.g(db2, "db");
            Cursor cursorD0 = db2.D0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z10 = false;
                if (cursorD0.moveToFirst() && cursorD0.getInt(0) == 0) {
                    z10 = true;
                }
                a.a(cursorD0, null);
                return z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.a(cursorD0, th);
                    throw th2;
                }
            }
        }

        public final boolean b(g db2) throws IOException {
            l.g(db2, "db");
            Cursor cursorD0 = db2.D0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z10 = false;
                if (cursorD0.moveToFirst() && cursorD0.getInt(0) != 0) {
                    z10 = true;
                }
                a.a(cursorD0, null);
                return z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.a(cursorD0, th);
                    throw th2;
                }
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Lt2/t$b;", "", "", "version", "<init>", "(I)V", "Lx2/g;", "database", "Lqc/E;", "b", "(Lx2/g;)V", "a", "d", "c", "db", "Lt2/t$c;", "g", "(Lx2/g;)Lt2/t$c;", "f", "e", "I", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final int version;

        public b(int i10) {
            this.version = i10;
        }

        public abstract void a(g database);

        public abstract void b(g database);

        public abstract void c(g database);

        public abstract void d(g database);

        public abstract void e(g database);

        public abstract void f(g database);

        public abstract c g(g db2);
    }

    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lt2/t$c;", "", "", "isValid", "", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "a", "Z", "b", "Ljava/lang/String;", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final boolean isValid;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String expectedFoundMsg;

        public c(boolean z10, String str) {
            this.isValid = z10;
            this.expectedFoundMsg = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(f configuration, b delegate, String identityHash, String legacyHash) {
        super(delegate.version);
        l.g(configuration, "configuration");
        l.g(delegate, "delegate");
        l.g(identityHash, "identityHash");
        l.g(legacyHash, "legacyHash");
        this.configuration = configuration;
        this.delegate = delegate;
        this.identityHash = identityHash;
        this.legacyHash = legacyHash;
    }

    private final void h(g db2) throws IOException {
        if (!INSTANCE.b(db2)) {
            c cVarG = this.delegate.g(db2);
            if (cVarG.isValid) {
                this.delegate.e(db2);
                j(db2);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.expectedFoundMsg);
            }
        }
        Cursor cursorM1 = db2.m1(new p357x2.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorM1.moveToFirst() ? cursorM1.getString(0) : null;
            a.a(cursorM1, null);
            if (l.c(this.identityHash, string) || l.c(this.legacyHash, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.identityHash + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(cursorM1, th);
                throw th2;
            }
        }
    }

    private final void i(g db2) {
        db2.E("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(g db2) {
        i(db2);
        db2.E(s.a(this.identityHash));
    }

    @Override // x2.h.a
    public void b(g db2) {
        l.g(db2, "db");
        super.b(db2);
    }

    @Override // x2.h.a
    public void d(g db2) throws IOException {
        l.g(db2, "db");
        boolean zA = INSTANCE.a(db2);
        this.delegate.a(db2);
        if (!zA) {
            c cVarG = this.delegate.g(db2);
            if (!cVarG.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.expectedFoundMsg);
            }
        }
        j(db2);
        this.delegate.c(db2);
    }

    @Override // x2.h.a
    public void e(g db2, int oldVersion, int newVersion) {
        l.g(db2, "db");
        g(db2, oldVersion, newVersion);
    }

    @Override // x2.h.a
    public void f(g db2) throws IOException {
        l.g(db2, "db");
        super.f(db2);
        h(db2);
        this.delegate.d(db2);
        this.configuration = null;
    }

    @Override // x2.h.a
    public void g(g db2, int oldVersion, int newVersion) {
        List<p312u2.b> listD;
        l.g(db2, "db");
        f fVar = this.configuration;
        if (fVar == null || (listD = fVar.migrationContainer.d(oldVersion, newVersion)) == null) {
            f fVar2 = this.configuration;
            if (fVar2 != null && !fVar2.a(oldVersion, newVersion)) {
                this.delegate.b(db2);
                this.delegate.a(db2);
                return;
            }
            throw new IllegalStateException("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.delegate.f(db2);
        Iterator<T> it = listD.iterator();
        while (it.hasNext()) {
            ((p312u2.b) it.next()).a(db2);
        }
        c cVarG = this.delegate.g(db2);
        if (cVarG.isValid) {
            this.delegate.e(db2);
            j(db2);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + cVarG.expectedFoundMsg);
        }
    }
}
