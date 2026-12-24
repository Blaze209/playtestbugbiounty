package p357x2;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.util.Pair;
import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SupportSQLiteDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010$\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00022\u0012\u0010#\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\"\u0018\u00010!H&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\"0!H&¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000fR\u0016\u0010.\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\r8gX¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u000fR(\u00105\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000202\u0018\u0001018fX¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00066À\u0006\u0001"}, d2 = {"Lx2/g;", "Ljava/io/Closeable;", "", "sql", "Lx2/k;", "P", "(Ljava/lang/String;)Lx2/k;", "Lqc/E;", "s", "()V", "t0", "H0", "q0", "", "g1", "()Z", "query", "Landroid/database/Cursor;", "D0", "(Ljava/lang/String;)Landroid/database/Cursor;", "Lx2/j;", "m1", "(Lx2/j;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "G1", "(Lx2/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "u0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "E", "(Ljava/lang/String;)V", "bindArgs", "s0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "isOpen", "m", "()Ljava/lang/String;", "path", "q1", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "y", "()Ljava/util/List;", "attachedDbs", "sqlite_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public interface g extends Closeable {
    Cursor D0(String query);

    void E(String sql);

    Cursor G1(j query, CancellationSignal cancellationSignal);

    void H0();

    k P(String sql);

    boolean g1();

    boolean isOpen();

    String m();

    Cursor m1(j query);

    void q0();

    boolean q1();

    void s();

    void s0(String sql, Object[] bindArgs);

    void t0();

    int u0(String table, int conflictAlgorithm, ContentValues values, String whereClause, Object[] whereArgs);

    List<Pair<String, String>> y();
}
