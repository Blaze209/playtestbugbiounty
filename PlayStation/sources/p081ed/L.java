package p081ed;

import kotlin.jvm.functions.Function1;
import p323ud.c;

/* JADX INFO: loaded from: classes3.dex */
class L implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final M f32178q;

    public L(M m10) {
        this.f32178q = m10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return M.c(this.f32178q, (c) obj);
    }
}
