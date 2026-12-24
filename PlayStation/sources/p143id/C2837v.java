package p143id;

import Vc.h0;
import kotlin.jvm.functions.Function1;
import p323ud.f;

/* JADX INFO: renamed from: id.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2837v implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h0 f37244q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2841z f37245u;

    public C2837v(h0 h0Var, C2841z c2841z) {
        this.f37244q = h0Var;
        this.f37245u = c2841z;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C2841z.g1(this.f37244q, this.f37245u, (f) obj);
    }
}
