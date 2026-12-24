package G4;

import java.io.IOException;

/* JADX INFO: compiled from: SettableCacheEvent.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements F4.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f3198i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static l f3199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f3200k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F4.d f3201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IOException f3206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private F4.c.a f3207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f3208h;

    private l() {
    }

    public static l a() {
        synchronized (f3198i) {
            try {
                l lVar = f3199j;
                if (lVar == null) {
                    return new l();
                }
                f3199j = lVar.f3208h;
                lVar.f3208h = null;
                f3200k--;
                return lVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c() {
        this.f3201a = null;
        this.f3202b = null;
        this.f3203c = 0L;
        this.f3204d = 0L;
        this.f3205e = 0L;
        this.f3206f = null;
        this.f3207g = null;
    }

    public void b() {
        synchronized (f3198i) {
            try {
                if (f3200k < 5) {
                    c();
                    f3200k++;
                    l lVar = f3199j;
                    if (lVar != null) {
                        this.f3208h = lVar;
                    }
                    f3199j = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l d(F4.d dVar) {
        this.f3201a = dVar;
        return this;
    }

    public l e(long j10) {
        this.f3204d = j10;
        return this;
    }

    public l f(long j10) {
        this.f3205e = j10;
        return this;
    }

    public l g(F4.c.a aVar) {
        this.f3207g = aVar;
        return this;
    }

    public l h(IOException iOException) {
        this.f3206f = iOException;
        return this;
    }

    public l i(long j10) {
        this.f3203c = j10;
        return this;
    }

    public l j(String str) {
        this.f3202b = str;
        return this;
    }
}
