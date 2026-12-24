package p128hd;

import Dd.f;
import Ed.a;
import Id.InterfaceC0770w;
import Ld.n;
import Nd.p;
import Vc.I;
import Vc.l0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p065dd.c;
import p081ed.A;
import p081ed.C2140d;
import p081ed.InterfaceC2156u;
import p081ed.InterfaceC2157v;
import p097fd.i;
import p097fd.j;
import p097fd.o;
import p173kd.b;
import p203md.e0;
import p218nd.D;
import p218nd.v;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f36731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2156u f36732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f36733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p218nd.n f36734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f36735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0770w f36736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f36737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f36738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f36739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f36740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n f36741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final D f36742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l0 f36743m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c f36744n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final I f36745o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Sc.o f36746p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2140d f36747q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e0 f36748r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC2157v f36749s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f36750t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p f36751u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p081ed.D f36752v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final A f36753w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f f36754x;

    public d(n storageManager, InterfaceC2156u finder, v kotlinClassFinder, p218nd.n deserializedDescriptorResolver, o signaturePropagator, InterfaceC0770w errorReporter, j javaResolverCache, i javaPropertyInitializerEvaluator, a samConversionResolver, b sourceElementFactory, n moduleClassResolver, D packagePartProvider, l0 supertypeLoopChecker, c lookupTracker, I module, Sc.o reflectionTypes, C2140d annotationTypeQualifierResolver, e0 signatureEnhancement, InterfaceC2157v javaClassesTracker, e settings, p kotlinTypeChecker, p081ed.D javaTypeEnhancementState, A javaModuleResolver, f syntheticPartsProvider) {
        l.g(storageManager, "storageManager");
        l.g(finder, "finder");
        l.g(kotlinClassFinder, "kotlinClassFinder");
        l.g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        l.g(signaturePropagator, "signaturePropagator");
        l.g(errorReporter, "errorReporter");
        l.g(javaResolverCache, "javaResolverCache");
        l.g(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        l.g(samConversionResolver, "samConversionResolver");
        l.g(sourceElementFactory, "sourceElementFactory");
        l.g(moduleClassResolver, "moduleClassResolver");
        l.g(packagePartProvider, "packagePartProvider");
        l.g(supertypeLoopChecker, "supertypeLoopChecker");
        l.g(lookupTracker, "lookupTracker");
        l.g(module, "module");
        l.g(reflectionTypes, "reflectionTypes");
        l.g(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        l.g(signatureEnhancement, "signatureEnhancement");
        l.g(javaClassesTracker, "javaClassesTracker");
        l.g(settings, "settings");
        l.g(kotlinTypeChecker, "kotlinTypeChecker");
        l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
        l.g(javaModuleResolver, "javaModuleResolver");
        l.g(syntheticPartsProvider, "syntheticPartsProvider");
        this.f36731a = storageManager;
        this.f36732b = finder;
        this.f36733c = kotlinClassFinder;
        this.f36734d = deserializedDescriptorResolver;
        this.f36735e = signaturePropagator;
        this.f36736f = errorReporter;
        this.f36737g = javaResolverCache;
        this.f36738h = javaPropertyInitializerEvaluator;
        this.f36739i = samConversionResolver;
        this.f36740j = sourceElementFactory;
        this.f36741k = moduleClassResolver;
        this.f36742l = packagePartProvider;
        this.f36743m = supertypeLoopChecker;
        this.f36744n = lookupTracker;
        this.f36745o = module;
        this.f36746p = reflectionTypes;
        this.f36747q = annotationTypeQualifierResolver;
        this.f36748r = signatureEnhancement;
        this.f36749s = javaClassesTracker;
        this.f36750t = settings;
        this.f36751u = kotlinTypeChecker;
        this.f36752v = javaTypeEnhancementState;
        this.f36753w = javaModuleResolver;
        this.f36754x = syntheticPartsProvider;
    }

    public final C2140d a() {
        return this.f36747q;
    }

    public final p218nd.n b() {
        return this.f36734d;
    }

    public final InterfaceC0770w c() {
        return this.f36736f;
    }

    public final InterfaceC2156u d() {
        return this.f36732b;
    }

    public final InterfaceC2157v e() {
        return this.f36749s;
    }

    public final A f() {
        return this.f36753w;
    }

    public final i g() {
        return this.f36738h;
    }

    public final j h() {
        return this.f36737g;
    }

    public final p081ed.D i() {
        return this.f36752v;
    }

    public final v j() {
        return this.f36733c;
    }

    public final p k() {
        return this.f36751u;
    }

    public final c l() {
        return this.f36744n;
    }

    public final I m() {
        return this.f36745o;
    }

    public final n n() {
        return this.f36741k;
    }

    public final D o() {
        return this.f36742l;
    }

    public final Sc.o p() {
        return this.f36746p;
    }

    public final e q() {
        return this.f36750t;
    }

    public final e0 r() {
        return this.f36748r;
    }

    public final o s() {
        return this.f36735e;
    }

    public final b t() {
        return this.f36740j;
    }

    public final n u() {
        return this.f36731a;
    }

    public final l0 v() {
        return this.f36743m;
    }

    public final f w() {
        return this.f36754x;
    }

    public final d x(j javaResolverCache) {
        l.g(javaResolverCache, "javaResolverCache");
        return new d(this.f36731a, this.f36732b, this.f36733c, this.f36734d, this.f36735e, this.f36736f, javaResolverCache, this.f36738h, this.f36739i, this.f36740j, this.f36741k, this.f36742l, this.f36743m, this.f36744n, this.f36745o, this.f36746p, this.f36747q, this.f36748r, this.f36749s, this.f36750t, this.f36751u, this.f36752v, this.f36753w, null, 8388608, null);
    }

    public /* synthetic */ d(n nVar, InterfaceC2156u interfaceC2156u, v vVar, p218nd.n nVar2, o oVar, InterfaceC0770w interfaceC0770w, j jVar, i iVar, a aVar, b bVar, n nVar3, D d10, l0 l0Var, c cVar, I i10, Sc.o oVar2, C2140d c2140d, e0 e0Var, InterfaceC2157v interfaceC2157v, e eVar, p pVar, p081ed.D d11, A a10, f fVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, interfaceC2156u, vVar, nVar2, oVar, interfaceC0770w, jVar, iVar, aVar, bVar, nVar3, d10, l0Var, cVar, i10, oVar2, c2140d, e0Var, interfaceC2157v, eVar, pVar, d11, a10, (i11 & 8388608) != 0 ? f.f1670a.a() : fVar);
    }
}
