package Id;

/* JADX INFO: compiled from: DeserializedPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r extends Yc.H {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Ld.n f4071z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p323ud.c fqName, Ld.n storageManager, Vc.I module) {
        super(module, fqName);
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(module, "module");
        this.f4071z = storageManager;
    }

    public abstract InterfaceC0758j F0();

    public boolean K0(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        Fd.k kVarR = r();
        return (kVarR instanceof Kd.w) && ((Kd.w) kVarR).t().contains(name);
    }

    public abstract void L0(C0762n c0762n);
}
