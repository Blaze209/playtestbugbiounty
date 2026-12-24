package p158jd;

import Md.AbstractC0880f0;
import Nd.g;
import Vc.InterfaceC1166e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1166e f37732q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i f37733u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AbstractC0880f0 f37734v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a f37735w;

    public h(InterfaceC1166e interfaceC1166e, i iVar, AbstractC0880f0 abstractC0880f0, a aVar) {
        this.f37732q = interfaceC1166e;
        this.f37733u = iVar;
        this.f37734v = abstractC0880f0;
        this.f37735w = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return i.k(this.f37732q, this.f37733u, this.f37734v, this.f37735w, (g) obj);
    }
}
