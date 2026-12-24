package p235p0;

import p220o0.d;
import p220o0.e;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f42232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f42233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e.b f42234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f42235e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42236f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f42237g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f42238h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f42239i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f42240j = b.NONE;

    /* JADX INFO: compiled from: WidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42241a;

        static {
            int[] iArr = new int[d.b.values().length];
            f42241a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42241a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42241a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42241a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42241a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WidgetRun.java */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(e eVar) {
        this.f42232b = eVar;
    }

    private void l(int i10, int i11) {
        int i12 = this.f42231a;
        if (i12 == 0) {
            this.f42235e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f42235e.d(Math.min(g(this.f42235e.f42217m, i10), i11));
            return;
        }
        if (i12 == 2) {
            e eVarG = this.f42232b.G();
            if (eVarG != null) {
                g gVar = (i10 == 0 ? eVarG.f41371e : eVarG.f41373f).f42235e;
                if (gVar.f42205j) {
                    e eVar = this.f42232b;
                    this.f42235e.d(g((int) ((gVar.f42202g * (i10 == 0 ? eVar.f41395q : eVar.f41401t)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        e eVar2 = this.f42232b;
        m mVar = eVar2.f41371e;
        e.b bVar = mVar.f42234d;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && mVar.f42231a == 3) {
            l lVar = eVar2.f41373f;
            if (lVar.f42234d == bVar2 && lVar.f42231a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            mVar = eVar2.f41373f;
        }
        if (mVar.f42235e.f42205j) {
            float fT = eVar2.t();
            this.f42235e.d(i10 == 1 ? (int) ((mVar.f42235e.f42202g / fT) + 0.5f) : (int) ((fT * mVar.f42235e.f42202g) + 0.5f));
        }
    }

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f42207l.add(fVar2);
        fVar.f42201f = i10;
        fVar2.f42206k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f42207l.add(fVar2);
        fVar.f42207l.add(this.f42235e);
        fVar.f42203h = i10;
        fVar.f42204i = gVar;
        fVar2.f42206k.add(fVar);
        gVar.f42206k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        int iMax;
        if (i11 == 0) {
            e eVar = this.f42232b;
            int i12 = eVar.f41393p;
            iMax = Math.max(eVar.f41391o, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax == i10) {
                return i10;
            }
        } else {
            e eVar2 = this.f42232b;
            int i13 = eVar2.f41399s;
            iMax = Math.max(eVar2.f41397r, i10);
            if (i13 > 0) {
                iMax = Math.min(i13, i10);
            }
            if (iMax == i10) {
                return i10;
            }
        }
        return iMax;
    }

    protected final f h(d dVar) {
        d dVar2 = dVar.f41321d;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f41319b;
        int i10 = a.f42241a[dVar2.f41320c.ordinal()];
        if (i10 == 1) {
            return eVar.f41371e.f42238h;
        }
        if (i10 == 2) {
            return eVar.f41371e.f42239i;
        }
        if (i10 == 3) {
            return eVar.f41373f.f42238h;
        }
        if (i10 == 4) {
            return eVar.f41373f.f42228k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f41373f.f42239i;
    }

    protected final f i(d dVar, int i10) {
        d dVar2 = dVar.f41321d;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f41319b;
        m mVar = i10 == 0 ? eVar.f41371e : eVar.f41373f;
        int i11 = a.f42241a[dVar2.f41320c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f42239i;
        }
        return mVar.f42238h;
    }

    public long j() {
        g gVar = this.f42235e;
        if (gVar.f42205j) {
            return gVar.f42202g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f42237g;
    }

    abstract boolean m();

    protected void n(d dVar, d dVar2, d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f42205j && fVarH2.f42205j) {
            int iC = fVarH.f42202g + dVar2.c();
            int iC2 = fVarH2.f42202g - dVar3.c();
            int i11 = iC2 - iC;
            if (!this.f42235e.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f42235e;
            if (gVar.f42205j) {
                if (gVar.f42202g == i11) {
                    this.f42238h.d(iC);
                    this.f42239i.d(iC2);
                    return;
                }
                e eVar = this.f42232b;
                float fW = i10 == 0 ? eVar.w() : eVar.K();
                if (fVarH == fVarH2) {
                    iC = fVarH.f42202g;
                    iC2 = fVarH2.f42202g;
                    fW = 0.5f;
                }
                this.f42238h.d((int) (iC + 0.5f + (((iC2 - iC) - this.f42235e.f42202g) * fW)));
                this.f42239i.d(this.f42238h.f42202g + this.f42235e.f42202g);
            }
        }
    }

    @Override // p235p0.d
    public void a(d dVar) {
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
