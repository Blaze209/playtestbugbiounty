package p314u4;

/* JADX INFO: compiled from: RenderOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b.r f47037a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f47038b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f47039c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g.C3199b f47040d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f47041e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g.C3199b f47042f = null;

    public f a(String str) {
        this.f47037a = new b(b.u.RenderOptions).d(str);
        return this;
    }

    public boolean b() {
        b.r rVar = this.f47037a;
        return rVar != null && rVar.f() > 0;
    }

    public boolean c() {
        return this.f47038b != null;
    }

    public boolean d() {
        return this.f47039c != null;
    }

    public boolean e() {
        return this.f47041e != null;
    }

    public boolean f() {
        return this.f47040d != null;
    }

    public boolean g() {
        return this.f47042f != null;
    }

    public f h(float f10, float f11, float f12, float f13) {
        this.f47042f = new g.C3199b(f10, f11, f12, f13);
        return this;
    }
}
