package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2987b implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j0 f40334q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2993h[] f40335u;

    public C2987b(j0 j0Var, C2993h[] c2993hArr) {
        this.f40334q = j0Var;
        this.f40335u = c2993hArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC2989d.e(this.f40334q, this.f40335u, ((Number) obj).intValue());
    }
}
