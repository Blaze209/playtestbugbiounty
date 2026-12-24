package p016ad;

import Id.InterfaceC0770w;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: RuntimeErrorReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements InterfaceC0770w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f13407b = new j();

    private j() {
    }

    @Override // Id.InterfaceC0770w
    public void a(InterfaceC1166e descriptor, List<String> unresolvedSuperClasses) {
        l.g(descriptor, "descriptor");
        l.g(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // Id.InterfaceC0770w
    public void b(InterfaceC1163b descriptor) {
        l.g(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
