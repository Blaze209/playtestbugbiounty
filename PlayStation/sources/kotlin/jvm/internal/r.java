package kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference1Impl.java */
/* JADX INFO: loaded from: classes2.dex */
public class r extends q {
    public r(Mc.f fVar, String str, String str2) {
        super(AbstractC2919c.NO_RECEIVER, ((InterfaceC2920d) fVar).e(), str, str2, !(fVar instanceof Mc.d) ? 1 : 0);
    }

    @Override // Mc.n
    public Object get(Object obj) {
        return g0().call(obj);
    }

    public r(Class cls, String str, String str2, int i10) {
        super(AbstractC2919c.NO_RECEIVER, cls, str, str2, i10);
    }
}
