package p120h5;

import L4.k;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import p105g5.r;

/* JADX INFO: compiled from: GenericDraweeHierarchyBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final r f35491t = r.f34040h;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final r f35492u = r.f34041i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f35493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f35495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f35496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f35497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f35498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f35499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f35500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f35501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f35502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r f35503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f35504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f35505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PointF f35506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorFilter f35507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f35508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<Drawable> f35509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f35510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f35511s;

    public b(Resources resources) {
        this.f35493a = resources;
        s();
    }

    private void s() {
        this.f35494b = 300;
        this.f35495c = 0.0f;
        this.f35496d = null;
        r rVar = f35491t;
        this.f35497e = rVar;
        this.f35498f = null;
        this.f35499g = rVar;
        this.f35500h = null;
        this.f35501i = rVar;
        this.f35502j = null;
        this.f35503k = rVar;
        this.f35504l = f35492u;
        this.f35505m = null;
        this.f35506n = null;
        this.f35507o = null;
        this.f35508p = null;
        this.f35509q = null;
        this.f35510r = null;
        this.f35511s = null;
    }

    public static b t(Resources resources) {
        return new b(resources);
    }

    private void v() {
        List<Drawable> list = this.f35509q;
        if (list != null) {
            Iterator<Drawable> it = list.iterator();
            while (it.hasNext()) {
                k.g(it.next());
            }
        }
    }

    public a a() {
        v();
        return new a(this);
    }

    public ColorFilter b() {
        return this.f35507o;
    }

    public PointF c() {
        return this.f35506n;
    }

    public r d() {
        return this.f35504l;
    }

    public Drawable e() {
        return this.f35508p;
    }

    public int f() {
        return this.f35494b;
    }

    public Drawable g() {
        return this.f35500h;
    }

    public r h() {
        return this.f35501i;
    }

    public List<Drawable> i() {
        return this.f35509q;
    }

    public Drawable j() {
        return this.f35496d;
    }

    public r k() {
        return this.f35497e;
    }

    public Drawable l() {
        return this.f35510r;
    }

    public Drawable m() {
        return this.f35502j;
    }

    public r n() {
        return this.f35503k;
    }

    public Resources o() {
        return this.f35493a;
    }

    public Drawable p() {
        return this.f35498f;
    }

    public r q() {
        return this.f35499g;
    }

    public d r() {
        return this.f35511s;
    }

    public b u(d dVar) {
        this.f35511s = dVar;
        return this;
    }
}
