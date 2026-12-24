package Zc;

import Vc.x0;
import Vc.y0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f12812c = new b();

    private b() {
        super("protected_and_package", true);
    }

    @Override // Vc.y0
    public Integer a(y0 visibility) {
        l.g(visibility, "visibility");
        if (l.c(this, visibility)) {
            return 0;
        }
        if (visibility == x0.b.f10155c) {
            return null;
        }
        return Integer.valueOf(x0.f10151a.b(visibility) ? 1 : -1);
    }

    @Override // Vc.y0
    public String b() {
        return "protected/*protected and package*/";
    }

    @Override // Vc.y0
    public y0 d() {
        return x0.g.f10160c;
    }
}
