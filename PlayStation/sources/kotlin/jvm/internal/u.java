package kotlin.jvm.internal;

/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends y implements Mc.m {
    public u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2919c
    protected Mc.c computeReflected() {
        return D.g(this);
    }

    @Override // Fc.a
    public Object invoke() {
        return get();
    }

    @Override // Mc.l
    public Mc.m.a f() {
        return ((Mc.m) getReflected()).f();
    }
}
