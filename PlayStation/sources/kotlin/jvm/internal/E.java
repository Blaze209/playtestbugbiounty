package kotlin.jvm.internal;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class E {
    public Mc.d b(Class cls) {
        return new C2921e(cls);
    }

    public Mc.f c(Class cls, String str) {
        return new t(cls, str);
    }

    public String h(InterfaceC2924h interfaceC2924h) {
        String string = interfaceC2924h.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String i(n nVar) {
        return h(nVar);
    }

    public Mc.g a(C2925i c2925i) {
        return c2925i;
    }

    public Mc.i d(o oVar) {
        return oVar;
    }

    public Mc.j e(q qVar) {
        return qVar;
    }

    public Mc.m f(u uVar) {
        return uVar;
    }

    public Mc.n g(w wVar) {
        return wVar;
    }
}
