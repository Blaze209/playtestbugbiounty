package Md;

/* JADX INFO: renamed from: Md.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0905t extends s0<C0905t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Wc.h f6189a;

    public C0905t(Wc.h annotations) {
        kotlin.jvm.internal.l.g(annotations, "annotations");
        this.f6189a = annotations;
    }

    @Override // Md.s0
    public Mc.d<? extends C0905t> b() {
        return kotlin.jvm.internal.D.b(C0905t.class);
    }

    @Override // Md.s0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0905t a(C0905t c0905t) {
        return c0905t == null ? this : new C0905t(Wc.j.a(this.f6189a, c0905t.f6189a));
    }

    public final Wc.h e() {
        return this.f6189a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0905t) {
            return kotlin.jvm.internal.l.c(((C0905t) obj).f6189a, this.f6189a);
        }
        return false;
    }

    @Override // Md.s0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0905t c(C0905t c0905t) {
        if (kotlin.jvm.internal.l.c(c0905t, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f6189a.hashCode();
    }
}
