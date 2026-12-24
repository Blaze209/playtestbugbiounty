package p235p0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DependencyNode.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f42199d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f42201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42202g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f42196a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42197b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42198c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f42200e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f42203h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f42204i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42205j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f42206k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f42207l = new ArrayList();

    /* JADX INFO: compiled from: DependencyNode.java */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(m mVar) {
        this.f42199d = mVar;
    }

    @Override // p235p0.d
    public void a(d dVar) {
        Iterator<f> it = this.f42207l.iterator();
        while (it.hasNext()) {
            if (!it.next().f42205j) {
                return;
            }
        }
        this.f42198c = true;
        d dVar2 = this.f42196a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f42197b) {
            this.f42199d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f42207l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f42205j) {
            g gVar = this.f42204i;
            if (gVar != null) {
                if (!gVar.f42205j) {
                    return;
                } else {
                    this.f42201f = this.f42203h * gVar.f42202g;
                }
            }
            d(fVar.f42202g + this.f42201f);
        }
        d dVar3 = this.f42196a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f42206k.add(dVar);
        if (this.f42205j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f42207l.clear();
        this.f42206k.clear();
        this.f42205j = false;
        this.f42202g = 0;
        this.f42198c = false;
        this.f42197b = false;
    }

    public void d(int i10) {
        if (this.f42205j) {
            return;
        }
        this.f42205j = true;
        this.f42202g = i10;
        for (d dVar : this.f42206k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f42199d.f42232b.r());
        sb2.append(":");
        sb2.append(this.f42200e);
        sb2.append("(");
        sb2.append(this.f42205j ? Integer.valueOf(this.f42202g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f42207l.size());
        sb2.append(":d=");
        sb2.append(this.f42206k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
