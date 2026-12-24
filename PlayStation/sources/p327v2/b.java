package p327v2;

import Cc.a;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import app.notifee.core.event.NotificationEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;
import p297t2.r;
import p357x2.g;
import p357x2.j;

/* JADX INFO: compiled from: DBUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lt2/r;", "db", "Lx2/j;", "sqLiteQuery", "", "maybeCopy", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", "b", "(Lt2/r;Lx2/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;", "Lx2/g;", "Lqc/E;", "a", "(Lx2/g;)V", "Ljava/io/File;", "databaseFile", "", "c", "(Ljava/io/File;)I", "room-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class b {
    public static final void a(g db2) throws IOException {
        l.g(db2, "db");
        List listC = C3181o.c();
        Cursor cursorD0 = db2.D0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorD0.moveToNext()) {
            try {
                listC.add(cursorD0.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.a(cursorD0, th);
                    throw th2;
                }
            }
        }
        E e10 = E.f45250a;
        a.a(cursorD0, null);
        for (String triggerName : C3181o.a(listC)) {
            l.f(triggerName, "triggerName");
            if (Zd.l.H(triggerName, "room_fts_content_sync_", false, 2, null)) {
                db2.E("DROP TRIGGER IF EXISTS " + triggerName);
            }
        }
    }

    public static final Cursor b(r db2, j sqLiteQuery, boolean z10, CancellationSignal cancellationSignal) {
        l.g(db2, "db");
        l.g(sqLiteQuery, "sqLiteQuery");
        Cursor cursorX = db2.x(sqLiteQuery, cancellationSignal);
        if (!z10 || !(cursorX instanceof AbstractWindowedCursor)) {
            return cursorX;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorX;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? a.a(cursorX) : cursorX;
    }

    public static final int c(File databaseFile) throws IOException {
        l.g(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            a.a(channel, null);
            return i10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(channel, th);
                throw th2;
            }
        }
    }
}
