package Zc;

import Vc.x0;
import Vc.y0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12811c = new a();

    private a() {
        super("package", false);
    }

    @Override // Vc.y0
    public Integer a(y0 visibility) {
        l.g(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        return x0.f10151a.b(visibility) ? 1 : -1;
    }

    @Override // Vc.y0
    public String b() {
        return "public/*package*/";
    }

    @Override // Vc.y0
    public y0 d() {
        return x0.g.f10160c;
    }
}
