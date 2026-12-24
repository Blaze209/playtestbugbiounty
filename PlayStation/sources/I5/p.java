package I5;

import android.net.Uri;

/* JADX INFO: compiled from: DefaultCacheKeyFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static p f3757a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3758b = false;

    protected p() {
    }

    public static synchronized p f() {
        try {
            if (f3757a == null) {
                f3757a = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3757a;
    }

    @Override // I5.k
    public F4.d a(U5.b bVar, Object obj) {
        F4.d dVar;
        String name;
        U5.d dVarL = bVar.l();
        if (dVarL != null) {
            F4.d dVarC = dVarL.c();
            name = dVarL.getClass().getName();
            dVar = dVarC;
        } else {
            dVar = null;
            name = null;
        }
        BitmapMemoryCacheKey bitmapMemoryCacheKey = new BitmapMemoryCacheKey(e(bVar.v()).toString(), bVar.r(), bVar.t(), bVar.h(), dVar, name);
        if (f3758b) {
            bitmapMemoryCacheKey.d(null);
        } else {
            bitmapMemoryCacheKey.d(obj);
        }
        return bitmapMemoryCacheKey;
    }

    @Override // I5.k
    public F4.d b(U5.b bVar, Object obj) {
        BitmapMemoryCacheKey bitmapMemoryCacheKey = new BitmapMemoryCacheKey(e(bVar.v()).toString(), bVar.r(), bVar.t(), bVar.h(), null, null);
        if (f3758b) {
            bitmapMemoryCacheKey.d(null);
        } else {
            bitmapMemoryCacheKey.d(obj);
        }
        return bitmapMemoryCacheKey;
    }

    @Override // I5.k
    public F4.d c(U5.b bVar, Object obj) {
        return d(bVar, bVar.v(), obj);
    }

    @Override // I5.k
    public F4.d d(U5.b bVar, Uri uri, Object obj) {
        return new F4.i(e(uri).toString());
    }

    protected Uri e(Uri uri) {
        return uri;
    }
}
