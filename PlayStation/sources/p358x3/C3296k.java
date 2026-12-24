package p358x3;

import D3.c;
import D3.d;
import D3.h;
import G3.e;
import K3.i;
import K3.j;
import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p145j0.l;

/* JADX INFO: renamed from: x3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes.dex */
public class C3296k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<e>> f49435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, O> f49436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f49437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, c> f49438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<h> f49439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l<d> f49440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p145j0.h<e> f49441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<e> f49442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f49443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f49444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f49445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f49446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f49447o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f49449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f49450r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y f49433a = new Y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f49434b = new HashSet<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f49448p = 0;

    public void a(String str) {
        K3.d.c(str);
        this.f49434b.add(str);
    }

    public Rect b() {
        return this.f49443k;
    }

    public l<d> c() {
        return this.f49440h;
    }

    public float d() {
        return (long) ((e() / this.f49446n) * 1000.0f);
    }

    public float e() {
        return this.f49445m - this.f49444l;
    }

    public float f() {
        return this.f49445m;
    }

    public Map<String, c> g() {
        return this.f49438f;
    }

    public float h(float f10) {
        return i.i(this.f49444l, this.f49445m, f10);
    }

    public float i() {
        return this.f49446n;
    }

    public Map<String, O> j() {
        float fE = j.e();
        if (fE != this.f49437e) {
            for (Map.Entry<String, O> entry : this.f49436d.entrySet()) {
                this.f49436d.put(entry.getKey(), entry.getValue().a(this.f49437e / fE));
            }
        }
        this.f49437e = fE;
        return this.f49436d;
    }

    public List<e> k() {
        return this.f49442j;
    }

    public h l(String str) {
        int size = this.f49439g.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = this.f49439g.get(i10);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f49448p;
    }

    public Y n() {
        return this.f49433a;
    }

    public List<e> o(String str) {
        return this.f49435c.get(str);
    }

    public float p() {
        return this.f49444l;
    }

    public boolean q() {
        return this.f49447o;
    }

    public void r(int i10) {
        this.f49448p += i10;
    }

    public void s(Rect rect, float f10, float f11, float f12, List<e> list, p145j0.h<e> hVar, Map<String, List<e>> map, Map<String, O> map2, float f13, l<d> lVar, Map<String, c> map3, List<h> list2, int i10, int i11) {
        this.f49443k = rect;
        this.f49444l = f10;
        this.f49445m = f11;
        this.f49446n = f12;
        this.f49442j = list;
        this.f49441i = hVar;
        this.f49435c = map;
        this.f49436d = map2;
        this.f49437e = f13;
        this.f49440h = lVar;
        this.f49438f = map3;
        this.f49439g = list2;
        this.f49449q = i10;
        this.f49450r = i11;
    }

    public e t(long j10) {
        return this.f49441i.f(j10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<e> it = this.f49442j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().z("\t"));
        }
        return sb2.toString();
    }

    public void u(boolean z10) {
        this.f49447o = z10;
    }

    public void v(boolean z10) {
        this.f49433a.b(z10);
    }
}
