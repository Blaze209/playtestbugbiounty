package p218nd;

import Vc.i0;
import Vc.j0;
import kotlin.jvm.internal.l;
import p143id.D;

/* JADX INFO: compiled from: KotlinJvmBinaryPackageSourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D f41032b;

    public y(D packageFragment) {
        l.g(packageFragment, "packageFragment");
        this.f41032b = packageFragment;
    }

    @Override // Vc.i0
    public j0 a() {
        j0 NO_SOURCE_FILE = j0.f10126a;
        l.f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public String toString() {
        return this.f41032b + ": " + this.f41032b.O0().keySet();
    }
}
