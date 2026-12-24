package p203md;

import kotlin.jvm.functions.Function1;
import p218nd.F;

/* JADX INFO: renamed from: md.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3008x implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final F f40405q;

    public C3008x(F f10) {
        this.f40405q = f10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.t(this.f40405q, (f0.a.C0453a) obj);
    }
}
