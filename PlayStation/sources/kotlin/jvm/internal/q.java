package kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference1.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends s implements Mc.j {
    public q(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2919c
    protected Mc.c computeReflected() {
        return D.f(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // Mc.l
    /* JADX INFO: renamed from: f */
    public Mc.n.a g0() {
        return ((Mc.j) getReflected()).g0();
    }

    @Override // Mc.h
    public Mc.j.a g() {
        return ((Mc.j) getReflected()).g();
    }
}
