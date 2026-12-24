package B4;

import android.app.DownloadManager;
import android.database.Cursor;
import android.os.SystemClock;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: OnProgress.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Callable<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.eko.b f922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.eko.a f923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C4.b f927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f928g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f929h = true;

    public c(com.eko.b bVar, com.eko.a aVar, long j10, long j11, long j12, C4.b bVar2) {
        this.f922a = bVar;
        this.f923b = aVar;
        this.f924c = j10;
        this.f925d = j11;
        this.f926e = j12;
        this.f927f = bVar2;
    }

    private long b(String str, Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex != -1) {
            return (long) cursor.getDouble(columnIndex);
        }
        return 0L;
    }

    private long c(int i10) {
        if (i10 != 1) {
            return i10 != 4 ? 250L : 2000L;
        }
        return 1000L;
    }

    private void d() {
        this.f928g = false;
        this.f929h = false;
    }

    private void e() {
        this.f928g = false;
        this.f929h = true;
    }

    private boolean f(Cursor cursor) {
        long jB = b("total_size", cursor);
        if (jB <= 0) {
            jB = this.f926e;
        }
        this.f926e = jB;
        long jB2 = b("bytes_so_far", cursor);
        if (jB2 <= 0) {
            jB2 = this.f925d;
        }
        long j10 = jB2;
        this.f925d = j10;
        long j11 = this.f926e;
        if (j11 > 0) {
            this.f927f.onProgress(this.f922a.f23455q, j10, j11);
        }
        long j12 = this.f926e;
        if (j12 > 0) {
            long j13 = this.f925d;
            if (j13 > 0 && j13 == j12) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d call() throws Exception {
        while (this.f928g) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(this.f924c);
            try {
                Cursor cursorQuery = this.f923b.f23454b.query(query);
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i10 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("status"));
                        if (i10 == 8) {
                            e();
                        } else {
                            if (i10 == 16) {
                                throw new Exception(this.f923b.f(i10, cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("reason"))));
                            }
                            if (f(cursorQuery)) {
                                e();
                            } else {
                                cursorQuery.close();
                                SystemClock.sleep(c(i10));
                            }
                        }
                    } else {
                        d();
                    }
                    cursorQuery.close();
                    break;
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e10) {
                d();
                this.f923b.a(this.f924c);
                throw e10;
            }
        }
        if (this.f929h) {
            return new d(this.f922a.f23455q, this.f925d, this.f926e);
        }
        return null;
    }
}
