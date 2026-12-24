package kotlin.jvm.internal;

/* JADX INFO: compiled from: PropertyReference1.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w extends y implements Mc.n {
    public w() {
    }

    @Override // kotlin.jvm.internal.AbstractC2919c
    protected Mc.c computeReflected() {
        return D.h(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public w(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // Mc.l
    /* JADX INFO: renamed from: f */
    public Mc.n.a g0() {
        return ((Mc.n) getReflected()).g0();
    }
}
