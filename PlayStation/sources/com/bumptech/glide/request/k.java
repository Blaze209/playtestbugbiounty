package com.bumptech.glide.request;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f23418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f23419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f23420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f23421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e.a f23422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f23423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23424g;

    public k(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f23422e = aVar;
        this.f23423f = aVar;
        this.f23419b = obj;
        this.f23418a = eVar;
    }

    private boolean m() {
        e eVar = this.f23418a;
        return eVar == null || eVar.l(this);
    }

    private boolean n() {
        e eVar = this.f23418a;
        return eVar == null || eVar.f(this);
    }

    private boolean o() {
        e eVar = this.f23418a;
        return eVar == null || eVar.h(this);
    }

    @Override // com.bumptech.glide.request.d
    public void a() {
        synchronized (this.f23419b) {
            try {
                if (!this.f23423f.b()) {
                    this.f23423f = e.a.PAUSED;
                    this.f23421d.a();
                }
                if (!this.f23422e.b()) {
                    this.f23422e = e.a.PAUSED;
                    this.f23420c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e, com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f23419b) {
            try {
                z10 = this.f23421d.b() || this.f23420c.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void c(d dVar) {
        synchronized (this.f23419b) {
            try {
                if (!dVar.equals(this.f23420c)) {
                    this.f23423f = e.a.FAILED;
                    return;
                }
                this.f23422e = e.a.FAILED;
                e eVar = this.f23418a;
                if (eVar != null) {
                    eVar.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f23419b) {
            this.f23424g = false;
            e.a aVar = e.a.CLEARED;
            this.f23422e = aVar;
            this.f23423f = aVar;
            this.f23421d.clear();
            this.f23420c.clear();
        }
    }

    @Override // com.bumptech.glide.request.e
    public e d() {
        e eVarD;
        synchronized (this.f23419b) {
            try {
                e eVar = this.f23418a;
                eVarD = eVar != null ? eVar.d() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVarD;
    }

    @Override // com.bumptech.glide.request.d
    public boolean e(d dVar) {
        if (!(dVar instanceof k)) {
            return false;
        }
        k kVar = (k) dVar;
        if (this.f23420c == null) {
            if (kVar.f23420c != null) {
                return false;
            }
        } else if (!this.f23420c.e(kVar.f23420c)) {
            return false;
        }
        if (this.f23421d == null) {
            if (kVar.f23421d != null) {
                return false;
            }
        } else if (!this.f23421d.e(kVar.f23421d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.e
    public boolean f(d dVar) {
        boolean z10;
        synchronized (this.f23419b) {
            try {
                z10 = n() && dVar.equals(this.f23420c) && !b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        boolean z10;
        synchronized (this.f23419b) {
            z10 = this.f23422e == e.a.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean h(d dVar) {
        boolean z10;
        synchronized (this.f23419b) {
            try {
                z10 = o() && (dVar.equals(this.f23420c) || this.f23422e != e.a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f23419b) {
            try {
                this.f23424g = true;
                try {
                    if (this.f23422e != e.a.SUCCESS) {
                        e.a aVar = this.f23423f;
                        e.a aVar2 = e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f23423f = aVar2;
                            this.f23421d.i();
                        }
                    }
                    if (this.f23424g) {
                        e.a aVar3 = this.f23422e;
                        e.a aVar4 = e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f23422e = aVar4;
                            this.f23420c.i();
                        }
                    }
                    this.f23424g = false;
                } catch (Throwable th) {
                    this.f23424g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f23419b) {
            z10 = this.f23422e == e.a.RUNNING;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void j(d dVar) {
        synchronized (this.f23419b) {
            try {
                if (dVar.equals(this.f23421d)) {
                    this.f23423f = e.a.SUCCESS;
                    return;
                }
                this.f23422e = e.a.SUCCESS;
                e eVar = this.f23418a;
                if (eVar != null) {
                    eVar.j(this);
                }
                if (!this.f23423f.b()) {
                    this.f23421d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean k() {
        boolean z10;
        synchronized (this.f23419b) {
            z10 = this.f23422e == e.a.SUCCESS;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean l(d dVar) {
        boolean z10;
        synchronized (this.f23419b) {
            try {
                z10 = m() && dVar.equals(this.f23420c) && this.f23422e != e.a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void p(d dVar, d dVar2) {
        this.f23420c = dVar;
        this.f23421d = dVar2;
    }
}
