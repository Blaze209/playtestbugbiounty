package p081ed;

import Vc.InterfaceC1163b;
import Vc.h0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ed.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2141e implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h0 f32239q;

    public C2141e(h0 h0Var) {
        this.f32239q = h0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(C2142f.l(this.f32239q, (InterfaceC1163b) obj));
    }
}
