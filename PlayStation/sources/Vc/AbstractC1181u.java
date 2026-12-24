package Vc;

/* JADX INFO: renamed from: Vc.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1181u {
    protected AbstractC1181u() {
    }

    public final Integer a(AbstractC1181u visibility) {
        kotlin.jvm.internal.l.g(visibility, "visibility");
        return b().a(visibility.b());
    }

    public abstract y0 b();

    public abstract String c();

    public final boolean d() {
        return b().c();
    }

    public abstract boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10);

    public abstract AbstractC1181u f();

    public final String toString() {
        return b().toString();
    }
}
