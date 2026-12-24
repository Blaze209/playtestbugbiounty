package Id;

/* JADX INFO: renamed from: Id.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0765q implements InterfaceC0758j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vc.P f4070a;

    public C0765q(Vc.P packageFragmentProvider) {
        kotlin.jvm.internal.l.g(packageFragmentProvider, "packageFragmentProvider");
        this.f4070a = packageFragmentProvider;
    }

    @Override // Id.InterfaceC0758j
    public C0757i a(p323ud.b classId) {
        C0757i c0757iA;
        kotlin.jvm.internal.l.g(classId, "classId");
        for (Vc.O o10 : Vc.U.c(this.f4070a, classId.f())) {
            if ((o10 instanceof r) && (c0757iA = ((r) o10).F0().a(classId)) != null) {
                return c0757iA;
            }
        }
        return null;
    }
}
