package p368xd;

import Ad.g;
import Ic.ObservableProperty;
import Ic.d;
import Mc.l;
import Md.U;
import Vc.u0;
import app.notifee.core.event.LogEvent;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2918b;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.x;
import p277rc.Q;
import p323ud.c;

/* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements w {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f49758Z = {D.f(new r(D.b(z.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), D.f(new r(D.b(z.class), "withDefinedIn", "getWithDefinedIn()Z")), D.f(new r(D.b(z.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), D.f(new r(D.b(z.class), "modifiers", "getModifiers()Ljava/util/Set;")), D.f(new r(D.b(z.class), "startFromName", "getStartFromName()Z")), D.f(new r(D.b(z.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), D.f(new r(D.b(z.class), "debugMode", "getDebugMode()Z")), D.f(new r(D.b(z.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), D.f(new r(D.b(z.class), LogEvent.LEVEL_VERBOSE, "getVerbose()Z")), D.f(new r(D.b(z.class), "unitReturnType", "getUnitReturnType()Z")), D.f(new r(D.b(z.class), "withoutReturnType", "getWithoutReturnType()Z")), D.f(new r(D.b(z.class), "enhancedTypes", "getEnhancedTypes()Z")), D.f(new r(D.b(z.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), D.f(new r(D.b(z.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), D.f(new r(D.b(z.class), "renderDefaultModality", "getRenderDefaultModality()Z")), D.f(new r(D.b(z.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), D.f(new r(D.b(z.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), D.f(new r(D.b(z.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), D.f(new r(D.b(z.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), D.f(new r(D.b(z.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), D.f(new r(D.b(z.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), D.f(new r(D.b(z.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), D.f(new r(D.b(z.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), D.f(new r(D.b(z.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), D.f(new r(D.b(z.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), D.f(new r(D.b(z.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), D.f(new r(D.b(z.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), D.f(new r(D.b(z.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), D.f(new r(D.b(z.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), D.f(new r(D.b(z.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), D.f(new r(D.b(z.class), "receiverAfterName", "getReceiverAfterName()Z")), D.f(new r(D.b(z.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), D.f(new r(D.b(z.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), D.f(new r(D.b(z.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), D.f(new r(D.b(z.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), D.f(new r(D.b(z.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), D.f(new r(D.b(z.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), D.f(new r(D.b(z.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), D.f(new r(D.b(z.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), D.f(new r(D.b(z.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), D.f(new r(D.b(z.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), D.f(new r(D.b(z.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), D.f(new r(D.b(z.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), D.f(new r(D.b(z.class), "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z")), D.f(new r(D.b(z.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), D.f(new r(D.b(z.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), D.f(new r(D.b(z.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), D.f(new r(D.b(z.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), D.f(new r(D.b(z.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), D.f(new r(D.b(z.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final d f49759A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final d f49760B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final d f49761C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final d f49762D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final d f49763E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final d f49764F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final d f49765G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final d f49766H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final d f49767I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final d f49768J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final d f49769K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final d f49770L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final d f49771M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final d f49772N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final d f49773O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final d f49774P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final d f49775Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final d f49776R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final d f49777S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final d f49778T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final d f49779U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final d f49780V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final d f49781W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final d f49782X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final d f49783Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f49784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f49785b = r0(InterfaceC3317b.c.f49698a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f49786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f49787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f49788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f49789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f49790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f49791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f49792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f49793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f49794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f49795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f49796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d f49797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d f49798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f49799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f49800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f49801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f49802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d f49803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f49804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f49805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d f49806w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final d f49807x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d f49808y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d f49809z;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class a<T> extends ObservableProperty<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f49810b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, z zVar) {
            super(obj);
            this.f49810b = zVar;
        }

        @Override // Ic.ObservableProperty
        protected boolean d(l<?> property, T t10, T t11) {
            kotlin.jvm.internal.l.g(property, "property");
            if (this.f49810b.p0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    public z() {
        Boolean bool = Boolean.TRUE;
        this.f49786c = r0(bool);
        this.f49787d = r0(bool);
        this.f49788e = r0(v.f49750v);
        Boolean bool2 = Boolean.FALSE;
        this.f49789f = r0(bool2);
        this.f49790g = r0(bool2);
        this.f49791h = r0(bool2);
        this.f49792i = r0(bool2);
        this.f49793j = r0(bool2);
        this.f49794k = r0(bool);
        this.f49795l = r0(bool2);
        this.f49796m = r0(bool2);
        this.f49797n = r0(bool2);
        this.f49798o = r0(bool);
        this.f49799p = r0(bool);
        this.f49800q = r0(bool2);
        this.f49801r = r0(bool2);
        this.f49802s = r0(bool2);
        this.f49803t = r0(bool2);
        this.f49804u = r0(bool2);
        this.f49805v = r0(null);
        this.f49806w = r0(bool2);
        this.f49807x = r0(bool2);
        this.f49808y = r0(x.f49756q);
        this.f49809z = r0(y.f49757q);
        this.f49759A = r0(bool);
        this.f49760B = r0(C.RENDER_OPEN);
        this.f49761C = r0(n.b.a.f49723a);
        this.f49762D = r0(F.PLAIN);
        this.f49763E = r0(D.ALL);
        this.f49764F = r0(bool2);
        this.f49765G = r0(bool2);
        this.f49766H = r0(E.DEBUG);
        this.f49767I = r0(bool2);
        this.f49768J = r0(bool2);
        this.f49769K = r0(Q.d());
        this.f49770L = r0(A.f49667a.a());
        this.f49771M = r0(null);
        this.f49772N = r0(EnumC3316a.NO_ARGUMENTS);
        this.f49773O = r0(bool2);
        this.f49774P = r0(bool);
        this.f49775Q = r0(bool);
        this.f49776R = r0(bool2);
        this.f49777S = r0(bool2);
        this.f49778T = r0(bool);
        this.f49779U = r0(bool);
        this.f49780V = r0(bool2);
        this.f49781W = r0(bool2);
        this.f49782X = r0(bool2);
        this.f49783Y = r0(bool);
    }

    private final <T> d<z, T> r0(T t10) {
        Ic.a aVar = Ic.a.f3933a;
        return new a(t10, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U s0(U it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v(u0 it) {
        kotlin.jvm.internal.l.g(it, "it");
        return "...";
    }

    public boolean A() {
        return ((Boolean) this.f49792i.a(this, f49758Z[7])).booleanValue();
    }

    public InterfaceC3317b B() {
        return (InterfaceC3317b) this.f49785b.a(this, f49758Z[0]);
    }

    public Function1<u0, String> C() {
        return (Function1) this.f49809z.a(this, f49758Z[24]);
    }

    public boolean D() {
        return ((Boolean) this.f49768J.a(this, f49758Z[34])).booleanValue();
    }

    public Set<c> E() {
        return (Set) this.f49769K.a(this, f49758Z[35]);
    }

    public boolean F() {
        return ((Boolean) this.f49778T.a(this, f49758Z[44])).booleanValue();
    }

    public boolean G() {
        return ((Boolean) this.f49804u.a(this, f49758Z[19])).booleanValue();
    }

    public boolean H() {
        return ((Boolean) this.f49783Y.a(this, f49758Z[49])).booleanValue();
    }

    public Set<v> I() {
        return (Set) this.f49788e.a(this, f49758Z[3]);
    }

    public boolean J() {
        return ((Boolean) this.f49797n.a(this, f49758Z[12])).booleanValue();
    }

    public C K() {
        return (C) this.f49760B.a(this, f49758Z[26]);
    }

    public D L() {
        return (D) this.f49763E.a(this, f49758Z[29]);
    }

    public boolean M() {
        return ((Boolean) this.f49779U.a(this, f49758Z[45])).booleanValue();
    }

    public boolean N() {
        return ((Boolean) this.f49781W.a(this, f49758Z[47])).booleanValue();
    }

    public E O() {
        return (E) this.f49766H.a(this, f49758Z[32]);
    }

    public Function1<g<?>, String> P() {
        return (Function1) this.f49805v.a(this, f49758Z[20]);
    }

    public boolean Q() {
        return ((Boolean) this.f49764F.a(this, f49758Z[30])).booleanValue();
    }

    public boolean R() {
        return ((Boolean) this.f49777S.a(this, f49758Z[43])).booleanValue();
    }

    public boolean S() {
        return ((Boolean) this.f49765G.a(this, f49758Z[31])).booleanValue();
    }

    public boolean T() {
        return ((Boolean) this.f49800q.a(this, f49758Z[15])).booleanValue();
    }

    public boolean U() {
        return ((Boolean) this.f49774P.a(this, f49758Z[40])).booleanValue();
    }

    public boolean V() {
        return ((Boolean) this.f49767I.a(this, f49758Z[33])).booleanValue();
    }

    public boolean W() {
        return ((Boolean) this.f49799p.a(this, f49758Z[14])).booleanValue();
    }

    public boolean X() {
        return ((Boolean) this.f49798o.a(this, f49758Z[13])).booleanValue();
    }

    public boolean Y() {
        return ((Boolean) this.f49801r.a(this, f49758Z[16])).booleanValue();
    }

    public boolean Z() {
        return ((Boolean) this.f49776R.a(this, f49758Z[42])).booleanValue();
    }

    @Override // p368xd.w
    public void a(InterfaceC3317b interfaceC3317b) {
        kotlin.jvm.internal.l.g(interfaceC3317b, "<set-?>");
        this.f49785b.b(this, f49758Z[0], interfaceC3317b);
    }

    public boolean a0() {
        return ((Boolean) this.f49775Q.a(this, f49758Z[41])).booleanValue();
    }

    @Override // p368xd.w
    public void b(Set<c> set) {
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.f49770L.b(this, f49758Z[36], set);
    }

    public boolean b0() {
        return ((Boolean) this.f49759A.a(this, f49758Z[25])).booleanValue();
    }

    @Override // p368xd.w
    public boolean c() {
        return w.a.b(this);
    }

    public boolean c0() {
        return ((Boolean) this.f49790g.a(this, f49758Z[5])).booleanValue();
    }

    @Override // p368xd.w
    public void d(boolean z10) {
        this.f49789f.b(this, f49758Z[4], Boolean.valueOf(z10));
    }

    public boolean d0() {
        return ((Boolean) this.f49789f.a(this, f49758Z[4])).booleanValue();
    }

    @Override // p368xd.w
    public void e(Set<? extends v> set) {
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.f49788e.b(this, f49758Z[3], set);
    }

    public F e0() {
        return (F) this.f49762D.a(this, f49758Z[28]);
    }

    @Override // p368xd.w
    public void f(boolean z10) {
        this.f49786c.b(this, f49758Z[1], Boolean.valueOf(z10));
    }

    public Function1<U, U> f0() {
        return (Function1) this.f49808y.a(this, f49758Z[23]);
    }

    @Override // p368xd.w
    public boolean g() {
        return ((Boolean) this.f49796m.a(this, f49758Z[11])).booleanValue();
    }

    public boolean g0() {
        return ((Boolean) this.f49803t.a(this, f49758Z[18])).booleanValue();
    }

    @Override // p368xd.w
    public void h(boolean z10) {
        this.f49807x.b(this, f49758Z[22], Boolean.valueOf(z10));
    }

    public boolean h0() {
        return ((Boolean) this.f49794k.a(this, f49758Z[9])).booleanValue();
    }

    @Override // p368xd.w
    public void i(F f10) {
        kotlin.jvm.internal.l.g(f10, "<set-?>");
        this.f49762D.b(this, f49758Z[28], f10);
    }

    public n.b i0() {
        return (n.b) this.f49761C.a(this, f49758Z[27]);
    }

    @Override // p368xd.w
    public void j(boolean z10) {
        this.f49791h.b(this, f49758Z[6], Boolean.valueOf(z10));
    }

    public boolean j0() {
        return ((Boolean) this.f49793j.a(this, f49758Z[8])).booleanValue();
    }

    @Override // p368xd.w
    public void k(boolean z10) {
        this.f49765G.b(this, f49758Z[31], Boolean.valueOf(z10));
    }

    public boolean k0() {
        return ((Boolean) this.f49786c.a(this, f49758Z[1])).booleanValue();
    }

    @Override // p368xd.w
    public void l(boolean z10) {
        this.f49764F.b(this, f49758Z[30], Boolean.valueOf(z10));
    }

    public boolean l0() {
        return ((Boolean) this.f49787d.a(this, f49758Z[2])).booleanValue();
    }

    @Override // p368xd.w
    public boolean m() {
        return w.a.a(this);
    }

    public boolean m0() {
        return ((Boolean) this.f49795l.a(this, f49758Z[10])).booleanValue();
    }

    @Override // p368xd.w
    public void n(D d10) {
        kotlin.jvm.internal.l.g(d10, "<set-?>");
        this.f49763E.b(this, f49758Z[29], d10);
    }

    public boolean n0() {
        return ((Boolean) this.f49807x.a(this, f49758Z[22])).booleanValue();
    }

    @Override // p368xd.w
    public Set<c> o() {
        return (Set) this.f49770L.a(this, f49758Z[36]);
    }

    public boolean o0() {
        return ((Boolean) this.f49806w.a(this, f49758Z[21])).booleanValue();
    }

    @Override // p368xd.w
    public boolean p() {
        return ((Boolean) this.f49791h.a(this, f49758Z[6])).booleanValue();
    }

    public final boolean p0() {
        return this.f49784a;
    }

    @Override // p368xd.w
    public EnumC3316a q() {
        return (EnumC3316a) this.f49772N.a(this, f49758Z[38]);
    }

    public final void q0() {
        this.f49784a = true;
    }

    @Override // p368xd.w
    public void r(boolean z10) {
        this.f49806w.b(this, f49758Z[21], Boolean.valueOf(z10));
    }

    public final z u() {
        z zVar = new z();
        Iterator itA = C2918b.a(z.class.getDeclaredFields());
        while (itA.hasNext()) {
            Field field = (Field) itA.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    kotlin.jvm.internal.l.f(name, "getName(...)");
                    Zd.l.H(name, "is", false, 2, null);
                    Mc.d dVarB = D.b(z.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    String name3 = field.getName();
                    kotlin.jvm.internal.l.f(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    field.set(zVar, zVar.r0(observableProperty.a(this, new x(dVarB, name2, sb2.toString()))));
                }
            }
        }
        return zVar;
    }

    public boolean w() {
        return ((Boolean) this.f49802s.a(this, f49758Z[17])).booleanValue();
    }

    public boolean x() {
        return ((Boolean) this.f49773O.a(this, f49758Z[39])).booleanValue();
    }

    public Function1<Wc.c, Boolean> y() {
        return (Function1) this.f49771M.a(this, f49758Z[37]);
    }

    public boolean z() {
        return ((Boolean) this.f49782X.a(this, f49758Z[48])).booleanValue();
    }
}
