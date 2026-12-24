package p353wd;

import java.io.IOException;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f48326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f48327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f48328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile q f48329d;

    protected void a(q qVar) {
        if (this.f48329d != null) {
            return;
        }
        synchronized (this) {
            if (this.f48329d != null) {
                return;
            }
            try {
                if (this.f48326a != null) {
                    this.f48329d = qVar.i().c(this.f48326a, this.f48327b);
                } else {
                    this.f48329d = qVar;
                }
            } catch (IOException unused) {
            }
        }
    }

    public int b() {
        return this.f48328c ? this.f48329d.e() : this.f48326a.size();
    }

    public q c(q qVar) {
        a(qVar);
        return this.f48329d;
    }

    public q d(q qVar) {
        q qVar2 = this.f48329d;
        this.f48329d = qVar;
        this.f48326a = null;
        this.f48328c = true;
        return qVar2;
    }
}
