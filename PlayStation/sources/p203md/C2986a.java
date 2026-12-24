package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2986a implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2989d f40331q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC2989d.a f40332u;

    public C2986a(AbstractC2989d abstractC2989d, AbstractC2989d.a aVar) {
        this.f40331q = abstractC2989d;
        this.f40332u = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(AbstractC2989d.i(this.f40331q, this.f40332u, obj));
    }
}
