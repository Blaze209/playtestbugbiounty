package Id;

/* JADX INFO: renamed from: Id.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0754f extends AbstractC0749a<Wc.c> implements InterfaceC0753e<Wc.c, Ad.g<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0755g f4021b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0754f(Vc.I module, Vc.N notFoundClasses, Hd.a protocol) {
        super(protocol);
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.l.g(protocol, "protocol");
        this.f4021b = new C0755g(module, notFoundClasses);
    }

    @Override // Id.InterfaceC0756h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Wc.c i(p248pd.b proto, p278rd.c nameResolver) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        return this.f4021b.a(proto, nameResolver);
    }

    @Override // Id.InterfaceC0753e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Ad.g<?> d(N container, p248pd.n proto, Md.U expectedType) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(expectedType, "expectedType");
        return null;
    }

    @Override // Id.InterfaceC0753e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Ad.g<?> j(N container, p248pd.n proto, Md.U expectedType) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(expectedType, "expectedType");
        p248pd.b.C0487b.c cVar = (p248pd.b.C0487b.c) p278rd.e.a(proto, m().b());
        if (cVar == null) {
            return null;
        }
        return this.f4021b.f(expectedType, cVar, container.b());
    }
}
