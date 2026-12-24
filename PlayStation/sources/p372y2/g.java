package p372y2;

import android.database.sqlite.SQLiteProgram;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p357x2.i;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ly2/g;", "Lx2/i;", "Landroid/database/sqlite/SQLiteProgram;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteProgram;)V", "", "index", "Lqc/E;", "Z0", "(I)V", "", "value", "n0", "(IJ)V", "", "V", "(ID)V", "", "F", "(ILjava/lang/String;)V", "", "y0", "(I[B)V", "close", "()V", "q", "Landroid/database/sqlite/SQLiteProgram;", "sqlite-framework_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public class g implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final SQLiteProgram delegate;

    public g(SQLiteProgram delegate) {
        l.g(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p357x2.i
    public void F(int index, String value) {
        l.g(value, "value");
        this.delegate.bindString(index, value);
    }

    @Override // p357x2.i
    public void V(int index, double value) {
        this.delegate.bindDouble(index, value);
    }

    @Override // p357x2.i
    public void Z0(int index) {
        this.delegate.bindNull(index);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // p357x2.i
    public void n0(int index, long value) {
        this.delegate.bindLong(index, value);
    }

    @Override // p357x2.i
    public void y0(int index, byte[] value) {
        l.g(value, "value");
        this.delegate.bindBlob(index, value);
    }
}
