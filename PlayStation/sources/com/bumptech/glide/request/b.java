package com.bumptech.glide.request;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f23358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f23359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f23360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e.a f23361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f23362f;

    public b(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f23361e = aVar;
        this.f23362f = aVar;
        this.f23357a = obj;
        this.f23358b = eVar;
    }

    private boolean m(d dVar) {
        return dVar.equals(this.f23359c) || (this.f23361e == e.a.FAILED && dVar.equals(this.f23360d));
    }

    private boolean n() {
        e eVar = this.f23358b;
        return eVar == null || eVar.l(this);
    }

    private boolean o() {
        e eVar = this.f23358b;
        return eVar == null || eVar.f(this);
    }

    private boolean p() {
        e eVar = this.f23358b;
        return eVar == null || eVar.h(this);
    }

    @Override // com.bumptech.glide.request.d
    public void a() {
        synchronized (this.f23357a) {
            try {
                e.a aVar = this.f23361e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f23361e = e.a.PAUSED;
                    this.f23359c.a();
                }
                if (this.f23362f == aVar2) {
                    this.f23362f = e.a.PAUSED;
                    this.f23360d.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e, com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                z10 = this.f23359c.b() || this.f23360d.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void c(d dVar) {
        synchronized (this.f23357a) {
            try {
                if (dVar.equals(this.f23360d)) {
                    this.f23362f = e.a.FAILED;
                    e eVar = this.f23358b;
                    if (eVar != null) {
                        eVar.c(this);
                    }
                    return;
                }
                this.f23361e = e.a.FAILED;
                e.a aVar = this.f23362f;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f23362f = aVar2;
                    this.f23360d.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f23357a) {
            try {
                e.a aVar = e.a.CLEARED;
                this.f23361e = aVar;
                this.f23359c.clear();
                if (this.f23362f != aVar) {
                    this.f23362f = aVar;
                    this.f23360d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public e d() {
        e eVarD;
        synchronized (this.f23357a) {
            try {
                e eVar = this.f23358b;
                eVarD = eVar != null ? eVar.d() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVarD;
    }

    @Override // com.bumptech.glide.request.d
    public boolean e(d dVar) {
        if (!(dVar instanceof b)) {
            return false;
        }
        b bVar = (b) dVar;
        return this.f23359c.e(bVar.f23359c) && this.f23360d.e(bVar.f23360d);
    }

    @Override // com.bumptech.glide.request.e
    public boolean f(d dVar) {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                z10 = o() && m(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                e.a aVar = this.f23361e;
                e.a aVar2 = e.a.CLEARED;
                z10 = aVar == aVar2 && this.f23362f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean h(d dVar) {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                z10 = p() && m(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f23357a) {
            try {
                e.a aVar = this.f23361e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f23361e = aVar2;
                    this.f23359c.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                e.a aVar = this.f23361e;
                e.a aVar2 = e.a.RUNNING;
                z10 = aVar == aVar2 || this.f23362f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void j(d dVar) {
        synchronized (this.f23357a) {
            try {
                if (dVar.equals(this.f23359c)) {
                    this.f23361e = e.a.SUCCESS;
                } else if (dVar.equals(this.f23360d)) {
                    this.f23362f = e.a.SUCCESS;
                }
                e eVar = this.f23358b;
                if (eVar != null) {
                    eVar.j(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean k() {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                e.a aVar = this.f23361e;
                e.a aVar2 = e.a.SUCCESS;
                z10 = aVar == aVar2 || this.f23362f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean l(d dVar) {
        boolean z10;
        synchronized (this.f23357a) {
            try {
                z10 = n() && m(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void q(d dVar, d dVar2) {
        this.f23359c = dVar;
        this.f23360d = dVar2;
    }
}
