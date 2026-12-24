package kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference0.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends s implements Mc.i {
    public o(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2919c
    protected Mc.c computeReflected() {
        return D.e(this);
    }

    @Override // Fc.a
    public Object invoke() {
        return get();
    }

    @Override // Mc.l
    public Mc.m.a f() {
        return ((Mc.i) getReflected()).f();
    }

    @Override // Mc.h
    public Mc.i.a g() {
        return ((Mc.i) getReflected()).g();
    }
}
