package p024b4;

import U3.a;
import X3.f;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f21875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21876c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f21878e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f21877d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f21874a = new j();

    @Deprecated
    protected e(File file, long j10) {
        this.f21875b = file;
        this.f21876c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized a d() {
        try {
            if (this.f21878e == null) {
                this.f21878e = a.V0(this.f21875b, 1, 1, this.f21876c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f21878e;
    }

    private synchronized void e() {
        this.f21878e = null;
    }

    @Override // p024b4.a
    public void a(f fVar, a.b bVar) {
        String strB = this.f21874a.b(fVar);
        this.f21877d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                a aVarD = d();
                if (aVarD.L0(strB) != null) {
                    this.f21877d.b(strB);
                    return;
                }
                a.c cVarM0 = aVarD.m0(strB);
                if (cVarM0 == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarM0.f(0))) {
                        cVarM0.e();
                    }
                    cVarM0.b();
                    this.f21877d.b(strB);
                } catch (Throwable th) {
                    cVarM0.b();
                    throw th;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
        } catch (Throwable th2) {
            this.f21877d.b(strB);
            throw th2;
        }
    }

    @Override // p024b4.a
    public File b(f fVar) {
        String strB = this.f21874a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            a.e eVarL0 = d().L0(strB);
            if (eVarL0 != null) {
                return eVarL0.a(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // p024b4.a
    public synchronized void clear() {
        try {
            try {
                d().i0();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
